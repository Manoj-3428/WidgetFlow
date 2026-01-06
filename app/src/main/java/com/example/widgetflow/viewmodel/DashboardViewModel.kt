package com.example.widgetflow.viewmodel

import androidx.lifecycle.ViewModel
import com.example.widgetflow.model.WidgetMetaData

/**
 * ViewModel for the Dashboard screen.
 * Manages the list of widget metadata received from the backend.
 */
class DashboardViewModel : ViewModel() {

    /**
     * Simulates fetching widget metadata from the backend.
     * In a real app, this would come from a repository/API.
     *
     * @return List of widget metadata in the order they should be rendered
     */
    fun getWidgetMetadata(): List<WidgetMetaData> {
        return listOf(
            WidgetMetaData(type = "banner", instanceId = "pokemon"),
            WidgetMetaData(type = "banner", instanceId = "cars"),
            WidgetMetaData(type = "banner", instanceId = "bikes"),
            WidgetMetaData(type = "list", instanceId = "movies"),
            WidgetMetaData(type = "list", instanceId = "shows")
        )
    }
}

