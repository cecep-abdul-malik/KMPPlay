package com.example.kmpplay

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kmpplay.ui.components.AppScaffold
import com.example.kmpplay.ui.components.Sidebar


@Composable
@Preview
fun App() {
    MaterialTheme(darkColorScheme()) {
        AppShell(::Sidebar) { onMenuClick ->
            AppScaffold(onMenuClick = onMenuClick) @Composable { paddingValues ->
                Column(
                    modifier = Modifier.padding(paddingValues)
                ) {
                    Text("Placeholder konten sebenarnya")
                }
            }
        }
    }
}