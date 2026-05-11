package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class ContactActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_contact)

        val btnSendContact: AppCompatButton = findViewById(R.id.btnSendContact)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnSendContact.setOnClickListener {
            Toast.makeText(this, getString(R.string.contact_form_sent_message), Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        navEvents.setOnClickListener {
            startActivity(Intent(this, EventsActivity::class.java))
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}