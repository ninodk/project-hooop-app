package com.example.devops_project_android_2122_h2_android

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabase
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData
import kotlinx.coroutines.runBlocking
import org.hamcrest.CoreMatchers
import org.hamcrest.MatcherAssert
import org.hamcrest.core.IsNot
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Assert.assertEquals
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

/**
 * This is not meant to be a full set of tests. For simplicity, most of your samples do not
 * include tests. However, when building the Room, it is helpful to make sure it works before
 * adding the UI.
 */

@RunWith(AndroidJUnit4::class)
class KunstwerkDatabaseTest {

    private lateinit var hooopDao: HoopDatabaseDAO
    private lateinit var db: HoopDatabase

    @Before
    fun createDb() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        // Using an in-memory database because the information stored here disappears when the
        // process is killed.
        db = Room.inMemoryDatabaseBuilder(context, HoopDatabase::class.java)
                // Allowing main thread queries, just for testing.
                .allowMainThreadQueries()
                .build()
        hooopDao = db.hoopDatabaseDAO
    }

    //krijg hier dat db has not been initialized
    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    @Throws(Exception::class)
    fun insertAndGetNight() = runBlocking {
        val kunstwerk = KunstwerkData()
        hooopDao.insert(kunstwerk,kunstwerk)

        val getKunstwerk = hooopDao.get(1)
        assertThat(getKunstwerk, IsNot.not(CoreMatchers.nullValue()))
    }
}

