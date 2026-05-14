package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.widget.AppCompatButton
import com.justdoit.sdmwapp.R

private const val ARG_USER_ID = "userId"

class FilterFragment : Fragment() {
    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            userId = it.getInt(ARG_USER_ID, 0)
        }
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_event_filter, container, false)

        view.findViewById<AppCompatButton>(R.id.btnApplyFilter).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, EventsFragment.newInstance(
                    userId,
                    view.findViewById<EditText>(R.id.inputFilterGemeente).text.toString(),
                    view.findViewById<EditText>(R.id.inputFilterDatum).text.toString(),
                    view.findViewById<EditText>(R.id.inputFilterType).text.toString()
                ))
                .commit()
        }

        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(userId: Int) =
            FilterFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_USER_ID, userId)
                }
            }
    }
}