package com.example.session1notesapp.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mynote.databinding.ActivityMainBinding
import com.example.session1notesapp.data.NoteDatabase
import com.example.session1notesapp.repo.NoteRepository
import com.example.session1notesapp.ui.adapter.NoteAdapter
import com.example.session1notesapp.viewModel.NoteViewModel
import com.example.session1notesapp.viewModel.NoteViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: NoteViewModel

    private var adapter = NoteAdapter{note->
        val intent = Intent(this, NoteEditor::class.java)

        intent.putExtra("NOTE",note)

        startActivity(intent)


    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUpViewModel()
        setUpRecyclerView()
        observeNotes()
        setUpSearch()

        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(this, NoteEditor::class.java))
        }
    }

    private fun setUpViewModel(){
        val dao = NoteDatabase.getDatabase(this).noteDao()
        val repo = NoteRepository(dao)
        val factory = NoteViewModelFactory(repo)

        viewModel = ViewModelProvider(this,factory)[NoteViewModel::class.java]

    }

    private fun setUpRecyclerView(){
        binding.rvNotes.layoutManager= LinearLayoutManager(this)
        binding.rvNotes.adapter=adapter
    }

    private fun observeNotes(){
        viewModel.allNotes.observe(this){notes->
            adapter.setNotes(notes)
        }
    }

    private fun setUpSearch(){
        binding.etSearch.addTextChangedListener{text->
            viewModel.searchNotes(text.toString()).observe(this){
                adapter.setNotes(it)
            }

        }
    }
}