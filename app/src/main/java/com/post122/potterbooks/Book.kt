package com.post122.potterbooks.model

data class Book(
    val number: Int?,
    val title: String?,
    val originalTitle: String?,
    val releaseDate: String?,
    val description: String? = ""
)
