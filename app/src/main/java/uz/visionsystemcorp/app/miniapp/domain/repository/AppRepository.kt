package uz.visionsystemcorp.app.miniapp.domain.repository

import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData

interface AppRepository {
    fun getValyutaData(onSuccess: (List<ValyutaData>) -> Unit, onError: (String) -> Unit)
}