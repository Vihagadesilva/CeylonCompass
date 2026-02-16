# Ceylon Compass - Travel Guide Sri Lanka 🇱🇰

A beautiful, modern Android mobile application built with **Kotlin** and **Jetpack Compose** that showcases Sri Lanka's top tourist destinations.

## 📱 Features

- **WelcomeScreen**: Splash-style introduction with tropical gradient background
- **HomeScreen**: Browse popular destinations and explore categories (Beaches, Heritage, Wildlife)
- **CategoryListScreen**: View filtered destinations by category
- **PlaceDetailScreen**: Detailed information about each location with ratings, descriptions, and booking options
- **SavedPlacesScreen**: View your favorite saved destinations

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material3)
- **Navigation**: androidx.navigation:navigation-compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Image Loading**: Coil
- **Design System**: Tropical color palette (Teals, Greens, Oranges)

## 📁 Project Structure

```
app/src/main/java/com/example/ceyloncompass/
├── model/
│   ├── TravelPlace.kt          # Data class for travel destinations
│   └── FakeData.kt              # Hardcoded sample data (8 Sri Lankan locations)
│
├── navigation/
│   ├── Screen.kt                # Sealed class for type-safe navigation routes
│   └── AppNavigation.kt         # NavHost setup with all screen routes
│
├── screens/
│   ├── WelcomeScreen.kt         # Splash/intro screen
│   ├── HomeScreen.kt            # Main screen with categories and destinations
│   ├── CategoryListScreen.kt   # Filtered list by category
│   ├── PlaceDetailScreen.kt    # Detailed view with booking button
│   └── SavedPlacesScreen.kt    # Favorites list
│
├── ui/theme/
│   ├── Color.kt                 # Sri Lankan tropical color palette
│   ├── Theme.kt                 # Material3 theme configuration
│   └── Type.kt                  # Typography settings
│
└── MainActivity.kt              # Main activity with navigation setup
```

## 🎨 Design Palette

### Primary Colors (Tropical Teal - Ocean)
- **TealPrimary**: `#00A693`
- **TealLight**: `#4FDCC8`
- **TealDark**: `#007566`

### Secondary Colors (Tropical Green - Nature)
- **GreenSecondary**: `#6FCF97`
- **GreenLight**: `#A8E6A1`
- **GreenDark**: `#4CAF50`

### Accent Colors (Sri Lankan Sunset Orange)
- **OrangeSunset**: `#FF6B35`
- **OrangeLight**: `#FF9A76`
- **OrangeDark**: `#E64A19`

### Neutral Colors
- **Cream**: `#FFF8E7`
- **Sand**: `#E8DCC4`
- **CharcoalGray**: `#2D3142`
- **LightGray**: `#F5F5F5`

## 🗺️ Included Destinations

The app includes 8 authentic Sri Lankan destinations:

1. **Sigiriya Rock Fortress** (Heritage) - Ancient rock fortress with stunning frescoes
2. **Ella Rock** (Heritage) - Scenic hiking destination with panoramic tea plantation views
3. **Mirissa Beach** (Beaches) - Golden sands with world-class whale watching
4. **Galle Fort** (Heritage) - 16th-century Portuguese fortress with colonial charm
5. **Yala National Park** (Wildlife) - Famous for high leopard density and diverse wildlife
6. **Unawatuna Beach** (Beaches) - Picturesque bay with calm waters for swimming
7. **Udawalawe National Park** (Wildlife) - Premier elephant observation destination
8. **Arugam Bay** (Beaches) - Top surfing destination with consistent waves

## 🚀 Getting Started

### Prerequisites
- Android Studio (Arctic Fox or later)
- Android SDK (API level 24 or higher)
- Kotlin 1.9+

### Installation

1. Clone or download this project to your local machine

2. Open the project in Android Studio

3. Sync Gradle files (Android Studio should prompt you automatically)

4. Run the app on an emulator or physical device

### Build and Run

```bash
# Build the project
./gradlew build

# Run on connected device or emulator
./gradlew installDebug
```

## 📐 Architecture

The app follows **MVVM (Model-View-ViewModel)** architecture pattern:

- **Model**: Data classes (`TravelPlace`) and data source (`FakeData`)
- **View**: Composable screens (`HomeScreen`, `PlaceDetailScreen`, etc.)
- **ViewModel**: Currently uses static data; can be extended with ViewModels for state management

## 🔄 Navigation Flow

```
WelcomeScreen
    ↓ (Get Started)
HomeScreen
    ↓ (Click Category)         ↓ (Click Saved)          ↓ (Click Place)
CategoryListScreen          SavedPlacesScreen        PlaceDetailScreen
    ↓ (Click Place)             ↓ (Click Place)              
PlaceDetailScreen           PlaceDetailScreen
```

## 🎯 Key Implementation Details

### Type-Safe Navigation

Uses sealed class for routes with parameterized navigation:

```kotlin
sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Home : Screen("home")
    data object CategoryList : Screen("category/{category}") {
        fun createRoute(category: String) = "category/$category"
    }
    data object PlaceDetail : Screen("place/{itemId}") {
        fun createRoute(itemId: Int) = "place/$itemId"
    }
    object SavedPlaces : Screen("saved")
}
```

### Image Loading

Uses **Coil** for efficient async image loading from Unsplash URLs:

```kotlin
AsyncImage(
    model = place.imageUrl,
    contentDescription = place.name,
    modifier = Modifier.fillMaxSize(),
    contentScale = ContentScale.Crop
)
```

## 🔧 Dependencies

```kotlin
// Navigation
implementation("androidx.navigation:navigation-compose:2.7.7")

// Image Loading
implementation("io.coil-kt:coil-compose:2.5.0")
```

## 📱 Permissions

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Required for loading images from remote URLs.

## 🎨 UI Highlights

- **Material3 Design System**: Modern, consistent UI components
- **Gradient Overlays**: Enhances readability on images
- **Lazy Compositions**: Efficient scrolling with `LazyColumn` and `LazyRow`
- **Responsive Cards**: Beautiful card designs with elevation and rounded corners
- **FloatingActionButton**: Prominent "Book Now" button on detail screen
- **Star Ratings**: Visual rating display with star icons
- **Category Badges**: Color-coded category indicators

## 🚧 Future Enhancements

- [ ] Implement actual ViewModel with LiveData/StateFlow
- [ ] Add Room database for favorites persistence
- [ ] Integrate real booking API
- [ ] Add search functionality
- [ ] Implement filters (price, rating, distance)
- [ ] Add map view of locations
- [ ] Include user reviews and comments
- [ ] Support multiple languages
- [ ] Add dark mode toggle
- [ ] Implement offline mode

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Development

Built by an expert Android developer specializing in Kotlin and Jetpack Compose.

---

**Explore the beauty of Sri Lanka! 🌴🌊🏔️**
