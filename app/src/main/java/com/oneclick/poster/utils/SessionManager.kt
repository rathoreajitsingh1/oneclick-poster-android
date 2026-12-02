package com.oneclick.poster.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

object SessionManager {
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        prefs = EncryptedSharedPreferences.create(
            context,
            "oneclick_secure_prefs",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    fun saveSession(url: String, username: String, appPassword: String, siteName: String, logoUrl: String) {
        prefs.edit().apply {
            putString("wp_url", url)
            putString("username", username)
            putString("app_password", appPassword)
            putString("site_name", siteName)
            putString("logo_url", logoUrl)
            putBoolean("is_logged_in", true)
            apply()
        }
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("is_logged_in", false)
    fun getWpUrl(): String = prefs.getString("wp_url", "") ?: ""
    fun getUsername(): String = prefs.getString("username", "") ?: ""
    fun getAppPassword(): String = prefs.getString("app_password", "") ?: ""
    fun getSiteName(): String = prefs.getString("site_name", "WordPress Site") ?: ""
    fun getLogoUrl(): String = prefs.getString("logo_url", "") ?: ""

    fun clear() {
        prefs.edit().clear().apply()
    }
}
