package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.KameraBuktiSection
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.hasCameraPermission

// Hands-on 2: Permission Check (Platform-Aware)
// `hasCameraPermission()` sudah diimplementasikan lewat expect/actual: cek
// ASLI di Android (ContextCompat.checkSelfPermission), stub `true` di iOS/Desktop.

@Composable
fun Handson2Screen() {
    var isGranted by remember { mutableStateOf(hasCameraPermission()) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check (${getPlatformName()})")
        Text(
            text = if (isGranted) {
                "Status izin kamera: DIBERIKAN — fitur kamera siap digunakan."
            } else {
                "Status izin kamera: DITOLAK — silakan izinkan akses kamera di pengaturan."
            },
            modifier = Modifier.padding(vertical = 8.dp)
        )
        Button(onClick = { isGranted = hasCameraPermission() }) {
            Text("Simulasikan Minta Izin")
        }
        KameraBuktiSection(onPermissionUpdated = { isGranted = hasCameraPermission() })
    }
}
