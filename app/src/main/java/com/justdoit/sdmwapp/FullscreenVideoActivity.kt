package com.justdoit.sdmwapp

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.MediaController
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.justdoit.sdmwapp.R

class FullscreenVideoActivity : AppCompatActivity() {
    private var videoView: VideoView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // make window fullscreen and black
        window.setBackgroundDrawable(ColorDrawable(Color.BLACK))
        window.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)

        setContentView(R.layout.activity_fullscreen_video)

        // hide app bar if present
        supportActionBar?.hide()

        videoView = findViewById(R.id.vv_fullscreen)
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView?.setMediaController(mediaController)

        val uriString = intent.getStringExtra("video_uri")
        val uri: Uri? = uriString?.let { Uri.parse(it) }

        uri?.let { u ->
            videoView?.setVideoURI(u)
            videoView?.setOnPreparedListener { mp: MediaPlayer ->
                // scale to fit while preserving aspect ratio
                val videoWidth = mp.videoWidth
                val videoHeight = mp.videoHeight
                val maxW = resources.displayMetrics.widthPixels
                val maxH = resources.displayMetrics.heightPixels

                var targetW = videoWidth
                var targetH = videoHeight
                if (videoWidth > 0 && videoHeight > 0) {
                    val widthRatio = videoWidth.toFloat() / maxW.toFloat()
                    val heightRatio = videoHeight.toFloat() / maxH.toFloat()
                    if (widthRatio > heightRatio) {
                        targetW = maxW
                        targetH = (videoHeight * (maxW.toFloat() / videoWidth)).toInt()
                    } else {
                        targetH = maxH
                        targetW = (videoWidth * (maxH.toFloat() / videoHeight)).toInt()
                    }
                } else {
                    targetW = maxW
                    targetH = maxH
                }

                val params = FrameLayout.LayoutParams(targetW, targetH, Gravity.CENTER)
                videoView?.layoutParams = params

                // show controller and start playback
                mediaController.show(0) // show indefinitely until user hides
                videoView?.start()
            }
            videoView?.setOnErrorListener { _, what, extra ->
                println("Fullscreen Video Error: what=$what, extra=$extra")
                true
            }
        }

        videoView?.setOnCompletionListener {
            finish()
        }

        // immersive flags
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        )
    }

    override fun onPause() {
        videoView?.pause()
        super.onPause()
    }

    override fun onDestroy() {
        videoView?.stopPlayback()
        super.onDestroy()
    }
}

