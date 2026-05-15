package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.justdoit.sdmwapp.R

class NewEventFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_new_event, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnSaveEvent = view.findViewById<Button>(R.id.btnSaveEvent)

        btnSaveEvent.setOnClickListener {
            Toast.makeText(requireContext(), "Event opgeslagen", Toast.LENGTH_SHORT).show()
        }
    }
}