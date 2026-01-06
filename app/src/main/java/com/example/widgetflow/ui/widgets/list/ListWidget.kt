package com.example.widgetflow.ui.widgets.list

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.widgetflow.data.ListWidgetConfig
import com.example.widgetflow.ui.theme.AppColors
import com.example.widgetflow.viewmodel.ListWidgetState
import com.example.widgetflow.viewmodel.ListWidgetViewModel
import com.example.widgetflow.viewmodel.ListWidgetViewModelFactory

/**
 * Stateful List Widget composable.
 * Each instance has its own ViewModel, isolated by instanceId.
 * Handles Loading, Success, and Error states.
 *
 * @param instanceId Unique identifier for this list widget instance
 * @param viewModel ViewModel instance (created with instanceId as key)
 * @param modifier Modifier for styling
 */
@Composable
fun ListWidget(
    instanceId: String,
    viewModel: ListWidgetViewModel = viewModel(
        key = instanceId,
        factory = ListWidgetViewModelFactory(instanceId)
    ),
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        when (val currentState = state) {
            is ListWidgetState.Loading -> {
                LoadingState()
            }
            is ListWidgetState.Success -> {
                SuccessState(
                    data = currentState.data,
                    instanceId = instanceId
                )
            }
            is ListWidgetState.Error -> {
                ErrorState(
                    message = currentState.message,
                    onRetry = { viewModel.retry() }
                )
            }
        }
    }
}

/**
 * Loading state UI.
 */
@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CircularProgressIndicator(
                color = AppColors.Blue,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = "Loading...",
                color = AppColors.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}

/**
 * Success state UI - displays the list of items.
 */
@Composable
private fun SuccessState(
    data: List<ListWidgetConfig>,
    instanceId: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.White)
            .padding(20.dp)
    ) {
        // Header with blue accent
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp)
        ) {
            Column {
                Text(
                    text = instanceId.replaceFirstChar { it.uppercase() },
                    color = AppColors.BlueDark,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.3f)
                        .height(3.dp)
                        .background(AppColors.Blue)
                        .padding(top = 4.dp)
                )
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            data.forEachIndexed { index, item ->
                ListItem(
                    item = item,
                    index = index + 1
                )
            }
        }
    }
}

/**
 * Error state UI with retry option.
 */
@Composable
private fun ErrorState(
    message: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Error: $message",
                color = AppColors.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal
            )
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Blue
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Retry",
                    color = AppColors.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

/**
 * Individual list item card.
 */
@Composable
private fun ListItem(
    item: ListWidgetConfig,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.BlueLight
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.BlueLight)
                .padding(16.dp)
        ) {
            Text(
                text = "${item.name} ${item.surname}",
                color = AppColors.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

