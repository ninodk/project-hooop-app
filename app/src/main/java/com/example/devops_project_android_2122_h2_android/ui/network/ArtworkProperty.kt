package com.example.devops_project_android_2122_h2_android.ui.network

import android.os.Parcelable
import com.squareup.moshi.Json
import kotlinx.android.parcel.Parcelize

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
    @Json(name = "collectieName")
    var collectieName: String?,
    @Json(name = "categoryNaam")
    var categoryNaam: String?,
    @Json(name = "price")
    var price: Double
) : Parcelable {
    var prijs: String = "€$price"

}
