package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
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

        view.findViewById<AppCompatButton>(R.id.btnSendContact).setOnClickListener {
            // TODO - save to database

            Toast.makeText(requireContext(),
                getString(R.string.contact_form_sent_message), Toast.LENGTH_SHORT).show()


            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, ProfileFragment.newInstance(userId!!))
                .commit()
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