package com.post122.potterbooks.google

data class GoogleBooksResponse(val items: List<GBItem>?)

data class GBItem(val volumeInfo: VolumeInfo?)

data class VolumeInfo(
    val title: String?,
    val authors: List<String>?,
    val imageLinks: ImageLinks?
)

data class ImageLinks(
    val smallThumbnail: String?,
    val thumbnail: String?
)
