package com.example.weathersnap.data.model

data class CurrentWeather(

    val temperature_2m: Double,

    val relative_humidity_2m: Int,

    val pressure_msl: Double,

    val wind_speed_10m: Double
)