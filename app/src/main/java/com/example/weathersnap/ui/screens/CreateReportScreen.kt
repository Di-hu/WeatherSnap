package com.example.weathersnap.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.example.weathersnap.data.db.WeatherReport
import com.example.weathersnap.viewmodel.ReportViewModel
import java.io.File
import java.io.FileOutputStream

fun saveBitmapToFile(
    context: Context,
    bitmap: Bitmap
): String {

    val file =
        File(
            context.cacheDir,
            "weather_${System.currentTimeMillis()}.jpg"
        )

    val stream =
        FileOutputStream(file)

    bitmap.compress(
        Bitmap.CompressFormat.JPEG,
        90,
        stream
    )

    stream.flush()

    stream.close()

    return file.absolutePath
}

@Composable
fun CreateReportScreen(
    navController: NavController,
    viewModel: ReportViewModel
) {

    val context = LocalContext.current

    var notes by remember {
        mutableStateOf("")
    }

    var imageBitmap by remember {
        mutableStateOf<Bitmap?>(null)
    }

    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.TakePicturePreview()
        ) { bitmap ->

            imageBitmap = bitmap
        }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {

                cameraLauncher.launch(null)
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Create Weather Report",

            style =
                MaterialTheme.typography.headlineLarge
        )

        Button(
            onClick = {

                when {

                    ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CAMERA
                    ) == PackageManager.PERMISSION_GRANTED -> {

                        cameraLauncher.launch(null)
                    }

                    else -> {

                        permissionLauncher.launch(
                            Manifest.permission.CAMERA
                        )
                    }
                }
            }
        ) {

            Text("Capture Photo")
        }

        imageBitmap?.let {

            Image(
                bitmap = it.asImageBitmap(),

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),

                contentScale =
                    ContentScale.Crop
            )
        }

        OutlinedTextField(
            value = notes,

            onValueChange = {

                notes = it
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Enter Notes")
            }
        )

        Button(
            onClick = {

                if (imageBitmap != null) {

                    val imagePath =
                        saveBitmapToFile(
                            context,
                            imageBitmap!!
                        )

                    val report = WeatherReport(

                        city = "Delhi",

                        temperature = 31.9,

                        humidity = 29,

                        pressure = 1002.4,

                        windSpeed = 5.4,

                        notes = notes,

                        imagePath = imagePath,

                        originalSize = 0L,

                        compressedSize = 0L,

                        timestamp =
                            System.currentTimeMillis()
                    )

                    viewModel.saveReport(report)

                    navController.popBackStack()
                }
            }
        ) {

            Text("Save Report")
        }
    }
}