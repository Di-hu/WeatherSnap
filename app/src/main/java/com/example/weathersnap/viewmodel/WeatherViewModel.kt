package com.example.weathersnap.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.data.model.City
import com.example.weathersnap.data.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    private val _cities =
        MutableStateFlow<List<City>>(emptyList())

    val cities: StateFlow<List<City>> =
        _cities

    private val _weatherState =
        MutableStateFlow<WeatherUiState>(
            WeatherUiState.Idle
        )

    val weatherState:
            StateFlow<WeatherUiState> =
        _weatherState

    fun searchCities(query: String) {

        if (query.length < 3) return

        viewModelScope.launch {

            try {

                _cities.value =
                    repository.searchCities(query)

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    fun loadWeather(city: City) {

        viewModelScope.launch {

            try {

                _weatherState.value =
                    WeatherUiState.Loading

                val result =
                    repository.getWeather(
                        city.latitude,
                        city.longitude
                    )

                _weatherState.value =
                    WeatherUiState.Success(
                        result.current
                    )

            } catch (e: Exception) {

                _weatherState.value =
                    WeatherUiState.Error(
                        e.message ?: "Unknown Error"
                    )
            }
        }
    }
}