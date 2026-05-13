package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.ProgressBar
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.adapters.EventAdapter
import com.justdoit.sdmwapp.models.Event
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val ARG_USER_ID = "userId"
private const val ARG_EVENTS_FILTER1 = "filter1"
private const val ARG_EVENTS_FILTER2 = "filter2"
private const val ARG_EVENTS_FILTER3 = "filter3"

class EventsFragment : Fragment() {
    private var userId: Int = 0
    private var filter1: String? = null
    private var filter2: String? = null
    private var filter3: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            userId = it.getInt(ARG_USER_ID)
            filter1 = it.getString(ARG_EVENTS_FILTER1)
            filter2 = it.getString(ARG_EVENTS_FILTER2)
            filter3 = it.getString(ARG_EVENTS_FILTER3)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_events, container, false)

        view.findViewById<AppCompatButton>(R.id.btnFilter).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, FilterFragment.newInstance(userId))
                .commit()
        }


        // haal op en geef een lijst van events weer
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // haal een aantal(in dit geval 6) events op uit de database
                // en filter ze op basis van de filters die zijn meegegeven aan deze fragment
                val events: List<Event> = Database().getEvents(10, filter1, filter2, filter3)
                // zet ze in de Listview met een custom adapter in de main thread
                withContext(Dispatchers.Main) {
                    view.findViewById<ProgressBar>(R.id.pb_loading_events).visibility = View.GONE

                    val listView = view.findViewById<ListView>(R.id.lv_user_events)
                    listView.adapter = EventAdapter(requireContext(), events)

                    listView.setOnItemClickListener { _, _, position, _ ->
                        val selectedEvent = events[position]
                        parentFragmentManager.beginTransaction()
                            .replace(
                                R.id.fl_fragment_container,
                                EventDetailFragment.newInstance(userId, selectedEvent)
                            )
                            .commit()
                    }


                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(userId: Int, filter1: String, filter2: String, filter3: String) =
            EventsFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_USER_ID, userId)
                    putString(ARG_EVENTS_FILTER1, filter1)
                    putString(ARG_EVENTS_FILTER2, filter2)
                    putString(ARG_EVENTS_FILTER3, filter3)
                }
            }
    }
}