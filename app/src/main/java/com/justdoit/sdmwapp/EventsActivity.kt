package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class EventsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_events)

        val btnFilter: AppCompatButton = findViewById(R.id.btnFilter)

        val eventItemOne: TextView = findViewById(R.id.eventItemOne)
        val eventItemTwo: TextView = findViewById(R.id.eventItemTwo)
        val eventItemThree: TextView = findViewById(R.id.eventItemThree)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnFilter.setOnClickListener {
            startActivity(Intent(this, FilterActivity::class.java))
        }

        eventItemOne.setOnClickListener {
            startActivity(Intent(this, EventDetailActivity::class.java))
        }

        eventItemTwo.setOnClickListener {
            startActivity(Intent(this, EventDetailActivity::class.java))
        }

        eventItemThree.setOnClickListener {
            startActivity(Intent(this, EventDetailActivity::class.java))
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        navEvents.setOnClickListener {
            // Je bent al op de events pagina
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}