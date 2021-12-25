package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.devops_project_android_2122_h2_android.ui.apiCommunication.HoopService
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO

class KunstwerkRecycleviewViewModelFactory (
    private val dataSource: HoopDatabaseDAO,
    //private val dataSource : HoopService,
    private val application: Application): ViewModelProvider.Factory {

    @Suppress("unchecked_cast")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(KunstwerkToonViewModel::class.java)) {
            return KunstwerkToonViewModel(dataSource, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}