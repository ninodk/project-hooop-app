package com.example.devops_project_android_2122_h2_android.ui.kunstwerkAPI

import android.app.Application
import androidx.lifecycle.*
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabase
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData
import com.example.devops_project_android_2122_h2_android.ui.network.ApiKunstwerkContainer
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkApi
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkProperty
import com.example.devops_project_android_2122_h2_android.ui.repository.KunstwerkRepository
import kotlinx.coroutines.*
import timber.log.Timber

enum class KunstwerkApiStatus { LOADING, ERROR, DONE }
class FromAPIViewModel(application: Application): AndroidViewModel(application) {

//    private val _response = MutableLiveData<ApiKunstwerkContainer>()
//    val response: LiveData<ApiKunstwerkContainer>
//        get() = _response

    private val _status = MutableLiveData<KunstwerkApiStatus>()
    val status: LiveData<KunstwerkApiStatus>
        get() = _status

    private val database = HoopDatabase.getInstance(application.applicationContext)
    private val kunstwerkRepository = KunstwerkRepository(database)

    val kunstwerken = kunstwerkRepository.kunstwerken
//
//    private var viewModelJob = Job()
//    private val coroutineScope = CoroutineScope(viewModelJob + Dispatchers.Main)

    init {
        Timber.i("getting jokes")
        viewModelScope.launch {
            _status.value = KunstwerkApiStatus.LOADING
            kunstwerkRepository.refreshKunstwerken()
            _status.value = KunstwerkApiStatus.DONE
        }
    }
    /*
    * No longer needed: the repository will take care of this
    * */
//    private suspend fun getKunstwerkProperties() {
//
//
//        _status.value = KunstwerkApiStatus.LOADING
//        var getKunstwerkenDeferred = KunstwerkApi.retrofitService.getKunstwerk()
//
//        try {
//            var res = getKunstwerkenDeferred.await()
//            _status.value = KunstwerkApiStatus.DONE
//            _response.value = res
//        } catch (e: Exception) {
//            _status.value = KunstwerkApiStatus.ERROR
//            _response.value = ArrayList()
//        }
//    }

    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }

    class Factory(val app: Application) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(FromAPIViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return FromAPIViewModel(app) as T
            }
            throw IllegalArgumentException("Unable to construct viewmodel")
        }
    }
}