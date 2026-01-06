# WidgetFlow - Dynamic Dashboard Android App

A production-quality Android application built with **Jetpack Compose** and **MVVM architecture** that implements a fully dynamic, metadata-driven dashboard. Widgets are rendered entirely from backend metadata with no hardcoded UI positions.

## 🎯 Overview

This app demonstrates a scalable architecture where:
- **Widgets render dynamically** based on metadata from the backend
- **No hardcoded UI positions** - everything is driven by metadata
- **Widgets render in exact order** received from backend
- **State is isolated per widget instance** using `instanceId`
- **Same widget types can appear multiple times** without conflicts

## 📦 Architecture

### MVVM Pattern
- **Model**: Data classes (`WidgetMetaData`, `BannerConfig`, `ListWidgetConfig`)
- **View**: Jetpack Compose UI (`DashboardScreen`, `BannerWidget`, `ListWidget`)
- **ViewModel**: Business logic and state management (`DashboardViewModel`, `ListWidgetViewModel`)

### Project Structure

```
app/src/main/java/com/example/widgetflow/
├── model/
│   └── WidgetMetaData.kt          # Widget metadata from backend
├── data/
│   ├── BannerConfig.kt            # Banner data model
│   ├── ListWidgetConfig.kt        # List widget data model
│   ├── BannerDataGenerator.kt     # Fake API for banner data
│   └── ListDataGenerator.kt       # Fake API for list data
├── viewmodel/
│   ├── DashboardViewModel.kt      # Dashboard state management
│   ├── ListWidgetViewModel.kt      # List widget state management
│   └── ListWidgetViewModelFactory.kt  # ViewModel factory
├── ui/
│   ├── dashboard/
│   │   └── DashboardScreen.kt     # Main dashboard screen
│   └── widgets/
│       ├── banner/
│       │   └── BannerWidget.kt    # Stateless banner widget
│       └── list/
│           └── ListWidget.kt      # Stateful list widget
└── MainActivity.kt                 # Entry point
```

## 🔑 Key Concepts

### Widget Identity with `instanceId`

Each widget instance is uniquely identified by its `instanceId`. This ensures:
- **State isolation**: Each widget instance maintains its own state
- **Data differentiation**: Different instances fetch different data
- **ViewModel scoping**: ViewModels are keyed by `instanceId` to prevent state sharing

**Example:**
```kotlin
WidgetMetaData(type = "banner", instanceId = "pokemon")
WidgetMetaData(type = "banner", instanceId = "cars")
WidgetMetaData(type = "banner", instanceId = "bikes")
```

Even though all three are "banner" type widgets, each has a unique `instanceId`, allowing them to:
- Display different data
- Maintain independent state (if stateful)
- Be rendered multiple times without conflicts

### Banner Widget - Stateless Design

The `BannerWidget` is **stateless** and fully driven by data:

**Characteristics:**
- ✅ No ViewModel required
- ✅ Uses `LaunchedEffect` to fetch data
- ✅ Data fetched directly from `BannerDataGenerator`
- ✅ Supports multiple banner items per widget instance
- ✅ Horizontal scrolling with `LazyRow`

**How it scales:**
- Multiple banner widgets can coexist independently
- Each uses its `instanceId` to fetch unique data
- No shared state means no conflicts
- Lightweight and performant

**Example Usage:**
```kotlin
BannerWidget(instanceId = "pokemon")  // Fetches Pokemon banners
BannerWidget(instanceId = "cars")    // Fetches Car banners
```

### List Widget - Stateful Design

The `ListWidget` is **stateful** with its own ViewModel:

**Characteristics:**
- ✅ Own ViewModel per instance (`ListWidgetViewModel`)
- ✅ State management with sealed classes (`Loading`, `Success`, `Error`)
- ✅ ViewModel keyed by `instanceId` for isolation
- ✅ Handles loading, success, and error states
- ✅ Retry functionality on error

**State Isolation:**
```kotlin
// Each ListWidget gets its own ViewModel
ListWidget(
    instanceId = "movies",
    viewModel = viewModel(
        key = "movies",  // Unique key ensures separate ViewModel
        factory = ListWidgetViewModelFactory("movies")
    )
)
```

**State Flow:**
1. **Loading**: Shows loading indicator
2. **Success**: Displays list of items
3. **Error**: Shows error message with retry button

**How state is isolated:**
- ViewModel is created with `instanceId` as the key
- Compose's `viewModel()` function caches ViewModels by key
- Different `instanceId` values = different ViewModel instances
- No state sharing between widget instances

### Dashboard Screen - Dynamic Rendering

The `DashboardScreen` renders widgets dynamically:

**Process:**
1. Fetches `List<WidgetMetaData>` from `DashboardViewModel`
2. Iterates through metadata in exact order
3. Renders appropriate widget based on `type`
4. Passes `instanceId` to each widget

**Key Features:**
- Uses `LazyColumn` for efficient scrolling
- `items()` function with `key = { it.instanceId }` ensures proper recomposition
- No hardcoded widget positions
- Supports any number of widgets in any order

