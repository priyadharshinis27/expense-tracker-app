package com.own.myexpensetracker.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.own.myexpensetracker.MyExpenseTracker
import com.own.myexpensetracker.model.Category
import com.own.myexpensetracker.viewmodel.AddNewCategoryViewModel
import com.own.myexpensetracker.views.common.CommonScaffold
import com.own.myexpensetracker.views.common.CommonTextField

@Composable
fun AddNewCatergory(navController: NavController)
{

    val application =
        LocalContext.current.applicationContext as MyExpenseTracker

    val viewModel: AddNewCategoryViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                AddNewCategoryViewModel(application.catRepository)
            }
        }
    )

    CommonScaffold(
        title = "My Categories",
    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding)
                .imePadding()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)

            ) {
                Text(
                    "Add Categories Screen",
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
                var category by remember { mutableStateOf("") }
                var notes by remember { mutableStateOf("") }

                var showError by remember { mutableStateOf(false) }
                val categories by viewModel.categories.collectAsStateWithLifecycle()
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
                    keyboardType = KeyboardOptions(keyboardType = KeyboardType.Text)
                )

                Button(onClick = {
                    if (category.isEmpty() || notes.isEmpty()) {
                        showError = true
                    } else {
                        viewModel.insertCategory(
                            Category(
                                categoryTitle = category,
                                additionalInfo = notes
                            )
                        )
                    }


                }) {
                    Text("Save Category")
                }
                showError = true
                if (showError) {
                    Text(
                        "Please Enter all the fields ${categories.size}",
                        color = MaterialTheme.colorScheme.error
                    )

                }
                LazyColumn()
                {
                    items(
                        items = categories,
                        key = { cat -> cat.categoryTitle }
                    ) { cat ->
                        Text(
                            text = cat.categoryTitle,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp)
                        )
                    }
                }

            }

        }


    }


}

@Preview(showBackground = true)
@Composable
fun AddNewCatergoryPreview() {
    var navController = rememberNavController()
    AddNewCatergory(navController )
}