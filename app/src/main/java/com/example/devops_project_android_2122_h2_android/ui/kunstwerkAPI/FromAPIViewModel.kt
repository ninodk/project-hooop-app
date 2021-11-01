package com.example.devops_project_android_2122_h2_android.ui.kunstwerkAPI

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkApi
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkProperty
import kotlinx.coroutines.*

enum class KunstwerkApiStatus { LOADING, ERROR, DONE }

class FromAPIViewModel: ViewModel() {

    private val _response = MutableLiveData<List<KunstwerkProperty>>()
    val response: LiveData<List<KunstwerkProperty>>
        get() = _response

    private val _status = MutableLiveData<KunstwerkApiStatus>()
    val status: LiveData<KunstwerkApiStatus>
        get() = _status

    private var viewModelJob = Job()
    private val coroutineScope = CoroutineScope(viewModelJob + Dispatchers.Main)

    init {
        viewModelScope.launch {
            getKunstwerkProperties()
        }
    }

    private suspend fun getKunstwerkProperties() {


        _status.value = KunstwerkApiStatus.LOADING
        var getKunstwerkenDeferred = KunstwerkApi.retrofitService.getKunstwerk()

        try {
            var res = getKunstwerkenDeferred.await()
            _status.value = KunstwerkApiStatus.DONE
            _response.value = res
        } catch (e: Exception) {
            _status.value = KunstwerkApiStatus.ERROR
            _response.value = ArrayList()
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }
}