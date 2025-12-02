package com.example.test_lab_week_12.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_lab_week_12.data.MovieRepository
import com.example.test_lab_week_12.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.util.Calendar

class MovieViewModel (private val movieRepository: MovieRepository)
    : ViewModel() {

    // define the StateFlow in replace of the LiveData
    private val _popularMovies = MutableStateFlow(
        emptyList<Movie>()
    )
    val popularMovies: StateFlow<List<Movie>> = _popularMovies

    private val _error = MutableStateFlow("")
    val error: StateFlow<String> = _error

    init {
        fetchPopularMovies()
    }

    private fun fetchPopularMovies() {
        // Launch a coroutine in viewModelScope
        viewModelScope.launch {
            movieRepository.fetchMovies()
                .map { movies ->
                    // 1. Ambil Tahun Saat Ini (Filter)
                    val currentYear = Calendar.getInstance().get(Calendar.YEAR).toString()

                    // 2. Terapkan Filter & Sorting (ASSIGNMENT FIX)
                    movies
                        .filter { movie ->
                            // Filter: Hanya film yang rilis di tahun saat ini
                            movie.releaseDate?.startsWith(currentYear) == true
                        }
                        // Sort: Diurutkan secara menurun berdasarkan popularity
                        .sortedByDescending { it.popularity }
                }
                .catch {
                    _error.value = "An exception occurred: ${it.message}"
                }
                .collect {
                    _popularMovies.value = it
                }
        }
    }
}