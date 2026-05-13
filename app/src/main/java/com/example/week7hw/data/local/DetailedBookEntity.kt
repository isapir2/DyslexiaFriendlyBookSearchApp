package com.example.week7hw.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "detailedBooksTable")
data class DetailedBookEntity(
    @PrimaryKey val bookId: String,

    val title: String,
    val author: String,
    val coverId: Int?
)