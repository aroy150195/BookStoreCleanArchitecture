package com.aroy.bookstorecleanarchitecture.data.network

import com.aroy.bookstorecleanarchitecture.data.model.BookResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Created by Amit Roy on Date : 20/02/26
 */
interface ApiService {

    @GET("/books/v1/volumes")
    suspend fun getBooks(
        @Query("q") query: String,
        @Query("inauthor") author: String? = null,
    ): BookResponse

}