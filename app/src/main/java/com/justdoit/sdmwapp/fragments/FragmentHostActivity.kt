package com.justdoit.sdmwapp.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.justdoit.sdmwapp.MainActivity
import com.justdoit.sdmwapp.R

class FragmentHostActivity : AppCompatActivity() {

    enum class Destination {
        LOGIN,
        REGISTER,
        EVENTS,
        FILTER,
        EVENT_DETAIL,
        PROFILE,
        CONTACT
    }

    companion object {
        private const val EXTRA_DESTINATION = "extra_destination"

        fun createIntent(context: Context, destination: Destination): Intent {
            return Intent(context, FragmentHostActivity::class.java)
                .putExtra(EXTRA_DESTINATION, destination.name)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fragment_host)

        if (savedInstanceState != null) {
            return
        }

        val destinationName = intent.getStringExtra(EXTRA_DESTINATION)
        val destination = destinationName?.let {
            runCatching { Destination.valueOf(it) }.getOrNull()
        } ?: Destination.LOGIN

        navigateTo(destination, addToBackStack = false)
    }

    fun navigateTo(destination: Destination, addToBackStack: Boolean = false) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, createFragment(destination))

        if (addToBackStack) {
            transaction.addToBackStack(destination.name)
        }

        transaction.commit()
    }

    fun navigateToInfoPage() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun createFragment(destination: Destination): Fragment {
        return when (destination) {
            Destination.LOGIN -> LoginFragment()
            Destination.REGISTER -> RegisterFragment()
            Destination.EVENTS -> EventsFragment()
            Destination.FILTER -> FilterFragment()
            Destination.EVENT_DETAIL -> EventDetailFragment()
            Destination.PROFILE -> ProfileFragment()
            Destination.CONTACT -> ContactFragment()
        }
    }
}

