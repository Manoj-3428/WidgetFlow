package com.example.widgetflow.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.widgetflow.model.WidgetMetaData
import com.example.widgetflow.ui.theme.AppColors
import com.example.widgetflow.ui.widgets.banner.BannerWidget
import com.example.widgetflow.ui.widgets.list.ListWidget
import com.example.widgetflow.viewmodel.DashboardViewModel

/**
 * Main Dashboard screen that renders widgets dynamically based on metadata.
 * Widgets are rendered in the exact order received from the backend.
 * No hardcoded UI positions - everything is driven by metadata.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = viewModel()
) {
    val widgetMetadata = viewModel.getWidgetMetadata()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Dynamic Dashboard",
                        color = AppColors.Blue,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppColors.BlueDark
                )
            )
        },
        containerColor = AppColors.White
    ) { paddingValues ->
        if (widgetMetadata.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(AppColors.White)
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No widgets to display",
                    color = AppColors.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(AppColors.White)
                    .padding(paddingValues)
            ) {
                items(
                    items = widgetMetadata,
                    key = { it.instanceId }
                ) { metadata ->
                    when (metadata.type) {
                        "banner" -> {
                            BannerWidget(
                                instanceId = metadata.instanceId,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                        "list" -> {
                            ListWidget(
                                instanceId = metadata.instanceId,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                        else -> {
                            // Unknown widget type - render placeholder
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "Unknown widget type: ${metadata.type}",
                                    color = AppColors.Black,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

