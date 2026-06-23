package uz.visionsystemcorp.app.miniapp.presenter.screen.detail

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData
import uz.visionsystemcorp.app.miniapp.domain.repository.AppRepository
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class DetailViewModelImpl @Inject constructor( private val appRepository: AppRepository) : DetailViewModel, ViewModel() {
    override val error = MutableLiveData<String>()
    override val loading = MutableLiveData<Boolean>()
    override val success = MutableLiveData<String>()
    override val selectedValyutaData = MutableLiveData<ValyutaData>()
    override val selectedValyutaMenu = MutableLiveData<ValyutaData>()
    override val twoValyutecalculate = MutableLiveData<String>()
    override val valyutaData = MutableLiveData<List<ValyutaData>>()
    override val amountResult = MutableLiveData<String>()

    private fun getData(){
        appRepository.getValyutaData(
            onSuccess = {data->
                valyutaData.value = data
            },
            onError = {msg->
                error.value = msg
            }
        )
    }

    override fun loadSelectedValyutaData(id: Int) {
        loading.value = true
        appRepository.getValyutaData(
            onSuccess = { data->
                loading.value = false
                val first = data.find { it.id == id }
                selectedValyutaData.value = first
                success.value = "Malumotlar yuklandi"

                val second = selectedValyutaMenu.value
                if (first != null && second != null) {
                    calculateValyuta(first, second, "1")
                }
            },
            onError = { msg->
                loading.value = false
                error.value = msg
            }
        )
    }

    override fun selectedMunuByValyutaData(id: Int) {

        loading.value = true
        appRepository.getValyutaData(
            onSuccess = { data ->
                loading.value = false
                val second = data.find { it.id == id }
                selectedValyutaMenu.value = second
                val first = selectedValyutaData.value
                if (first != null && second != null) {
                    calculateValyuta(first, second,"1")
                }
                success.value = "Malumotlar yuklandi"
            },
            onError = { msg ->
                loading.value = false
                error.value = msg
            }
        )


    }


    override fun calculateValyuta(base: ValyutaData, menu: ValyutaData,amountStr: String) {
        val first = base.rate.toDoubleOrNull() ?: 1.0
        val firstNominal = base.nominal.toDoubleOrNull() ?: 1.0
        val second = menu.rate.toDoubleOrNull() ?: 1.0
        val secondNominal = menu.nominal.toDoubleOrNull() ?: 1.0
        val amount = amountStr.toDoubleOrNull() ?: 1.0

        if (first != 0.0 && second != 0.0) {
            val result = (first / second) * (secondNominal / firstNominal)
            twoValyutecalculate.value = "1 ${base.ccy} = ${String.format(Locale.US, "%.4f", result)} ${menu.ccy}"
            val secondResult = amount * result
            amountResult.value = String.format(Locale.US, "%.2f", secondResult)
        }

    }

    init {
        getData()
        selectedMunuByValyutaData(68)
    }

}