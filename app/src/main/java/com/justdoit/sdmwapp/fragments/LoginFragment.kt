package com.justdoit.sdmwapp.fragments

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginFragment : Fragment() {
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
        val view: View = inflater.inflate(R.layout.fragment_login, container, false)
        val loginButton = view.findViewById<AppCompatButton>(R.id.btnLogin)
        val progressBar = view.findViewById<View>(R.id.pb_login)

        loginButton.setOnClickListener {
            loginButton.isEnabled = false
            loginButton.background = resources.getDrawable(R.drawable.btn_disabled_shape, null)
            progressBar.visibility = View.VISIBLE

            lifecycleScope.launch {
                try {
                    val user: User = withContext(Dispatchers.IO) {
                        Database().loginUser(
                            view.findViewById<EditText>(R.id.inputUsername).text.toString(),
                            view.findViewById<EditText>(R.id.inputPassword).text.toString()
                        )
                    }
                    listener?.onLoginSuccess(user)
                } catch (e: Exception) {
                    progressBar.visibility = View.INVISIBLE
                    loginButton.isEnabled = true
                    loginButton.background = resources.getDrawable(R.drawable.btn_main_shape, null)
                    e.printStackTrace()

                }
            }
        }

        view.findViewById<AppCompatButton>(R.id.btnRegister).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, RegisterFragment())
                .commit()
        }

        return view
    }
}