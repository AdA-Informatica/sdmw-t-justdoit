package com.justdoit.sdmwapp

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.justdoit.sdmwapp.fragments.AdminFragment
import com.justdoit.sdmwapp.fragments.EventsFragment
import com.justdoit.sdmwapp.fragments.GroupFragment
import com.justdoit.sdmwapp.fragments.InfoFragment
import com.justdoit.sdmwapp.fragments.LoginFragment
import com.justdoit.sdmwapp.fragments.ProfileFragment
import com.justdoit.sdmwapp.fragments.RegisterFragment
import com.justdoit.sdmwapp.models.User

class MainActivity : AppCompatActivity(), LoginFragment.LoginListener, RegisterFragment.LoginListener {
    var user: User? = null
    lateinit var gemeenten: ArrayList<String>
    lateinit var bottomNav: BottomNavigationView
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

        // gebruiker en gemeenten ophalen uit intent van loading activity
        user = intent.getSerializableExtra("user") as? User
        gemeenten = intent.getStringArrayListExtra("gemeenten") as ArrayList<String>

        // laad de navigatie menu logica
        bottomNav = findViewById(R.id.bn_bottom_nav_menu)

        // configureer de navigatie menu op basis van de bevoegdheid van de gebruiker
        configureBottomNav()

        // navigeer naar de juiste pagina gebaseerd op welk menu-item is geselecteerd
        bottomNav.setOnItemSelectedListener { navigate(it) }

        // laad de juiste fragment op basis van of de gebruiker is ingelogd of niet
        if (user != null) {
            bottomNav.selectedItemId = R.id.bni_2_events
        } else {
            fm.beginTransaction()
                .replace(R.id.fl_fragment_container, InfoFragment())
                .commit()
        }
    }

    override fun onLoginSuccess(user: User) {
        // zet de user uit de login fragment in de main activity zodat deze overal beschikbaar is
        this.user = user

        // sla de login gegevens op in de shared preferences
        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        prefs.edit {
            putString("user_login", user.login)
            putString("user_password", user.password)
        }

        // configureer de navigatie menu op basis van de bevoegdheid van de gebruiker
        // en stuur de gebruiker naar de events pagina
        runOnUiThread {
            configureBottomNav()
            bottomNav.selectedItemId = R.id.bni_2_events
        }
    }

    fun logout() {
        // gebruiker leegmaken
        user = null

        // opgeslagen login gegevens verwijderen
        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        prefs.edit {
            clear()
        }

        // navigatie opnieuw instellen
        configureBottomNav()

        // terug naar info pagina
        fm.beginTransaction()
            .replace(R.id.fl_fragment_container, InfoFragment())
            .commit()

        bottomNav.selectedItemId = R.id.bni_1_info
    }

    // configureer de navigatie menu op basis van de bevoegdheid van de gebruiker
    fun configureBottomNav() {
        // Events alleen aan als gebruiker ingelogd is
        bottomNav.menu.findItem(R.id.bni_2_events).isEnabled = user != null

        // Eerst alles verbergen wat afhankelijk is van type gebruiker
        bottomNav.menu.findItem(R.id.bni_3_profile).isVisible = false
        bottomNav.menu.findItem(R.id.bni_3_profile).isEnabled = false

        bottomNav.menu.findItem(R.id.bni_4_group).isVisible = false
        bottomNav.menu.findItem(R.id.bni_4_group).isEnabled = false

        bottomNav.menu.findItem(R.id.bni_5_admin).isVisible = false
        bottomNav.menu.findItem(R.id.bni_5_admin).isEnabled = false

        // Daarna juiste knop tonen
        if (user?.permissions == "admin") {
            // Admin ziet: Admin
            bottomNav.menu.findItem(R.id.bni_5_admin).isVisible = true
            bottomNav.menu.findItem(R.id.bni_5_admin).isEnabled = true
            bottomNav.menu.findItem(R.id.bni_4_group).isVisible = false
            bottomNav.menu.findItem(R.id.bni_3_profile).isVisible = false
        } else if (user?.permissions == "begeleider") {
            // Groep/begeleider ziet: Info | Events | Groep
            bottomNav.menu.findItem(R.id.bni_4_group).isVisible = true
            bottomNav.menu.findItem(R.id.bni_4_group).isEnabled = true
        } else if (user?.groupId != null) {
            // Groep/begeleider ziet: Info | Events | Profiel | Groep
            bottomNav.menu.findItem(R.id.bni_3_profile).isVisible = true
            bottomNav.menu.findItem(R.id.bni_3_profile).isEnabled = true
            bottomNav.menu.findItem(R.id.bni_4_group).isVisible = true
            bottomNav.menu.findItem(R.id.bni_4_group).isEnabled = true
        } else if (user != null) {
            // Normale gebruiker ziet: Info | Events | Profiel
            bottomNav.menu.findItem(R.id.bni_3_profile).isVisible = true
            bottomNav.menu.findItem(R.id.bni_3_profile).isEnabled = true
        }
    }

    fun navigate(menuItem: MenuItem): Boolean {
        when (menuItem.itemId) {
            R.id.bni_1_info -> {
                fm.beginTransaction()
                    .replace(R.id.fl_fragment_container, InfoFragment())
                    .commit()
                return true
            }

            R.id.bni_2_events -> {
                fm.beginTransaction()
                    .replace(
                        R.id.fl_fragment_container,
                        EventsFragment.newInstance(
                            user?.id ?: 0,
                            filter1 = "",
                            filter2 = "",
                            filter3 = ""
                        )
                    )
                    .commit()
                return true
            }

            R.id.bni_3_profile -> {
                user?.let { user ->
                    fm.beginTransaction()
                        .replace(R.id.fl_fragment_container, ProfileFragment.newInstance(user))
                        .commit()
                }
                return true
            }

            R.id.bni_4_group -> {
                fm.beginTransaction()
                    .replace(R.id.fl_fragment_container, GroupFragment.newInstance(user!!.groupId!!))
                    .commit()
                return true
            }

            R.id.bni_5_admin -> {
                fm.beginTransaction()
                    .replace(R.id.fl_fragment_container, AdminFragment())
                    .commit()
                return true
            }
        }

        return false
    }
}