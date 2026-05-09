package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_profile)

        val btnContactProfile: AppCompatButton = findViewById(R.id.btnContactProfile)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnContactProfile.setOnClickListener {
            startActivity(Intent(this, ContactActivity::class.java))
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        navEvents.setOnClickListener {
            startActivity(Intent(this, EventsActivity::class.java))
        }

        navProfile.setOnClickListener {
            // Je bent al op de profiel pagina
        }
    }
}