package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.SimpleAdapter
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.MainActivity
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val ARG_GROUP_ID = "groupId"

class GroupFragment : Fragment() {
    var groupId: Int = 0
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            groupId = it.getInt(ARG_GROUP_ID)
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_group, container, false)
        
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // en filter ze op basis van de filters die zijn meegegeven aan deze fragment
                val members: MutableList<User> = Database().getMembers(groupId)
                    // filter de begeleiders eruit zodat alleen de normale members overblijven
                    .filter { it.permissions != "begeleider" } as MutableList<User>

                // zet ze in de Listview met een custom adapter in de main thread
                withContext(Dispatchers.Main) {
                    val listView = view.findViewById<ListView>(R.id.lv_group_members)
                    // maakt een adapter aan die de login van elke member in een lijst zet en deze aan de listview koppelt
                    val adapter = ArrayAdapter(
                        requireContext(),
                        android.R.layout.simple_list_item_1,
                        members.map { it.login }
                    )
                    // zet de adapter op de listview zodat deze de logins van de members weergeeft
                    listView.adapter = adapter

                    // zet de progressbar onzichtbaar
                    view.findViewById<ProgressBar>(R.id.pb_loading_members).visibility = View.GONE

                    // zet de listview op clickable zodat er een profile kan worden geopend van een member
                    listView.setOnItemClickListener { _, _, position, _ ->
                        val selectedEvent = members[position]
                        parentFragmentManager.beginTransaction()
                            .replace(
                                R.id.fl_fragment_container,
                                ProfileFragment.newInstance(selectedEvent)
                            )
                            .commit()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        view.findViewById<AppCompatButton>(R.id.btnLogoutGroup).setOnClickListener {
            (activity as? MainActivity)?.logout()
        }

        return view
    }
    
    companion object {
        @JvmStatic
        fun newInstance(groupId: Int) =
            GroupFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_GROUP_ID, groupId)
                }
            }
    }
}