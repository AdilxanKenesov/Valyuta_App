package uz.visionsystemcorp.app.miniapp.data.mapper

import uz.visionsystemcorp.app.miniapp.data.sources.remote.response.ValyutaDataResponse
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData
import uz.visionsystemcorp.app.miniapp.util.getFlagUrl


fun ValyutaDataResponse.toValyutaData(): ValyutaData{
    val flagUrl = getFlagUrl(ccy)
    return ValyutaData(
        id = id,
        ccy = ccy,
        ccyNmUz = ccyNmUz,
        rate = rate,
        diff = diff,
        date = date,
        flagUrl = flagUrl,
        nominal = nominal,

    )
}

