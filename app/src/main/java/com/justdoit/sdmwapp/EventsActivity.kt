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

class EventsActivity : AppCompatActivity() {

    private var events: List<Event> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_events)

        val btnFilter: AppCompatButton = findViewById(R.id.btnFilter)

        val eventItemOne: TextView = findViewById(R.id.eventItemOne)
        val eventItemTwo: TextView = findViewById(R.id.eventItemTwo)
        val eventItemThree: TextView = findViewById(R.id.eventItemThree)

        val navInfo: LinearLayout = findViewById(R.id.navInfo)
        val navEvents: LinearLayout = findViewById(R.id.navEvents)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        loadEvents(eventItemOne, eventItemTwo, eventItemThree)

        btnFilter.setOnClickListener {
            startActivity(Intent(this, FilterActivity::class.java))
        }

        eventItemOne.setOnClickListener {
            openEventDetail(0)
        }

        eventItemTwo.setOnClickListener {
            openEventDetail(1)
        }

        eventItemThree.setOnClickListener {
            openEventDetail(2)
        }

        navInfo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        navEvents.setOnClickListener {
            // Je bent al op de events pagina
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun loadEvents(
        eventItemOne: TextView,
        eventItemTwo: TextView,
        eventItemThree: TextView
    ) {
        eventItemOne.text = "Events laden..."
        eventItemTwo.text = ""
        eventItemThree.text = ""

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val loadedEvents = Database().getEvents(3)

                withContext(Dispatchers.Main) {
                    events = loadedEvents

                    eventItemOne.text = if (events.size > 0) formatEventText(events[0]) else "Geen event gevonden"
                    eventItemTwo.text = if (events.size > 1) formatEventText(events[1]) else ""
                    eventItemThree.text = if (events.size > 2) formatEventText(events[2]) else ""

                    if (events.isEmpty()) {
                        Toast.makeText(this@EventsActivity, "Geen events gevonden", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (t: Throwable) {
                t.printStackTrace()

                withContext(Dispatchers.Main) {
                    eventItemOne.text = "Database fout:"
                    eventItemTwo.text = t.javaClass.simpleName
                    eventItemThree.text = t.message ?: "Geen extra foutmelding"

                    Toast.makeText(
                        this@EventsActivity,
                        "Events ophalen mislukt",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    private fun formatEventText(event: Event): String {
        return "${event.name} - ${event.date} - ${event.municipality}"
    }

    private fun openEventDetail(index: Int) {
        if (events.size > index) {
            val intent = Intent(this, EventDetailActivity::class.java)
            intent.putExtra("event_id", events[index].id)
            startActivity(intent)
        } else {
            Toast.makeText(this, "Event is nog niet geladen", Toast.LENGTH_SHORT).show()
        }
    }
}