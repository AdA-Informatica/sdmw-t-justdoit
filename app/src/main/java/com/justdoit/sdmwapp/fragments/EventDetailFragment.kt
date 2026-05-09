package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.justdoit.sdmwapp.R

private const val ARG_EVENT_DETAIL_PARAM1 = "param1"
private const val ARG_EVENT_DETAIL_PARAM2 = "param2"

class EventDetailFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_EVENT_DETAIL_PARAM1)
            param2 = it.getString(ARG_EVENT_DETAIL_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_event_detail, container, false)
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            EventDetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_EVENT_DETAIL_PARAM1, param1)
                    putString(ARG_EVENT_DETAIL_PARAM2, param2)
                }
            }
    }
}