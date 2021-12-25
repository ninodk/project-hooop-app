package com.example.devops_project_android_2122_h2_android.ui.network

import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData
import com.squareup.moshi.Json

data class KunstwerkProperty(
    var kunstwerkId: Long = 0L,
    var titel: String ="",
    var beschrijving: String ="",
    var prijs: Double =1.0){
    val foto = "https://emojipedia-us.s3.dualstack.us-west-1.amazonaws.com/thumbs/120/apple/285/grinning-face-with-big-eyes_1f603.png"
}
data class ApiKunstwerkContainer (
    @Json(name = "body")
    val apiKunstwerk: List<ApiKunstwerk>
)

data class ApiKunstwerk(
    @Json(name = "naam")
    var kunstwerkNaam: String = "",

    @Json(name = "beschrijving")
    var kunstwerkBeschrijving: String = "",

    @Json(name = "prijs")
    var kunstwerkPrijs: Double = -1.0

)


fun ApiKunstwerkContainer.asDomainModel(): List<KunstwerkProperty>{
    return apiKunstwerk.map{
        KunstwerkProperty(
            titel = it.kunstwerkNaam,
            beschrijving = it.kunstwerkBeschrijving,
            prijs = it.kunstwerkPrijs
        )
    }
}


fun ApiKunstwerkContainer.asDatabaseModel(): Array<KunstwerkData>{
    return apiKunstwerk.map{
        KunstwerkData(
            titelKunstwerk = it.kunstwerkNaam,
            beschrijvingKunstwerk = it.kunstwerkBeschrijving,
            prijs = it.kunstwerkPrijs
        )
    }.toTypedArray()
}



fun ApiKunstwerk.asDatabaseKunstwerk(): KunstwerkData{
    return KunstwerkData(
        titelKunstwerk = kunstwerkNaam,
        beschrijvingKunstwerk = kunstwerkBeschrijving,
        prijs = kunstwerkPrijs
    )
}