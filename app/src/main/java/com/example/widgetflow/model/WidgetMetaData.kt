package com.example.widgetflow.model

/**
 * Metadata for a widget instance.
 * This is provided by the backend to determine which widgets to render.
 *
 * @param type The type of widget ("banner" or "list")
 * @param instanceId Unique identifier for this widget instance
 */
data class WidgetMetaData(
    val type: String,
    val instanceId: String
)

