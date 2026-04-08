package com.example.session1notesapp.ui

import android.os.Bundle
import android.os.PersistableBundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.mynote.R
import com.example.mynote.databinding.ActivityNoteEditorBinding
import com.example.session1notesapp.data.Note
import com.example.session1notesapp.data.NoteDatabase
import com.example.session1notesapp.repo.NoteRepository
import com.example.session1notesapp.viewModel.NoteViewModel
import com.example.session1notesapp.viewModel.NoteViewModelFactory

class NoteEditor: AppCompatActivity() {

    private lateinit var binding: ActivityNoteEditorBinding

    private lateinit var viewModel: NoteViewModel

    private var currentNote: Note? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityNoteEditorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUpToolbar()
        setupViewModel()

        currentNote = intent.getParcelableExtra("NOTE")

        if(currentNote!=null){
            binding.etTitle.setText(currentNote!!.title)
            binding.etContent.setText((currentNote!!.content))
        }

    }
    fun setUpToolbar(){
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
    }

    fun setupViewModel(){
        val dao = NoteDatabase.getDatabase(this).noteDao()
        val repo = NoteRepository(dao)
        val factory = NoteViewModelFactory(repo)

        viewModel = ViewModelProvider(this,factory)[NoteViewModel::class.java]
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            android.R.id.home->{
                onBackPressed()
                true
            }
            R.id.action_save->{
                saveNote()
                true
            }
            R.id.action_delete->{
                deleteNote()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun saveNote(){
        val title= binding.etTitle.text.toString()
        val content= binding.etContent.text.toString()
        if(title.isEmpty()){
            binding.etTitle.error="Title is Empty"
            return
        }
        if(content.isEmpty()){
            binding.etContent.error="Content is Empty"
            return
        }
        if(currentNote==null){
            val note = Note(title=title, content = content)
            viewModel.insert(note)
        }
        else {
            val note = Note(title=title, content = content)
            viewModel.update(note)
        }
        finish()
    }

    private fun deleteNote(){
        if(currentNote!=null){
            viewModel.delete(currentNote!!)
        }
        finish()
    }
}