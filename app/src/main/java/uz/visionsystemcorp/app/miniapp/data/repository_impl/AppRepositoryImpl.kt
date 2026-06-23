package uz.visionsystemcorp.app.miniapp.data.repository_impl

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import uz.visionsystemcorp.app.miniapp.data.mapper.toValyutaData
import uz.visionsystemcorp.app.miniapp.data.sources.remote.api.ValyutaApi
import uz.visionsystemcorp.app.miniapp.data.sources.remote.response.ValyutaDataResponse
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData
import uz.visionsystemcorp.app.miniapp.domain.repository.AppRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepositoryImpl @Inject constructor(private val valyutaApi: ValyutaApi): AppRepository {

    override fun getValyutaData(onSuccess: (List<ValyutaData>) -> Unit, onError: (String) -> Unit) {
        valyutaApi.getValyutaData().enqueue(object : Callback<List<ValyutaDataResponse>>{
            override fun onResponse(call: Call<List<ValyutaDataResponse>?>, response: Response<List<ValyutaDataResponse>?>) {
                if (response.isSuccessful){
                    val data = response.body()
                    if (data != null) {
                        val list = data.map { item->
                            item.toValyutaData()
                        }
                        onSuccess(list)
                    }else{
                        onError("Malumotlar topilmadi")
                    }
                }else{
                    onError("Xatolik: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<ValyutaDataResponse>?>, t: Throwable) {
                onError("xatolik: ${t.message}")
            }

        })
    }

}