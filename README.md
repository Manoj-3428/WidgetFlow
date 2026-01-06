# WidgetFlow - Dynamic Dashboard Android App

A production-quality Android application built with Jetpack Compose and MVVM architecture that implements a fully dynamic, metadata-driven dashboard. Widgets are rendered entirely from backend metadata with no hardcoded UI positions.

## Widget Identity Handling

Each widget instance is uniquely identified through the `instanceId` parameter provided by the backend metadata. The `instanceId` serves as the primary mechanism for widget differentiation and state management. Multiple widgets of the same type can coexist with different `instanceId` values, allowing them to display different data and maintain independent state. For stateful widgets, the `instanceId` is used as the key parameter when creating ViewModels, ensuring each widget instance receives its own ViewModel instance and preventing state leakage between widgets of the same type.

## Widget Scaling

Banner widgets are designed as stateless components that scale horizontally using `LazyRow` for efficient scrolling and vertically by allowing multiple instances to coexist independently. Each instance operates without shared state, fetches its own data based on `instanceId`, and has minimal memory footprint. List widgets implement a stateful architecture that scales both in terms of data volume and instance count. Multiple list widget instances scale independently through ViewModel keying, where each instance receives its own ViewModel ensuring independent state management, separate data loading operations, and isolated error handling.

## List Widget State Management

The list widget implements state management using sealed classes and StateFlow. The state is defined as `Loading`, `Success(data)`, or `Error(message)`. State isolation is achieved through ViewModel keying where the `instanceId` is used as the key parameter when creating ViewModels. This ensures Compose's ViewModel system maintains separate ViewModel instances for different `instanceId` values. The state flow follows: initial `Loading` state, data fetching via coroutine, transition to `Success` or `Error` based on result, and UI updates through `collectAsState()`. The `retry()` function allows transitioning from `Error` back to `Loading` to trigger a new data fetch attempt.

## Future Improvements

Implement repository pattern to abstract data sources and enable easier testing. Add dependency injection using Hilt or Koin for better modularity. Convert list widget item rendering from `Column` to `LazyColumn` for better performance with large datasets. Implement multi-level caching strategy for widget data including memory and disk cache. Add pagination support for list widgets with infinite scrolling. Implement click handlers and navigation support for widget items. Enhance error handling with retry strategies and error categorization. Add analytics tracking for widget visibility and user interactions. Expand unit test coverage for ViewModels and data generators. Implement integration tests for widget rendering and state management.

## Technical Stack

Jetpack Compose, Material Design 3, ViewModel, Kotlin Coroutines, StateFlow, MVVM architecture pattern.

## Running the Application

Clone the repository, open in Android Studio, sync Gradle dependencies, and run on an emulator or device. The dashboard displays widgets in the order specified by `DashboardViewModel.getWidgetMetadata()`.
