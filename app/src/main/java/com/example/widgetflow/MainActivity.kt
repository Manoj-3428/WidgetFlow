package com.example.widgetflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import com.example.widgetflow.ui.dashboard.DashboardScreen
import com.example.widgetflow.ui.theme.WidgetFlowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WidgetFlowTheme {
                DashboardScreen()
            }
        }
    }
}