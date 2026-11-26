package com.example.weatherapplication

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import org.junit.Test
import org.junit.Assert.*
import com.example.weatherapplication.data.WeatherRepository
import com.example.weatherapplication.network.DailyWeather
import com.example.weatherapplication.network.CurrentWeather
import com.example.weatherapplication.network.DetailedWeather
import org.junit.Rule
import org.junit.rules.TemporaryFolder
import kotlinx.coroutines.test.runTest


class UnitTests {

    @get:Rule
    val temporaryFolder: TemporaryFolder = TemporaryFolder.builder()
        .assureDeletion()
        .build()

    @Test
    fun extractDailyWeatherTest() = runTest {

        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = {temporaryFolder.newFile("test_store.preferences_pb")}
        )
        val repository: WeatherRepository = WeatherRepository(dataStore)

        val list: List<DailyWeather> = listOf(DailyWeather("today","4",2))
        val testList: List<DailyWeather> = repository.extractDailyWeather(jsonStringDaily)

        assert(list[0].weatherCode == testList[0].weatherCode)

    }

    @Test
    fun extractDetailWeatherTest() = runTest {

        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = {temporaryFolder.newFile("test_store.preferences_pb")}
        )
        val repository: WeatherRepository = WeatherRepository(dataStore)

        val list: List<DetailedWeather> = listOf(DetailedWeather("today","4",2))
        val testList: List<DetailedWeather> = repository.extractDetailedWeather(jsonStringDetailed)

        assert(list[0].weatherCode == testList[0].weatherCode)

    }

    @Test
    fun extractCurrentWeatherTest() = runTest {

        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = {temporaryFolder.newFile("test_store.preferences_pb")}
        )
        val repository: WeatherRepository = WeatherRepository(dataStore)

        val baseLine: CurrentWeather = CurrentWeather("4",2)
        val test: CurrentWeather = repository.extractCurrentWeather(jsonStringCurrent)

        assert(baseLine.weatherCode == test.weatherCode)

    }









    val jsonStringDaily: String = "{\n" +
            "    \"latitude\": 52.512604,\n" +
            "    \"longitude\": 13.419517,\n" +
            "    \"generationtime_ms\": 0.2429485321044922,\n" +
            "    \"utc_offset_seconds\": 3600,\n" +
            "    \"timezone\": \"Europe/Berlin\",\n" +
            "    \"timezone_abbreviation\": \"GMT+1\",\n" +
            "    \"elevation\": 38.0,\n" +
            "    \"daily_units\": {\n" +
            "        \"time\": \"iso8601\",\n" +
            "        \"weather_code\": \"wmo code\",\n" +
            "        \"temperature_2m_mean\": \"°C\"\n" +
            "    },\n" +
            "    \"daily\": {\n" +
            "        \"time\": [\n" +
            "            \"today\"\n" +
            "            ],\n" +
            "        \"weather_code\": [\n" +
            "            2\n" +
            "            ],\n" +
            "        \"temperature_2m_mean\": [\n" +
            "            4\n" +
            "            ]\n" +
            "    }\n" +
            "}"


    val jsonStringDetailed: String = "{\n" +
            "    \"latitude\": 52.512604,\n" +
            "    \"longitude\": 13.419517,\n" +
            "    \"generationtime_ms\": 0.2429485321044922,\n" +
            "    \"utc_offset_seconds\": 3600,\n" +
            "    \"timezone\": \"Europe/Berlin\",\n" +
            "    \"timezone_abbreviation\": \"GMT+1\",\n" +
            "    \"elevation\": 38.0,\n" +
            "    \"hourly_units\": {\n" +
            "        \"time\": \"iso8601\",\n" +
            "        \"weather_code\": \"wmo code\",\n" +
            "        \"temperature_2m_mean\": \"°C\"\n" +
            "    },\n" +
            "    \"hourly\": {\n" +
            "        \"time\": [\n" +
            "            \"today\"\n" +
            "            ],\n" +
            "        \"weather_code\": [\n" +
            "            2\n" +
            "            ],\n" +
            "        \"temperature_2m\": [\n" +
            "            4\n" +
            "            ]\n" +
            "    }\n" +
            "}"

    val jsonStringCurrent: String = "{\n" +
            "    \"latitude\": 52.512604,\n" +
            "    \"longitude\": 13.419517,\n" +
            "    \"generationtime_ms\": 0.2429485321044922,\n" +
            "    \"utc_offset_seconds\": 3600,\n" +
            "    \"timezone\": \"Europe/Berlin\",\n" +
            "    \"timezone_abbreviation\": \"GMT+1\",\n" +
            "    \"elevation\": 38.0,\n" +
            "    \"daily_units\": {\n" +
            "        \"time\": \"iso8601\",\n" +
            "        \"weather_code\": \"wmo code\",\n" +
            "        \"temperature_2m_mean\": \"°C\"\n" +
            "    },\n" +
            "    \"current\": {\n" +
            "        \"time\": \"2026-11-26T11:30\",\n" +
            "        \"interval\": 900,\n" +
            "        \"temperature_2m\": 4,\n" +
            "        \"weather_code\": 2\n" +
            "    }\n" +
            "}"
}