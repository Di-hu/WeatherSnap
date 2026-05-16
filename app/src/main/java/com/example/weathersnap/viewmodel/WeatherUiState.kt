package com.example.weathersnap.viewmodel

import com.example.weathersnap.data.model.CurrentWeather

sealed class WeatherUiState {

    object Idle : WeatherUiState()

    object Loading : WeatherUiState()

    data class Success(
        val weather: CurrentWeather
    ) : WeatherUiState()

    data class Error(
        val message: String
    ) : WeatherUiState()
}