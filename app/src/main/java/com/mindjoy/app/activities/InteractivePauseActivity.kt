package com.mindjoy.app.activities

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.mindjoy.app.R

class InteractivePauseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_interactive_pause)

        val backButton = findViewById<Button>(R.id.backButton)
        val videoCard = findViewById<CardView>(R.id.videoCardTda)

        val videoUrl = "https://youtu.be/p2RM5zXbIZM"

        // Al tocar la tarjeta, abrir el video directamente en YouTube
        videoCard.setOnClickListener {
            openYouTubeExternally(videoUrl)
        }

        // Botón para volver al menú principal
        backButton.setOnClickListener {
            finish()
        }
    }

    /** 🔗 Abre el video directamente en la app de YouTube o navegador */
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

