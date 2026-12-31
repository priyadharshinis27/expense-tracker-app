package com.own.myexpensetracker.views

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import com.own.myexpensetracker.model.Category
import com.own.myexpensetracker.viewmodel.AddNewCategoryViewModel
import com.own.myexpensetracker.views.common.CommonScaffold
import com.own.myexpensetracker.views.common.CommonTextField

@Composable
fun AddNewCatergory(navController: NavController) {
    val viewModel: AddNewCategoryViewModel = hiltViewModel()

    CommonScaffold(
        title = "My Categories",
        onBackClick = { navController.popBackStack() },
    ) { innerPadding ->

        Column(
            modifier =
                Modifier
                    .padding(innerPadding)
                    .imePadding(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
            ) {
                Text(
                    "Add Categories Screen",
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
                var category by remember { mutableStateOf("") }
                var notes by remember { mutableStateOf("") }
                val categories by viewModel.categories.collectAsStateWithLifecycle()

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
                    category,
                    labelText = "Category",
                    onNameChange = { category = it },
                    keyboardType = KeyboardOptions(keyboardType = KeyboardType.Number),
                )

                CommonTextField(
                    notes,
                    labelText = "Notes",
                    onNameChange = { notes = it },
                    keyboardType = KeyboardOptions(keyboardType = KeyboardType.Text),
                )

                Button(onClick = {
                    if (category.isNotEmpty() || notes.isNotEmpty()) {
                        viewModel.insertCategory(
                            Category(
                                categoryTitle = category,
                                additionalInfo = notes,
                            ),
                        )
                    } else {
                        Toast
                            .makeText(
                                context,
                                "Please enter all the fields",
                                Toast.LENGTH_SHORT,
                            ).show()
                    }
                }, enabled = !isSaving) {
                    if (isSaving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                        )
                    } else {
                        Text("Save Category")
                    }
                }
                LazyColumn {
                    items(
                        items = categories,
                        key = { cat -> cat.categoryTitle },
                    ) { cat ->
                        Text(
                            text = cat.categoryTitle,
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddNewCategoryPreview() {
    var navController = rememberNavController()
    AddNewCatergory(navController)
}