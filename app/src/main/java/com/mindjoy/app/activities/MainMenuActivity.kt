package com.mindjoy.app.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.mindjoy.app.R
import com.mindjoy.app.utils.SessionManager

class MainMenuActivity : AppCompatActivity() {

    private lateinit var logoutButton: Button
    private lateinit var adminButton: Button
    private lateinit var sessionManager: SessionManager
    private var isLogoutVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)

        sessionManager = SessionManager(this)

        setupViews()
        checkAdminAccess()
    }

    private fun setupViews() {
        findViewById<Button>(R.id.aboutUsButton).setOnClickListener {
            navigateToAboutUs()
        }

        logoutButton = findViewById(R.id.logoutButton)
        adminButton = findViewById(R.id.adminButton)
        
        findViewById<ImageButton>(R.id.profileButton).setOnClickListener {
            toggleLogoutButton()
        }

        logoutButton.setOnClickListener {
            logout()
        }
        
        adminButton.setOnClickListener {
            navigateToAdmin()
        }

        findViewById<LinearLayout>(R.id.autismCard).setOnClickListener {
            navigateToAutismMenu()
        }

        findViewById<LinearLayout>(R.id.tdaCard).setOnClickListener {
            navigateToInteractivePause()
        }

        findViewById<LinearLayout>(R.id.tdahCard).setOnClickListener {
            navigateToVideoPlayer()
        }

        findViewById<LinearLayout>(R.id.calendarCard).setOnClickListener {
            navigateToCalendar()
        }
    }
    
    private fun checkAdminAccess() {
        if (sessionManager.isAdmin()) {
            adminButton.visibility = View.VISIBLE
        } else {
            adminButton.visibility = View.GONE
        }
    }

    private fun toggleLogoutButton() {
        isLogoutVisible = !isLogoutVisible
        logoutButton.visibility = if (isLogoutVisible) View.VISIBLE else View.GONE
    }

    private fun navigateToAboutUs() {
        val intent = Intent(this, AboutUsActivity::class.java)
        startActivity(intent)
    }

    private fun logout() {
        sessionManager.clearSession()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun navigateToAutismMenu() {
        val intent = Intent(this, AutismMenuActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToCalendar() {
        val intent = Intent(this, CalendarActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToInteractivePause() {
        val intent = Intent(this, InteractivePauseActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToVideoPlayer() {
        val intent = Intent(this, VideoPlayerActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToAdmin() {
        val intent = Intent(this, AdminActivity::class.java)
        startActivity(intent)
    }
}
