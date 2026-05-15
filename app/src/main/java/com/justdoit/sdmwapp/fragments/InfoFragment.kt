package com.justdoit.sdmwapp.fragments

import android.content.res.ColorStateList
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.HorizontalScrollView
import android.widget.ImageView
import androidx.appcompat.widget.AppCompatButton
import androidx.core.net.toUri
import com.justdoit.sdmwapp.MainActivity
import com.justdoit.sdmwapp.R

class InfoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_info, container, false)

        view.findViewById<HorizontalScrollView>(R.id.videos_scroll_view).post {
            view.findViewById<HorizontalScrollView>(R.id.videos_scroll_view).scrollTo(0, 0)
        }

        val btnJoin: AppCompatButton = view.findViewById(R.id.btn_info_join)
        val mainActivity = activity as? MainActivity

        if (mainActivity?.user != null) {
            btnJoin.isEnabled = false
            btnJoin.text = getString(R.string.already_logged_in)
            btnJoin.backgroundTintList = ColorStateList.valueOf(
                requireContext().getColor(R.color.gray)
            )
        } else {
            btnJoin.isEnabled = true
            btnJoin.text = getString(R.string.meld_je_aan)

            btnJoin.setOnClickListener {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fl_fragment_container, LoginFragment())
                    .commit()
            }
        }

        val videoResources = mapOf<Int, Int>(
            R.id.iv_video1 to R.raw.video1,
            R.id.iv_video2 to R.raw.video2,
            R.id.iv_video3 to R.raw.video3,
            R.id.iv_video4 to R.raw.video4,
            R.id.iv_video5 to R.raw.video5
        )

        for ((viewId, resId) in videoResources) {
            val vv = view.findViewById<ImageView>(viewId)
            vv.isFocusable = false
            vv.setOnClickListener {
                val videoUri = "android.resource://${requireContext().packageName}/$resId".toUri()

                val intent = android.content.Intent(
                    requireContext(),
                    com.justdoit.sdmwapp.FullscreenVideoActivity::class.java
                )

                intent.putExtra("video_uri", videoUri.toString())
                startActivity(intent)
            }
        }

        return view
    }
}