package com.own.myexpensetracker.views

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.viewmodel.AddExpensesViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.own.myexpensetracker.MyExpenseTracker
import com.own.myexpensetracker.views.common.CategoryDropdown
import com.own.myexpensetracker.views.common.CommonScaffold
import com.own.myexpensetracker.views.common.CommonTextField
import java.time.Instant
import java.time.ZoneOffset

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddExpense(navController: NavController) {
    val application =
        LocalContext.current.applicationContext as MyExpenseTracker

    val viewModel: AddExpensesViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                AddExpensesViewModel(application.repository, application.catRepository)
            }
        }
    )
    CommonScaffold(
        title = "Add Expenses"
    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding).imePadding()
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text(
                    "Add Expense Screen",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row {
                    Button(onClick = {
                        navController.navigate("expense_list")
                    }) {
                        Text("Expense List")
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = {
                        navController.popBackStack()
                    }) {
                        Text("Back")
                    }
                }
            }
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                var amount by remember { mutableStateOf("") }
                var date by remember { mutableStateOf("") }

                var category by remember { mutableStateOf("Food") }
                var paymentType by remember { mutableStateOf("UPI") }

                //val categoryList = listOf("Food", "Transport", "Shopping", "Bills")
                val paymentList = listOf("UPI", "Debit Card", "Credit Card", "Cash")
                var showPicker by remember { mutableStateOf(false) }
                var selectedDate by remember { mutableStateOf("Select Date") }

                val datePickerState = rememberDatePickerState()
                var showError by remember { mutableStateOf(false) }
                val expenses by viewModel.expenses.collectAsStateWithLifecycle()
                val categoryList by viewModel.categories.collectAsStateWithLifecycle()
                CommonTextField(
                    amount,
                    labelText = "Amount Spent",
                    onNameChange = { amount = it },
                    keyboardType = KeyboardOptions(keyboardType = KeyboardType.Number),
                )

                Row {
                    CategoryDropdown(
                        categories = categoryList.map { category -> category.categoryTitle }
                            .distinct(),
                        selectedCategory = category,
                        onCategorySelected = { category = it }
                    )

                    IconButton(
                        onClick = {
                            navController.navigate("add_category")
                        }, shape = IconButtonDefaults.filledShape,
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add"
                        )
                    }
                }


                CategoryDropdown(
                    categories = paymentList,
                    selectedCategory = paymentType,
                    onCategorySelected = { paymentType = it },
                )

                if (showPicker) {
                    DatePickerDialog(
                        onDismissRequest = { showPicker = false },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    datePickerState.selectedDateMillis?.let {
                                        selectedDate = Instant.ofEpochMilli(it)
                                            .atZone(ZoneOffset.UTC)
                                            .toLocalDate()
                                            .toString()
                                    }
                                    showPicker = false
                                }
                            ) {
                                Text("OK")
                            }
                        }
                    ) {
                        DatePicker(state = datePickerState)
                    }
                }


                CommonTextField(
                    date,
                    labelText = "Date",
                    onNameChange = {showPicker = true },
                    keyboardType = KeyboardOptions(keyboardType = KeyboardType.Text),
                    onClick = {
                        showPicker = true
                    }
                )


                Button(onClick = {
                    if (amount.isEmpty() || date.isEmpty()) {
                        showError = true
                    } else {
                        viewModel.insertExpense(
                            Expense(
                                amount = amount.toInt(),
                                date = date.trim(),
                                category = category,
                                paymentMode = paymentType
                            )
                        )
                    }


                }) {
                    Text("Save Expense")
                }
                showError = true
                if (showError) {
                    Text(
                        "Please Enter all the fields ${expenses.size}",
                        color = MaterialTheme.colorScheme.error
                    )

                }

            }

        }


    }
}


@Preview(showBackground = true)
@Composable
fun AddExpenseScreenPreview() {
    var navController = rememberNavController()
    AddExpense(navController )
}
