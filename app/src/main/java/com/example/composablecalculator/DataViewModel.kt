package com.example.composablecalculator

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
class DataViewModel: ViewModel() {
    var firstNumber by  mutableStateOf("")
    var secondNumber by mutableStateOf("")
    var result by mutableStateOf("")
    var showResult by mutableStateOf(false)   // Display when the flag is true
    var selectedOp by mutableStateOf("")      // Track selected operator

    fun add(){
        val f1 = firstNumber.toDoubleOrNull()
        val f2= secondNumber.toDoubleOrNull()
        if(f1 != null && f2 !=null){
            result = (f1+f2).toString()
            showResult = true       // Show the result after the calculation
            performOperation { f1, f2 -> f1 + f2 }
        }
    }

    fun sub(){
        val f1 = firstNumber.toDoubleOrNull()
        val f2= secondNumber.toDoubleOrNull()
        if(f1 != null && f2 !=null){
            result = (f1-f2).toString()
            showResult = true
            performOperation { f1, f2 -> f1 - f2 }
        }
    }

    fun mul(){
        val f1 = firstNumber.toDoubleOrNull()
        val f2= secondNumber.toDoubleOrNull()
        if(f1 != null && f2 !=null){
            result = (f1*f2).toString()
            showResult = true
            performOperation { f1, f2 -> f1 * f2 }
        }
    }

    fun div(){
        val f1 = firstNumber.toDoubleOrNull()
        val f2= secondNumber.toDoubleOrNull()
        if(f1 != null && f2 !=null){
            result = (f1/f2).toString()
            showResult = true
            performOperation { f1, f2 -> f1 / f2 }

        }
    }

    fun resetResultVisibility() {
        showResult = false
    }

    // For selected operator
    private fun performOperation(op: (Double, Double) -> Double){
        val f1 = firstNumber.toDoubleOrNull()
        val f2 = secondNumber.toDoubleOrNull()
        if(f1 != null && f2 != null){
            result = op(f1, f2).toString()
            showResult = true
        }
    }

    fun selectOperator(op: String){
        selectedOp = op
    }
}
