package com.example.devops_project_android_2122_h2_android.ui.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkProperty
import com.squareup.moshi.Json

@Entity(tableName = "kunstwerk_table")
data class KunstwerkData(
    @PrimaryKey(autoGenerate = true)
    var kunstwerkId: Long = 0L,

    @ColumnInfo(name = "kunstwerk_titel")
    @Json(name = "titel") var titelKunstwerk: String = "",

    @ColumnInfo(name = "kunstwerk_beschrijving")
    @Json(name = "beschrijving") var beschrijvingKunstwerk: String = "",

    @ColumnInfo(name = "kunstwerk_prijs")
    var prijs: Double = -1.0

)
//convert Kunstwerk to ApiKunstwerk
fun List<KunstwerkData>.asDomainModel() : List<KunstwerkProperty>{
    return map {
        KunstwerkProperty(
            titel = it.titelKunstwerk,
            beschrijving = it.beschrijvingKunstwerk,
            prijs = it.prijs
        )
    }
}
