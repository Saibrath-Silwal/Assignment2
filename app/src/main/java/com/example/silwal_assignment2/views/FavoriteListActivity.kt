package com.example.silwal_assignment2.views

import com.example.silwal_assignment2.views.AddEditMovieActivity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.silwal_assignment2.Adapter.MovieAdapter
import com.example.silwal_assignment2.R
import com.example.silwal_assignment2.model.Movie
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class FavoriteListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MovieAdapter
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val movieList = mutableListOf<Movie>()



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorite_list)

        val uid = auth.currentUser?.uid ?: return

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerViewMovies)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Initialize adapter
        adapter = MovieAdapter(
            movieList,
            onEdit = { movie ->
                val intent = Intent(this, AddEditMovieActivity::class.java)
                intent.putExtra("movie", movie)
                startActivity(intent)
            },
            onDelete = { movie ->
                db.collection("users").document(uid)
                    .collection("movies").document(movie.id)
                    .delete()
            }
        )

        recyclerView.adapter = adapter

        // Add movie button
        findViewById<Button>(R.id.buttonAddMovie).setOnClickListener {
            startActivity(Intent(this, AddEditMovieActivity::class.java))
        }

        // Load movie list from Firestore
        loadMovies(uid)
    }

    private fun loadMovies(uid: String) {
        db.collection("users").document(uid)
            .collection("movies")
            .limit(20)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val movies = snapshot.documents.mapNotNull {
                        val movie = it.toObject(Movie::class.java)
                        movie?.apply { id = it.id }
                    }
                    adapter.updateList(movies)
                }
            }
    }
}