package com.example.kmpplay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Surface
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun AppShell(
    sidebar: @Composable () -> Unit,
    content: @Composable (onMenuClick: () -> Unit) -> Unit,
) {
    BoxWithConstraints {
        if (maxWidth >= 840.dp) {
            var open by rememberSaveable { mutableStateOf(true) }
            Row {
                AnimatedVisibility(
                    visible = open,
                    enter = expandHorizontally(),
                    exit = shrinkHorizontally(),
                ) {
                    Surface(Modifier.width(280.dp).fillMaxHeight(), tonalElevation = 1.dp) {
                        sidebar()
                    }
                }
                Box(Modifier.weight(1f)) { content { open = !open } }
            }
        } else {
            val drawerState = rememberDrawerState(DrawerValue.Closed)
            val scope = rememberCoroutineScope()
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = { ModalDrawerSheet { sidebar() } },
            ) {
                content { scope.launch { drawerState.open() } }
            }
        }
    }
}