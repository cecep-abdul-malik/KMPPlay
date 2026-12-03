package com.example.kmpplay.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.RectangleShape


@Composable
fun AppScaffold(
    onMenuClick: () -> Unit,
    content: @Composable ((PaddingValues) -> Unit) = {},
) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Button(
                        shape = RectangleShape,
                        onClick = { onMenuClick() },
                    ) {
                        Text("Sidebar")
                    }
                },
                title = {
                    Text(
                        text = "App Aing Sorangan",
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        content = content,
    )
}