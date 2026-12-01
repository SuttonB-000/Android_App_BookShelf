package com.example.bookshelf.model

/** Book fields the UI needs, mapped from the Google Books API response. */
data class Book(
    val id: String,
    val title: String?,
    val thumbnailUrl: String?
)
