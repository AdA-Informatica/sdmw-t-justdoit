package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R

private const val ARG_USER_ID = "userId"

class ContactFragment : Fragment() {
    private var userId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            userId = it.getInt(ARG_USER_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_contact, container, false)
        val sendButton = view.findViewById<AppCompatButton>(R.id.btnSendContact)
        val progressBar = view.findViewById<View>(R.id.pb_contact)

        sendButton.setOnClickListener {
            val uid = userId ?: return@setOnClickListener
            val name = view.findViewById<EditText>(R.id.inputContactName).text.toString()
            val email = view.findViewById<EditText>(R.id.inputContactEmail).text.toString()

            sendButton.isEnabled = false
            sendButton.background = resources.getDrawable(R.drawable.btn_disabled_shape, null)
            progressBar.visibility = View.VISIBLE

            lifecycleScope.launch {
                try {
                    withContext(Dispatchers.IO) {
                        Database().saveContactInfo(uid, name, email)
                    }
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.contact_form_sent_message),
                        Toast.LENGTH_SHORT
                    ).show()
                } catch (e: Exception) {
                    if (e.message == "Te vaak contactgegevens ingevuld") {
                        Toast.makeText(
                            requireContext(),
                            "Te vaak contactgegevens ingevuld: probeer het later opnieuw",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    e.printStackTrace()
                } finally {
                    progressBar.visibility = View.INVISIBLE
                }
            }
        }

        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(userId: Int) =
            ContactFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_USER_ID, userId)
                }
            }
    }
}