package com.example.bookshelf.data.network

import com.example.bookshelf.model.VolumeDetailsDto
import com.example.bookshelf.model.VolumeSearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/** Retrofit endpoints for the Google Books volumes API. */
interface BooksApiService {
    @GET("volumes")
    suspend fun searchVolumes(
        @Query("q") query: String
    ): VolumeSearchResponseDto

    @GET("volumes/{volumeId}")
    suspend fun getVolume(
        @Path("volumeId") volumeId: String
    ): VolumeDetailsDto
}
