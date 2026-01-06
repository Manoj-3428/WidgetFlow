package com.example.widgetflow.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ListWidgetViewModelFactory(
    private val instanceId: String
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ListWidgetViewModel::class.java)) {
            return ListWidgetViewModel(instanceId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
