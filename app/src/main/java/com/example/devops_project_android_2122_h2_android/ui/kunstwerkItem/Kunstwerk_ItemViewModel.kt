package com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem

import android.os.CountDownTimer
import android.text.format.DateUtils
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData

class Kunstwerk_ItemViewModel :  ViewModel() {
    val kunstwerk = KunstwerkData()

    companion object {
        // These represent different important times
        // Dit is wnr het bieding over is
        const val DONE = 0L

        // Dit is de tijd wanneer je gsm zal trillen (word wel nog niet gebruikt)
        private const val COUNTDOWN_PANIC_SECONDS = 10L

        // dit is het aantal miliseconde in een seconde
        const val ONE_SECOND = 1000L
        // Dit is het totaal aantal tijd in de bieding
        const val COUNTDOWN_TIME = 60000L
    }
    private val timer: CountDownTimer

    //current Time
    private val _currentTime = MutableLiveData<Long>()
    val currentTime: LiveData<Long>
        get() = _currentTime

    val currentTimeString = Transformations.map(currentTime) { time ->
        DateUtils.formatElapsedTime(time)
    }

    private val _biedingFinish = MutableLiveData<Boolean>()
    val biedingFinish: LiveData<Boolean>
        get() = _biedingFinish




    init {
        timer = object : CountDownTimer(COUNTDOWN_TIME, ONE_SECOND) {

            override fun onTick(millisUntilFinished: Long) {
                _currentTime.value = (millisUntilFinished / ONE_SECOND)
                /*if (millisUntilFinished / ONE_SECOND <= COUNTDOWN_PANIC_SECONDS) {
                    _eventBuzz.value = BuzzType.COUNTDOWN_PANIC
                }*/
            }

            override fun onFinish() {
                _currentTime.value = DONE
                //_eventBuzz.value = BuzzType.GAME_OVER
                _biedingFinish.value = true
            }
        }

        timer.start()
    }

}