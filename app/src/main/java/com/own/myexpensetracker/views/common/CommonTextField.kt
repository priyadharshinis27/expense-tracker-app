package com.own.myexpensetracker.views.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CommonTextField(
    name: String, labelText: String,
    onNameChange: (String) -> Unit,
    keyboardType: KeyboardOptions,
    onClick: (() -> Unit)? = null
)
{
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        label =  {Text(labelText) },
        keyboardOptions = keyboardType,
        singleLine = true,
        readOnly = onClick != null
    )
    if (onClick != null) {
        Box(
            modifier = Modifier
                .clickable(onClick = onClick)
        )

    }
}