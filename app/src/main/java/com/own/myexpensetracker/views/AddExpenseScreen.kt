package com.own.myexpensetracker.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@Composable
fun AddExpense(navController: NavController)
{
    CommonScaffold(title = "Add Expenses"
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Add Expense Screen")
            Button(onClick = {
                navController.popBackStack()
            }) {
                Text("Back")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddExpenseScreenPreview()
{
    var navController = rememberNavController()
    AddExpense(navController)
}
