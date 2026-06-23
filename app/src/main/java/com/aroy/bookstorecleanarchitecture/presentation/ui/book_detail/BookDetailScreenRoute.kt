package com.aroy.bookstorecleanarchitecture.presentation.ui.book_detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.aroy.bookstorecleanarchitecture.domain.model.Book
import com.aroy.bookstorecleanarchitecture.presentation.viewmodel.book_detail.BookDetailViewModel

/** 
 * Created by Amit Roy on Date : 22/02/26
 */
@Composable
fun BookDetailScreenRoute(
    bookDetailViewModel: BookDetailViewModel = hiltViewModel(),
    book: Book?
) {
    bookDetailViewModel.setBookDetailState(book)
    val bookDetailState = bookDetailViewModel.bookDetailState.collectAsState()
    BookDetailScreen(bookDetailState.value)
}