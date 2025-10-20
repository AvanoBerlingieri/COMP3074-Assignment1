package com.example.comp3074_assignment1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen(
                    onAboutClick = {
                        startActivity(Intent(this, AboutActivity::class.java))
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(onAboutClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calculator Page") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PayCalculation()

            Button(
                onClick = onAboutClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("About")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PayCalculation() {
    var hoursWorkedInput by remember { mutableStateOf("") }
    var hourlyRateInput by remember { mutableStateOf("") }
    var taxRateInput by remember { mutableStateOf("") }

    var regularTimePay by remember { mutableDoubleStateOf(0.0) }
    var overtimePay by remember { mutableDoubleStateOf(0.0) }
    var totalPay by remember { mutableDoubleStateOf(0.0) }
    var taxPaid by remember { mutableDoubleStateOf(0.0) }
    var netPay by remember { mutableDoubleStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextField(
            value = hoursWorkedInput,
            onValueChange = { hoursWorkedInput = it },
            label = { Text("Hours Worked") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = hourlyRateInput,
            onValueChange = { hourlyRateInput = it },
            label = { Text("Hourly Rate") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = taxRateInput,
            onValueChange = { taxRateInput = it },
            label = { Text("Tax Rate (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val hours = hoursWorkedInput.toDoubleOrNull() ?: 0.0
                val rate = hourlyRateInput.toDoubleOrNull() ?: 0.0
                val taxRate = taxRateInput.toDoubleOrNull() ?: 0.0

                if (hours <= 40) {
                    overtimePay = 0.0
                    regularTimePay = hours * rate
                } else {
                    overtimePay = (hours - 40) * rate * 1.5
                    regularTimePay = 40 * rate
                }

                totalPay = regularTimePay + overtimePay
                taxPaid = totalPay * taxRate
                netPay = totalPay - taxPaid
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Pay")
        }

        Text(text = "Regular Pay: $$regularTimePay", fontSize = 15.sp)
        Text(text = "Overtime Pay: $$overtimePay", fontSize = 15.sp)
        Text(text = "Total Pay Before Taxes: $$totalPay", fontSize = 15.sp)
        Text(text = "Taxes: $$taxPaid", fontSize = 15.sp)
        Text(text = "Net Pay After taxes: $$netPay", fontSize = 15.sp)
    }
}
