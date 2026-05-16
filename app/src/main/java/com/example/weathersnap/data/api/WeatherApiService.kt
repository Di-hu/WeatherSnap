package com.example.weathersnap.data.api

import com.example.weathersnap.data.model.CityResponse
import com.example.weathersnap.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface WeatherApiService {

    @GET
    suspend fun searchCities(

        @Url url: String,

        @Query("name")
        name: String,

        @Query("count")
        count: Int = 10,

        @Query("language")
        language: String = "en",

        @Query("format")
        format: String = "json"

    ): CityResponse

    @GET
    suspend fun getWeather(

        @Url url: String,

        @Query("latitude")
        latitude: Double,

        @Query("longitude")
        longitude: Double,

        @Query("current")
        current: String =
            "temperature_2m,relative_humidity_2m,pressure_msl,wind_speed_10m"

    ): WeatherResponse
}