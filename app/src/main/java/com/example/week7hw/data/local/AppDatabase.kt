package com.example.week7hw.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [HomeBookEntity::class, DetailedBookEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
}