package com.example.devops_project_android_2122_h2_android.ui.network

import com.squareup.moshi.Moshi
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Deferred
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

private const val BASE_URL = "https://mars.udacity.com/"

private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .addConverterFactory(MoshiConverterFactory.create(moshi))
    .addCallAdapterFactory(CoroutineCallAdapterFactory())
    .baseUrl(BASE_URL)
    .build()

interface KunstwerkApiService {
    @GET("kunstwerken")
    fun getKunstwerk(): Deferred<List<KunstwerkProperty>>
}

object KunstwerkApi {
    val retrofitService: KunstwerkApiService by lazy {
        retrofit.create(KunstwerkApiService::class.java)
    }
}