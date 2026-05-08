package com.justdoit.sdmwapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun bottomNavBar(user: User) {
        val bnb: BottomNavigationView = findViewById(R.id.bottom_nav_bar)

        if (user.permission == "admin") {
            bnb.menu.removeItem(R.id.bni_3_profile)
            bnb.menu.removeItem(R.id.bni_4_group)
        }
        else if (user.permission == "begeleider" or user.group != null){
            bnb.menu.removeItem(R.id.bni_3_profile)
            bnb.menu.removeItem(R.id.bni_5_admin)
        }
        else {
            bnb.menu.removeItem(R.id.bni_4_group)
            bnb.menu.removeItem(R.id.bni_5_admin)
        }
    }
}