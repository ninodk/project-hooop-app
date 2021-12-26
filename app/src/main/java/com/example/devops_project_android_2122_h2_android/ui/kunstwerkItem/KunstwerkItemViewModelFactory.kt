package com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.devops_project_android_2122_h2_android.ui.network.ArtworkProperty

class KunstwerkItemViewModelFactory(
    private val artworkProperty: ArtworkProperty,
    private val application: Application
) : ViewModelProvider.Factory {
    @Suppress("unchecked_cast")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(Kunstwerk_ItemViewModel::class.java)) {
            return Kunstwerk_ItemViewModel(artworkProperty, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
