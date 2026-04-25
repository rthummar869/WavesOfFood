package com.example.wavesoffood

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("UserSession", Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = prefs.edit()

    companion object {
        private const val IS_LOGGED_IN = "isLoggedIn"
        private const val USER_EMAIL = "userEmail"
        private const val USER_NAME = "userName"
    }

    fun setLogin(isLoggedIn: Boolean, email: String? = null, name: String? = null) {
        editor.putBoolean(IS_LOGGED_IN, isLoggedIn)
        editor.putString(USER_EMAIL, email)
        editor.putString(USER_NAME, name)
        editor.apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(IS_LOGGED_IN, false)
    }

    fun getUserEmail(): String? {
        return prefs.getString(USER_EMAIL, null)
    }

    fun getUserName(): String? {
        return prefs.getString(USER_NAME, null)
    }

    fun logout() {
        editor.clear()
        editor.apply()
    }
}
