package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO

class KunstwerkToonViewModel(
    val database: HoopDatabaseDAO,
    application: Application
) : AndroidViewModel(application) {

    val kunstwerken = database.getAllKunstwerkLive()

    private val _navigateToKunstwerkDetail = MutableLiveData<Long?>()
    val navigateToKunstwerk
        get() = _navigateToKunstwerkDetail


    fun onKunstwerkClicked(id: Long) {
        _navigateToKunstwerkDetail.value = id
    }

    fun onKunstwerkNavigated() {
        _navigateToKunstwerkDetail.value = null
    }


}



