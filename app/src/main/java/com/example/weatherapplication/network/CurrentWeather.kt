package com.example.weatherapplication.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName(value = "current")
data class CurrentWeather (
    @SerialName(value = "temperature_2m")
    val temperature: String,
    @SerialName(value = "weather_code")
    val weatherCode: Int
) {
}