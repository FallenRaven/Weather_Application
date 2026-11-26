package com.example.weatherapplication.ui.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weatherapplication.ui.viewmodel.WeatherVM



@Composable
fun DetailScreen ( vm: WeatherVM) {

    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(snackbarHost = { SnackbarHost(hostState = snackbarHostState)}) {

        Column(modifier = Modifier.fillMaxSize().padding(it), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {


            Text("Detailed Forecast",modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.headlineMedium)

            LazyColumn(modifier = Modifier
                .padding(16.dp)
                .fillMaxSize()
                .weight(1f)) {
                items(vm.weatherData.detailedWeatherList) { data ->
                    WeatherRowHourly(data.day,data.temperature,vm.weatherCodeTranslation(data.weatherCode))
                }
            }

            Text("Weakly Forecast",modifier = Modifier
                .padding(2.dp),
                style = MaterialTheme.typography.headlineMedium)

            LazyColumn(modifier = Modifier
                .padding(2.dp)
                .fillMaxSize()
                .weight(1f)) {
                items(vm.weatherData.dailyWeatherList) { data ->
                    WeatherRowDaily(data.day,data.temperature,vm.weatherCodeTranslation(data.weatherCode))
                }
            }

        }
    }

}



@Composable
fun WeatherRowDaily (day: String, temperature: String, weatherDescription: String) {
    Row(modifier = Modifier.padding(4.dp), horizontalArrangement = Arrangement.Start) {
        Text("Date: ${day.replace("\"","")}", modifier = Modifier.padding(2.dp).weight(1f,false).fillMaxWidth())
        Text("Temp: $temperature C", modifier = Modifier.padding(2.dp).weight(1f,false).fillMaxWidth())
        Text(weatherDescription, modifier = Modifier.padding(2.dp).weight(1f,false).fillMaxWidth())
    }
}

@Composable
fun WeatherRowHourly (day: String, temperature: String, weatherDescription: String) {
    Row(modifier = Modifier.padding(4.dp), horizontalArrangement = Arrangement.Start) {
        Text("Hour: ${day.takeLast(6).take(5)}", modifier = Modifier.padding(2.dp).weight(1f,false).fillMaxWidth())
        Text("Temp: $temperature C", modifier = Modifier.padding(2.dp).weight(1f,false).fillMaxWidth())
        Text(weatherDescription, modifier = Modifier.padding(2.dp).weight(1f,false).fillMaxWidth())
    }
}


