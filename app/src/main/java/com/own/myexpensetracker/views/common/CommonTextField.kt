package com.own.myexpensetracker.views.common

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CommonTextField(
    name: String,
    labelText: String,
    onNameChange: (String) -> Unit,
    keyboardType: KeyboardOptions,
) {
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        label = { Text(labelText) },
        keyboardOptions = keyboardType,
        singleLine = true,
    )
}