package com.example.kmpplay.data.tables

import androidx.room3.Dao
import androidx.room3.Query


@Dao
interface MessageDao {
    @Query("SELECT * FROM messages")
    suspend fun getAll(): List<Message>
}