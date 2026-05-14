package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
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

        btnNieuweEvent.setOnClickListener {
            Toast.makeText(requireContext(), "Nieuwe event pagina", Toast.LENGTH_SHORT).show()
        }

        btnAlleEvents.setOnClickListener {
            Toast.makeText(requireContext(), "Alle events pagina", Toast.LENGTH_SHORT).show()
        }

        btnNieuweGroep.setOnClickListener {
            Toast.makeText(requireContext(), "Nieuwe groep pagina", Toast.LENGTH_SHORT).show()
        }

        btnAlleGroepen.setOnClickListener {
            Toast.makeText(requireContext(), "Alle groepen pagina", Toast.LENGTH_SHORT).show()
        }
    }
}