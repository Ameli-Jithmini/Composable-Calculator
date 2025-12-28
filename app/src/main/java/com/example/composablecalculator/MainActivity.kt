package com.example.composablecalculator

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composablecalculator.ui.theme.ComposableCalculatorTheme
import com.example.composablecalculator.ui.theme.Purple80
import com.example.composablecalculator.ui.theme.PurpleGrey40
import com.example.composablecalculator.ui.theme.PurpleGrey80

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposableCalculatorTheme {
                val dataViewModel:DataViewModel = DataViewModel()
                Box(modifier = Modifier
                    .fillMaxSize()
                    .background(PurpleGrey80),
                    contentAlignment = Alignment.Center){
                    mainScreen(viewModel = dataViewModel)
                }
            }
        }
    }
}

@Composable
fun inputTaking(viewModel: DataViewModel){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
    ) {
        TextField(
            value = viewModel.firstNumber,
            onValueChange = { text ->
                viewModel.firstNumber = text
                viewModel.resetResultVisibility()  // Hides result when typing
            },
            label = {Text("First number")},
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        )
        TextField(
            value = viewModel.secondNumber,
            onValueChange = { text ->
                viewModel.secondNumber = text
                viewModel.resetResultVisibility()
            },
            label = {Text("Second number")},
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        )
    }
}
@Preview
@Composable
fun inputTakingView(){
    val dataViewModel:DataViewModel = DataViewModel()
    inputTaking(viewModel = dataViewModel)
}

@Composable
fun calculatorButtons(viewModel: DataViewModel){
    val buttonModifier = Modifier.size(64.dp) // optional size for uniform buttons

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        // Add button
        Button(
            onClick = {
                viewModel.add()
                viewModel.selectOperator("+")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if(viewModel.selectedOp == "+") Purple80 else PurpleGrey40
            ),
            modifier = buttonModifier
        ) {
            Icon(
                painter = painterResource(id = R.drawable.plus),
                contentDescription = "Add",
                modifier = Modifier.size(24.dp)
            )
        }

        // Subtract button
        Button(
            onClick = {
                viewModel.sub()
                viewModel.selectOperator("-")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if(viewModel.selectedOp == "-") Purple80 else PurpleGrey40
            ),
            modifier = buttonModifier
        ) {
            Icon(
                painter = painterResource(id = R.drawable.minus),
                contentDescription = "Sub",
                modifier = Modifier.size(24.dp)
            )
        }

        // Multiply button
        Button(
            onClick = {
                viewModel.mul()
                viewModel.selectOperator("*")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if(viewModel.selectedOp == "*") Purple80 else PurpleGrey40
            ),
            modifier = buttonModifier
        ) {
            Icon(
                painter = painterResource(id = R.drawable.mul),
                contentDescription = "Mul",
                modifier = Modifier.size(24.dp)
            )
        }

        // Divide button
        Button(
            onClick = {
                viewModel.div()
                viewModel.selectOperator("/")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if(viewModel.selectedOp == "/") Purple80 else PurpleGrey40
            ),
            modifier = buttonModifier
        ) {
            Icon(
                painter = painterResource(id = R.drawable.division),
                contentDescription = "Divide",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}


@Preview
@Composable
fun calculatorButtonsView(){
    val dataViewModel:DataViewModel = DataViewModel()
    calculatorButtons(viewModel = dataViewModel)
}

@Composable
fun showResult(viewModel: DataViewModel){
        if (viewModel.showResult) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "The result is ${viewModel.result}",
                    style = TextStyle(fontSize = 18.sp)
                )
            }
        }
}

@Preview
@Composable
fun showResultView(){
    val dataViewModel:DataViewModel = DataViewModel()
    showResult(viewModel = dataViewModel)
}

@Composable
fun mainScreen(viewModel: DataViewModel){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray),
        verticalArrangement = Arrangement.Center
    ){
        inputTaking(viewModel = viewModel)
        calculatorButtons(viewModel = viewModel)
        Spacer(modifier = Modifier.height(20.dp))
        showResult(viewModel = viewModel)
    }
}
@Preview
@Composable
fun mainScreenView(){
    val dataViewModel:DataViewModel = DataViewModel()
    mainScreen(viewModel = dataViewModel)
}

