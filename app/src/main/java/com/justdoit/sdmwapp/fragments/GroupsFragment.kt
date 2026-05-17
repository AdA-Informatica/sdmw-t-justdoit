package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.adapters.GroupAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GroupsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_groups, container, false)

        val lvGroups = view.findViewById<ListView>(R.id.lv_contact_forms)

        lifecycleScope.launch(Dispatchers.IO) {
            val groups = Database().getGroupLeaders()
            withContext(Dispatchers.Main) {
                lvGroups.adapter = GroupAdapter(requireContext(), groups)

                lvGroups.setOnItemClickListener { _, _, position, _ ->
                    parentFragmentManager.beginTransaction()
                    .replace(R.id.fl_fragment_container,
                        GroupFragment.newInstance(groups.keys.elementAt(position)))
                    .commit()
                    true
                }

                lvGroups.setOnItemLongClickListener { _, _, position, _ ->
                    groupsDialogMenu(groups.keys.elementAt(position))
                    true
                }
            }

        }
        return view
    }

    fun groupsDialogMenu(groupId: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("Groep verwijderen")
            .setMessage("wilt u deze groep verwijderen?")
            .setPositiveButton("Ja") { _, _ ->
                // perform DB delete on background thread
                lifecycleScope.launch(Dispatchers.IO) {
                    Database().deleteGroup(groupId)
                    withContext(Dispatchers.Main) {
                        // reload the EventsFragment
                        parentFragmentManager.beginTransaction()
                            .replace(
                                R.id.fl_fragment_container,
                                GroupsFragment()
                            )
                            .commit()
                    }
                }
            }
            .setNegativeButton("Nee", null)
            .show()
    }
}