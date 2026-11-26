package com.example.weatherapplication.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
@SerialName(value = "Daily")
data class DailyWeather (
    @SerialName(value =  "time")
    val day: String,
    @SerialName(value = "temperature_2m_mean")
    val temperature: String,
    @SerialName(value = "weather_code")
    val weatherCode: Int
) {}