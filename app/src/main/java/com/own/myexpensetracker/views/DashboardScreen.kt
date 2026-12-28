package com.own.myexpensetracker.views

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.own.myexpensetracker.MyExpenseTracker
import com.own.myexpensetracker.viewmodel.DashboardViewModel
import com.own.myexpensetracker.views.common.CommonScaffold

@SuppressLint("DefaultLocale")
@Composable
fun MyDashBoard(navController: NavController) {
    val application =
        LocalContext.current.applicationContext as MyExpenseTracker

    val viewModel: DashboardViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                DashboardViewModel(application.repository)
            }
        }
    )
    val expenses  by viewModel.expenses.collectAsStateWithLifecycle()
    CommonScaffold(
        title = "My Expense Tracker",
        bottomAppBar = {
            BottomBarComponent(navController)
    }) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(16.dp).padding(innerPadding)
        ) {
            Text(
                text = "Welcome to Expense Tracker",
                style = MaterialTheme.typography.titleMedium
            )
                Button(
                    onClick = {
                        navController.navigate("expense_list")
                    }
                ) {
                    Text("Expense List")
                }
            TotalSpentCard(expenses.sumOf { it.amount })
            LazyColumn {
                val categoryTotals = expenses.groupBy{ it.category }.mapValues { (_, catergory) ->
                    catergory.sumOf { it.amount }
                }
                items(
                    items = categoryTotals.toList(),
                    key = { it.first }
                ) { (category, amount) ->

                    CategoryBar(
                        category = category,
                        amount = amount,
                        totalAmount = expenses.sumOf { it.amount }
                    )
                }
            }




        }
    }
}

@Composable
fun BottomBarComponent(navController: NavController)
{
    Surface(
        shadowElevation = 8.dp
    ) {
        Button(
            onClick = { navController.navigate("add_expense") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("+ Add Expense")
        }
    }
}
@Composable
fun TotalSpentCard(totalAmount: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Current Month Expense",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "₹${String.format("%,d", totalAmount)}",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}
@Composable
fun CategoryBar(category: String,
                 amount: Int,
                 totalAmount: Int)
{
    val progress = if (totalAmount > 0) {
        (amount.toFloat() / totalAmount).coerceIn(0f, 1f)
    } else {
        0f
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(category)
            Text("₹${String.format("%,d", amount)}")
        }

        Spacer(Modifier.height(6.dp))

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview()
{
    val navController = rememberNavController()
    MyDashBoard(
        navController =navController
    )
}
