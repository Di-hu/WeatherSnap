package com.example.weathersnap.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportDao {

    @Insert
    suspend fun insertReport(
        report: WeatherReport
    )

    @Query(
        "SELECT * FROM WeatherReport ORDER BY timestamp DESC"
    )
    fun getReports(): Flow<List<WeatherReport>>
}