package com.itera.pam.p9

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"

actual fun vibrate() {
    println("Desktop tidak mendukung getar (vibrate) — no-op.")
}

actual fun hasCameraPermission(): Boolean = true // stub: model permission Desktop di luar cakupan hands-on ini

@Composable
actual fun KameraBuktiSection(onPermissionUpdated: () -> Unit) {
    Text("Desktop JVM tidak memakai runtime CAMERA permission atau TakePicturePreview Android.")
}
