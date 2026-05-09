package com.justdoit.sdmwapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.justdoit.sdmwapp.models.Event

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

        loadEventsFromDatabase(eventItemOne, eventItemTwo, eventItemThree)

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

    private fun loadEventsFromDatabase(
        eventItemOne: TextView,
        eventItemTwo: TextView,
        eventItemThree: TextView
    ) {
        Thread {
            try {
                val database = Database()
                val loadedEvents = database.getEvents(3)

                runOnUiThread {
                    events = loadedEvents

                    if (events.isNotEmpty()) {
                        eventItemOne.text = formatEventText(events[0])
                    }

                    if (events.size > 1) {
                        eventItemTwo.text = formatEventText(events[1])
                    }

                    if (events.size > 2) {
                        eventItemThree.text = formatEventText(events[2])
                    }

                    if (events.isEmpty()) {
                        Toast.makeText(this, "Geen events gevonden", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()

                runOnUiThread {
                    Toast.makeText(
                        this,
                        "Events ophalen mislukt: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }.start()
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