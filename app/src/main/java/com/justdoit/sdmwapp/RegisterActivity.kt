package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        val btnRegisterSubmit: AppCompatButton = findViewById(R.id.btnRegisterSubmit)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnRegisterSubmit.setOnClickListener {
            Toast.makeText(this, "Registratie opgeslagen", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navEvents.setOnClickListener {
            Toast.makeText(this, "Log eerst in om events te bekijken", Toast.LENGTH_SHORT).show()
        }

        navProfile.setOnClickListener {
            Toast.makeText(this, "Log eerst in om je profiel te bekijken", Toast.LENGTH_SHORT).show()
        }
    }
}