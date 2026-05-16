package com.example.weathersnap.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.data.db.ReportDao
import com.example.weathersnap.data.db.WeatherReport
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SavedReportsViewModel @Inject constructor(
    private val dao: ReportDao
) : ViewModel() {

    private val _reports =
        MutableStateFlow<List<WeatherReport>>(emptyList())

    val reports: StateFlow<List<WeatherReport>> =
        _reports

    init {

        loadReports()
    }

    private fun loadReports() {

        viewModelScope.launch {

            dao.getReports().collect {

                _reports.value = it
            }
        }
    }
}