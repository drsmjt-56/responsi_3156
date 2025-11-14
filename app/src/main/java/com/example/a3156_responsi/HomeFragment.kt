package com.example.a3156_responsi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var noteAdapter: NoteAdapter
    private lateinit var fabAddNote: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflating the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewNotes)
        fabAddNote = view.findViewById(R.id.fabAddNote)

        // Set up RecyclerView and Adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        noteAdapter = NoteAdapter(NoteRepository.getNotes()) { position ->
            val intent = Intent(requireContext(), DetailNoteActivity::class.java)
            val note = NoteRepository.getNoteAt(position)
            intent.putExtra("NOTE_TITLE", note?.title)
            intent.putExtra("NOTE_CONTENT", note?.content)
            intent.putExtra("NOTE_PRIORITY", note?.priority)
            startActivity(intent)
        }
        recyclerView.adapter = noteAdapter

        // FloatingActionButton click listener to add new note
        fabAddNote.setOnClickListener {
            val intent = Intent(requireContext(), AddNoteActivity::class.java)
            startActivity(intent)
        }

        return view
    }
}
