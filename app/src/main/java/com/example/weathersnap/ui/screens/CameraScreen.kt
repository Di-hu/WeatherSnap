package com.example.weathersnap.ui.screens

import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import java.io.File

@Composable
fun CameraScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val imageCapture = remember {
        mutableStateOf<ImageCapture?>(null)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        AndroidView(

            factory = { ctx ->

                val previewView = PreviewView(ctx)

                val cameraProviderFuture =
                    ProcessCameraProvider.getInstance(ctx)

                cameraProviderFuture.addListener({

                    val cameraProvider =
                        cameraProviderFuture.get()

                    val preview =
                        Preview.Builder().build()

                    preview.setSurfaceProvider(
                        previewView.surfaceProvider
                    )

                    val capture =
                        ImageCapture.Builder().build()

                    imageCapture.value = capture

                    val cameraSelector =
                        CameraSelector.DEFAULT_BACK_CAMERA

                    cameraProvider.unbindAll()

                    cameraProvider.bindToLifecycle(
                        context as androidx.lifecycle.LifecycleOwner,
                        cameraSelector,
                        preview,
                        capture
                    )

                }, ContextCompat.getMainExecutor(ctx))

                previewView
            },

            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.Bottom
        ) {

            Text(
                text = "Custom Camera",
                style = MaterialTheme.typography.headlineSmall
            )

            Button(
                onClick = {

                    val photoFile = File(
                        context.cacheDir,
                        "weather_${System.currentTimeMillis()}.jpg"
                    )

                    val outputOptions =
                        ImageCapture.OutputFileOptions
                            .Builder(photoFile)
                            .build()

                    imageCapture.value?.takePicture(

                        outputOptions,

                        ContextCompat.getMainExecutor(context),

                        object :
                            ImageCapture.OnImageSavedCallback {

                            override fun onImageSaved(
                                outputFileResults:
                                ImageCapture.OutputFileResults
                            ) {

                                navController
                                    .previousBackStackEntry
                                    ?.savedStateHandle
                                    ?.set(
                                        "image",
                                        photoFile.absolutePath
                                    )

                                navController.popBackStack()
                            }

                            override fun onError(
                                exception:
                                ImageCaptureException
                            ) {

                                exception.printStackTrace()
                            }
                        }
                    )
                }
            ) {

                Text("Capture")
            }

            Button(
                onClick = {
                    navController.popBackStack()
                }
            ) {

                Text("Close")
            }
        }
    }
}