package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NewGroupFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_new_group, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnImportFile = view.findViewById<Button>(R.id.btnDownloadTemplate)
        val btnSaveGroup = view.findViewById<Button>(R.id.btnSaveGroup)

        btnImportFile.setOnClickListener {
            val users: MutableList<User> = mutableListOf()



            lifecycleScope.launch(Dispatchers.IO) {
                try {
                    Database().addGroup(users)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            Toast.makeText(requireContext(), "Bestand importeren", Toast.LENGTH_SHORT).show()
        }

        btnSaveGroup.setOnClickListener {
            Toast.makeText(requireContext(), "Groep opgeslagen", Toast.LENGTH_SHORT).show()
        }
    }
}