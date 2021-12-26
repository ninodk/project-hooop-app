package com.example.devops_project_android_2122_h2_android.ui.kunstwerkToevoegen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabase
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO
import kotlinx.coroutines.launch

class KunstwerkToevoegenViewModel(
    val database: HoopDatabaseDAO,
    application: Application
) : AndroidViewModel(application) {
    private val _saveEvent = MutableLiveData<Boolean>()
    private val db = HoopDatabase.getInstance(application.applicationContext)
    init {
        _saveEvent.value = false
    }

    private suspend fun clear() {
        database.clear()
    }

    fun KunstwerkToevoegenClick() {
        _saveEvent.value = true
    }

    fun onClear() {
        viewModelScope.launch {
            // Clear the database table.
            clear()
        }
    }
}
