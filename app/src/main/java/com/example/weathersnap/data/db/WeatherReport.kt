package com.example.weathersnap.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class WeatherReport(

    @PrimaryKey(autoGenerate = true)

    val id: Int = 0,

    val city: String,

    val temperature: Double,

    val humidity: Int,

    val pressure: Double,

    val windSpeed: Double,

    val imagePath: String,

    val notes: String,

    val originalSize: Long,

    val compressedSize: Long,

    val timestamp: Long
)