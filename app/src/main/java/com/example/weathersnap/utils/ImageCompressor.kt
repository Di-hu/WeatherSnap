package com.example.weathersnap.utils

import android.content.Context
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream

object ImageCompressor {

    fun compressImage(
        context: Context,
        file: File
    ): File {

        val bitmap = BitmapFactory.decodeFile(
            file.absolutePath
        )

        val compressedFile = File(
            context.cacheDir,
            "compressed_${file.name}"
        )

        val outputStream =
            FileOutputStream(compressedFile)

        bitmap.compress(
            android.graphics.Bitmap.CompressFormat.JPEG,
            60,
            outputStream
        )

        outputStream.flush()

        outputStream.close()

        return compressedFile
    }
}