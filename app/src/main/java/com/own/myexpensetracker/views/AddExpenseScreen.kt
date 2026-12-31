package com.own.myexpensetracker.views

import android.icu.text.SimpleDateFormat
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.own.myexpensetracker.interfaces.ExpenseUiEvent
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.viewmodel.AddExpensesViewModel
import com.own.myexpensetracker.views.common.CategoryDropdown
import com.own.myexpensetracker.views.common.CommonScaffold
import com.own.myexpensetracker.views.common.CommonTextField
import java.util.Date
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddExpense(navController: NavController) {
//    val application =
//        LocalContext.current.applicationContext as MyExpenseTracker
//
//    val viewModel: AddExpensesViewModel =
//        viewModel(
//            factory =
//                viewModelFactory {
//                    initializer {
//                        AddExpensesViewModel(application.repository, application.catRepository)
//                    }
//                },
//        )
    val viewModel: AddExpensesViewModel = hiltViewModel()
    CommonScaffold(
        title = "Add Expenses",
        onBackClick = { navController.popBackStack() },
    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding).imePadding(),
        ) {
            Column(
                modifier =
                    Modifier
                        .padding(16.dp),
            ) {
                Text(
                    "Add Expense Screen",
                    style = MaterialTheme.typography.titleMedium,
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row {
                    Button(onClick = {
                        navController.navigate("expense_list")
                    }) {
                        Text("Expense List")
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            Column(
                modifier =
                    Modifier
                        .padding(16.dp),
            ) {
                var amount by remember { mutableStateOf("") }

                var category by remember { mutableStateOf("Food") }
                var paymentType by remember { mutableStateOf("UPI") }

                // val categoryList = listOf("Food", "Transport", "Shopping", "Bills")
                val paymentList = listOf("UPI", "Debit Card", "Credit Card", "Cash")
                var showPicker by remember { mutableStateOf(false) }
                var selectedDate by remember { mutableStateOf("Select Date") }

                val datePickerState = rememberDatePickerState()
                val expenses by viewModel.expenses.collectAsStateWithLifecycle()
                val categoryList by viewModel.categories.collectAsStateWithLifecycle()

                val context = LocalContext.current

                // 1. Collect saving state to prevent double-clicks
                val isSaving by viewModel.isSaving.collectAsStateWithLifecycle()

                LaunchedEffect(Unit) {
                    viewModel.uiEvents.collect { event ->
                        when (event) {
                            is ExpenseUiEvent.ShowToast ->
                                Toast
                                    .makeText(
                                        context,
                                        event.message,
                                        Toast.LENGTH_SHORT,
                                    ).show()
                            ExpenseUiEvent.NavigateBack -> { }
                        }
                    }
                }
                CommonTextField(
                    amount,
                    labelText = "Amount Spent",
                    onNameChange = { amount = it },
                    keyboardType = KeyboardOptions(keyboardType = KeyboardType.Number),
                )

                Row {
                    CategoryDropdown(
                        categories =
                            categoryList
                                .map { category -> category.categoryTitle }
                                .distinct(),
                        selectedCategory = category,
                        onCategorySelected = { category = it },
                    )

                    IconButton(
                        onClick = {
                            navController.navigate("add_category")
                        },
                        shape = IconButtonDefaults.filledShape,
                        colors =
                            IconButtonDefaults.iconButtonColors(
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            ),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add",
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
                                    datePickerState.selectedDateMillis?.let { millis ->
                                        val formatter =
                                            SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                        selectedDate = formatter.format(Date(millis))
                                    }
                                    showPicker = false
                                },
                            ) {
                                Text("OK")
                            }
                        },
                    ) {
                        DatePicker(state = datePickerState)
                    }
                }

                Box {
                    CommonTextField(
                        selectedDate,
                        labelText = "Date",
                        onNameChange = { showPicker = true },
                        keyboardType = KeyboardOptions(keyboardType = KeyboardType.Text),
                    )
                    // 2. Transparent overlay catches the click cleanly
                    Box(
                        modifier =
                            Modifier
                                .matchParentSize()
                                .clickable { showPicker = true },
                    )
                }

                Button(onClick = {
                    if (amount.isNotEmpty() || selectedDate.isNotEmpty()) {
                        val parsedAmount = amount.toIntOrNull() ?: 0
                        if (parsedAmount > 0) {
                            viewModel.insertExpense(
                                Expense(
                                    amount = parsedAmount,
                                    date = selectedDate.trim(),
                                    category = category,
                                    paymentMode = paymentType,
                                ),
                            )
                        } else {
                            Toast
                                .makeText(
                                    context,
                                    "Enter a valid amount",
                                    Toast.LENGTH_SHORT,
                                ).show()
                        }
                    }
                }, enabled = !isSaving) {
                    if (isSaving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                        )
                    } else {
                        Text("Save Expense")
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun AddExpenseScreenPreview() {
    var navController = rememberNavController()
    AddExpense(navController)
}