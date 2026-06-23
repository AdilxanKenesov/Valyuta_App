package uz.visionsystemcorp.app.miniapp.presenter.screen.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData
import uz.visionsystemcorp.app.miniapp.domain.repository.AppRepository
import javax.inject.Inject

@HiltViewModel
class HomeViewModelImpl @Inject constructor(
    private val appRepository: AppRepository
) : HomeViewModel, ViewModel() {
    override val valyutaData = MutableLiveData<List<ValyutaData>>()
    override val error = MutableLiveData<String>()
    override val loading = MutableLiveData<Boolean>()
    override val success = MutableLiveData<String>()

    override fun loadValyutaData() {
        loading.value = true
        appRepository.getValyutaData(
            onSuccess = {list->
                loading.value = false
                valyutaData.value = list
                success.value = "Malumotlar yuklandi"
            },
            onError = { msg->
                loading.value = false
                error.value = msg
            }
        )
    }
}