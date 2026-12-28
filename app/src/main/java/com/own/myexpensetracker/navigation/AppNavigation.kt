package com.own.myexpensetracker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.own.myexpensetracker.views.AddExpense
import com.own.myexpensetracker.views.AddNewCatergory
import com.own.myexpensetracker.views.ExpenseList
import com.own.myexpensetracker.views.MyDashBoard

@Composable
fun AppNavHost()
{
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "dashboard")
    {
        composable("dashboard"){
            MyDashBoard(navController)
        }
        composable("add_expense"){
            AddExpense(navController)
        }
        composable("expense_list"){
            ExpenseList(navController)
        }
        composable("add_category"){
            AddNewCatergory(navController)
        }
    }

}