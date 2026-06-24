package com.example.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val amount: Double,
    val currency: String, // "VES" or "USD"
    val dueDate: Long,
    val category: String,
    val isPaid: Boolean = false,
    val notes: String = ""
)
