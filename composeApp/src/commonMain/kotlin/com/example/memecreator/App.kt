package com.example.memecreator


import androidx.compose.runtime.*
import com.example.memecreator.core.presentation.NavigationRoot
import com.example.memecreator.core.theme.MemeCreatorTheme
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
@Preview
fun App() {
    MemeCreatorTheme {
        NavigationRoot()
    }
}