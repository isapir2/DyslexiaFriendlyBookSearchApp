package com.example.week7hw.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao interface BookDao {
    @Query("SELECT * FROM homeBooksTable")
    suspend fun getAllHomeBooks(): List<HomeBookEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertToHomeBooks(items: List<HomeBookEntity>)

    @Query("SELECT * FROM detailedBooksTable")
    suspend fun getAllDetailedBooks(): List<DetailedBookEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertToDetailedBooks(items: List<DetailedBookEntity>)
}