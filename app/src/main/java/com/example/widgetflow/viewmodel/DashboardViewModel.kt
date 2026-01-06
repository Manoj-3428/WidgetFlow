package com.example.widgetflow.viewmodel

import androidx.lifecycle.ViewModel
import com.example.widgetflow.model.WidgetMetaData

class DashboardViewModel : ViewModel() {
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
