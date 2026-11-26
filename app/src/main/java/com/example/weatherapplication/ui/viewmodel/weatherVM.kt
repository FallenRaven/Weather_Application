package com.example.weatherapplication.ui.viewmodel

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.util.Log
import androidx.core.content.getSystemService
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.weatherapplication.data.WeatherRepository
import com.example.weatherapplication.WeatherApplication
import com.example.weatherapplication.data.CollectedWeather
import com.example.weatherapplication.network.CurrentWeather
import com.example.weatherapplication.network.DailyWeather
import com.example.weatherapplication.network.DetailedWeather
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.stateIn
import java.io.IOException
import kotlin.time.Duration.Companion.milliseconds




interface WeatherViewModel {


}


class WeatherVM (private val  weatherRepository: WeatherRepository, context: Context): WeatherViewModel, ViewModel() {



    private val emptyDailyList: List<DailyWeather> = emptyList()
    private val emptyDetailedList: List<DetailedWeather> = emptyList()

    var weatherData: CollectedWeather = CollectedWeather(emptyDailyList,emptyDetailedList, CurrentWeather("",0))

    private val _dataAvailable: MutableStateFlow<Boolean> = MutableStateFlow(false)
    var dataAvailable: StateFlow<Boolean> = _dataAvailable.asStateFlow()
    private val _connectivityIssues: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val connectivityIssues: StateFlow<Boolean> = _connectivityIssues.asStateFlow()

    private val connectivityObserver: ConnectivityObserver = ConnectivityObserver(context)

    val isConnected = connectivityObserver.isConnected.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), connectivityObserver.isCurrentlyConnected())





    suspend fun searchWeather(latitude: String, longitude: String) {
        if (isConnected.value) {
            try {
                weatherRepository.fetchWeatherFrom("$latitude,$longitude")
            } catch (e: IOException) {
                Log.d("Connectivity",e.toString())
            }
        }

        delay(500.milliseconds)
        weatherData = weatherRepository.getWeatherInfo()
        _dataAvailable.value = true
    }



    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as WeatherApplication)
                WeatherVM(application.weatherRespository,application.applicationContext)
            }
        }
    }



    fun weatherCodeTranslation(code: Int): String {
        return when (code) {
            0 -> "Clear sky"
            1 -> "Mainly clear"
            2 -> "Partly cloudy"
            3 -> "Overcast"
            45 -> "Fog"
            48 -> "Depositing rime fog"
            51 -> "Light drizzle"
            53 -> "Moderate drizzle"
            55 -> "Dense drizzle"
            56 -> "Light freezing drizzle"
            57 -> "Dense freezing drizzle"
            61 -> "Slight rain"
            63 -> "Moderate rain"
            65 -> "Heavy rain"
            66 -> "Light freezing rain"
            67 -> "Heavy freezing rain"
            71 -> "Slight snowfall"
            73 -> "Moderate snowfall"
            75 -> "Heavy snowfall"
            77 -> "Snow grains"
            80 -> "Slight rain showers"
            81 -> "Moderate rain showers"
            82 -> "Violent rain showers"
            85 -> "Slight snow showers"
            86 -> "Heavy snow showers"
            95 -> "Thunderstorm"
            96 -> "Thunderstorm with slight hail"
            97 -> "Heavy thunderstorm"
            99 -> "Thunderstorm with heavy hail"
            else -> "Error"
        }
    }

}

class ConnectivityObserver(private val context: Context) {

    private val connectivityManager = context.getSystemService<ConnectivityManager>()!!

    fun isCurrentlyConnected(): Boolean {
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    val isConnected: Flow<Boolean>
        get() = callbackFlow {
            trySend(isCurrentlyConnected())

            val callback = object : ConnectivityManager.NetworkCallback() {

                override fun onAvailable(network: Network) {
                    super.onAvailable(network)
                    trySend(true)
                }

                override fun onLost(network: Network) {
                    super.onLost(network)
                    trySend(false)
                }

                override fun onUnavailable() {
                    super.onUnavailable()
                    trySend(false)
                }

                override fun onCapabilitiesChanged(
                    network: Network,
                    networkCapabilities: NetworkCapabilities
                ) {
                    super.onCapabilitiesChanged(network, networkCapabilities)
                    val connected = networkCapabilities.hasCapability(
                        NetworkCapabilities.NET_CAPABILITY_VALIDATED
                    )
                    trySend(connected)
                }
            }

            connectivityManager.registerDefaultNetworkCallback(callback)

            awaitClose {
                connectivityManager.unregisterNetworkCallback(callback)
            }
        }


}




