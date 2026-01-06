package com.example.widgetflow.data

import kotlinx.coroutines.delay

/**
 * Fake API for generating list widget data.
 * Uses instanceId to return different dummy data for different widget instances.
 */
object ListDataGenerator {
    
    /**
     * Simulates fetching list data for a given widget instance.
     * Different instanceIds return different data sets.
     *
     * @param instanceId The unique identifier for the widget instance
     * @return List of list widget configurations for this instance
     */
    suspend fun getListData(instanceId: String): List<ListWidgetConfig> {
        // Simulate network delay
        delay(500)
        
        return when (instanceId) {
            "movies" -> listOf(
                ListWidgetConfig("Christopher", "Nolan"),
                ListWidgetConfig("Quentin", "Tarantino"),
                ListWidgetConfig("Martin", "Scorsese"),
                ListWidgetConfig("Steven", "Spielberg"),
                ListWidgetConfig("Denis", "Villeneuve")
            )
            "shows" -> listOf(
                ListWidgetConfig("Breaking", "Bad"),
                ListWidgetConfig("Game of", "Thrones"),
                ListWidgetConfig("The", "Crown"),
                ListWidgetConfig("Stranger", "Things"),
                ListWidgetConfig("The", "Office")
            )
            else -> listOf(
                ListWidgetConfig("Default", "Item 1"),
                ListWidgetConfig("Default", "Item 2"),
                ListWidgetConfig("Default", "Item 3")
            )
        }
    }
}

