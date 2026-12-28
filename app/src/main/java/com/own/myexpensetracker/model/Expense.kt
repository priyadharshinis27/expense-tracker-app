package com.own.myexpensetracker.model

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    @ColumnInfo(name = "Amount")
    var amount: Int = 0,

    @ColumnInfo(name = "Category")
    var category: String,

    @ColumnInfo(name = "Date")
    var date : String,

    @ColumnInfo(name = "PaymentMode")
    var paymentMode: String)
