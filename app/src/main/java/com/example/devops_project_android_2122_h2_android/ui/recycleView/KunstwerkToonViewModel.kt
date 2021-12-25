package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.devops_project_android_2122_h2_android.ui.apiCommunication.HoopService
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO
import com.example.devops_project_android_2122_h2_android.ui.network.ArtworkApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import retrofit2.Callback
import retrofit2.Response
import java.lang.Exception

class KunstwerkToonViewModel(
    val database : HoopDatabaseDAO,
    //val database: HoopService,
    application: Application
) : AndroidViewModel(application) {

    //var kunstwerken = database.getArtworks()
    var kunstwerken = database.getAllKunstwerkLive()
    private val _response = MutableLiveData<String>()
    private var viewModelJob = Job()

    private val coroutineScope = CoroutineScope(viewModelJob + Dispatchers.Main)

    private val _navigateToKunstwerkDetail = MutableLiveData<Long?>()
    val navigateToKunstwerk
        get() = _navigateToKunstwerkDetail


    // The external immutable LiveData for the response String
    val response: LiveData<String>
        get() = _response


    init {
        getArtwork()
    }

    fun onKunstwerkClicked(id: Long) {
        _navigateToKunstwerkDetail.value = id
    }

    fun onKunstwerkNavigated() {
        _navigateToKunstwerkDetail.value = null
    }



    private fun getArtwork() {
        coroutineScope.launch {
            var getArtDeferred = ArtworkApi.retrofitService.getProperties()
            try {
                var listResult = getArtDeferred.await()
                _response.value = "succes: ${listResult.totalAmount} Artwork retrievedNEW ${listResult.artworks.first().id}"
               // kunstwerken = database.getArtworks()
            }
            catch (e : Exception){
                _response.value = "Failure: ${e.message}"

            }


        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelJob.cancel()
    }
}
