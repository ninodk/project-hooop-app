package com.example.devops_project_android_2122_h2_android.ui.kunstwerkToevoegen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabase
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabaseDAO
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData
import com.example.devops_project_android_2122_h2_android.ui.network.KunstwerkProperty
import com.example.devops_project_android_2122_h2_android.ui.repository.KunstwerkRepository
import kotlinx.coroutines.launch

class KunstwerkToevoegenViewModel(
    val database: HoopDatabaseDAO,
    application: Application): AndroidViewModel(application) {



    private val _saveEvent = MutableLiveData<Boolean>()
    val saveEvent: LiveData<Boolean>
        get() = _saveEvent
    private val db = HoopDatabase.getInstance(application.applicationContext)
    private val repository = KunstwerkRepository(db)


    init {
        _saveEvent.value = false
    }

    /**
     * If this is true, immediately `show()` a toast and call `doneShowingSnackbar()`.
     */
    private var _showSnackbarEvent = MutableLiveData<Boolean>()

    val showSnackBarEvent: LiveData<Boolean>
        get() = _showSnackbarEvent

//    fun doneShowingSnackbar() {
//        _showSnackbarEvent.value = false
//    }

    private suspend fun clear() {
        database.clear()
    }

    fun KunstwerkToevoegenClick(){
        _saveEvent.value = true
    }

    fun saveEventDone(){
        _saveEvent.value = false
    }

//    fun saveKunstwerk(newKunstwerk: String, newprijs: Double){
//        viewModelScope.launch{
//            val kunstwerk = KunstwerkProperty()
//            kunstwerk.titel = newKunstwerk
//            kunstwerk.beschrijving
//            kunstwerk.prijs = newprijs
//            saveJokeWithRepository(kunstwerk)
//        }
//    }

    fun saveKunstwerk(newKunstwerk : String, newPrijs: Double){
        viewModelScope.launch{
            val kunstwerk = KunstwerkProperty()
            kunstwerk.titel = newKunstwerk
            kunstwerk.prijs = newPrijs
            //saveJokeToDatabase(joke)
            saveKunstwerkWithRepository(kunstwerk, kunstwerk)
        }
    }
    //suspend methods
    suspend fun saveKunstwerkToDatabase(newKunstwerk: KunstwerkData, prijs: KunstwerkData){
        database.insert(newKunstwerk, prijs)
    }

    suspend fun saveKunstwerkWithRepository(newKunstwerk: KunstwerkProperty, prijs: KunstwerkProperty){
        repository.createKunstwerk(newKunstwerk, prijs)
    }

    fun onClear() {
        viewModelScope.launch {
            // Clear the database table.
            clear()

        }

        // Show a snackbar message, because it's friendly.
//        _showSnackbarEvent.value = true
    }
}