package com.mindjoy.app.activities

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.mindjoy.app.R
import com.mindjoy.app.database.AppDatabase
import com.mindjoy.app.database.entities.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class RegisterActivity : AppCompatActivity() {
    
    private lateinit var nameInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var confirmPasswordInput: EditText
    private lateinit var termsCheckbox: CheckBox
    private lateinit var registerButton: Button
    private lateinit var loginLink: TextView
    private val database by lazy { AppDatabase.getDatabase(applicationContext) }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        
        setupViews()
    }
    
    private fun setupViews() {
        nameInput = findViewById(R.id.nameInput)
        emailInput = findViewById(R.id.emailInput)
        passwordInput = findViewById(R.id.passwordInput)
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput)
        termsCheckbox = findViewById(R.id.termsCheckbox)
        registerButton = findViewById(R.id.registerButton)
        loginLink = findViewById(R.id.loginLink)
        
        loginLink.setOnClickListener {
            finish()
        }
        
        registerButton.setOnClickListener {
            handleRegister()
        }
    }
    
    private fun handleRegister() {
        val name = nameInput.text.toString().trim()
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString()
        val confirmPassword = confirmPasswordInput.text.toString()
        
        when {
            name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() -> {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                Toast.makeText(this, "Por favor ingresa un email válido", Toast.LENGTH_SHORT).show()
            }
            password != confirmPassword -> {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
            }
            password.length < 6 -> {
                Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
            }
            !termsCheckbox.isChecked -> {
                Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            }
            else -> {
                lifecycleScope.launch(Dispatchers.IO) {
                    try {
                        // Check if email already exists
                        val existingUser = database.userDao().getUserByEmail(email)
                        
                        withContext(Dispatchers.Main) {
                            if (existingUser != null) {
                                Toast.makeText(
                                    this@RegisterActivity,
                                    "Este email ya está registrado",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                // Create new user in background
                                lifecycleScope.launch(Dispatchers.IO) {
                                    val newUser = User(
                                        name = name,
                                        email = email,
                                        password = password
                                    )
                                    
                                    database.userDao().insertUser(newUser)
                                    
                                    withContext(Dispatchers.Main) {
                                        Toast.makeText(
                                            this@RegisterActivity,
                                            "Registro exitoso. Por favor inicia sesión",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        finish()
                                    }
                                }
                            }
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(
                                this@RegisterActivity,
                                "Error al registrar: ${e.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }
    }
}
