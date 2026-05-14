package com.justdoit.sdmwapp.fragments

import android.content.Context.MODE_PRIVATE
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.edit
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.adapters.EventAdapter
import com.justdoit.sdmwapp.models.Event
import com.justdoit.sdmwapp.models.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val ARG_USER = "user"

class ProfileFragment : Fragment() {
    private var user: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            user = it.getSerializable(ARG_USER) as User
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_profile, container, false)

        view.findViewById<TextView>(R.id.txtProfileName).text = user!!.login



        // haal op en geef een lijst van events weer
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // haal een aantal(in dit geval 6) events op uit de database
                // en filter ze op basis van de filters die zijn meegegeven aan deze fragment
                val events: List<Event> = Database().getUserEvents(user!!.id)
                // zet ze in de Listview met een custom adapter in de main thread
                withContext(Dispatchers.Main) {
                    val listView = view.findViewById<ListView>(R.id.lv_user_events)
                    listView.adapter = EventAdapter(requireContext(), events)

                    listView.setOnItemClickListener { _, _, position, _ ->
                        val selectedEvent = events[position]
                        parentFragmentManager.beginTransaction()
                            .replace(
                                R.id.fl_fragment_container,
                                EventDetailFragment.newInstance(user!!.id, selectedEvent)
                            )
                            .commit()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        view.findViewById<AppCompatButton>(R.id.btnContactProfile).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, ContactFragment.newInstance(user!!.id))
                .commit()
        }

        view.findViewById<AppCompatButton>(R.id.btnLogout).setOnClickListener {
            val prefs = view.context.getSharedPreferences("user_session", MODE_PRIVATE)
            prefs.edit { clear() }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, LoginFragment())
                .commit()
        }

        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(user: User) =
            ProfileFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(ARG_USER, user)
                }
            }
    }
}