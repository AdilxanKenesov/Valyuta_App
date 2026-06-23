package uz.visionsystemcorp.app.miniapp.presenter.screen.detail

import androidx.lifecycle.LiveData
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData

interface DetailViewModel {
    val error: LiveData<String>
    val loading: LiveData<Boolean>
    val success: LiveData<String>
    val selectedValyutaData: LiveData<ValyutaData>
    val selectedValyutaMenu: LiveData<ValyutaData>
    val twoValyutecalculate: LiveData<String>
    val valyutaData: LiveData<List<ValyutaData>>

    val amountResult: LiveData<String>
    fun loadSelectedValyutaData(id: Int)
    fun selectedMunuByValyutaData(id: Int)
    fun calculateValyuta(base: ValyutaData, menu: ValyutaData, amountStr: String)
}