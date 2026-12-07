package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.util.Properties

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Database disimpan di berkas catatan.db (bukan IN_MEMORY), jadi data
        // tetap ada setelah aplikasi ditutup lalu dibuka lagi.
        // Constructor yang menerima Schema otomatis membuat tabel saat berkas
        // masih baru, dan tidak membuatnya ulang kalau berkas sudah ada.
        return JdbcSqliteDriver("jdbc:sqlite:catatan.db", Properties(), AppDatabase.Schema)
    }
}
