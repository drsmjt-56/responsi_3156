package com.example.a3156_responsi

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailNoteActivity : AppCompatActivity() {

    private lateinit var tvDetailTitle: TextView
    private lateinit var tvDetailContent: TextView
    private lateinit var tvDetailPriority: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_note)

        // Inisialisasi TextView
        tvDetailTitle = findViewById(R.id.tvDetailTitle)
        tvDetailContent = findViewById(R.id.tvDetailContent)
        tvDetailPriority = findViewById(R.id.tvDetailPriority)

        // Mengambil index catatan yang dipilih melalui Intent
        val noteIndex = intent.getIntExtra("NOTE_INDEX", -1)

        if (noteIndex != -1) {
            // Mengambil catatan berdasarkan index
            val note = NoteRepository.getNoteAt(noteIndex)
            if (note != null) {
                // Menampilkan detail catatan jika note ditemukan
                tvDetailTitle.text = note.title
                tvDetailContent.text = note.content
                tvDetailPriority.text = note.priority
            } else {
                // Jika catatan tidak ditemukan, tampilkan pesan error
                tvDetailTitle.text = "Catatan tidak ditemukan"
                tvDetailContent.text = "Catatan tidak tersedia"
                tvDetailPriority.text = "N/A"
            }
        } else {
            // Jika index tidak valid, tampilkan pesan error
            tvDetailTitle.text = "Catatan tidak ditemukan"
            tvDetailContent.text = "Catatan tidak tersedia"
            tvDetailPriority.text = "N/A"
        }
    }
}
