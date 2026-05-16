package com.example.weathersnap.data.repository

import com.example.weathersnap.data.db.ReportDao
import com.example.weathersnap.data.db.WeatherReport
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ReportRepository @Inject constructor(
    private val dao: ReportDao
) {

    suspend fun insertReport(
        report: WeatherReport
    ) {

        dao.insertReport(report)
    }

    fun getReports():
            Flow<List<WeatherReport>> {

        return dao.getReports()
    }
}