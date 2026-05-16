package com.csit284.locateme

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Switch

class SettingsPageActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.settings)

        val musicSwitch = findViewById<Switch>(R.id.musicSwitch)
        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)


        musicSwitch.isChecked = prefs.getBoolean("music_enabled", true)


        musicSwitch.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("music_enabled", isChecked).apply()
            if (isChecked) {
                MusicManager.start(this)
            } else {
                MusicManager.stop()
            }
        }

        val logoutButton = findViewById<Button>(R.id.btnLogout)
        logoutButton.setOnClickListener {
            showLogoutConfirmation()
        }

        val btnDevelopers = findViewById<Button>(R.id.btnDevelopers)
        btnDevelopers.setOnClickListener {
            val intent = Intent(this, DevelopersActivity::class.java)
            startActivity(intent)
        }
    }

    private fun showLogoutConfirmation() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Log Out")
        builder.setMessage("Are you sure you want to log out?")
        builder.setPositiveButton("Yes") { _, _ ->
            logout()
        }
        builder.setNegativeButton("No", null)
        builder.show()
    }

    private fun logout() {
        val prefs = getSharedPreferences("user", Context.MODE_PRIVATE)
        prefs.edit().clear().apply()


        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
