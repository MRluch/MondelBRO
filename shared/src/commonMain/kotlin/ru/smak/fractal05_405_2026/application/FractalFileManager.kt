package ru.smak.fractal05_405_2026.application

import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.dialogs.openFileSaver
import io.github.vinceglb.filekit.writeString
import ru.smak.fractal05_405_2026.domain.Plane

object FractalFileManager {

    suspend fun save(plane: Plane): Boolean {
        return try {
            val file = FileKit.openFileSaver(
                suggestedName = "my_fractal",
                defaultExtension = "frac",
                allowedExtensions = setOf("frac")
            ) ?: return false
            val text = "${plane.xMin},${plane.xMax},${plane.yMin},${plane.yMax}"
            file.writeString(text)
            true
        } catch (e: Exception) {
            false
        }
    }
}