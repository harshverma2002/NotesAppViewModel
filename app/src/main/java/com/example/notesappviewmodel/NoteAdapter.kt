package com.example.notesappviewmodel

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NoteAdapter(val context: Context,val listener: INoteAdapter) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>(){

    val allNotes = ArrayList<Note>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        Log.d("NoteAdapter","onCreateViewHolder: view holder created ")
        val viewHolder = NoteViewHolder(LayoutInflater.from(context).inflate(R.layout.note_item, parent, false))
        return viewHolder
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val currentNote = allNotes[position]
        holder.titleTextView?.text = currentNote.text
        holder.deleteButton?.setOnClickListener {
            listener.onItemClicked(allNotes[position])
        }
        Log.d("NoteAdapter","onBindViewHolder: position is $position and note is ${currentNote.text}")
    }

    override fun getItemCount(): Int {
        Log.d("NoteAdapter","getItemCount : item count is ${allNotes.size}")
        return allNotes.size
    }

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTextView = itemView.findViewById<TextView>(R.id.text)
        val deleteButton = itemView.findViewById<ImageView>(R.id.deleteButton)
    }

    fun updateList(newsList: List<Note>){
        allNotes.clear()
        allNotes.addAll(newsList)
        notifyDataSetChanged()
        Log.d("NoteAdapter","list updated")
    }
}

interface INoteAdapter{
    fun onItemClicked(note: Note)
}