package com.example.weathersnap.data.repository

import android.util.Log
import com.example.weathersnap.data.api.WeatherApiService
import com.example.weathersnap.data.model.City
import javax.inject.Inject

class WeatherRepository @Inject constructor(
    private val api: WeatherApiService
) {

    suspend fun searchCities(
        query: String
    ): List<City> {

        return try {

            val response =
                api.searchCities(
                    url =
                        "https://geocoding-api.open-meteo.com/v1/search",

                    name = query
                )

            Log.d(
                "API_RESPONSE",
                response.toString()
            )

            response.results ?: emptyList()

        } catch (e: Exception) {

            e.printStackTrace()

            emptyList()
        }
    }

    suspend fun getWeather(
        latitude: Double,
        longitude: Double
    ) = api.getWeather(

        url =
            "https://api.open-meteo.com/v1/forecast",

        latitude = latitude,

        longitude = longitude
    )
}