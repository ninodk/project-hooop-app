//package com.example.devops_project_android_2122_h2_android.ui.network
//
//import com.squareup.moshi.Moshi
//import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
//import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
//import kotlinx.coroutines.Deferred
//import okhttp3.OkHttpClient
//import okhttp3.logging.HttpLoggingInterceptor
//import retrofit2.Call
//import retrofit2.Retrofit
//import retrofit2.converter.moshi.MoshiConverterFactory
//import retrofit2.http.Body
//import retrofit2.http.GET
//import retrofit2.http.POST
//
//private const val BASE_URL = "https://mars.udacity.com/"
//private val logger = HttpLoggingInterceptor().apply{level = HttpLoggingInterceptor.Level.BASIC}
//private val client = OkHttpClient.Builder()
//    .addInterceptor(logger)
//    .build()
//
//private val moshi = Moshi.Builder()
//    .add(KotlinJsonAdapterFactory())
//    .build()
//
//private val retrofit = Retrofit.Builder()
//    .addConverterFactory(MoshiConverterFactory.create(moshi))
//    .addCallAdapterFactory(CoroutineCallAdapterFactory())
//    .baseUrl(BASE_URL)
//    .client(client)
//    .build()
//
//interface KunstwerkApiService {
//    //de value is je endpoint
//    @GET("kunstwerk")
//    fun getKunstwerk(): Deferred<ApiKunstwerkContainer>
//
//    //zo post je, nog niet uitgewerkt
//    @POST("bieding")
//    fun putBieding(@Body joke: ApiKunstwerk): Deferred<ApiKunstwerk>
//}
//
//object KunstwerkApi {
//    val retrofitService: KunstwerkApiService by lazy {
//        retrofit.create(KunstwerkApiService::class.java)
//    }
//    fun KunstwerkApiService.mockPutKunstwerk(kunstwerk: ApiKunstwerk):ApiKunstwerk{
//        return kunstwerk
//    }
//}