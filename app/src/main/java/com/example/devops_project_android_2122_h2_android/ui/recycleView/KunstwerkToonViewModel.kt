package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO

class KunstwerkToonViewModel(
    val database: HoopDatabaseDAO,
    application: Application
) : AndroidViewModel(application) {

    val kunstwerken = database.getAllKunstwerkLive()
}