**Example Metadata:**
```kotlin
listOf(
    WidgetMetaData(type = "banner", instanceId = "pokemon"),
    WidgetMetaData(type = "banner", instanceId = "cars"),
    WidgetMetaData(type = "banner", instanceId = "bikes"),
    WidgetMetaData(type = "list", instanceId = "movies"),
    WidgetMetaData(type = "list", instanceId = "shows")
)
```

**Renders:**
1. Pokemon banner widget
2. Cars banner widget
3. Bikes banner widget
4. Movies list widget
5. Shows list widget

## 🏗️ Architecture Benefits

### 1. **Scalability**
- Easy to add new widget types
- No need to modify existing code
- Widgets are self-contained

### 2. **Maintainability**
- Clear separation of concerns
- Business logic in ViewModels
- UI logic in Composables
- No business logic in Composables

### 3. **Testability**
- ViewModels are easily testable
- Data generators can be mocked
- Composables can be previewed

### 4. **Flexibility**
- Backend controls widget order and types
- Frontend adapts automatically
- No app updates needed for widget changes

## 🚀 Adding New Widget Types

To add a new widget type (e.g., "grid"):

### Step 1: Create Data Model
```kotlin
// data/GridWidgetConfig.kt
data class GridWidgetConfig(
    val title: String,
    val imageUrl: String
)
```

### Step 2: Create Data Generator
```kotlin
// data/GridDataGenerator.kt
object GridDataGenerator {
    suspend fun getGridData(instanceId: String): List<GridWidgetConfig> {
        // Return data based on instanceId
    }
}
```

### Step 3: Create ViewModel (if stateful)
```kotlin
// viewmodel/GridWidgetViewModel.kt
class GridWidgetViewModel(instanceId: String) : ViewModel() {
    // State management
}
```

### Step 4: Create Widget Composable
```kotlin
// ui/widgets/grid/GridWidget.kt
@Composable
fun GridWidget(instanceId: String) {
    // Widget UI
}
```

### Step 5: Update DashboardScreen
```kotlin
// In DashboardScreen.kt, add to when statement:
"grid" -> {
    GridWidget(instanceId = metadata.instanceId)
}
```

That's it! The new widget type is now supported.

## 📱 Current Widget Types

### Banner Widget
- **Type**: `"banner"`
- **State**: Stateless
- **Layout**: Horizontal scrolling (`LazyRow`)
- **Data**: `List<BannerConfig>`
- **Instances**: pokemon, cars, bikes

### List Widget
- **Type**: `"list"`
- **State**: Stateful (with ViewModel)
- **Layout**: Vertical list (`LazyColumn`)
- **Data**: `List<ListWidgetConfig>`
- **States**: Loading, Success, Error
- **Instances**: movies, shows

## 🔄 State Management Flow

### Banner Widget Flow
```
Metadata → BannerWidget → BannerDataGenerator.getBanner(instanceId) → Display
```

### List Widget Flow
```
Metadata → ListWidget → ListWidgetViewModel(instanceId) → ListDataGenerator.getListData(instanceId) → State → Display
```

## 🧪 Testing Strategy

### Unit Tests
- Test ViewModels with different `instanceId` values
- Verify state transitions (Loading → Success/Error)
- Test data generators return correct data

### UI Tests
- Test widget rendering order matches metadata order
- Verify multiple instances of same type work independently
- Test error states and retry functionality

## 🎨 UI/UX Features

- **Material Design 3**: Modern, beautiful UI
- **Loading States**: Clear feedback during data fetching
- **Error Handling**: User-friendly error messages with retry
- **Smooth Scrolling**: Efficient `LazyColumn` and `LazyRow` usage
- **Card-based Design**: Clean, organized widget presentation

## 🔮 Future Improvements

### 1. **Repository Pattern**
- Abstract data fetching behind repositories
- Support for real API calls
- Caching and offline support

### 2. **Dependency Injection**
- Use Hilt or Koin for dependency injection
- Better testability and modularity

### 3. **Widget Configuration**
- Support for widget-specific configuration
- Customizable layouts and styles
- Theme support per widget

### 4. **Pagination**
- Support for paginated data in list widgets
- Infinite scrolling
- Pull-to-refresh

### 5. **Widget Interactions**
- Click handlers for widget items
- Navigation to detail screens
- Share functionality

### 6. **Analytics**
- Track widget visibility
- Monitor performance
- User interaction analytics

### 7. **Offline Support**
- Cache widget data
- Show cached data when offline
- Sync when connection restored

### 8. **Widget Refresh**
- Manual refresh per widget
- Auto-refresh intervals
- Background data updates

## 📋 Dependencies

- **Jetpack Compose**: Modern declarative UI
- **Material 3**: Material Design components
- **ViewModel**: State management
- **Coroutines**: Asynchronous operations
- **Lifecycle**: Lifecycle-aware components

## 🏃 Running the App

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run on an emulator or device
5. The dashboard will display widgets in the order defined in `DashboardViewModel.getWidgetMetadata()`

## 📝 Notes

- All data is currently generated locally (fake API)
- In production, replace data generators with actual API calls
- ViewModel keys ensure proper state isolation
- Widget order is strictly maintained from metadata
- No business logic exists in Composables

## 📄 License

This project is for demonstration purposes.

---

**Built with ❤️ using Jetpack Compose and MVVM Architecture**

