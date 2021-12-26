package com.example.devops_project_android_2122_h2_android.ui.network

import android.os.Parcel
import android.os.Parcelable
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData
import com.squareup.moshi.Json
import kotlinx.android.parcel.Parcelize
import java.util.*

@Parcelize
data class ArtworkProperty(
    @Json(name = "id")
    var kunstwerkId: String?,
    @Json(name = "name")
    var name: String?,
    @Json(name = "description")
    var description: String?,
    @Json(name = "imageUrl")
    var imgurl: String?,
//    @Json(name = "beginDatum")
//    var beginDatum: Date,
//    @Json(name = "eindDatum")
//    var eindDatum: Date,
    @Json(name = "collectieName")
    var collectieName: String?,
    @Json(name = "categoryNaam")
    var categoryNaam: String?,
    @Json(name = "price")
    var price: Double): Parcelable{
        var prijs :String = "€$price"
    }

//    :Parcelable {
//    constructor(parcel: Parcel) : this(
//        parcel.readString(),
//        parcel.readString(),
//        parcel.readString(),
//        parcel.readString(),
//        parcel.readString(),
//        parcel.readString(),
//        parcel.readDouble()
//    ) {
//    }
//
//    override fun writeToParcel(parcel: Parcel, flags: Int) {
//        parcel.writeString(kunstwerkId)
//        parcel.writeString(name)
//        parcel.writeString(description)
//        parcel.writeString(imgurl)
//        parcel.writeString(collectieName)
//        parcel.writeString(categoryNaam)
//        parcel.writeDouble(price)
//    }
//
//    override fun describeContents(): Int {
//        return 0
//    }
//
//    companion object CREATOR : Parcelable.Creator<ArtworkProperty> {
//        override fun createFromParcel(parcel: Parcel): ArtworkProperty {
//            return ArtworkProperty(parcel)
//        }
//
//        override fun newArray(size: Int): Array<ArtworkProperty?> {
//            return arrayOfNulls(size)
//        }
//    }
//}
//
//
//data class ApiKunstwerkContainer (
//    @Json(name = "body")
//    val apiKunstwerk: List<ApiKunstwerk>
//)
//
//data class ApiKunstwerk(
//    @Json(name = "name")
//    var kunstwerkNaam: String = "",
//
//    @Json(name = "price")
//    var kunstwerkPrijs: Double = -1.0
//
//)
//
//
////fun ApiKunstwerkContainer.asDomainModel(): List<KunstwerkProperty>{
////    return apiKunstwerk.map{
////        KunstwerkProperty(
////            titel = it.kunstwerkNaam,
////            prijs = it.kunstwerkPrijs
////        )
////    }
////}
//
//
//fun ApiKunstwerkContainer.asDatabaseModel(): Array<KunstwerkData>{
//    return apiKunstwerk.map{
//        KunstwerkData(
//            titelKunstwerk = it.kunstwerkNaam,
//            prijs = it.kunstwerkPrijs
//        )
//    }.toTypedArray()
//}
//
//
//
//fun ApiKunstwerk.asDatabaseKunstwerk(): KunstwerkData{
//    return KunstwerkData(
//        titelKunstwerk = kunstwerkNaam,
//        prijs = kunstwerkPrijs
//    )
//}