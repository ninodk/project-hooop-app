package com.example.devops_project_android_2122_h2_android.ui.recycleView

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class KunstwerkToonViewModelTest {
    @get:Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    @Test
    fun simple_test() {
        assertThat(
            1,
            `is`
                (
                1
            )
        )
    }

    @Test
    fun failed() {
        assertThat(
            2,
            `is`
                (
                1
            )
        )
    }

    @Test
    fun simple_viewModel_test() {
        // val jokeViewModel = JokeViewModel()
        // Moet dit anders gebruik je geen Observer
        // val value = jokeViewModel.currentJoke.getOrAwaitValue()
        // assertThat(value.currentJoke,not(nullValue()))
    }
}
