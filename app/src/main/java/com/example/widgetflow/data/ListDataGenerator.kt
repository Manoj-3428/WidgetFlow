package com.example.widgetflow.data

import kotlinx.coroutines.delay

object ListDataGenerator {
    suspend fun getListData(instanceId: String): List<ListWidgetConfig> {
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
