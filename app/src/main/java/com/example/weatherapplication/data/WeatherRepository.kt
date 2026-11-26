package com.example.weatherapplication.data

import android.util.Log
import com.example.weatherapplication.network.WeatherAPI
import java.io.IOException
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.weatherapplication.network.CurrentWeather
import com.example.weatherapplication.network.DailyWeather
import com.example.weatherapplication.network.DetailedWeather
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive


class WeatherRepository (
    private val dataStore: DataStore<Preferences>
) {


    private var currentLocation: String = ""



    /**
     * Fetches weather information from openmeteo and saves it in the datastore
     * The data is stored as Daily---Detailed---Current
     *
     * @Param location Takes a string formated latitude,longitude
     */
    suspend fun fetchWeatherFrom(location: String) {
        saveWeatherData(location, getDailyWeatherData(location) + "---" + getDetailedWeatherData(location) + "---" + getCurrentWeatherData(location))
    }


    /**
     * Returns a CollectedWeather object with the weather information from the last fetched location
     *
     * @return a CollectedWeather object
     */
    suspend fun getWeatherInfo(): CollectedWeather {
        Log.d("Test", "in getWeatherinfo")
        val rawWeatherData: List<String> = getWeatherData()
        return CollectedWeather(extractDailyWeather(rawWeatherData[0]), extractDetailedWeather(rawWeatherData[1]), extractCurrentWeather(rawWeatherData[2]))
    }



    private suspend fun getDailyWeatherData(location: String): String {

        var weatherInfo: String = ""
        val cords: List<String> = cordSplit(location)
        try {
            weatherInfo = WeatherAPI.retrofitService.getDailyWeatherData(cords[0],cords[1])
            Log.d("API", "getWeatherData: $weatherInfo")
        } catch (e: Exception) {
            Log.e("ERROR","API filed for location $location",e )
        }
        return weatherInfo
    }

    private suspend fun getDetailedWeatherData(location: String): String {

        var weatherInfo: String = ""
        val cords: List<String> = cordSplit(location)
        try {
            weatherInfo = WeatherAPI.retrofitService.getDetailedWeatherData(cords[0],cords[1])
            Log.d("API", "getWeatherData: $weatherInfo")
        } catch (e: Exception) {
            Log.e("ERROR","API filed for location $location",e )
        }
        return weatherInfo
    }

    private suspend fun getCurrentWeatherData(location: String): String {

        var weatherInfo: String = ""
        val cords: List<String> = cordSplit(location)
        try {
            weatherInfo = WeatherAPI.retrofitService.getCurrentWeatherData(cords[0],cords[1])
            Log.d("API", "getWeatherData: $weatherInfo")
        } catch (e: Exception) {
            Log.e("ERROR","API filed for location $location",e )
        }
        return weatherInfo
    }

    private suspend fun saveWeatherData(keyString: String, data: String) {
        setCurrentLocation(keyString)
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey(currentLocation)] = data
        }
    }

    private suspend fun getWeatherData(): List<String> {
        val weatherData: List<String> = jsonSplit(jsonStringFlow.first())

        return weatherData

    }

    private val jsonStringFlow: Flow<String> = dataStore.data
        .catch {
            if (it is IOException) {
                Log.e("Tag","Error reading", it)
                emit(emptyPreferences())
            }else {
                throw it
            }
        }.map { preferences ->
            preferences[stringPreferencesKey(currentLocation)] ?: ""
        }





    private fun isLocationStored(location: String): () -> Flow<Boolean> = {
        dataStore.data
            .map { preferences -> preferences.contains(stringPreferencesKey(location)) }
    }


    fun extractDailyWeather(json: String): List<DailyWeather> {
        val element = Json.parseToJsonElement(json)
        var returnList: List<DailyWeather> = emptyList()

        val timeArray = element.jsonObject["daily"]!!.jsonObject["time"]!!.jsonArray
        val temperatureArray = element.jsonObject["daily"]!!.jsonObject["temperature_2m_mean"]!!.jsonArray
        val weatherCodeArray = element.jsonObject["daily"]!!.jsonObject["weather_code"]!!.jsonArray

        for (i in timeArray.indices) {
            returnList = returnList.plus(DailyWeather(timeArray[i].jsonPrimitive.toString(), temperatureArray[i].jsonPrimitive.toString(), weatherCodeArray[i].jsonPrimitive.int))
        }

        return returnList
    }

    fun extractDetailedWeather(json: String): List<DetailedWeather> {
        val element = Json.parseToJsonElement(json)
        var returnList: List<DetailedWeather> = emptyList()

        val timeArray = element.jsonObject["hourly"]!!.jsonObject["time"]!!.jsonArray
        val temperatureArray = element.jsonObject["hourly"]!!.jsonObject["temperature_2m"]!!.jsonArray
        val weatherCodeArray = element.jsonObject["hourly"]!!.jsonObject["weather_code"]!!.jsonArray

        for (i in timeArray.indices) {
            returnList = returnList.plus(DetailedWeather(timeArray[i].jsonPrimitive.toString(), temperatureArray[i].jsonPrimitive.toString(), weatherCodeArray[i].jsonPrimitive.int))
        }

        return returnList

    }

    fun extractCurrentWeather(json: String): CurrentWeather {
        val element = Json.parseToJsonElement(json)
        return CurrentWeather(element.jsonObject["current"]!!.jsonObject["temperature_2m"]!!.jsonPrimitive.toString(), element.jsonObject["current"]!!.jsonObject["weather_code"]!!.jsonPrimitive.int)
    }


    private fun setCurrentLocation(location: String) {
        currentLocation = location
    }

    private fun cordSplit (cords: String): List<String> {
        return cords.split(",")
    }

    fun jsonSplit (json: String): List<String> {
        return json.split("---")
    }

}