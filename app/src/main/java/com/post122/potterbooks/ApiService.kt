package com.post122.potterbooks

import com.post122.potterbooks.model.Book
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface PotterApi {
    @GET("en/books")
    suspend fun getBooks(): List<Book>
}

object ApiService {
    private const val BASE_URL = "https://potterapi-fedeperin.vercel.app/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    val retrofit: PotterApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PotterApi::class.java)
    }
}