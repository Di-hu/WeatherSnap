package com.example.weathersnap.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weathersnap.viewmodel.SavedReportsViewModel
import android.graphics.BitmapFactory

@Composable
fun SavedReportsScreen(
    viewModel: SavedReportsViewModel =
        hiltViewModel()
) {

    val reports by
    viewModel.reports.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {

        items(reports) { report ->

            Card(
                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier =
                        Modifier.padding(12.dp)
                ) {

                    val bitmap =
                        BitmapFactory.decodeFile(
                            report.imagePath
                        )

                    bitmap?.let {

                        Image(
                            bitmap =
                                it.asImageBitmap(),

                            contentDescription = null,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                    }

                    Text(
                        text =
                            "City: ${report.city}",

                        style =
                            MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text =
                            "Notes: ${report.notes}"
                    )

                    Text(
                        text =
                            "Temp: ${report.temperature}°C"
                    )
                }
            }
        }
    }
}