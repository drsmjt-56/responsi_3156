package com.example.a3156_responsi

object NoteRepository {
    private val notes = mutableListOf<Note>()

    // Menambahkan catatan baru
    fun addNote(note: Note) {
        notes.add(note)
    }

    // Mendapatkan semua catatan
    fun getNotes(): List<Note> {
        return notes
    }

    // Mengambil catatan berdasarkan index
    fun getNoteAt(index: Int): Note? {
        return if (index >= 0 && index < notes.size) {
            notes[index]  // Mengembalikan catatan sesuai dengan index
        } else {
            null  // Mengembalikan null jika index tidak valid
        }
    }
}




