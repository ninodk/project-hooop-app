package com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem

import android.app.Application
import android.os.CountDownTimer
import android.text.format.DateUtils
import androidx.lifecycle.*
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData
import com.example.devops_project_android_2122_h2_android.ui.network.ArtworkProperty

class Kunstwerk_ItemViewModel(artworkProperty: ArtworkProperty, app: Application) : AndroidViewModel(app) {
    private val _selectedArtwork = MutableLiveData<ArtworkProperty>()
    val selectedArtwork: LiveData<ArtworkProperty>
        get() = _selectedArtwork
    init {
        _selectedArtwork.value = artworkProperty
    }

    val displayPropertyPrice = Transformations.map(selectedArtwork) {
        app.applicationContext.getString(
            R.string.display_price
        )
    }
}