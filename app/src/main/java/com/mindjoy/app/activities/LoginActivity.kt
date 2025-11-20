package com.mindjoy.app.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.mindjoy.app.R
import com.mindjoy.app.database.AppDatabase
import com.mindjoy.app.utils.SessionManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class LoginActivity : AppCompatActivity() {

    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var signupLink: TextView
    private lateinit var forgotPasswordLink: TextView
    private val database by lazy { AppDatabase.getDatabase(applicationContext) }
    private val sessionManager by lazy { SessionManager(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        lifecycleScope.launch {
            if (sessionManager.isLoggedIn()) {
                navigateToMainMenu()
                return@launch
            }

            withContext(Dispatchers.Main) {
                setupViews()
            }
        }
    }

    private fun setupViews() {
        emailInput = findViewById(R.id.emailInput)
        passwordInput = findViewById(R.id.passwordInput)
        loginButton = findViewById(R.id.loginButton)
        signupLink = findViewById(R.id.signupLink)
        forgotPasswordLink = findViewById(R.id.forgotPassword)

        loginButton.setOnClickListener {
            handleLogin()
        }

        signupLink.setOnClickListener {
            navigateToRegister()
        }

        forgotPasswordLink.setOnClickListener {
            navigateToChangePassword()
        }
    }

    private fun handleLogin() {
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString()

        when {
            email.isEmpty() || password.isEmpty() -> {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            }
            else -> {
                lifecycleScope.launch(Dispatchers.IO) {
                    try {
                        val user = database.userDao().login(email, password)

                        withContext(Dispatchers.Main) {
                            if (user != null) {
                                // Update last login timestamp in background
                                lifecycleScope.launch(Dispatchers.IO) {
                                    database.userDao().updateLastLogin(user.id, System.currentTimeMillis())
                                }

                                // Save session
                                sessionManager.saveUserSession(user.id, user.name, user.email)

                                Toast.makeText(
                                    this@LoginActivity,
                                    "Bienvenido ${user.name}",
                                    Toast.LENGTH_SHORT
                                ).show()
                                navigateToMainMenu()
                            } else {
                                Toast.makeText(
                                    this@LoginActivity,
                                    "Email o contraseña incorrectos",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(
                                this@LoginActivity,
                                "Error al iniciar sesión: ${e.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }
    }

    private fun navigateToRegister() {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToChangePassword() {
        val intent = Intent(this, ChangePasswordActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToMainMenu() {
        val intent = Intent(this, MainMenuActivity::class.java)
        startActivity(intent)
        finish()
    }
}