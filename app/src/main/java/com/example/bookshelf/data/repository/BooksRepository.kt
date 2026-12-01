package com.example.bookshelf.data.repository

import com.example.bookshelf.model.Book

/** Supplies books to the UI without exposing the network implementation. */
interface BooksRepository {
    suspend fun searchBooks(query: String): List<Book>
}
