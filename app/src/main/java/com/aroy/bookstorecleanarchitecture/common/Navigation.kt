package com.aroy.bookstorecleanarchitecture.common

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aroy.bookstorecleanarchitecture.domain.model.Book
import com.aroy.bookstorecleanarchitecture.presentation.ui.book_detail.BookDetailScreenRoute
import com.aroy.bookstorecleanarchitecture.presentation.ui.search_book.SearchScreenRoute

/**
 * Created by Amit Roy on Date : 20/02/26
 */
@Composable
fun Navigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.SearchBookScreen.route
    ) {
        composable(
            route = Screen.SearchBookScreen.route,
            enterTransition = {
                fadeIn(animationSpec = tween(700))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(700))
            }
        ) {
            SearchScreenRoute(navController = navController)
        }
        composable(
            route = Screen.BookDetailScreen.route,
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { 1000 },
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { -1000 },
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -1000 },
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { 1000 },
                    animationSpec = tween(700)
                )
            }
        ) {
            val book = navController.currentBackStackEntry?.savedStateHandle?.get<Book>("book")
            BookDetailScreenRoute(book = book)
        }
    }
}