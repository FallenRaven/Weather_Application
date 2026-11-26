package com.example.weatherapplication.network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.Query


private const val BASE_URL =
    "https://api.open-meteo.com/v1/"


private val retrofit = Retrofit.Builder()
    .addConverterFactory(ScalarsConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()


interface WeatherAPIService {

    @GET("forecast")
    suspend fun getDailyWeatherData(
        @Query("latitude") latitude: String,
        @Query("longitude") longitude: String,
        @Query("daily") daily: String = "weather_code,temperature_2m_mean",
        @Query("timezone", encoded = true) timeZone: String = "Europe%2FBerlin"): String

    @GET("forecast")
    suspend fun getDetailedWeatherData(
        @Query("latitude") latitude: String,
        @Query("longitude") longitude: String,
        @Query("hourly") hourly: String = "temperature_2m,weather_code",
        @Query("timezone", encoded = true) timeZone: String = "Europe%2FBerlin",
        @Query("forecast_days") days: String = "1"): String

    @GET("forecast")
    suspend fun getCurrentWeatherData(
        @Query("latitude") latitude: String,
        @Query("longitude") longitude: String,
        @Query("current") current: String = "temperature_2m,weather_code",
        @Query("timezone", encoded = true) timeZone: String = "Europe%2FBerlin"): String
}




object WeatherAPI {
    val retrofitService : WeatherAPIService by lazy {
        retrofit.create(WeatherAPIService::class.java)
    }
}
