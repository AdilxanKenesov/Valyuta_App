package uz.visionsystemcorp.app.miniapp.presenter.screen.home

import androidx.lifecycle.LiveData
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData

interface HomeViewModel {
    val valyutaData: LiveData<List<ValyutaData>>
    val error: LiveData<String>
    val loading: LiveData<Boolean>
    val success: LiveData<String>

    fun loadValyutaData()
}