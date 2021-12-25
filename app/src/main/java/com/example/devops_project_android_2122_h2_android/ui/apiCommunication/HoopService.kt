package com.example.devops_project_android_2122_h2_android.ui.apiCommunication

import com.example.devops_project_android_2122_h2_android.ui.apiCommunication.data.Artwork
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Deferred
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET


interface HoopService {

    @GET("/api/Artwork")
    fun getArtworks(): Deferred<Artwork>

    @GET("/api/Artwork/{id}")
    fun getCurrentArt(): Deferred<Artwork>


    companion object{
        private val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

        private const val BASE_URL = "https://hooopArt.azurewebsites.net"

        fun create(): HoopService{

            val client = OkHttpClient.Builder()
                .build()



            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addCallAdapterFactory(CoroutineCallAdapterFactory())
                .addConverterFactory(MoshiConverterFactory.create(moshi).asLenient())
                .build()
                .create(HoopService::class.java)}

        val HoopService = create()
    }
}