package com.example.devops_project_android_2122_h2_android.ui.network

import android.os.Parcelable
import com.squareup.moshi.Json

data class KunstwerkProperty(
    val id: String,
    // used to map img_src from the JSON to imgSrcUrl in our class
    @Json(name = "img_src") val imgSrcUrl: String,
    val type: String,
    val price: Double){

    val foto = "https://emojipedia-us.s3.dualstack.us-west-1.amazonaws.com/thumbs/120/apple/285/grinning-face-with-big-eyes_1f603.png"
}
