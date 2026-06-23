package uz.visionsystemcorp.app.miniapp.data.sources.remote.api

import retrofit2.Call
import retrofit2.http.GET
import uz.visionsystemcorp.app.miniapp.data.sources.remote.response.ValyutaDataResponse

interface ValyutaApi {
    @GET("uz/arkhiv-kursov-valyut/json/")
    fun getValyutaData(): Call<List<ValyutaDataResponse>>
}