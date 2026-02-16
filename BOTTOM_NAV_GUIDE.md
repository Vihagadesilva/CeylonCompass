# Bottom Navigation Bar - Implementation Guide

## Overview

The Ceylon Compass app now features a **Material3 NavigationBar** (bottom navigation) with three main tabs for easy access to key sections of the app.

---

## Bottom Navigation Structure

### 3 Main Tabs

1. **🏠 Home** - Popular destinations and categories
2. **🧭 Explore** - Grid view of all categories
3. **❤️ Saved** - Favorite/saved places

---

## Visual Layout

```
┌─────────────────────────────────┐
│       Screen Content            │
│                                 │
│     (Home/Explore/Saved)        │
│                                 │
│                                 │
├─────────────────────────────────┤
│  Bottom Navigation Bar          │
│  ┌─────┬─────┬─────┐           │
│  │🏠   │🧭   │❤️   │           │
│  │Home │Explo│Saved│           │
│  └─────┴─────┴─────┘           │
└─────────────────────────────────┘
```

---

## Navigation Flow

### With Bottom Nav (Persistent)
```
Welcome Screen
    ↓
┌─────────────────────────────┐
│  MainScreen (Bottom Nav)    │
│  ┌───────────────────────┐  │
│  │  Home / Explore /Saved│  │
│  └───────────────────────┘  │
│  ┌───────────────────────┐  │
│  │ [🏠] [🧭] [❤️]       │←── Always visible
│  └───────────────────────┘  │
└─────────────────────────────┘
```

### Without Bottom Nav (Full Screen)
```
Category List Screen  ←── Click category from Home/Explore
Place Detail Screen   ←── Click any place card
```

---

## File Structure

### New Files Created

1. **BottomNavItem.kt**
   - Defines the 3 bottom nav items
   - Sealed class with icons and routes
   
2. **MainScreen.kt**
   - Wrapper that contains the NavigationBar
   - Switches between Home/Explore/Saved based on selected tab
   
3. **ExploreScreen.kt**
   - New screen showing categories in grid layout
   - Accessible from Explore tab in bottom nav

### Modified Files

4. **AppNavigation.kt**
   - Updated to use MainScreen for bottom nav routes
   - CategoryList and PlaceDetail remain full-screen
   
5. **HomeScreen.kt, ExploreScreen.kt, SavedPlacesScreen.kt**
   - Added optional `paddingValues` parameter
   - Support both standalone and bottom nav integration

---

## Code Implementation

### 1. BottomNavItem Definition

```kotlin
sealed class BottomNavItem(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    object Home : BottomNavItem(
        route = "home",
        title = "Home",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    )
    
    object Explore : BottomNavItem(
        route = "explore",
        title = "Explore",
        selectedIcon = Icons.Filled.Explore,
        unselectedIcon = Icons.Outlined.Explore
    )
    
    object Saved : BottomNavItem(
        route = "saved",
        title = "Saved",
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder
    )
}
```

### 2. NavigationBar Component

```kotlin
NavigationBar(
    containerColor = MaterialTheme.colorScheme.surface,
    tonalElevation = 8.dp
) {
    bottomNavItems.forEach { item ->
        val selected = currentDestination?.hierarchy?.any { 
            it.route == item.route 
        } == true
        
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = if (selected) item.selectedIcon 
                                 else item.unselectedIcon,
                    contentDescription = item.title
                )
            },
            label = { Text(text = item.title) },
            selected = selected,
            onClick = {
                navController.navigate(item.route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
    }
}
```

### 3. Navigation Routes

#### Bottom Nav Routes (with persistent bottom bar):
- `home` - HomeScreen
- `explore` - ExploreScreen
- `saved` - SavedPlacesScreen

#### Full-Screen Routes (no bottom bar):
- `welcome` - WelcomeScreen
- `category/{category}` - CategoryListScreen
- `place/{itemId}` - PlaceDetailScreen

---

## Screen Descriptions

### 🏠 Home Screen
- **Purpose**: Main landing page after welcome
- **Features**:
  - TopAppBar with "Ceylon Compass" title
  - Horizontal scrolling category chips
  - Vertical list of popular destinations
  - Favorite button in top bar
- **Navigation**: 
  - Click category → CategoryListScreen (full-screen)
  - Click place → PlaceDetailScreen (full-screen)
  - Click favorite → Navigate to Saved tab

### 🧭 Explore Screen
- **Purpose**: Browse all categories
- **Features**:
  - TopAppBar with "Explore Sri Lanka" title
  - 2-column grid of category cards
  - Large gradient cards with emojis
  - Shows count of places per category
- **Navigation**:
  - Click category → CategoryListScreen (full-screen)

