package com.justdoit.sdmwapp

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.justdoit.sdmwapp.fragments.FragmentHostActivity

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
            val destination = if (isLoggedIn()) {
                FragmentHostActivity.Destination.EVENTS
            } else {
                FragmentHostActivity.Destination.LOGIN
            }
            startActivity(FragmentHostActivity.createIntent(this, destination))
        }

        btnProfile.setOnClickListener {
            val destination = if (isLoggedIn()) {
                FragmentHostActivity.Destination.PROFILE
            } else {
                FragmentHostActivity.Destination.LOGIN
            }
            startActivity(FragmentHostActivity.createIntent(this, destination))
        }

        navInfo.setOnClickListener {
            Toast.makeText(this, getString(R.string.already_on_info_page), Toast.LENGTH_SHORT).show()
        }

        navEvents.setOnClickListener {
            val destination = if (isLoggedIn()) {
                FragmentHostActivity.Destination.EVENTS
            } else {
                FragmentHostActivity.Destination.LOGIN
            }
            startActivity(FragmentHostActivity.createIntent(this, destination))
        }

        navProfile.setOnClickListener {
            val destination = if (isLoggedIn()) {
                FragmentHostActivity.Destination.PROFILE
            } else {
                FragmentHostActivity.Destination.LOGIN
            }
            startActivity(FragmentHostActivity.createIntent(this, destination))
        }
    }
}