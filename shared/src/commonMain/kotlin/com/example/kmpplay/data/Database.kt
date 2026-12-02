package com.example.kmpplay.data

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor
import com.example.kmpplay.data.tables.Message
import com.example.kmpplay.data.tables.MessageDao
import com.example.kmpplay.data.tables.Role
import com.example.kmpplay.data.tables.Session

@Database(entities = [Message::class, Role::class, Session::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao
}

@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}