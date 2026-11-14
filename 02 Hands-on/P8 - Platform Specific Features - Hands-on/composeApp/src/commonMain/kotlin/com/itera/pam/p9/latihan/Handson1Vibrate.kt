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
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.vibrate

// Hands-on 1: expect/actual Lanjutan — Getar Perangkat
// `vibrate()` sudah diimplementasikan lewat expect/actual (lihat Platform.kt
// dan actual-nya di androidMain/iosMain/desktopMain).

@Composable
fun Handson1Screen() {
    var status by remember { mutableStateOf("Belum ditekan") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")
        Text(
            "Android & iOS mendukung getaran perangkat asli; Desktop hanya mencetak log ke console (no-op).",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        Button(onClick = {
            vibrate()
            status = "vibrate() dipanggil di ${getPlatformName()}"
        }) {
            Text("Getar!")
        }
        Text("Status: $status", modifier = Modifier.padding(top = 8.dp))
    }
}
