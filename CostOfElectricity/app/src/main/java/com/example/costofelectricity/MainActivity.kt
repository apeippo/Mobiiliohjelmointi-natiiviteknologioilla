package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.costofelectricity.ui.theme.CostOfElectricityTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CostOfElectricityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ElectricityCost(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ElectricityCost(modifier: Modifier = Modifier) {
    var consumptionInput by remember { mutableStateOf("") }
    var price by remember { mutableFloatStateOf(0f) }
    var lowVat by remember { mutableStateOf(false) }

    val consumption = consumptionInput.toFloatOrNull() ?: 0f
    val roundedPrice = (price * 100).roundToInt() / 100f
    val vat = if (lowVat) 10 else 24
    val cost = consumption * roundedPrice
    val total = cost + cost * vat / 100

    Column(modifier = modifier.padding(8.dp)) {
        Text(
            text = "Cost of electricity",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = consumptionInput,
            onValueChange = { consumptionInput = it.replace(',', '.') },
            label = { Text("Consumption in kWh") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Price/kWh $roundedPrice",
            modifier = Modifier.padding(top = 16.dp)
        )
        Slider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0f..1f
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = lowVat,
                onCheckedChange = { lowVat = it }
            )
            Text("VAT 10%")
        }
        Surface(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = String.format("%.2f€", total),
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}