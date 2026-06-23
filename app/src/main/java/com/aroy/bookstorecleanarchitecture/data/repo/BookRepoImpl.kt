package com.aroy.bookstorecleanarchitecture.data.repo

import com.aroy.bookstorecleanarchitecture.data.network.ApiService
import com.aroy.bookstorecleanarchitecture.domain.model.Book
import com.aroy.bookstorecleanarchitecture.domain.repo.BookRepository
import javax.inject.Inject

/**
 * Created by Amit Roy on Date : 20/02/26
 */
class BookRepoImpl @Inject constructor(private val apiService: ApiService) : BookRepository {
    override suspend fun getBooks(
        query: String,
        author: String?
    ): List<Book>? {
        return apiService.getBooks(query, author).items?.map {
            Book(
                title = it.volumeInfo?.title.orEmpty(),
                description = it.volumeInfo?.description.orEmpty(),
                author = it.volumeInfo?.authors?.getOrNull(0).orEmpty(),
                imageUrl = it.volumeInfo?.imageLinks?.thumbnail
            )
        }
    }
}