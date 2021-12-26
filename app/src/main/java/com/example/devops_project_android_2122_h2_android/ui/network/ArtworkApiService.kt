package com.example.devops_project_android_2122_h2_android.ui.network

import com.example.devops_project_android_2122_h2_android.ui.apiCommunication.HoopService
import com.example.devops_project_android_2122_h2_android.ui.apiCommunication.data.Artwork
import com.example.devops_project_android_2122_h2_android.ui.apiCommunication.data.ArtworkX
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import kotlinx.coroutines.Deferred
import retrofit2.Call

private const val BASE_URL = "https://hooopArt.azurewebsites.net"

/**
 * Build the Moshi object that Retrofit will be using, making sure to add the Kotlin adapter for
 * full Kotlin compatibility.
 */
private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

/**
 * Use the Retrofit builder to build a retrofit object using a Moshi converter with our Moshi
 * object.
 */
private val retrofit = Retrofit.Builder()
    .addConverterFactory(MoshiConverterFactory.create(moshi))
    .addCallAdapterFactory(CoroutineCallAdapterFactory())
    .baseUrl(BASE_URL)
    .build()
/**
 * A public interface that exposes the [getProperties] method
 */
interface ArtworkApiService {
    /**
     * Returns a Retrofit callback that delivers a String
     * The @GET annotation indicates that the "artwork" endpoint will be requested with the GET
     * HTTP method
     */
    @GET("/api/artwork/app")
    fun getArtwork(): Deferred<List<ArtworkProperty>>
}

/**
 * A public Api object that exposes the lazy-initialized Retrofit service
 */
object ArtworkApi {
    val retrofitService : ArtworkApiService by lazy { retrofit.create(ArtworkApiService::class.java) }
}
