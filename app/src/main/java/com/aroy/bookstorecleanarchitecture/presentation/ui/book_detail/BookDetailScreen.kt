package com.aroy.bookstorecleanarchitecture.presentation.ui.book_detail

import android.util.Log
import androidx.compose.runtime.Composable
import com.aroy.bookstorecleanarchitecture.presentation.viewmodel.book_detail.BookDetailState

/** 
 * Created by Amit Roy on Date : 22/02/26
 */
@Composable
fun BookDetailScreen(bookDetailState: BookDetailState) {
    val title = bookDetailState.title
    val description = bookDetailState.description
    val author = bookDetailState.author
    val imageUrl = bookDetailState.imageUrl
    Log.d("TAG", "BookDetailScreen: $title $description $author $imageUrl")
}