package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class MainActivity : AppCompatActivity() {

    private fun isLoggedIn(): Boolean {
        val preferences = getSharedPreferences("user_session", MODE_PRIVATE)
        return preferences.getBoolean("is_logged_in", false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnWhatIsSdmw: AppCompatButton = findViewById(R.id.btnWhatIsSdmw)
        val btnEvents: AppCompatButton = findViewById(R.id.btnEvents)
        val btnProfile: AppCompatButton = findViewById(R.id.btnProfile)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnWhatIsSdmw.setOnClickListener {
            Toast.makeText(this, getString(R.string.already_on_info_page), Toast.LENGTH_SHORT).show()
        }

        btnEvents.setOnClickListener {
            if (isLoggedIn()) {
                startActivity(Intent(this, EventsActivity::class.java))
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }

        btnProfile.setOnClickListener {
            if (isLoggedIn()) {
                startActivity(Intent(this, ProfileActivity::class.java))
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }

        navInfo.setOnClickListener {
            Toast.makeText(this, getString(R.string.already_on_info_page), Toast.LENGTH_SHORT).show()
        }

        navEvents.setOnClickListener {
            if (isLoggedIn()) {
                startActivity(Intent(this, EventsActivity::class.java))
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }

        navProfile.setOnClickListener {
            if (isLoggedIn()) {
                startActivity(Intent(this, ProfileActivity::class.java))
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
    }
}