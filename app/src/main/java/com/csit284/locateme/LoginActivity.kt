package com.csit284.locateme

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast

class LoginActivity : Activity() {

    private lateinit var sharedPrefs: SharedPreferences

    companion object {
        private const val PREFS_NAME = "LoginPrefs"
        private const val KEY_USERNAME = "login"
        private const val KEY_PASSWORD = "password"
        private const val KEY_REMEMBER_ME = "remember_me"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        sharedPrefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        val usernameEdit = findViewById<EditText>(R.id.enterUsername)
        val passwordEdit = findViewById<EditText>(R.id.enterPassword)
        val rememberMeCheckBox = findViewById<CheckBox>(R.id.rememberMeCheckBox)
        val loginButton = findViewById<Button>(R.id.loginBtn)
        val btnRegister = findViewById<Button>(R.id.register_signup)


        if (sharedPrefs.getBoolean(KEY_REMEMBER_ME, false)) {
            usernameEdit.setText(sharedPrefs.getString(KEY_USERNAME, ""))
            passwordEdit.setText(sharedPrefs.getString(KEY_PASSWORD, ""))
            rememberMeCheckBox.isChecked = true
        }

        loginButton.setOnClickListener {
            val username = usernameEdit.text.toString().trim()
            val password = passwordEdit.text.toString().trim()
            val rememberMe = rememberMeCheckBox.isChecked

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            performLogin(username, password, rememberMe)
        }

        btnRegister.setOnClickListener {
            Toast.makeText(this, "Proceeding to Register", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun performLogin(username: String, password: String, rememberMe: Boolean) {
        val savedUsername = sharedPrefs.getString(KEY_USERNAME, null)
        val savedPassword = sharedPrefs.getString(KEY_PASSWORD, null)

        if (username == savedUsername && password == savedPassword) {
            if (rememberMe) {
                sharedPrefs.edit()
                    .putBoolean(KEY_REMEMBER_ME, true)
                    .putString(KEY_USERNAME, username)
                    .putString(KEY_PASSWORD, password)
                    .apply()
            } else {
                sharedPrefs.edit()
                    .putBoolean(KEY_REMEMBER_ME, false)
                    .remove(KEY_USERNAME)
                    .remove(KEY_PASSWORD)
                    .apply()
            }

            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Dashboard::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Incorrect username or password!", Toast.LENGTH_SHORT).show()
        }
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
