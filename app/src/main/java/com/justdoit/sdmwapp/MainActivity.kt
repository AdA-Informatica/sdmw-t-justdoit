package com.justdoit.sdmwapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager
import com.justdoit.sdmwapp.fragments.EventsFragment
import com.justdoit.sdmwapp.fragments.InfoFragment
import com.justdoit.sdmwapp.fragments.LoginFragment
import com.justdoit.sdmwapp.models.User

class MainActivity : AppCompatActivity() {
    val user: User = intent.getSerializableExtra("user") as User
    val fm: FragmentManager = supportFragmentManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (user != null) {
            fm.beginTransaction()
                .replace(R.id.fl_fragment_container, EventsFragment())
                .commit()
        } else {
            fm.beginTransaction()
                .replace(R.id.fl_fragment_container, InfoFragment())
                .commit()
        }
    }
}