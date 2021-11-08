package com.example.devops_project_android_2122_h2_android.ui.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface HoopDatabaseDAO {
    //insert
    @Insert
    fun insert(kunstwerk: KunstwerkData)

    //Update
    @Update
    fun update(kunstwerk: KunstwerkData)


    //kunstwerk get met de id
    @Query("SELECT * from kunstwerk_table WHERE kunstwerkId = :key")
    fun get(key:Long): KunstwerkData

    //alle kolommen verwijderen
    @Query("DELETE FROM kunstwerk_table")
    fun clear()

    //Alle Kunstwerken tonen
    //Livedata gaat ook automatisch aanpassen als er veranderingen zijn
    @Query("SELECT * FROM kunstwerk_table ORDER BY kunstwerkId DESC")
    fun GetAllKunstwerken(): LiveData<List<KunstwerkData>>

}