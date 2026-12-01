package com.example.bookshelf.model

import com.google.gson.annotations.SerializedName

/** Response from the Google Books volumes search endpoint. */
data class VolumeSearchResponseDto(
    @SerializedName("items")
    val items: List<VolumeSearchItemDto>? = null
)

/** Minimal search result used to request full volume details. */
data class VolumeSearchItemDto(
    @SerializedName("id")
    val id: String? = null
)

/** Response from the Google Books endpoint for one volume. */
data class VolumeDetailsDto(
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("volumeInfo")
    val volumeInfo: VolumeInfoDto? = null
)

data class VolumeInfoDto(
    @SerializedName("title")
    val title: String? = null,
    @SerializedName("imageLinks")
    val imageLinks: VolumeImageLinksDto? = null
)

data class VolumeImageLinksDto(
    @SerializedName("thumbnail")
    val thumbnail: String? = null
)
