package com.example.milestokilometers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.milestokilometers.ui.theme.MilesToKilometersTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MilesToKilometersTheme {
                MilesToKilometersApp()
            }
        }
    }
}

@Composable
fun MilesToKilometersApp() {
    var milesInput by remember { mutableStateOf("") }

    val miles = milesInput.toDoubleOrNull() ?: 0.0
    val kilometers = if (miles > 0) miles * 1.609 else 0.0

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .padding(30.dp)
                .fillMaxWidth()
        ) {

            Text(
                text = stringResource(R.string.app_title),
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()

            )

            OutlinedTextField(
                value = milesInput,
                onValueChange = { milesInput = it },
                label = { Text(stringResource(R.string.miles_label)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = String.format(Locale.getDefault(), "%.2f", kilometers),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}