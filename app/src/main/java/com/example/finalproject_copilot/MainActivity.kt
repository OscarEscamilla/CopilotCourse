package com.example.finalproject_copilot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.finalproject_copilot.ui.screens.NewsView
import com.example.finalproject_copilot.ui.theme.FinalProject_CopilotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinalProject_CopilotTheme {
                NewsView()
            }
        }
    }
}