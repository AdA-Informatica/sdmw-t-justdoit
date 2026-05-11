package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.models.Event
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EventDetailActivity : AppCompatActivity() {

    private var event: Event? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_event_detail)

        val txtEventDetailTitle: TextView = findViewById(R.id.txtEventDetailTitle)
        val txtEventDetailSubtitle: TextView = findViewById(R.id.txtEventDetailSubtitle)
        val txtEventProgramText: TextView = findViewById(R.id.txtEventProgramText)
        val txtEventLocationText: TextView = findViewById(R.id.txtEventLocationText)
        val txtEventInfoText: TextView = findViewById(R.id.txtEventInfoText)
        val txtEventHighlightsText: TextView = findViewById(R.id.txtEventHighlightsText)

        val btnShowInterest: AppCompatButton = findViewById(R.id.btnShowInterest)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        val eventId = intent.getIntExtra("event_id", -1)

        if (eventId == -1) {
            Toast.makeText(this, "Geen event gekozen", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        txtEventDetailTitle.text = "Event laden..."
        txtEventDetailSubtitle.text = ""
        txtEventProgramText.text = ""
        txtEventLocationText.text = ""
        txtEventInfoText.text = ""
        txtEventHighlightsText.text = ""

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val loadedEvent = Database().getEvent(eventId)

                withContext(Dispatchers.Main) {
                    event = loadedEvent

                    txtEventDetailTitle.text = loadedEvent.name
                    txtEventDetailSubtitle.text = "${loadedEvent.date} - ${loadedEvent.municipality}"

                    txtEventProgramText.text = loadedEvent.programInfo
                    txtEventLocationText.text = "${loadedEvent.address}\n${loadedEvent.municipality}"
                    txtEventInfoText.text = loadedEvent.practicalInfo
                    txtEventHighlightsText.text = loadedEvent.description
                }
            } catch (t: Throwable) {
                t.printStackTrace()

                withContext(Dispatchers.Main) {
                    txtEventDetailTitle.text = "Database fout"
                    txtEventDetailSubtitle.text = t.javaClass.simpleName
                    txtEventProgramText.text = t.message ?: "Geen extra foutmelding"

                    Toast.makeText(
                        this@EventDetailActivity,
                        "Event ophalen mislukt",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        btnShowInterest.setOnClickListener {
            val selectedEvent = event

            if (selectedEvent == null) {
                Toast.makeText(this, "Event is nog niet geladen", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Interesse opgeslagen voor ${selectedEvent.name}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        navEvents.setOnClickListener {
            startActivity(Intent(this, EventsActivity::class.java))
            finish()
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}