package com.post122.potterbooks

import com.post122.potterbooks.google.GoogleBooksResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URLEncoder

class BooksRepository(
    private val potterApi: PotterApiService = RetrofitClient.potterApi,
    private val googleApi: com.post122.potterbooks.google.GoogleBooksService = RetrofitClient.googleApi
) {
    suspend fun fetchMergedBooks(): List<BookWithCover> = withContext(Dispatchers.IO) {
        val potterBooks = try {
            potterApi.getBooks()
        } catch (e: Exception) {
            emptyList()
        }

        potterBooks.map { book ->
            val cover = try {
                val titleQuery = book.title ?: ""
                val q = "intitle:${URLEncoder.encode(titleQuery, "UTF-8")}"

                val resp: GoogleBooksResponse = googleApi.searchVolumes(q)
                val thumb = resp.items
                    ?.asSequence()
                    ?.mapNotNull { it.volumeInfo?.imageLinks?.thumbnail }
                    ?.firstOrNull()
                    ?.replace("http://", "https://")

                thumb
            } catch (e: Exception) {
                null
            }

            BookWithCover(book, cover)
        }
    }
}
