package com.example.weatherapplication.data

import com.example.weatherapplication.network.CurrentWeather
import com.example.weatherapplication.network.DailyWeather
import com.example.weatherapplication.network.DetailedWeather

data class CollectedWeather (
    val dailyWeatherList: List<DailyWeather>,
    val detailedWeatherList: List<DetailedWeather>,
    val currentWeather: CurrentWeather
) {}