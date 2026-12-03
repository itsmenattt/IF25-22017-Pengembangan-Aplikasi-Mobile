package com.itera.pam.p9.ui

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/**
 * Tombol ambil foto bukti di `androidMain` sesuai Langkah 7 Modul 8:
 * meminta izin [Manifest.permission.CAMERA] tepat saat tombol ditekan, tetap menjaga form aktif
 * saat ditolak, dan menawarkan pintasan [bukaPengaturan].
 */
@Composable
fun TombolFoto(
    onFoto: (Bitmap?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    var ditolak by remember { mutableStateOf(false) }

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview(),
    ) { bitmap ->
        onFoto(bitmap)
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { boleh ->
        ditolak = !boleh
        if (boleh) kamera.launch(null)
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Button(onClick = { izin.launch(Manifest.permission.CAMERA) }) {
            Text("Ambil foto bukti")
        }
        if (ditolak) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = "Tanpa foto, laporan tetap terkirim.",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.weight(1f),
                )
                TextButton(onClick = { bukaPengaturan(context) }) {
                    Text("Buka Pengaturan")
                }
            }
        }
    }
}

@Composable
internal fun TombolFotoDemoCard(onPermissionUpdated: () -> Unit) {
    var fotoTerakhir by remember { mutableStateOf<Bitmap?>(null) }

    Column(modifier = Modifier.padding(top = 16.dp)) {
        Text(
            text = "Langkah 7 Modul 8: TombolFoto (Android Runtime Permission + Kamera)",
            style = MaterialTheme.typography.titleSmall,
        )
        TombolFoto(
            onFoto = { bitmap ->
                fotoTerakhir = bitmap
                onPermissionUpdated()
            },
            modifier = Modifier.padding(top = 8.dp),
        )
        fotoTerakhir?.let { bmp ->
            Text(
                text = "Foto diterima: ${bmp.width}x${bmp.height} px",
                modifier = Modifier.padding(top = 8.dp),
            )
            Image(
                bitmap = bmp.asImageBitmap(),
                contentDescription = "Pratinjau foto bukti",
                modifier = Modifier.padding(top = 4.dp).size(120.dp),
            )
        }
    }
}
