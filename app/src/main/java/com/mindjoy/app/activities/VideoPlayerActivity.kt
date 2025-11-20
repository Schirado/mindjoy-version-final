package com.mindjoy.app.activities

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.mindjoy.app.R

class VideoPlayerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video_player)

        setupVideoCards()
        setupBackButton()
    }

    private fun setupVideoCards() {
        val videoCard1 = findViewById<CardView>(R.id.videoCard1)
        val videoCard2 = findViewById<CardView>(R.id.videoCard2)
        val videoCard3 = findViewById<CardView>(R.id.videoCard3)

        // 🔹 Primer botón → https://youtu.be/kdNV86dFSvA
        videoCard1.setOnClickListener {
            openYouTubeExternally("https://youtu.be/kdNV86dFSvA?si=YQX0kZnHBK6wKVmX")
        }

        // 🔹 Segundo botón → https://youtu.be/V2I1AD0Q4bM
        videoCard2.setOnClickListener {
            openYouTubeExternally("https://youtu.be/V2I1AD0Q4bM?si=-sGTPsv_QQrxgIM8")
        }

        // 🔹 Tercer botón → https://youtu.be/Uk-fctQNuyY
        videoCard3.setOnClickListener {
            openYouTubeExternally("https://youtu.be/Uk-fctQNuyY?si=t-Ggs_o8swFgg1Lv")
        }
    }

    private fun setupBackButton() {
        val backButton = findViewById<Button>(R.id.backButton)
        backButton.setOnClickListener {
            finish()
        }
    }

    /** 🔗 Abre un video directamente en YouTube o navegador */
    private fun openYouTubeExternally(url: String) {
        val appIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url.replace("https://youtu.be/", "vnd.youtube:")))
        val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        try {
            startActivity(appIntent)
        } catch (e: ActivityNotFoundException) {
            startActivity(webIntent)
        }
    }
}
