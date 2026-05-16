package com.example.weathersnap.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.weathersnap.data.model.City
import com.example.weathersnap.ui.navigation.Routes
import com.example.weathersnap.viewmodel.WeatherUiState
import com.example.weathersnap.viewmodel.WeatherViewModel

@Composable
fun WeatherScreen(
    navController: NavController,
    viewModel: WeatherViewModel = hiltViewModel()
) {

    var query by remember {
        mutableStateOf("")
    }

    val cities by viewModel.cities.collectAsState()

    val weatherState by viewModel.weatherState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "WeatherSnap",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = query,

            onValueChange = { text ->

                query = text

                viewModel.searchCities(text)
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Search City")
            }
        )

        Text(
            text =
                "Enter more than 2 letters to start city suggestions"
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(
                items = cities,
                key = { city -> city.id }
            ) { city ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {

                            viewModel.loadWeather(city)
                        }
                ) {

                    Text(
                        text = "${city.name}, ${city.country}",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        when (val state = weatherState) {

            is WeatherUiState.Loading -> {

                CircularProgressIndicator()
            }

            is WeatherUiState.Success -> {

                val data = state.weather

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text =
                                "Temperature: ${data.temperature_2m}°C"
                        )

                        Text(
                            text =
                                "Humidity: ${data.relative_humidity_2m}%"
                        )

                        Text(
                            text =
                                "Pressure: ${data.pressure_msl} hPa"
                        )

                        Text(
                            text =
                                "Wind Speed: ${data.wind_speed_10m} km/h"
                        )
                    }
                }

                Button(
                    onClick = {

                        navController.navigate(
                            Routes.REPORT
                        )
                    }
                ) {

                    Text("Create Report")
                }
            }

            is WeatherUiState.Error -> {

                Text("Error: ${state.message}")
            }

            else -> {}
        }

        Button(
            onClick = {

                navController.navigate(
                    Routes.SAVED_REPORTS
                )
            }
        ) {

            Text("Saved Reports")
        }
    }
}