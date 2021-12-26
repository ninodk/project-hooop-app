package com.example.devops_project_android_2122_h2_android.ui.kunstwerkToevoegen

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO

class KunstwerkViewModelFactory(
    private val dataSource: HoopDatabaseDAO,
    private val application: Application
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KunstwerkToevoegenViewModel::class.java)) {
            return KunstwerkToevoegenViewModel(dataSource, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