### ❤️ Saved Screen
- **Purpose**: View favorite places
- **Features**:
  - TopAppBar with heart icon and title
  - Horizontal card layout (compact)
  - Shows first 3 places (simulated favorites)
  - No back button when accessed via bottom nav
- **Navigation**:
  - Click place → PlaceDetailScreen (full-screen)

---

## Key Implementation Details

### State Management

```kotlin
val navBackStackEntry by navController.currentBackStackEntryAsState()
val currentDestination = navBackStackEntry?.destination
```

This ensures the correct tab is highlighted based on current route.

### Padding Management

Each screen accepts optional `paddingValues`:
- When in bottom nav: Gets padding to avoid overlap
- When standalone: Uses default 0.dp padding

```kotlin
fun HomeScreen(
    onCategoryClick: (String) -> Unit,
    onPlaceClick: (Int) -> Unit,
    onSavedPlacesClick: () -> Unit,
    paddingValues: PaddingValues = PaddingValues(0.dp)
)
```

### Back Button Control

SavedPlacesScreen has conditional back button:
```kotlin
fun SavedPlacesScreen(
    onBackClick: () -> Unit,
    onPlaceClick: (Int) -> Unit,
    showBackButton: Boolean = true, // Hide when in bottom nav
    paddingValues: PaddingValues = PaddingValues(0.dp)
)
```

---

## Navigation Behavior

### Bottom Nav Click Behavior

```kotlin
onClick = {
    navController.navigate(item.route) {
        // Pop to start destination to avoid stack buildup
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true  // Save screen state
        }
        launchSingleTop = true  // Avoid duplicates
        restoreState = true     // Restore previous state
    }
}
```

**Benefits**:
- ✅ No duplicate destinations in backstack
- ✅ State is preserved when switching tabs
- ✅ Smooth transitions without recreating screens
- ✅ Single instance per tab

### Back Button Behavior

- **From CategoryList/PlaceDetail**: Returns to last bottom nav screen
- **From Bottom nav screen**: Exits app (system back)
- **Welcome → Home**: Welcome is removed from backstack

---

## Color Scheme

### Bottom Navigation Colors

```kotlin
colors = NavigationBarItemDefaults.colors(
    selectedIconColor = MaterialTheme.colorScheme.primary,      // Teal
    selectedTextColor = MaterialTheme.colorScheme.primary,      // Teal
    indicatorColor = MaterialTheme.colorScheme.primaryContainer,// Light teal
    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
)
```

### Category Colors (Explore Screen)

- **Beaches**: Blue gradient (`#4FC3F7` → `#29B6F6`) 🏖️
- **Heritage**: Orange gradient (`#FF9800` → `#FB8C00`) 🏛️
- **Wildlife**: Green gradient (`#66BB6A` → `#4CAF50`) 🦁

---

## User Experience

### Benefits of Bottom Navigation

1. **Quick Access**: Jump between main sections instantly
2. **Context Preservation**: Each tab maintains its scroll position
3. **Clear Hierarchy**: Main sections always accessible
4. **Modern Design**: Follows Material Design 3 guidelines
5. **Visual Feedback**: Selected tab is clearly highlighted

### Detail Screens (Full-Screen)

CategoryList and PlaceDetail open as full overlays:
- **Reason**: Focus user attention on specific content
- **Navigation**: Clear back button returns to previous screen
- **No distraction**: Bottom nav hidden for immersive experience

---

## Testing Checklist

- [ ] Tap Home tab - shows popular destinations
- [ ] Tap Explore tab - shows category grid
- [ ] Tap Saved tab - shows favorites
- [ ] Switch between tabs - state is preserved
- [ ] Click category - opens full-screen list
- [ ] Click place - opens full-screen detail
- [ ] Back button from detail - returns to correct tab
- [ ] Icons change when tab selected
- [ ] Indicator appears under selected tab
- [ ] Bottom bar has proper elevation/shadow

---

## Future Enhancements

Potential improvements:
- [ ] Badge on Saved tab showing count
- [ ] Swipeable tabs between Home/Explore/Saved
- [ ] Long-press gesture on nav items for shortcuts
- [ ] Animation when switching tabs
- [ ] Haptic feedback on tap
- [ ] Dynamic category icons in Explore

---

## Summary

✅ **3 Bottom Nav Tabs**: Home, Explore, Saved
✅ **Material3 NavigationBar**: Modern design
✅ **State Preservation**: Tabs remember scroll position
✅ **Flexible Architecture**: Screens work with/without bottom nav
✅ **Intuitive UX**: Clear hierarchy and navigation

The bottom navigation provides a modern, user-friendly way to navigate the Ceylon Compass app!
