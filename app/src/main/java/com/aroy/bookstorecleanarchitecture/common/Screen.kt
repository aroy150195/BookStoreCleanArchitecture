package com.aroy.bookstorecleanarchitecture.common

import kotlinx.serialization.Serializable

/**
 * Created by Amit Roy on Date : 20/02/26
 */
@Serializable
sealed class Screen(val route: String) {
    @Serializable
    data object SearchBookScreen : Screen("search_book_screen")
    @Serializable
    data object BookDetailScreen : Screen("book_detail_screen")
}