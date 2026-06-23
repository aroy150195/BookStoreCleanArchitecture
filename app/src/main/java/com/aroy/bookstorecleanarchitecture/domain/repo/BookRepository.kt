package com.aroy.bookstorecleanarchitecture.domain.repo

import com.aroy.bookstorecleanarchitecture.domain.model.Book

/**
 * Created by Amit Roy on Date : 20/02/26
 */
interface BookRepository {
    suspend fun getBooks(query: String, author: String? = null): List<Book>?
}