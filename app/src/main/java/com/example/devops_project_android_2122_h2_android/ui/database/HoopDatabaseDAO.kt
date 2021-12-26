package com.example.devops_project_android_2122_h2_android.ui.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface HoopDatabaseDAO {

    // adding insert all with vararg
    // replace strategy: upsert
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg kunstwerken: KunstwerkData)

    // insert
    @Insert
    suspend fun insertKunstwerk(
        kunstwerk: KunstwerkData
    )

    @Insert
    suspend fun insert(
        kunstwerk: KunstwerkData,
        prijs: KunstwerkData
    )

    // Update
    @Update
    suspend fun update(kunstwerk: KunstwerkData)

    // Kunstwerk get Livedata
    @Query("SELECT * FROM kunstwerk_table ORDER BY kunstwerkId DESC")
    fun getAllKunstwerkLive(): LiveData<List<KunstwerkData>>

    // kunstwerk get met de id
    @Query("SELECT * from kunstwerk_table WHERE kunstwerkId = :key")
    suspend fun get(key: Long): KunstwerkData

    // alle kolommen verwijderen
    @Query("DELETE FROM kunstwerk_table")
    suspend fun clear()

    // Alle Kunstwerken tonen
    // Livedata gaat ook automatisch aanpassen als er veranderingen zijn
    @Query("SELECT * FROM kunstwerk_table ORDER BY kunstwerkId DESC")
    // suspend fun GetAllKunstwerken(): LiveData<List<KunstwerkData>>
    suspend fun GetAllKunstwerken(): List<KunstwerkData>
}
