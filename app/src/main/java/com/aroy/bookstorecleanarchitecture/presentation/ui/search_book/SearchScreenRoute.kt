package com.aroy.bookstorecleanarchitecture.presentation.ui.search_book

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.aroy.bookstorecleanarchitecture.presentation.viewmodel.search_book.SearchBookViewModel

/** 
 * Created by Amit Roy on Date : 21/02/26
 */
@Composable
fun SearchScreenRoute(
    viewModel: SearchBookViewModel = hiltViewModel(),
    navController: NavHostController
) {
    val searchQuery = viewModel.searchQuery.collectAsState().value
    val bookState = viewModel.bookState.collectAsState().value

    SearchBookScreen(
        bookState = bookState,
        searchQuery = searchQuery,
        onQueryChange = viewModel::setQuery,
        navController = navController
    )
}