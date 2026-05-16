package com.example.weathersnap.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.weathersnap.ui.screens.CameraScreen
import com.example.weathersnap.ui.screens.CreateReportScreen
import com.example.weathersnap.ui.screens.SavedReportsScreen
import com.example.weathersnap.ui.screens.WeatherScreen

object Routes {

    const val WEATHER = "weather"

    const val REPORT = "report"

    const val CAMERA = "camera"

    const val SAVED_REPORTS = "saved_reports"
}

@Composable
fun AppNavigation(
    navController: NavHostController
) {

    NavHost(
        navController = navController,

        startDestination = Routes.WEATHER
    ) {

        composable(Routes.WEATHER) {

            WeatherScreen(navController)
        }

        composable(Routes.REPORT) {

            CreateReportScreen(

                navController = navController,

                viewModel = hiltViewModel()
            )
        }

        composable(Routes.CAMERA) {

            CameraScreen(navController)
        }

        composable(Routes.SAVED_REPORTS) {

            SavedReportsScreen()
        }
    }
}