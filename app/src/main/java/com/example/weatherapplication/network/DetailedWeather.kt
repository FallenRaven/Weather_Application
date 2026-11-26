package com.example.weatherapplication.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
@SerialName(value = "hourly")
data class DetailedWeather (
    @SerialName(value =  "time")
    val day: String,
    @SerialName(value = "temperature_2m")
    val temperature: String,
    @SerialName(value = "weather_code")
    val weatherCode: Int
) {}