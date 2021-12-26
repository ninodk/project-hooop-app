package com.example.devops_project_android_2122_h2_android.ui.apiCommunication.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json

data class ArtworkX(
    val id: Int,
    val name: String,
    val price: Int
)
