package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.User

private const val ARG_USER = "userid"

class ProfileFragment : Fragment() {
    private var userid: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            userid = it.getInt(ARG_USER)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view: View = inflater.inflate(R.layout.fragment_profile, container, false)

//        user = Database().getUser(userid)

        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(userid: Int) =
            ProfileFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_USER, userid)
                }
            }
    }
}