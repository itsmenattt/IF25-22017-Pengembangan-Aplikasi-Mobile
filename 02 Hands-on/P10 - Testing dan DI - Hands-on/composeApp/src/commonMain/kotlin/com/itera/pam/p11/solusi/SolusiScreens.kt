package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Unit Test Dasar — Counter (AAA)")
        Text("CounterTest menguji increment(), decrement() di batas nol, dan reset() menggunakan kotlin.test.assertEquals.")
        Text("Jalankan via terminal: gradle :composeApp:desktopTest", modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Test Double — FakeClockProvider")
        Text("FakeClockProvider mendelegasikan TimeSource ke TestTimeSource sehingga SessionLoggerTest deterministik.")
        Text("Jalankan via terminal: gradle :composeApp:desktopTest", modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Koin DI Module Test")
        Text("KoinModuleTest memverifikasi appModule dapat me-resolve Counter dan SessionLogger lewat KoinTest + inject().")
        Text("Jalankan via terminal: gradle :composeApp:desktopTest", modifier = Modifier.padding(top = 8.dp))
    }
}
