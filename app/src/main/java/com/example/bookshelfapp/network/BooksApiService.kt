package com.example.bookshelfapp.network

import com.example.bookshelfapp.model.BooksResponse
import com.example.bookshelfapp.model.BookDetail
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BooksApiService {
    @GET("volumes")
    suspend fun searchBooks(@Query("q") query: String): BooksResponse

    @GET("volumes/{id}")
    suspend fun getBookById(@Path("id") bookId: String): BookDetail
}
