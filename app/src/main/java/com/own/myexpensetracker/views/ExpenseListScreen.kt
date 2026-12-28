package com.own.myexpensetracker.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.viewmodel.ExpenseListViewModel
import com.own.myexpensetracker.views.common.CommonScaffold
import kotlin.text.take

@Composable
fun ExpenseList(navController: NavController)
{
    val application =
        LocalContext.current.applicationContext as MyExpenseTracker
    val viewModel: ExpenseListViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                ExpenseListViewModel(application.repository)
            }
        }
    )
    CommonScaffold(
        title = "My Expense Tracker",
    ) { innerPadding ->
        val expenses by viewModel.expenses.collectAsStateWithLifecycle()
        var totalAmount by remember(expenses) { mutableStateOf<Int>(expenses.sumOf { it.amount }) }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Welcome to Expense Tracker",
                style = MaterialTheme.typography.titleMedium
            )

            Row {
                Button(onClick = {
                    navController.navigate("add_expense")
                }) {
                    Text("Add Expense")
                }
                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = {
                    navController.popBackStack()
                }) {
                    Text("Back")
                }
            }


            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // 1. Total Spent Section
                item {
                    TotalSpentSection(totalAmount)
                }

                // 2. Horizontal Filter summary
                if (expenses.isNotEmpty()) {

                    item {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AssistChip(
                                onClick = { totalAmount = 1800 },
                                label = { Text("Today") }
                            )
                            AssistChip(
                                onClick = { totalAmount = 1700 },
                                label = { Text("Yesterday") }
                            )
                            AssistChip(
                                onClick = { totalAmount = 7090 },
                                label = { Text("This Month") }
                            )
                        }
                    }
                }

                item { HorizontalDivider(thickness = 0.5.dp) }

                // 3. Section Heading
                item {
                    Text(
                        text = "Recent Expenses",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // 4. Empty State or Expense Rows
                if (expenses.isEmpty()) {
                    item {
                        Text(
                            text = "No expenses yet. Tap + to add your first entry.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .padding(vertical = 24.dp)
                                .clickable {
                                    navController.navigate("add_expense")
                                }
                        )
                    }
                } else {
                    items(
                        items = expenses,
                        key = { expense -> expense.id }
                    ) { expense ->
                        ExpenseDashboardRow(expense)
                    }
                }
            }
        }
    }
}

@Composable
fun TotalSpentSection(currentTotal: Int)
{
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = "TOTAL SPENT",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text =  "₹${String.format("%,d", currentTotal)}",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
fun ExpenseDashboardRow(expense: Expense) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // First letter avatar badge (Zero icon mapping needed)
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = expense.category.take(1).uppercase(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        // Category Title & Date
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = expense.category,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = expense.date,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Right-aligned Amount
        Text(
            text = "₹${String.format("%,d", expense.amount)}",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseListPreview()
{
    var navController = rememberNavController()
    ExpenseList(navController)
}
