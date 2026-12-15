package com.example.bmi

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ViewModel_bmi : ViewModel() {
    var height by mutableStateOf("")
        private set
    var weight by mutableStateOf("")
        private set
    fun updateHeight(value: String) { height = value}
    fun updateWeight(value: String) { weight = value}

    val bmi:Double get(){
        val h = height.toDoubleOrNull() ?:return 0.0
        val w = weight.toDoubleOrNull() ?:return 0.0
        return if (h > 0 && w > 0){
            w/(h*h)
        }else{
            0.0
        }

    }
}

