package com.example.movieapp.ui

import android.os.Bundle
import android.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapp.ViewModel.MovieViewModel
import com.example.movieapp.adapter.MovieListAdapter
import com.example.movieapp.data.MovieResponse
import com.example.movieapp.data.Result
import com.example.movieapp.databinding.ActivityMainBinding
import java.util.Locale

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
                mAdapter = MovieListAdapter(data.results)
                binding.recyclerview.layoutManager = LinearLayoutManager(this)
                binding.recyclerview.adapter = mAdapter
            }

            binding.searchview.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener{
                override fun onQueryTextSubmit(p0: String?): Boolean {
                    return false
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    filterData(newText,data)
                    return true
                }
            })

        }
    }

    private fun filterData(query: String?,data: MovieResponse?) {
        val filterList = ArrayList<Result>()
        if (query!=null)
        {
            for (i in data!!.results)
            {
                if (i.title.lowercase(Locale.ROOT).startsWith(query) || i.title.uppercase(Locale.ROOT).startsWith(query))
                {
                    filterList.add(i)
                }
            }

            if (filterList.isEmpty)
            {
                Toast.makeText(applicationContext,"Data not found", Toast.LENGTH_SHORT).show()
            }else
            {
                mAdapter.setFilteredList(filterList)
            }
        }
    }
}