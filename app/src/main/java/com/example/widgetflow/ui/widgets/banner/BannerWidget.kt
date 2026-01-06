package com.example.widgetflow.ui.widgets.banner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.widgetflow.data.BannerConfig
import com.example.widgetflow.data.BannerDataGenerator
import com.example.widgetflow.ui.theme.AppColors

/**
 * Stateless Banner Widget composable.
 * Fully driven by data, no ViewModel required.
 * Uses instanceId to fetch and display banner data.
 *
 * @param instanceId Unique identifier for this banner widget instance
 * @param modifier Modifier for styling
 */
@Composable
fun BannerWidget(
    instanceId: String,
    modifier: Modifier = Modifier
) {
    var banners by remember { mutableStateOf<List<BannerConfig>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(instanceId) {
        isLoading = true
        banners = BannerDataGenerator.getBanner(instanceId)
        isLoading = false
    }

    if (isLoading) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Loading banners...",
                color = AppColors.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal
            )
        }
    } else {
        LazyRow(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(banners) { banner ->
                BannerItem(banner = banner)
            }
        }
    }
}

/**
 * Individual banner item card.
 */
@Composable
private fun BannerItem(
    banner: BannerConfig,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(120.dp)
            .fillMaxWidth(0.85f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.White)
        ) {
            // Blue accent border effect
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(AppColors.Blue)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .padding(top = 8.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = banner.title,
                    color = AppColors.Black,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                Text(
                    text = banner.subtitle,
                    color = AppColors.BlackLight,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

