package com.mindjoy.app.activities

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mindjoy.app.R
import com.mindjoy.app.adapters.UserAdapter
import com.mindjoy.app.database.AppDatabase
import kotlinx.coroutines.launch

class AdminActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var userAdapter: UserAdapter
    private lateinit var backButton: Button
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        database = AppDatabase.getDatabase(this)
        
        setupViews()
        loadUsers()
    }

    private fun setupViews() {
        recyclerView = findViewById(R.id.usersRecyclerView)
        backButton = findViewById(R.id.backButton)
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        userAdapter = UserAdapter()
        recyclerView.adapter = userAdapter
        
        backButton.setOnClickListener {
            finish()
        }
    }

    private fun loadUsers() {
        lifecycleScope.launch {
            try {
                val users = database.userDao().getAllUsers()
                userAdapter.submitList(users)
                
                if (users.isEmpty()) {
                    Toast.makeText(
                        this@AdminActivity,
                        "No hay usuarios registrados",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@AdminActivity,
                    "Error al cargar usuarios: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
