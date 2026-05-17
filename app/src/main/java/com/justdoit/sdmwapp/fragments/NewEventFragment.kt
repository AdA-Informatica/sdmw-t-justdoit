package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.MainActivity
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.Event
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.lang.String.format

private const val ARG_EVENT = "event"
class NewEventFragment : Fragment() {
    private var event: Event? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            event = it.getSerializable(ARG_EVENT) as Event?
        }
    }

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

        val et_event_naam: EditText = view.findViewById(R.id.etEventTitle)
        val et_event_datum: EditText = view.findViewById(R.id.etEventDate)
        val et_event_gemeente: AutoCompleteTextView = view.findViewById(R.id.etEventMunicipality)
        val et_event_adres: EditText = view.findViewById(R.id.etEventAddress)
        val mlt_programma_info: EditText = view.findViewById(R.id.etProgramInfo)
        val mlt_practische_info: EditText = view.findViewById(R.id.etPracticalInfo)
        val mlt_description: EditText = view.findViewById(R.id.etEventDescription)

        // AutoCompleteTextView voor gemeente van de layout
        val gemeenten = (activity as? MainActivity)?.gemeenten!!
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            gemeenten
        )
        // stel de adapter in op de AutoCompleteTextView
        et_event_gemeente.setAdapter(adapter)


        if (event != null) {
            et_event_naam.setText(event!!.name)
            et_event_datum.setText(event!!.date.split("-").let { format("%s-%s-%s", it[2], it[1], it[0]) })
            et_event_gemeente.setText(event!!.municipality)
            et_event_adres.setText(event!!.address)
            mlt_programma_info.setText(event!!.programInfo)
            mlt_practische_info.setText(event!!.practicalInfo)
            mlt_description.setText(event!!.description)
        }

        btnSaveEvent.setOnClickListener {
            if (
                et_event_naam.text.toString() != "" &&
                et_event_datum.text.toString() != "" &&
                et_event_gemeente.text.toString() != "" &&
                et_event_adres.text.toString() != "" &&
                mlt_programma_info.text.toString() != "" &&
                mlt_practische_info.text.toString() != "" &&
                mlt_description.text.toString() != ""
            )
            {
                lifecycleScope.launch(Dispatchers.IO) {
                    try {

                        if (event != null) {
                            val tempEvent = Event(
                                event!!.id,
                                et_event_naam.text.toString(),
                                et_event_datum.text.toString().split("-").let { format("%s-%s-%s", it[2], it[1], it[0]) },
                                et_event_gemeente.text.toString(),
                                et_event_adres.text.toString(),
                                mlt_programma_info.text.toString(),
                                mlt_practische_info.text.toString(),
                                mlt_description.text.toString(),
                            )
                            Database().updateEvent(tempEvent)
                        } else {
                            val tempEvent = Event(
                                0,
                                et_event_naam.text.toString(),
                                et_event_datum.text.toString().split("-").let { format("%s-%s-%s", it[2], it[1], it[0]) },
                                et_event_gemeente.text.toString(),
                                et_event_adres.text.toString(),
                                mlt_programma_info.text.toString(),
                                mlt_practische_info.text.toString(),
                                mlt_description.text.toString(),
                            )
                            Database().addEvent(tempEvent)
                        }
                    } catch (e: Exception) {
                        Toast.makeText(requireContext(), "gegevens ongeldig", Toast.LENGTH_SHORT).show()
                    }
                }
                Toast.makeText(requireContext(), "Event opgeslagen", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Vul alle velden in", Toast.LENGTH_SHORT).show()
            }
        }
    }

     private fun formatDate(date: String): String =
        // expect input yyyy-MM-dd, return dd-MM-yyyy
        date.split("-").let { format("%s-%s-%s", it[2], it[1], it[0]) }

    companion object {
        @JvmStatic
        fun newInstance(event: Event) =
            NewEventFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(ARG_EVENT, event)
                }
            }
    }
}