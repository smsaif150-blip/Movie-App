package com.example.movieapp.repository

import com.example.movieapp.data.MovieResponse
import com.example.movieapp.utils.retrofitInstance
import java.io.IOException

class MovieRepository {

    val key = "b894f5251037dd0d2b83e7d58242bee3"
    suspend fun getMovies(): MovieResponse? {
        return try {
            val response = retrofitInstance.api.getPopularMovies(key)
            if (response.isSuccessful)
            {
                response.body()
            }
            else
            {
                throw Exception("Failed")
            }
        }
        catch (e: IOException) {
            throw Exception("No Internet Connection")
        }
    }
}