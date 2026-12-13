package com.je.parapp

import android.content.Context
import android.util.Log
import java.io.BufferedWriter
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

class RegistryUtils {
    companion object {
        private const val REGISTRY_FILE_NAME: String = "registry"

        fun loadRegisteredNames(context: Context, registeredNames: ArrayList<String>) {
            registeredNames.clear()
            val file = File(context.filesDir, REGISTRY_FILE_NAME)
            if(!file.exists()) {
                file.parentFile?.mkdirs()
                file.createNewFile()
                return
            }

            val fis: FileInputStream = context.openFileInput(REGISTRY_FILE_NAME)
            fis.bufferedReader(Charsets.UTF_8).useLines { lines ->
                lines.forEach { line ->
                    if (line.isNotBlank()) {
                        registeredNames.add(line)
                    }
                }
            }

            Log.d("nameloader", "Loaded names: $registeredNames")
        }

        fun registerNames(context: Context, registeredNames: java.util.ArrayList<String>) {
            Log.d("nameloader", "Storing $registeredNames")
            val fos: FileOutputStream = context.openFileOutput(REGISTRY_FILE_NAME, Context.MODE_PRIVATE)
            val bfw: BufferedWriter = fos.bufferedWriter(Charsets.UTF_8)
            bfw.write(formatData(registeredNames))
            bfw.close()
            fos.close()
        }

        private fun formatData(data: List<String>) = data.joinToString(separator = "\n", postfix = if (data.isEmpty()) "" else "\n")
    }
}