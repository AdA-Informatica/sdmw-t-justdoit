package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.justdoit.sdmwapp.MainActivity
import com.justdoit.sdmwapp.R

class GroupFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_group, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnLogoutGroup = view.findViewById<Button>(R.id.btnLogoutGroup)

        btnLogoutGroup.setOnClickListener {
            (activity as? MainActivity)?.logout()
        }
    }
}