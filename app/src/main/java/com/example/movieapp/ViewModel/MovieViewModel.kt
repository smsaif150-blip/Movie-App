package com.example.movieapp.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.MovieResponse
import com.example.movieapp.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel: ViewModel() {

    val repository = MovieRepository()

    val  movieLiveData = MutableLiveData<MovieResponse?>()

    fun getPopularMovies()
    {
        viewModelScope.launch {
            val result = repository.getMovies()
            movieLiveData.value = result
        }

    }
}