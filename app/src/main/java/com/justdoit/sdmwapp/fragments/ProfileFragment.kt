package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.MainActivity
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

        // Haal op en geef een lijst van events weer
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val events: List<Event> = Database().getUserEvents(user!!.id)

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
            (activity as? MainActivity)?.logout()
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