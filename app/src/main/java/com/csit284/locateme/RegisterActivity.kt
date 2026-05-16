package com.csit284.locateme

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class RegisterActivity : Activity() {

    private lateinit var sharedPrefs: SharedPreferences

    companion object {
        private const val PREFS_NAME = "LoginPrefs"
        private const val KEY_USERNAME = "login"
        private const val KEY_PASSWORD = "password"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register)

        sharedPrefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        //val enterEmail = findViewById<EditText>(R.id.registerEmail)
        val enterUsername = findViewById<EditText>(R.id.registerUsername)
        val enterPassword = findViewById<EditText>(R.id.registerPassword)
        val passwordConfirm = findViewById<EditText>(R.id.registerConfirm)
        val btnRegister = findViewById<Button>(R.id.signupBtn)
        //val btnLogin = findViewById<Button>(R.id.registerloginBtn)

        btnRegister.setOnClickListener {
            //val email = enterEmail.text.toString().trim()
            val username = enterUsername.text.toString().trim()
            val password = enterPassword.text.toString().trim()
            val confirmPassword = passwordConfirm.text.toString().trim()

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            performRegistration(username, password)
        }
/*
        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }*/
    }

    private fun performRegistration(username: String, password: String) {
        val editor = sharedPrefs.edit()
        editor.putString(KEY_USERNAME, username)
        editor.putString(KEY_PASSWORD, password)
        editor.apply()

        Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()

        // After registration, go to LoginActivity
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish() // Finish RegisterActivity so user cannot go back here
    }
}
