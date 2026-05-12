package com.justdoit.sdmwapp.fragments

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegisterFragment : Fragment() {
    interface LoginListener {
        fun onLoginSuccess(user: User)
    }

    private var listener: LoginListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        listener = context as? LoginListener
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_register, container, false)
        val registerButton = view.findViewById<AppCompatButton>(R.id.btnRegisterSubmit)
        val progressBar = view.findViewById<View>(R.id.pb_register)

        registerButton.setOnClickListener {
            registerButton.isEnabled = false
            registerButton.background = resources.getDrawable(R.drawable.btn_disabled_shape, null)
            progressBar.visibility = View.VISIBLE

            val login = view.findViewById<android.widget.EditText>(R.id.inputRegisterUsername).text.toString()
            val password = view.findViewById<android.widget.EditText>(R.id.inputRegisterPassword).text.toString()

            lifecycleScope.launch {
                try {
                    val user: User = withContext(Dispatchers.IO) {
                        Database().newUser(login, password)
                    }
                    listener?.onLoginSuccess(user)
                } catch (e: Exception) {
                    progressBar.visibility = View.INVISIBLE
                    registerButton.isEnabled = true
                    registerButton.background = resources.getDrawable(R.drawable.btn_main_shape, null)
                    e.printStackTrace()
                }
            }
        }

        return view
    }
}