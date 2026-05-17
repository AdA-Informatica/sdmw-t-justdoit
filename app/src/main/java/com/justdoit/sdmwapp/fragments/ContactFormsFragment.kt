package com.justdoit.sdmwapp.fragments

import android.R.attr.label
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.Toast
import androidx.core.content.ContextCompat.getSystemService
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.adapters.ContactFormAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class ContactFormsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        val view: View = inflater.inflate(R.layout.fragment_contact_forms, container, false)

        lifecycleScope.launch(Dispatchers.IO) {
            val forms: MutableMap<String, String> = Database().getContactForms()

            withContext(Dispatchers.Main) {
                val listView = view.findViewById<ListView>(R.id.lv_contact_forms)
                listView.adapter = ContactFormAdapter(
                    requireContext(),
                    forms
                )

                listView.setOnItemClickListener { _, _, position, _ ->
                    val selectedForm = forms.entries.elementAt(position)
                    val name = selectedForm.key
                    val email = selectedForm.value

                    // kopieer naar clipboard
                    val clipboard = getSystemService(requireContext(), ClipboardManager::class.java)
                    val clip = ClipData.newPlainText(name, email)
                    clipboard!!.setPrimaryClip(clip)

                    // toon melding
                    Toast.makeText(requireContext(),
                        "Email adres gekopieerd naar clipboard",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
        return view
    }
}