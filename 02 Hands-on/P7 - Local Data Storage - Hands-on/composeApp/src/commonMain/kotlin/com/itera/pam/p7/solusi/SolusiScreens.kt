package com.itera.pam.p7.solusi

import androidx.compose.runtime.Composable
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.latihan.Handson1Screen
import com.itera.pam.p7.latihan.Handson2Screen
import com.itera.pam.p7.latihan.Handson3Screen

@Composable
fun Handson1ScreenSolusi(database: AppDatabase) = Handson1Screen(database)

@Composable
fun Handson2ScreenSolusi(database: AppDatabase) = Handson2Screen(database)

@Composable
fun Handson3ScreenSolusi(database: AppDatabase) = Handson3Screen(database)
