package com.example.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Double,
    val currency: String, // "VES" or "USD"
    val description: String,
    val timestamp: Long,
    val category: String,
    val exchangeRate: Double // BCV or Binance rate at the moment
)
