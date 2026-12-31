package com.own.myexpensetracker.modules

import android.content.Context
import androidx.room3.Room
import com.own.myexpensetracker.dao.CategoryDao
import com.own.myexpensetracker.dao.ExpenseDao
import com.own.myexpensetracker.repository.ExpenseDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object ExpenseDatabaseModule {
    @Provides
    @Singleton
    fun provideExpenseDatabase(
        @ApplicationContext context: Context,
    ): ExpenseDatabase =
        Room
            .databaseBuilder(
                context,
                ExpenseDatabase::class.java,
                "expense_database",
            ).build()

    @Provides
    fun provideExpenseRepository(database: ExpenseDatabase): ExpenseDao = database.expenseDao()

    @Provides
    fun provideCategoryRepository(database: ExpenseDatabase): CategoryDao = database.categoryDao()
}