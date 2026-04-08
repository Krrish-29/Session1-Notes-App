package com.example.session1notesapp.repo

import androidx.lifecycle.LiveData
import com.example.session1notesapp.data.Note
import com.example.session1notesapp.data.NoteDao

class NoteRepository(private val noteDao: NoteDao) {

    val allNotes: LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insert(note:Note){
        noteDao.insert(note)
    }

    suspend fun update(note:Note){
        noteDao.update(note)
    }

    suspend fun delete(note:Note){
        noteDao.delete(note)
    }

    fun searchNotes(query:String):LiveData<List<Note>>{
        return noteDao.searchNotes("%$query%")
    }

}