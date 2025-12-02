package com.example.test_lab_week_12.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_lab_week_12.data.MovieRepository
import com.example.test_lab_week_12.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map // ⬅️ Perlu import map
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

                    // 2. Terapkan Filter & Sorting (ASSIGNMENT KELAR DI SINI)
                    movies
                        .filter { movie ->
                            movie.releaseDate?.startsWith(currentYear) == true
                        }
                        .sortedByDescending { it.popularity }
                }
                .catch {
                    // catch is a terminal operator that catches exceptions from the Flow
                    _error.value = "An exception occurred: ${it.message}"
                }
                .collect {
                    // collect is a terminal operator that collects the values from the Flow
                    _popularMovies.value = it
                }
        }
    }
}