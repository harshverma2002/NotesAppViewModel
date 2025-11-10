package com.example.notesappviewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    val repository : NoteRepository

    val allNotes: LiveData<List<Note>>

    init{
        val database = NoteDatabase.getDatabase(application)
        val dao = database.getNoteDao()
        repository = NoteRepository(dao)
        allNotes = repository.allNotes
    }

    fun deleteNote(note: Note)=viewModelScope.launch(Dispatchers.IO){
        repository.deleteNote(note)
    }

    fun insertNote(note: Note)=viewModelScope.launch(Dispatchers.IO){
        repository.insertNote(note)
    }
}