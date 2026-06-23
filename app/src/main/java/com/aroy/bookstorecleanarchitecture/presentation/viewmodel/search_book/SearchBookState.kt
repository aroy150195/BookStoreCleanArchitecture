package com.aroy.bookstorecleanarchitecture.presentation.viewmodel.search_book

import com.aroy.bookstorecleanarchitecture.domain.model.Book

/**
 * Created by Amit Roy on Date : 20/02/26
 */
data class SearchBookState(
    val isLoading: Boolean = false,
    val books: List<Book> = emptyList(),
    val error: String = ""
)
