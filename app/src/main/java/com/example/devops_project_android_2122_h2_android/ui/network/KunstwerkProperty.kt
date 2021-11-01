package com.example.devops_project_android_2122_h2_android.ui.network

import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData
import com.squareup.moshi.Json

data class ArtworkProperty(

    @Json(name = "id")
    var kunstwerkId: String,
    @Json(name = "name")
    var name: String,
    @Json(name = "description")
    var description: String,
    @Json(name = "imageUrl")
    var imgurl: String

)

data class ApiKunstwerkContainer (
    @Json(name = "body")
    val apiKunstwerk: List<ApiKunstwerk>
)

data class ApiKunstwerk(
    @Json(name = "name")
    var kunstwerkNaam: String = "",

    @Json(name = "price")
    var kunstwerkPrijs: Double = -1.0

)


//fun ApiKunstwerkContainer.asDomainModel(): List<KunstwerkProperty>{
//    return apiKunstwerk.map{
//        KunstwerkProperty(
//            titel = it.kunstwerkNaam,
//            prijs = it.kunstwerkPrijs
//        )
//    }
//}


fun ApiKunstwerkContainer.asDatabaseModel(): Array<KunstwerkData>{
    return apiKunstwerk.map{
        KunstwerkData(
            titelKunstwerk = it.kunstwerkNaam,
            prijs = it.kunstwerkPrijs
        )
    }.toTypedArray()
}



fun ApiKunstwerk.asDatabaseKunstwerk(): KunstwerkData{
    return KunstwerkData(
        titelKunstwerk = kunstwerkNaam,
        prijs = kunstwerkPrijs
    )
}