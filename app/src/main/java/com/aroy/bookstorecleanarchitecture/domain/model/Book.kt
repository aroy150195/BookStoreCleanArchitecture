package com.aroy.bookstorecleanarchitecture.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

/**
 * Created by Amit Roy on Date : 20/02/26
 */
@Serializable
@Parcelize
data class Book(
    val title: String? = null,
    val description: String? = null,
    val author: String? = null,
    val imageUrl: String? = null
) : Parcelable
