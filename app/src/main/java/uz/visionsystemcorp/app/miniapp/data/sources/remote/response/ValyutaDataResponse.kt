package uz.visionsystemcorp.app.miniapp.data.sources.remote.response

import com.google.gson.annotations.SerializedName

data class ValyutaDataResponse(
    val id: Int,
    @SerializedName("Code")
    val code: String,
    @SerializedName("Ccy")
    val ccy: String,
    @SerializedName("CcyNm_RU")
    val ccyNmRu: String,
    @SerializedName("CcyNm_UZ")
    val ccyNmUz: String,
    @SerializedName("CcyNm_UZC")
    val ccyNmUzb: String,
    @SerializedName("CcyNm_EN")
    val ccyNmEn: String,
    @SerializedName("Nominal")
    val nominal: String,
    @SerializedName("Rate")
    val rate: String,
    @SerializedName("Diff")
    val diff: String,
    @SerializedName("Date")
    val date: String

)

/*
  "id": 68,
    "Code": "840",
    "Ccy": "USD",
    "CcyNm_RU": "Доллар США",
    "CcyNm_UZ": "AQSH dollari",
    "CcyNm_UZC": "АҚШ доллари",
    "CcyNm_EN": "US Dollar",
    "Nominal": "1",
    "Rate": "11990.26",
    "Diff": "-68.19",
    "Date": "23.06.2026"
    "
 */