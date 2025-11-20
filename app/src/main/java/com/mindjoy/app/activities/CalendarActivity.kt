package com.mindjoy.app.activities

import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.CalendarView
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mindjoy.app.R
import com.mindjoy.app.adapters.NoteAdapter
import com.mindjoy.app.models.CalendarNote
import java.text.SimpleDateFormat
import java.util.*

class CalendarActivity : AppCompatActivity() {
    
    private lateinit var calendarView: CalendarView
    private lateinit var notesRecyclerView: RecyclerView
    private lateinit var addNoteButton: Button
    private lateinit var selectedDateText: TextView
    private lateinit var noteAdapter: NoteAdapter
    
    private var selectedDate: String = ""
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)
        
        setupViews()
        loadNotesForDate(dateFormat.format(Date()))
    }
    
    private fun setupViews() {
        calendarView = findViewById(R.id.calendarView)
        notesRecyclerView = findViewById(R.id.notesRecyclerView)
        addNoteButton = findViewById(R.id.addNoteButton)
        selectedDateText = findViewById(R.id.selectedDateText)
        
        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }
        
        // Set initial selected date
        selectedDate = dateFormat.format(Date())
        selectedDateText.text = "Notas para: $selectedDate"
        
        // Setup RecyclerView
        noteAdapter = NoteAdapter(
            notes = mutableListOf(),
            onDeleteClick = { note -> deleteNote(note) }
        )
        notesRecyclerView.layoutManager = LinearLayoutManager(this)
        notesRecyclerView.adapter = noteAdapter
        
        // Calendar date change listener
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            selectedDate = dateFormat.format(calendar.time)
            selectedDateText.text = "Notas para: $selectedDate"
            loadNotesForDate(selectedDate)
        }
        
        // Add note button
        addNoteButton.setOnClickListener {
            showAddNoteDialog()
        }
    }
    
    private fun showAddNoteDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_note, null)
        val noteInput = dialogView.findViewById<EditText>(R.id.noteInput)
        
        AlertDialog.Builder(this)
            .setTitle("Agregar Nota")
            .setView(dialogView)
            .setPositiveButton("Guardar") { _, _ ->
                val noteText = noteInput.text.toString()
                if (noteText.isNotEmpty()) {
                    saveNote(noteText)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
    
    private fun saveNote(noteText: String) {
        val sharedPrefs = getSharedPreferences("calendar_notes", Context.MODE_PRIVATE)
        val existingNotes = sharedPrefs.getStringSet(selectedDate, mutableSetOf()) ?: mutableSetOf()
        val newNotes = existingNotes.toMutableSet()
        
        // Create note with timestamp
        val timestamp = System.currentTimeMillis()
        val noteWithId = "$timestamp|$noteText"
        newNotes.add(noteWithId)
        
        sharedPrefs.edit().putStringSet(selectedDate, newNotes).apply()
        loadNotesForDate(selectedDate)
    }
    
    private fun deleteNote(note: CalendarNote) {
        val sharedPrefs = getSharedPreferences("calendar_notes", Context.MODE_PRIVATE)
        val existingNotes = sharedPrefs.getStringSet(selectedDate, mutableSetOf()) ?: mutableSetOf()
        val newNotes = existingNotes.toMutableSet()
        
        val noteWithId = "${note.id}|${note.text}"
        newNotes.remove(noteWithId)
        
        sharedPrefs.edit().putStringSet(selectedDate, newNotes).apply()
        loadNotesForDate(selectedDate)
    }
    
    private fun loadNotesForDate(date: String) {
        val sharedPrefs = getSharedPreferences("calendar_notes", Context.MODE_PRIVATE)
        val notesSet = sharedPrefs.getStringSet(date, mutableSetOf()) ?: mutableSetOf()
        
        val notes = notesSet.map { noteString ->
            val parts = noteString.split("|", limit = 2)
            CalendarNote(
                id = parts[0].toLong(),
                text = parts.getOrNull(1) ?: "",
                date = date
            )
        }.sortedByDescending { it.id }
        
        noteAdapter.updateNotes(notes)
    }
}
