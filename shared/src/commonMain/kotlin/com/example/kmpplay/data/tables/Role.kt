package com.example.kmpplay.data.tables

import androidx.room3.Entity
import androidx.room3.PrimaryKey


@Entity(tableName = "roles")
data class Role(
    @PrimaryKey val id: Int = 0,
)