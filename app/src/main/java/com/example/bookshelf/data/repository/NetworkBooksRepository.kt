package com.example.bookshelf.data.repository

import com.example.bookshelf.data.network.BooksApiService
import com.example.bookshelf.model.Book

/** Loads search results and their volume details from Google Books. */
class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun searchBooks(query: String): List<Book> {
        val volumeIds = booksApiService.searchVolumes(query)
            .items
            .orEmpty()
            .mapNotNull { it.id }

        return buildList {
            for (volumeId in volumeIds) {
                val details = booksApiService.getVolume(volumeId)
                val volumeInfo = details.volumeInfo
                val thumbnailUrl = volumeInfo?.imageLinks?.thumbnail
                    ?.replace("http://", "https://")

                add(
                    Book(
                        id = details.id ?: volumeId,
                        title = volumeInfo?.title,
                        thumbnailUrl = thumbnailUrl
                    )
                )
            }
        }
    }
}
