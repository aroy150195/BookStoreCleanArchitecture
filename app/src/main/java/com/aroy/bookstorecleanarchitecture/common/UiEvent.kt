package com.aroy.bookstorecleanarchitecture.common

/**
 * Created by Amit Roy on Date : 20/02/26
 */
sealed class UiEvent<T>(val data: T? = null, val message: String? = null) {
    class Loading<T> : UiEvent<T>()
    class Success<T>(data: T) : UiEvent<T>(data = data)
    class Error<T>(message: String) : UiEvent<T>(message = message)
}