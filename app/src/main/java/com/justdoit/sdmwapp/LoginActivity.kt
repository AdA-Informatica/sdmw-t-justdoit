package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class LoginActivity : AppCompatActivity() {

    private fun setLoggedIn() {
        val preferences = getSharedPreferences("user_session", MODE_PRIVATE)
        preferences.edit().putBoolean("is_logged_in", true).apply()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val btnLogin: AppCompatButton = findViewById(R.id.btnLogin)
        val btnRegister: AppCompatButton = findViewById(R.id.btnRegister)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnLogin.setOnClickListener {
            setLoggedIn()

            Toast.makeText(this, getString(R.string.login_success_message), Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navEvents.setOnClickListener {
            Toast.makeText(this, getString(R.string.login_required_events_message), Toast.LENGTH_SHORT).show()
        }

        navProfile.setOnClickListener {
            Toast.makeText(this, getString(R.string.login_required_profile_message), Toast.LENGTH_SHORT).show()
        }
    }
}