package com.example.widgetflow.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.widgetflow.data.ListDataGenerator
import com.example.widgetflow.data.ListWidgetConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * UI state for a List Widget.
 * Sealed class ensures type-safe state handling.
 */
sealed class ListWidgetState {
    object Loading : ListWidgetState()
    data class Success(val data: List<ListWidgetConfig>) : ListWidgetState()
    data class Error(val message: String) : ListWidgetState()
}

/**
 * ViewModel for a List Widget instance.
 * Each widget instance has its own ViewModel, isolated by instanceId.
 *
 * @param instanceId Unique identifier for this widget instance
 */
class ListWidgetViewModel(
    private val instanceId: String
) : ViewModel() {

    private val _state = MutableStateFlow<ListWidgetState>(ListWidgetState.Loading)
    val state: StateFlow<ListWidgetState> = _state.asStateFlow()

    init {
        loadData()
    }

    /**
     * Fetches data for this widget instance.
     * Uses instanceId to get the correct data set.
     */
    private fun loadData() {
        viewModelScope.launch {
            _state.value = ListWidgetState.Loading
            try {
                val data = ListDataGenerator.getListData(instanceId)
                _state.value = ListWidgetState.Success(data)
            } catch (e: Exception) {
                _state.value = ListWidgetState.Error(e.message ?: "Unknown error")
            }
        }
    }

    /**
     * Retry loading data in case of error.
     */
    fun retry() {
        loadData()
    }
}

