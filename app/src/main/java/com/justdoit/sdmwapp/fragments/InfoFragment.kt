package com.justdoit.sdmwapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.VideoView
import androidx.appcompat.widget.AppCompatButton
import com.justdoit.sdmwapp.R
import androidx.core.net.toUri

class InfoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // inflate een view uit de layout
        val view: View = inflater.inflate(R.layout.fragment_info, container, false)

        view.findViewById<HorizontalScrollView>(R.id.videos_scroll_view).post {
            view.findViewById<HorizontalScrollView>(R.id.videos_scroll_view).scrollTo(0, 0)
        }

        // geeft de knop de actie om naar de login fragment pagina te gaan
        val btn: AppCompatButton = view.findViewById(R.id.btn_info_join)
        btn.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fl_fragment_container, LoginFragment())
                .commit()
        }

        // Add MediaController to each video for fullscreen capability
        // Removed: MediaController - only show in fullscreen dialog

        val videoResources = mapOf<Int, Int>(
            R.id.iv_video1 to R.raw.video1,
            R.id.iv_video2 to R.raw.video2,
            R.id.iv_video3 to R.raw.video3,
            R.id.iv_video4 to R.raw.video4,
            R.id.iv_video5 to R.raw.video5
        )

        // Attach click listeners to each VideoView using the map
        for ((viewId, resId) in videoResources) {
            val vv = view.findViewById<ImageView>(viewId)
            vv.isFocusable = false
            vv?.setOnClickListener {
                val videoUri = "android.resource://${requireContext().packageName}/$resId".toUri()
                // Launch fullscreen activity to ensure it covers everything
                val intent = android.content.Intent(requireContext(), com.justdoit.sdmwapp.FullscreenVideoActivity::class.java)
                intent.putExtra("video_uri", videoUri.toString())
                startActivity(intent)
            }
        }

        return view
    }
}