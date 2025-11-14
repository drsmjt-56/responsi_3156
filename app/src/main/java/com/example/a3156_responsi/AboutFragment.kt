package com.example.a3156_responsi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class AboutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_about, container, false)

        // Get the TextView and set the text using a string resource
        val textViewAbout: TextView = view.findViewById(R.id.textViewAbout)
        textViewAbout.text = "note" // Use the string from strings.xml

        return view
    }
}
