package com.example.silwal_assignment2.Adapter

import com.example.silwal_assignment2.model.Movie
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import com.example.silwal_assignment2.R

class MovieAdapter(
    private var movieList: List<Movie>,
    private val onEdit: (Movie) -> Unit,
    private val onDelete: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    inner class MovieViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val poster: ImageView = view.findViewById(R.id.imagePoster)
        val title: TextView = view.findViewById(R.id.textTitle)
        val year: TextView = view.findViewById(R.id.textYear)
        val rating: TextView = view.findViewById(R.id.textRating)
        val delete: ImageButton = view.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.movie_item, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movieList[position]

        holder.title.text = movie.title
        holder.year.text = "Year: ${movie.year}"
        holder.rating.text = "Critic Rating: ${movie.criticRating}"

        // Instead of loading from URL, use a default local drawable (e.g., movie_placeholder.png)
        holder.poster.setImageResource(R.drawable.btc)

        holder.itemView.setOnClickListener { onEdit(movie) }
        holder.delete.setOnClickListener { onDelete(movie) }
    }

    override fun getItemCount(): Int = movieList.size

    fun updateList(newList: List<Movie>) {
        movieList = newList
        notifyDataSetChanged()
    }
}