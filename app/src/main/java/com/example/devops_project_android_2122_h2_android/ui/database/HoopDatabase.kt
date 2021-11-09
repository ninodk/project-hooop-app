package com.example.devops_project_android_2122_h2_android.ui.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

//als je andere databanken ebt zoals KunstwerkData dan moet je dat ook hier toevoegen
//Elke keer als je de database verandert moet je ook de version veranderen
@Database(entities = [KunstwerkData::class], version = 1, exportSchema = false)
abstract class HoopDatabase : RoomDatabase() {
    abstract val hoopDatabaseDAO: HoopDatabaseDAO

    companion object {

        // Zorgt ervoor dat we niet constant de database moeten opnieuw Oproepen
        //Volatile zorgt ervoor dat alles up to date zijn => worden nooit gecached en altijd vanuit de main memory
        @Volatile
        private var INSTANCE: HoopDatabase? = null
        fun getInstance(context: Context): HoopDatabase {
            synchronized(this) {
                var instance = INSTANCE

                //Kijken of de database leeg is
                if (instance == null){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        HoopDatabase::class.java,
                        "kunstwerken_database"
                    )
                            //zorgt ervoor dat als je nieuwe update hebt dat je niet alle data kwijt zijt
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }

                return instance
            }

        }

    }
}