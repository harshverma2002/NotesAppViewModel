package com.example.notesappviewmodel

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity(), INoteAdapter {

    lateinit var viewModel: NoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.d("MainActivity", "onCreate: main activity created")
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = NoteAdapter(this, this)
        recyclerView.adapter = adapter

        viewModel = ViewModelProvider(
            this,
            ViewModelProvider.AndroidViewModelFactory.getInstance(application)
            ).get(NoteViewModel::class.java)

        viewModel.allNotes.observe(this, Observer{
            adapter.updateList(it)
            Log.d("MainActivity", "viewModel.allNotes.observe : notes list updated")
        })

        val submitBtn = findViewById<Button>(R.id.button)
        submitBtn.setOnClickListener {
            Log.d("MainActivity", "submitBtn.setOnClickListener : submit button clicked")
            val noteText = findViewById<EditText>(R.id.entertext).text.toString()
            if(noteText.isNotEmpty()){
                Log.d("MainActivity", "submitBtn.setOnClickListener : note added to list")
                viewModel.insertNote(Note(noteText))
            }
        }

    }

    override fun onItemClicked(note: Note) {
        Log.d("MainActivity", "onItemClicked : note deleted")
        viewModel.deleteNote(note)
    }
}
