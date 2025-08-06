package com.example.silwal_assignment2.views

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import com.example.silwal_assignment2.model.Movie
import com.example.silwal_assignment2.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AddEditMovieActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    private lateinit var titleEdit: EditText
    private lateinit var yearEdit: EditText
    private lateinit var posterEdit: EditText
    private lateinit var ratingEdit: EditText
    private lateinit var submitButton: Button
    private lateinit var cancelButton: Button

    private var movieToEdit: Movie? = null
    private var isEditMode = false

//    val movie = intent.getSerializableExtra("movie") as? Movie

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_movie)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        titleEdit = findViewById(R.id.editTextTitle)
        yearEdit = findViewById(R.id.editTextYear)
        posterEdit = findViewById(R.id.editTextPoster)
        ratingEdit = findViewById(R.id.editTextRating)
        submitButton = findViewById(R.id.buttonSubmit)
        cancelButton = findViewById(R.id.buttonCancel)

        // Check if editing
        movieToEdit = intent.getSerializableExtra("movie") as? Movie
        isEditMode = movieToEdit != null

        if (isEditMode) {
            titleEdit.setText(movieToEdit?.title)
            yearEdit.setText(movieToEdit?.year.toString())
            posterEdit.setText(movieToEdit?.posterUrl)
            ratingEdit.setText(movieToEdit?.criticRating.toString())
            submitButton.text = "Update Movie"
        } else {
            submitButton.text = "Add Movie"
        }

        submitButton.setOnClickListener { handleSubmit() }
        cancelButton.setOnClickListener {
            finish() // Navigate back
        }
    }

    private fun handleSubmit() {
        val title = titleEdit.text.toString().trim()
        val year = yearEdit.text.toString().toIntOrNull()
        val poster = posterEdit.text.toString().trim()
        val rating = ratingEdit.text.toString().toDoubleOrNull()

        if (title.isEmpty() || year == null || poster.isEmpty() || rating == null) {
            Toast.makeText(this, "Please fill all fields correctly.", Toast.LENGTH_SHORT).show()
            return
        }

        val uid = auth.currentUser?.uid ?: return
        val movieData = hashMapOf(
            "title" to title,
            "year" to year,
            "posterUrl" to poster,
            "criticRating" to rating
        )

        if (isEditMode && movieToEdit != null) {
            // UPDATE
            db.collection("users").document(uid)
                .collection("movies").document(movieToEdit!!.id)
                .set(movieData)
                .addOnSuccessListener {
                    Toast.makeText(this, "Movie updated", Toast.LENGTH_SHORT).show()
                    finish()
                }
        } else {
            // ADD
            db.collection("users").document(uid)
                .collection("movies").add(movieData)
                .addOnSuccessListener {
                    Toast.makeText(this, "Movie added", Toast.LENGTH_SHORT).show()
                    finish()
                }
        }
    }
}