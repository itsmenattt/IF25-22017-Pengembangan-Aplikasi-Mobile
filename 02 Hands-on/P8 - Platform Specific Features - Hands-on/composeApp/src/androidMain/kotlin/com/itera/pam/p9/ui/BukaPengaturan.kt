package com.itera.pam.p9.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

/** Membuka halaman detail aplikasi di Pengaturan sistem untuk menyalakan izin kamera secara manual. */
fun bukaPengaturan(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null),
    ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}
