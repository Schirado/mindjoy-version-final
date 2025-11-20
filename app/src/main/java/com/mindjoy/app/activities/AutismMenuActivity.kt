package com.mindjoy.app.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.mindjoy.app.R

class AutismMenuActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_autism_menu)
        
        setupViews()
    }
    
    private fun setupViews() {
        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }
        
        findViewById<LinearLayout>(R.id.pictogramsCard).setOnClickListener {
            navigateToPictograms()
        }
        
        findViewById<LinearLayout>(R.id.videosCard).setOnClickListener {
            navigateToVideos()
        }
    }
    
    private fun navigateToPictograms() {
        val intent = Intent(this, PictogramsActivity::class.java)
        startActivity(intent)
    }
    
    private fun navigateToVideos() {
        val intent = Intent(this, VideoPlayerActivity::class.java)
        startActivity(intent)
    }
}
