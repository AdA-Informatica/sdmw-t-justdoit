package com.justdoit.sdmwapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.justdoit.sdwmapp.R

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        val btnSdmwInfo: Button = findViewById(R.id.btnSdmwInfo)
        val btnEvents: Button = findViewById(R.id.btnEvents)
        val btnProfile: Button = findViewById(R.id.btnProfile)

        btnSdmwInfo.setOnClickListener {
            Toast.makeText(this, "SDMW info komt later", Toast.LENGTH_SHORT).show()
        }

        btnEvents.setOnClickListener {
            Toast.makeText(this, "Events-scherm komt later", Toast.LENGTH_SHORT).show()
        }

        btnProfile.setOnClickListener {
            Toast.makeText(this, "Profiel komt later", Toast.LENGTH_SHORT).show()
        }
    }
}