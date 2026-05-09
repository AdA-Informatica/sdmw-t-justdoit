package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class EventDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_event_detail)

        val btnShowInterest: AppCompatButton = findViewById(R.id.btnShowInterest)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnShowInterest.setOnClickListener {
            Toast.makeText(this, getString(R.string.interest_saved_message), Toast.LENGTH_SHORT).show()
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        navEvents.setOnClickListener {
            startActivity(Intent(this, EventsActivity::class.java))
            finish()
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}