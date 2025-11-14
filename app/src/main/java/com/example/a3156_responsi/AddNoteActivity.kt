package com.example.a3156_responsi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity() {

    private lateinit var edtTitle: EditText
    private lateinit var edtContent: EditText
    private lateinit var spinnerPriority: Spinner
    private lateinit var btnSaveNote: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        edtTitle = findViewById(R.id.edtTitle)
        edtContent = findViewById(R.id.edtContent)
        spinnerPriority = findViewById(R.id.spinnerPriority)
        btnSaveNote = findViewById(R.id.btnSaveNote)

        // Setup Spinner untuk prioritas
        val priorities = listOf("Tinggi", "Sedang", "Rendah")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorities)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerPriority.adapter = adapter

        btnSaveNote.setOnClickListener {
            val title = edtTitle.text.toString()
            val content = edtContent.text.toString()
            val priority = spinnerPriority.selectedItem.toString()

            if (title.isNotEmpty() && content.isNotEmpty()) {
                // Menambah catatan baru ke repository
                val newNote = Note(title, content, priority)
                NoteRepository.addNote(newNote)

                // Kembali ke halaman utama
                finish()
            } else {
                Toast.makeText(this, "Isi semua data catatan", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
