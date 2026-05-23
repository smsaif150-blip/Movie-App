package com.example.movieapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapp.ViewModel.MovieViewModel
import com.example.movieapp.adapter.MovieListAdapter
import com.example.movieapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var movieViewmodel: MovieViewModel
    private lateinit var mAdapter: MovieListAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        movieViewmodel = ViewModelProvider(this).get(MovieViewModel::class.java)

        movieViewmodel.getPopularMovies()

        movieViewmodel.movieLiveData.observe(this){data ->

            if (data !=null)
            {
                mAdapter = MovieListAdapter(data)
                binding.recyclerview.layoutManager = LinearLayoutManager(this)
                binding.recyclerview.adapter = mAdapter
            }

        }


    }
}