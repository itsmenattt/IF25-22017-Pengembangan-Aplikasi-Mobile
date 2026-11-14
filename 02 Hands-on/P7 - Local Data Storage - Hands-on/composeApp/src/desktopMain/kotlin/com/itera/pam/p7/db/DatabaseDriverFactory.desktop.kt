package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Menggunakan file SQLite lokal di build/catatan.db agar data tetap persisten
        // lintas restart aplikasi Desktop (offline-first).
        val dbFile = File("build/catatan.db")
        dbFile.parentFile?.mkdirs()
        val alreadyExists = dbFile.exists()
        val driver: SqlDriver = JdbcSqliteDriver("jdbc:sqlite:${dbFile.absolutePath}")
        if (!alreadyExists) {
            AppDatabase.Schema.create(driver)
        }
        return driver
    }
}
