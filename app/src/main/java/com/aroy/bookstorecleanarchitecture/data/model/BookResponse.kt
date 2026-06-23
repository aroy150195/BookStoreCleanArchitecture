package com.aroy.bookstorecleanarchitecture.data.model

import kotlinx.serialization.SerialName

/**
 * Created by Amit Roy on Date : 26/11/25
 */
data class BookResponse(
    @SerialName("items") val items: List<BookItems>?
)
