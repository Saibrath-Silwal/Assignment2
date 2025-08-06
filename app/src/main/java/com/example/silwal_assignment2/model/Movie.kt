package com.example.silwal_assignment2.model

import java.io.Serializable

data class Movie(
    var id: String = "",
    val title: String = "",
    var year: Int = 0,
    val criticRating: Double = 0.0,
    val posterUrl: String = ""
) : Serializable