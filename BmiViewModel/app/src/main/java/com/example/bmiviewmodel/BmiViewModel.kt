package com.example.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {


    var heightInput by mutableStateOf("")
        private set

    var weightInput by mutableStateOf("")
        private set


    private val height: Float
        get() = heightInput.replace(',', '.').toFloatOrNull() ?: 0.0f

    private val weight: Float
        get() = weightInput.replace(',', '.').toFloatOrNull() ?: 0.0f


    val bmi: Float
        get() = if (height > 0.0f && weight > 0.0f) {
            weight / (height * height)
        } else {
            0.0f
        }


    fun changeHeightInput(value: String) {
        heightInput = value
    }

    fun changeWeightInput(value: String) {
        weightInput = value
    }
}