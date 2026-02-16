# Quick Start - Adding Real Images to CeylonCompass

## 🚀 Super Quick Method (3 Steps)

### Step 1: Download Images (Automatic)
```bash
# Just double-click this file:
download_images.bat
```

This will automatically download 14 images (8 destinations + 6 food spots) to your drawable folder.

### Step 2: Update the Code

Add this import to `FakeData.kt`:
```kotlin
import com.example.ceyloncompass.R
```

Change each `imageUrl` line to use local resources:
```kotlin
// Before:
imageUrl = "https://picsum.photos/seed/sigiriya/800/600",

// After:
imageUrl = "sigiriya_rock_fortress", // Can be used as fallback
imageRes = R.drawable.sigiriya_rock_fortress, // Add this new line
```

### Step 3: Update TravelPlace Model

In `TravelPlace.kt`, add the imageRes field:
```kotlin
import androidx.annotation.DrawableRes

data class TravelPlace(
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val imageUrl: String,
    @DrawableRes val imageRes: Int? = null, // Add this line
    val rating: Double,
    val category: String
)
```

### Step 4: Update All Screens

In all screen files that use `AsyncImage`, change:
```kotlin
// Before:
AsyncImage(
    model = place.imageUrl,
    contentDescription = place.name,
    ...
)

// After:
AsyncImage(
    model = place.imageRes ?: place.imageUrl, // Try drawable first, fallback to URL
    contentDescription = place.name,
    ...
)
```

Files to update:
- `HomeScreen.kt`
- `PlaceDetailScreen.kt`
- `SavedPlacesScreen.kt`
- `CategoryListScreen.kt`
- `FoodSpotsScreen.kt`

## 🎨 Current Status (No Action Needed)

Your app already works with placeholder images!
- All image URLs updated to use consistent placeholders
- Images will load from Picsum (internet required)
- Perfect for development and testing

## 📸 Image Filenames Reference

### Destinations
- `sigiriya_rock_fortress.jpg`
- `ella_rock.jpg`
- `mirissa_beach.jpg`
- `galle_fort.jpg`
- `yala_national_park.jpg`
- `unawatuna_beach.jpg`
- `udawalawe_national_park.jpg`
- `arugam_bay.jpg`

### Food Spots
- `ministry_of_crab.jpg`
- `the_lagoon.jpg`
- `upalis.jpg`
- `galle_fort_hotel.jpg`
- `hela_bojun.jpg`
- `empire_cafe.jpg`

## 📂 Where Files Go

All images go here:
```
app/src/main/res/drawable/
```

## ✅ That's It!

After updating:
1. Clean & Rebuild project (Build > Clean Project, Build > Rebuild Project)
2. Run the app
3. Enjoy your beautiful Sri Lankan destination images!

---

**Need more help?** Check `IMAGE_GUIDE.md` for detailed instructions.
