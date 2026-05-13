package com.example.week7hw.data.model

import com.google.gson.annotations.SerializedName

data class BookResponse(
    @SerializedName("docs") val docs: List<Book>?
)

data class Book(
    @SerializedName("key") val id: String,
    val title: String,
    @SerializedName("author_name") val author: List<String>?,
    @SerializedName("cover_i") val coverId: Int? // <-- We added this!
)