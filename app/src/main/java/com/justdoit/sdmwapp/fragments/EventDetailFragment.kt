package com.justdoit.sdmwapp.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.MainActivity
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.Event
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.lang.String.format
import kotlin.text.format

private const val ARG_USER_ID = "userId"
private const val ARG_EVENT = "event"

class EventDetailFragment : Fragment() {
    private var userId: Int? = null
    private var event: Event? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            userId = it.getInt(ARG_USER_ID)
            event = it.getSerializable(ARG_EVENT) as Event?
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_event_detail, container, false)

        println(event)
        // Event gegevens in de tekstvakken zetten. wordt gedaan met let om not null te garanderen
        event?.let { event ->
            view.findViewById<android.widget.TextView>(R.id.txtEventDetailSubtitle)
                .text = getString(R.string.event_detail_subtitle,
                    event.name,
                    event.municipality,
                    event.date.split("-").let { format("%s-%s-%s", it[2], it[1], it[0]) }
                )
            view.findViewById<android.widget.TextView>(R.id.txtEventProgramText)
                .text = event.programInfo
            view.findViewById<android.widget.TextView>(R.id.txtEventLocationText)
                .text = event.address
            view.findViewById<android.widget.TextView>(R.id.txtEventInfoText)
                .text = event.practicalInfo
            view.findViewById<android.widget.TextView>(R.id.txtEventDescriptionText)
                .text = event.description
        }

        // Als de gebruiker lid is van een groep en niet de begeleider is, is de knop niet zichtbaar
        if ((activity as MainActivity).user!!.permissions != "begeleider" && (activity as MainActivity).user!!.groupId != null) {
            view.findViewById<AppCompatButton>(R.id.btnShowInterest).visibility = View.GONE
        }

        view.findViewById<AppCompatButton>(R.id.btnShowInterest).setOnClickListener {
            it.isEnabled = false
            it.background = resources.getDrawable(R.drawable.btn_disabled_shape, null)
            Toast.makeText(requireContext(),"Aangemeld", Toast.LENGTH_SHORT).show()
            lifecycleScope.launch(Dispatchers.IO) {
                try {
                    if ((activity as MainActivity).user!!.permissions == "begeleider") {
                        Database().registerGroupForEvent((activity as MainActivity).user!!.groupId!!, event!!.id)
                    } else {
                        Database().registerForEvent(userId!!, event!!.id)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(userId: Int, event: Event) =
            EventDetailFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_USER_ID, userId)
                    putSerializable(ARG_EVENT, event)
                }
            }
    }
}