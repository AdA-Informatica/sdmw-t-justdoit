package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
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
                val badges: HashMap<String, Int> = Database().getUserBadges(user!!.id)

                withContext(Dispatchers.Main) {
                    val listView = view.findViewById<ListView>(R.id.lv_user_events)
                    listView.adapter = EventAdapter(requireContext(), events)

                    val badge1: TextView = view.findViewById(R.id.badgeOne)
                    val badge2: TextView = view.findViewById(R.id.badgeTwo)
                    val badge3: TextView = view.findViewById(R.id.badgeThree)

                    // maak de badges zwart als de gebruiker ze heeft
                    if (badges.containsKey("Starter")) badge1
                        .setTextColor(resources.getColor(R.color.black))
                    if (badges.containsKey("Teamwork")) badge2
                        .setTextColor(resources.getColor(R.color.black))
                    if (badges.containsKey("Discipline")) badge3
                        .setTextColor(resources.getColor(R.color.black))

                    if ((activity as MainActivity).user?.permissions == "begeleider") {
                        badge1.setOnClickListener {
                            grandBadgeAlert("Starter", 1)
                        }
                        badge2.setOnClickListener {
                            grandBadgeAlert("Teamwork", 2)
                        }
                        badge3.setOnClickListener {
                            grandBadgeAlert("Discipline", 3)
                        }
                    }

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
                .replace(R.id.fl_fragment_container,
                    ContactFragment.newInstance(user!!.id))
                .commit()
        }

        view.findViewById<AppCompatButton>(R.id.btnLogout).setOnClickListener {
            (activity as? MainActivity)?.logout()
        }

        return view
    }

    // Show confirmation dialog and add badge on confirmation.
    fun grandBadgeAlert(badge: String, badgeId: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("Badge: $badge")
            .setMessage("Deze badge toekennen aan gebruiker.")
            .setPositiveButton("Ja") { _, _ ->
                // perform DB write on background thread
                lifecycleScope.launch(Dispatchers.IO) {
                    Database().addUserBadge(badgeId, user!!.id)
                }
            }
            .setNegativeButton("Nee", null)
            .show()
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