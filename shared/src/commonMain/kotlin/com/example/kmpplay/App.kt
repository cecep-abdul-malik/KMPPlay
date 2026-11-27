package com.example.kmpplay

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme(darkColorScheme()) { AppShell(::Sidebar, ::Content) }
}

@Composable
fun Content(
    onMenuClick: () -> Unit,
) {
    Button(
        onClick = { onMenuClick() },
    ) {
        Text("Sidebar")
    }
}

@Composable
@Preview
fun Sidebar() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        for (i in 0..9) {
            Text("$i")
        }
    }
}