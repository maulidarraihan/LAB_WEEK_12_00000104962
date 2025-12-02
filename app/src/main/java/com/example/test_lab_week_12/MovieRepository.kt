package com.example.test_lab_week_12.data

import com.example.test_lab_week_12.model.Movie
import com.example.test_lab_week_12.data.MovieService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MovieRepository (private val movieService: MovieService) {
    // ⚠️ API KEY LO
    private val apiKey = "4e647f65285b8f2d523b690a2939ac08"

    // fetch movies from the API
    // this function returns a Flow of Movie objects
    fun fetchMovies(): Flow<List<Movie>> {
        return flow {
            // emit the list of popular movies from the API
            emit(movieService.getPopularMovies (apiKey).results)
        }.flowOn(Dispatchers.IO) // use Dispatchers.IO to run this coroutine on a shared pool of threads
    }
}