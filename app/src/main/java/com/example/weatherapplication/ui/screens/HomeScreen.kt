package com.example.weatherapplication.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.weatherapplication.ui.viewmodel.WeatherVM
import kotlinx.coroutines.launch





@Composable
fun HomeScreen (
    vm: WeatherVM,
    onMoreDetails: () -> Unit
) {

    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val latitudeState = rememberTextFieldState()
    val longitudeState = rememberTextFieldState()
    val dataAvailable = vm.dataAvailable.collectAsState()
    val connectionAvailable = vm.isConnected.collectAsState()

    var wasOnline by remember { mutableStateOf(true) }

    LaunchedEffect(connectionAvailable.value) {
        if (wasOnline && !connectionAvailable.value) {
            snackbarHostState.showSnackbar(
                message = "No Internet Connection",
                duration = SnackbarDuration.Indefinite
            )
        } else if (!wasOnline && connectionAvailable.value) {
            snackbarHostState.currentSnackbarData?.dismiss()
        }
        wasOnline = vm.isConnected.value
    }


    Scaffold(snackbarHost = { SnackbarHost(hostState = snackbarHostState)}) {

        Column(modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .padding(it), verticalArrangement = Arrangement.SpaceBetween, horizontalAlignment = Alignment.CenterHorizontally) {


            Text("Weather App",modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.headlineMedium)


            Column(modifier = Modifier.padding(12.dp).weight(1f, false)) {


                if (dataAvailable.value) {

                    Text("The Weather is:${vm.weatherCodeTranslation(vm.weatherData.currentWeather.weatherCode)}")

                    Text("The Temperature is: ${vm.weatherData.currentWeather.temperature}C")

                    ElevatedButton(
                        onClick = { onMoreDetails() },
                        modifier = Modifier.padding(4.dp)
                    ) {
                        Text("More Details")
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp).weight(1f, false), verticalArrangement = Arrangement.SpaceBetween, horizontalAlignment = Alignment.CenterHorizontally) {


            Row(modifier = Modifier.padding(12.dp).weight(1f, false), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End) {

                OutlinedTextField(
                    state = latitudeState,
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxWidth()
                        .weight(1f),
                    label = { Text("Latitude") },
                    placeholder = { Text("52.52")},
                    lineLimits = TextFieldLineLimits.SingleLine,
                    labelPosition = TextFieldLabelPosition.Above(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    inputTransformation = InputTransformation {
                        if (!Regex("""^(?:-|-0(?:.0?)?|-?(?:90(?:.0{0,2})?|(?:[1-8]?\d)(?:.\d{0,2})?))$""").matches(asCharSequence()))
                            revertAllChanges()
                    }

                )

                OutlinedTextField(
                    state = longitudeState,
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxWidth()
                        .weight(1f),
                    label = { Text("Longitude") },
                    placeholder = { Text("13.41")},
                    lineLimits = TextFieldLineLimits.SingleLine,
                    labelPosition = TextFieldLabelPosition.Above(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    inputTransformation = InputTransformation {
                        if (!Regex("""^(?:-|-0(?:.0?)?|-?(?:180(?:.0{0,2})?|(?:1[0-7]\d|[1-9]?\d)(?:.\d{0,2})?))$""").matches(asCharSequence()))
                            revertAllChanges()
                    }

                )
            }

            ElevatedButton(onClick = {
                coroutineScope.launch {
                    vm.searchWeather(latitudeState.text.toString(),longitudeState.text.toString())
                }}, modifier = Modifier.padding(4.dp)) {
                Text("Fetch Weather")
            }

            }

        }
    }

}




