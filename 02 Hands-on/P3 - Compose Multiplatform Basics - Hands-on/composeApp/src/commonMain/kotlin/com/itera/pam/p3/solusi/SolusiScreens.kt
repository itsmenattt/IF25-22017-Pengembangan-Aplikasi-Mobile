package com.itera.pam.p3.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import com.itera.pam.p3.latihan.LoginForm
import com.itera.pam.p3.latihan.ProdukItem
import com.itera.pam.p3.latihan.ProfileCard
import com.itera.pam.p3.latihan.daftarProdukContoh

@Composable
fun Handson1ScreenSolusi() {
    ProfileCard(name = "John Doe", bio = "Mobile Developer")
}

@Composable
fun Handson2ScreenSolusi() {
    var status by remember { mutableStateOf("") }
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        LoginForm(onLogin = { user, _ ->
            status = "Login sebagai: $user"
        })
        if (status.isNotEmpty()) {
            Text(status, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column {
        daftarProdukContoh.forEach { produk ->
            ProdukItem(produk)
        }
    }
}
