package com.example.week7hw.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "homeBooksTable")
data class HomeBookEntity(
    @PrimaryKey val bookId: String,
    val title: String,
    val author: String,
    val coverId: Int? // <-- We added this!
)