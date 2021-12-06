package com.example.devops_project_android_2122_h2_android.ui.kunstwerkAPI

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkApi
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkProperty
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Response
import retrofit2.await
import javax.security.auth.callback.Callback

enum class KunstwerkApiStatus { LOADING, ERROR, DONE }

class FromAPIViewModel: ViewModel() {

    private val _response = MutableLiveData<KunstwerkProperty>()
    val response: LiveData<KunstwerkProperty>
        get() = _response

    private val _status = MutableLiveData<KunstwerkApiStatus>()
    val status: LiveData<KunstwerkApiStatus>
        get() = _status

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
        } catch (e: Exception){
            _status.value = KunstwerkApiStatus.ERROR
        }
    }
}