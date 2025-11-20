package com.mindjoy.app.activities

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.mindjoy.app.R

class AboutUsActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about_us)
        
        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }
    }
}
