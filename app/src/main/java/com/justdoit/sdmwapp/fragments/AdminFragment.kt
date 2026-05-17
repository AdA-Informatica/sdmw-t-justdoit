package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.justdoit.sdmwapp.MainActivity
import com.justdoit.sdmwapp.R

class AdminFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_admin, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnNieuweEvent = view.findViewById<Button>(R.id.btnNieuweEvent)
        val btnAlleEvents = view.findViewById<Button>(R.id.btnAlleEvents)
        val btnNieuweGroep = view.findViewById<Button>(R.id.btnNieuweGroep)
        val btnAlleGroepen = view.findViewById<Button>(R.id.btnAlleGroepen)
        val btnContactForms = view.findViewById<Button>(R.id.btnContactForms)
        val btnLogoutAdmin = view.findViewById<Button>(R.id.btnLogoutAdmin)

        btnNieuweEvent.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, NewEventFragment())
                .addToBackStack(null)
                .commit()
        }

        btnAlleEvents.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(
                    R.id.fl_fragment_container,
                    EventsFragment.newInstance(
                        userId = 0,
                        filter1 = "",
                        filter2 = "",
                        filter3 = ""
                    )
                )
                .addToBackStack(null)
                .commit()
        }

        btnNieuweGroep.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, NewGroupFragment())
                .addToBackStack(null)
                .commit()
        }

        btnAlleGroepen.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, GroupsFragment())
                .addToBackStack(null)
                .commit()
        }

        btnContactForms.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, ContactFormsFragment())
                .addToBackStack(null)
                .commit()
        }

        btnLogoutAdmin.setOnClickListener {
            (activity as? MainActivity)?.logout()
        }
    }
}