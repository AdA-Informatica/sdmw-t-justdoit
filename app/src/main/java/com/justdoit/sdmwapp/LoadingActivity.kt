package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.models.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.ArrayList

class LoadingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loading)

        // Inlog gegevens ophalen vanuit SharedPreferences
        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        val login = prefs.getString("user_login", null)
        val password = prefs.getString("user_password", null)

        // lifecycleScope gebruiken om asynchroon uit te voeren
        lifecycleScope.launch(Dispatchers.IO) {
            // gebruiker var aanmaken
            var user: User? = null

            // gebruiker ophalen uit database
            try {
                if (login != null && password != null) { user = Database().loginUser(login, password) }
            } catch (e: Exception) { e.printStackTrace() }

            // api laden
            Api(this@LoadingActivity) { gemeenten ->
                // intent maken
                val intent = Intent(this@LoadingActivity, MainActivity::class.java)

                // gemeenten toevoegen aan intent en omzetten naar ArrayList
                intent.putStringArrayListExtra("gemeenten", gemeenten as ArrayList<String>)

                // gebruiker toevoegen aan intent
                intent.putExtra("user", user)

                // intent starten en lifecycle stoppen
                startActivity(intent)
                finish()
            }
        }
    }
}