package com.example.bmi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmi.ui.theme.BmiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BmiTheme {
                    BMIScreen()
                }
            }
        }
    }

@Composable
fun BMIScreen(bmi: ViewModel_bmi = viewModel()) {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = "BMI Calculator!",
            style = MaterialTheme.typography.headlineMedium
        )
        TextField(
            value = bmi.height,
            onValueChange = { bmi.updateHeight(it)},
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )
        TextField(

            value = bmi.weight,
            onValueChange = { bmi.updateWeight(it)},
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
        )
        )
        Text(text = "Your BMI is %.2f".format(bmi.bmi))
    }
}


@Preview(showBackground = true)
@Composable
fun BmiPreview() {
    BmiTheme {
        BMIScreen()
    }
}