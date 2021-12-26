//package com.example.devops_project_android_2122_h2_android.ui.repository
//
//import androidx.lifecycle.LiveData
//import androidx.lifecycle.Transformations
//import com.example.devops_project_android_2122_h2_android.ui.apiCommunication.data.ArtworkX
//import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabase
//import com.example.devops_project_android_2122_h2_android.ui.network.*
//import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkApi.mockPutKunstwerk
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import timber.log.Timber
//import androidx.lifecycle.lifecycleScope
//import kotlinx.coroutines.launch
//import java.lang.Exception
//
//class KunstwerkRepository(private val database: HoopDatabase) {
//
//
///*
//    suspend fun getArt(){
//        try {
//            var getArtDeferred = ArtworkApi.retrofitService.getProperties()
//            val art= getArtDeferred.await().artworks
//            val artWorks : LiveData<List<ArtworkX>> =
//                Transformations.map(art){
//                    it.asDomainModel()
//                }
//        }catch (e: Exception){
//
//        }
//
//    }
//*/
//
//
//    //Network call
////    val kunstwerken: LiveData<List<KunstwerkProperty>> =
////        Transformations.map(database.hoopDatabaseDAO.getAllKunstwerkLive()){
////            it.asDomainModel()
////        }
//
//    //Database call
//    suspend fun refreshKunstwerken(){
//        //switch context to IO thread
//        withContext(Dispatchers.IO){
//            val kunstwerken = KunstwerkApi.retrofitService.getKunstwerk().await()
//            database.hoopDatabaseDAO.insertAll(*kunstwerken.asDatabaseModel())
//            Timber.i("end suspend")
//        }
//    }
//
////    suspend fun createKunstwerk(newKunstwerk: KunstwerkProperty, newPrijs: KunstwerkProperty): KunstwerkProperty {
////        val newApiKunstwerk = ApiKunstwerk(
////            kunstwerkNaam = newKunstwerk.titel,
////            kunstwerkPrijs = newPrijs.prijs)
////
////        val checkApiKunstwerk = KunstwerkApi.retrofitService.mockPutKunstwerk(newApiKunstwerk)
////
////        database.hoopDatabaseDAO.insertKunstwerk(checkApiKunstwerk.asDatabaseKunstwerk())
////        return newKunstwerk
////    }
//}
