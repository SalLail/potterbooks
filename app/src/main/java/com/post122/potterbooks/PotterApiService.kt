package com.post122.potterbooks

import com.post122.potterbooks.model.Book
import retrofit2.http.GET

interface PotterApiService {
    @GET("en/books")
    suspend fun getBooks(): List<Book>
}
