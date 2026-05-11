package com.justdoit.sdmwapp

import android.app.Activity
import android.content.Intent
import android.view.MenuItem
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.justdoit.sdmwapp.models.User
import androidx.core.view.get

class BottomNav(activity: Activity, val user: User? = null) {
    private val bottomNavView: BottomNavigationView = activity.findViewById(R.id.bottomNav)
    private val context = bottomNavView.context
    private val selectedMenuItem: Int = activity.intent.getIntExtra("selectedMenuItem", -1)

    init {
        // verwijder knoppen gebaseerd op de bevoegdheid van de gebruiker
        if (user?.permissions == "admin") {
            bottomNavView.menu.removeItem(R.id.bni_3_profile)
            bottomNavView.menu.removeItem(R.id.bni_4_group)
        } else if (user?.groupId != null) {
            bottomNavView.menu.removeItem(R.id.bni_3_profile)
            bottomNavView.menu.removeItem(R.id.bni_5_admin)
        } else {
            bottomNavView.menu.removeItem(R.id.bni_4_group)
            bottomNavView.menu.removeItem(R.id.bni_5_admin)
        }

        // zet knoppen uit als de gebruiker niet ingelogd is
        if (user == null) {
            bottomNavView.menu.findItem(R.id.bni_2_events).isEnabled = false // home
            bottomNavView.menu.findItem(R.id.bni_3_profile).isEnabled = false // search
        }

        // selecteer de vorige geselecteerde menu item (als deze nog bestaat)
        if (selectedMenuItem != -1) {
            bottomNavView.menu.findItem(selectedMenuItem).isChecked = true
        }

        bottomNavView.setOnItemSelectedListener { navigate(it) }
    }

    fun navigate(menuItem: MenuItem): Boolean {
        when (menuItem.itemId) {
            R.id.bni_1_info -> {
                val intent = Intent(context, MainActivity::class.java)
                intent.putExtra("selectedMenuItem", menuItem.itemId)
                intent.putExtra("user", user)
                context.startActivity(intent)
                return true
            }
            R.id.bni_2_events -> {
                val intent = Intent(context, EventsActivity::class.java)
                intent.putExtra("selectedMenuItem", menuItem.itemId)
                intent.putExtra("user", user)
                context.startActivity(intent)
                return true
            }
            R.id.bni_3_profile -> {
                val intent = Intent(context, ProfileActivity::class.java)
                intent.putExtra("selectedMenuItem", menuItem.itemId)
                intent.putExtra("user", user)
                context.startActivity(intent)
                return true
            }
            R.id.bni_4_group -> {
                val intent = Intent(context, FilterActivity::class.java)
                intent.putExtra("selectedMenuItem", menuItem.itemId)
                intent.putExtra("user", user)
                context.startActivity(intent)
                return true
            }
            R.id.bni_5_admin -> {
                val intent = Intent(context, ContactActivity::class.java)
                intent.putExtra("selectedMenuItem", menuItem.itemId)
                intent.putExtra("user", user)
                context.startActivity(intent)
                return true
            }
        }
        return false
    }
}

