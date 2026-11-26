package com.example.weatherapplication


import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.weatherapplication.data.WeatherRepository



private const val APP_PREFERENCES_NAME = "weather_preferences"
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = APP_PREFERENCES_NAME
)

/*
* Custom app entry point for manual dependency injection
 */
class WeatherApplication: Application() {
    lateinit var weatherRespository: WeatherRepository

    override fun onCreate() {
        super.onCreate()
        weatherRespository = WeatherRepository(dataStore)
    }
}