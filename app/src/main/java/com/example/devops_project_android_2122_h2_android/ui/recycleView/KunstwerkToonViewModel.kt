package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO
import com.example.devops_project_android_2122_h2_android.ui.network.ArtworkApi
import com.example.devops_project_android_2122_h2_android.ui.network.ArtworkProperty
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
enum class ArtworkApiStatus { LOADING, ERROR, DONE }

class KunstwerkToonViewModel(
    val database : HoopDatabaseDAO,
    //val database: HoopService,
    application: Application
) : AndroidViewModel(application) {
    private val _status = MutableLiveData<ArtworkApiStatus>()

    // The external immutable LiveData for the response String
    val status: LiveData<ArtworkApiStatus>
        get() = _status

    private val _artwork = MutableLiveData<List<ArtworkProperty>>()

    val artwork: LiveData<List<ArtworkProperty>>
        get() = _artwork

    private val _navigateToSelectedArtwork = MutableLiveData<ArtworkProperty?>()
    val navigateToSelectedArtwork: LiveData<ArtworkProperty?>
        get() = _navigateToSelectedArtwork


    private var viewModelJob = Job()
    private val coroutineScope = CoroutineScope(viewModelJob + Dispatchers.Main)

    private val _navigateToKunstwerkDetail = MutableLiveData<Long?>()
    val navigateToKunstwerk
        get() = _navigateToKunstwerkDetail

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
            var getPropertiesDeferred = ArtworkApi.retrofitService.getArtwork()
            try {
                _status.value = ArtworkApiStatus.LOADING
                //dit word gerunt op een thread door Retrofit
                var listResult = getPropertiesDeferred.await()
                _status.value = ArtworkApiStatus.DONE
                _artwork.value = listResult
            } catch (t: Throwable) {
                _status.value = ArtworkApiStatus.ERROR
                _artwork.value = ArrayList()
            }
        }
    }


    override fun onCleared() {
        super.onCleared()
        viewModelJob.cancel()
    }

    fun displayArtworkDetails(artworkProperty: ArtworkProperty) {
        _navigateToSelectedArtwork.value = artworkProperty
    }
    fun displayArtworkDetailsComplete() {
        _navigateToSelectedArtwork.value = null
    }
}
