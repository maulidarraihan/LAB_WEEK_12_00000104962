package com.example.test_lab_week_12

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.test_lab_week_12.data.MovieRepository
import com.example.test_lab_week_12.model.Movie
import com.example.test_lab_week_12.viewmodel.MovieViewModel
import com.google.android.material.snackbar.Snackbar
// Tambahan import untuk Flow dari Part 2
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import kotlinx.coroutines.launch
import java.util.Calendar // Tetap dibutuhkan jika ada logic filter

class MainActivity : AppCompatActivity() {
    private val movieAdapter by lazy {
        MovieAdapter(object : MovieAdapter.MovieClickListener {
            override fun onMovieClick(movie: Movie) {
                openMovieDetails(movie)
            }
        })
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.movie_list)
        recyclerView.adapter = movieAdapter

        val movieRepository = (application as MovieApplication).movieRepository

        // Inisiasi MovieViewModel (Ini sama di Part 1 dan Part 2)
        val movieViewModel = ViewModelProvider(
            this, object: ViewModelProvider.Factory {
                override fun <T: ViewModel> create (modelClass: Class<T>): T{
                    return MovieViewModel (movieRepository) as T
                }
            }
        )[MovieViewModel::class.java]

        // ⬅️ START: Menggantikan LiveData Observer (KODE DARI PART 2)
        lifecycleScope.launch { // [cite: 220]
            repeatOnLifecycle (Lifecycle.State.STARTED) { // [cite: 222]

                launch { // [cite: 223]
                    // collect the list of movies from the StateFlow [cite: 224]
                    movieViewModel.popularMovies.collect { movies ->
                        // add the List of movies to the adapter [cite: 225]
                        movieAdapter.addMovies (movies)
                    }
                }

                launch { // [cite: 229]
                    // collect the error message from the StateFlow [cite: 230]
                    movieViewModel.error.collect { error ->
                        // if an error occurs, show a Snackbar with the error message [cite: 231]
                        if (error.isNotEmpty()) Snackbar // [cite: 232]
                            .make(
                                recyclerView, error, Snackbar.LENGTH_LONG // [cite: 234]
                            ).show() // [cite: 235]
                    }
                }
            }
        }
    } // ⬅️ FIX: HARUS ADA PENUTUP onCreate() DI SINI

    private fun openMovieDetails(movie: Movie) {
        val intent = Intent(this, DetailsActivity::class.java).apply {
            putExtra(DetailsActivity.EXTRA_TITLE, movie.title)
            putExtra(DetailsActivity.EXTRA_RELEASE, movie.releaseDate)
            putExtra(DetailsActivity.EXTRA_OVERVIEW, movie.overview)
            putExtra(DetailsActivity.EXTRA_POSTER, movie.posterPath)
        }
        startActivity(intent)
    }
}