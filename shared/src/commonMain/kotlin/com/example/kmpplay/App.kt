package com.example.kmpplay

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import com.example.kmpplay.ui.components.Sidebar


@Composable
@Preview
fun App() {
    MaterialTheme(darkColorScheme()) { AppShell(::Sidebar, ::Content) }
}

@Composable
fun Content(
    onMenuClick: () -> Unit,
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
    ) {}
}