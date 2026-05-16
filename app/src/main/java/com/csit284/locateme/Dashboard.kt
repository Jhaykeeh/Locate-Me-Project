package com.csit284.locateme

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.csit284.locateme.R.*


class Dashboard : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(layout.activity_dashboard)
        val btnPlay = findViewById<Button>(id.playBtn)
        val btnSettings = findViewById<Button>(id.settingsBtn)
        val btnGuide = findViewById<Button>(id.btnGuide)

        btnPlay.setOnClickListener{
            val intent = Intent(this,GameActivity::class.java)
            startActivity(intent)
        }

        btnGuide.setOnClickListener {
            val intent = Intent(this,HowToPlay::class.java)
            startActivity(intent)
        }

        btnSettings.setOnClickListener {
            val intent = Intent(this,SettingsPageActivity::class.java)
            startActivity(intent)
        }

    }
}