package com.example.kmpplay

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.kmpplay.ui.components.Sidebar
import com.example.kmpplay.ui.screens.ConversationScreen


@Composable
@Preview
fun App() {
    MaterialTheme(darkColorScheme()) {
        AppShell(::Sidebar, ::ConversationScreen)
    }
}