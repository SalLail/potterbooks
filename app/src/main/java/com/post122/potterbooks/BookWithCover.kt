package com.post122.potterbooks

import com.post122.potterbooks.model.Book

data class BookWithCover(
    val book: Book,
    val coverUrl: String?
)
