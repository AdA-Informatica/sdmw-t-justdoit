package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.justdoit.sdmwapp.R
class InfoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // inflate een view uit de layout
        val view: View = inflater.inflate(R.layout.fragment_info, container, false)

        // geeft de knop de actie om naar de login fragment pagina te gaan
        val btn: AppCompatButton = view.findViewById(R.id.btn_info_join)
        btn.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, LoginFragment())
                .commit()
        }

        return view
    }
}