package com.own.myexpensetracker.model

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "category")
data class Category(
    @PrimaryKey(autoGenerate = true)
    var categoryId: Int = 0,

    @ColumnInfo(name = "CategoryTitle")
    var categoryTitle: String,

    @ColumnInfo(name = "Info")
    var additionalInfo: String)
