# Adding Accurate Destination Images to CeylonCompass

This guide explains how to add accurate images for Sri Lankan destinations to your CeylonCompass app.

## Current Status

Your app currently uses placeholder image URLs from Picsum (`https://picsum.photos/seed/...`). These are random photos and don't accurately represent the actual Sri Lankan destinations.

## Recommended Approach: Add Local Drawable Resources

### Step 1: Download Accurate Destination Images

Download high-quality images for each destination:

1. **Sigiriya Rock Fortress** - Ancient rock fortress and UNESCO World Heritage site
2. **Ella Rock** - Mountain hiking destination with tea plantations
3. **Mirissa Beach** - Golden sand beach with turquoise waters
4. **Galle Fort** - Dutch colonial fortress
5. **Yala National Park** - Wildlife sanctuary (leopards and elephants)
6. **Unawatuna Beach** - Bay with calm waters and reef
7. **Udawalawe National Park** - Elephant habitat
8. **Arugam Bay** - Surfing destination

**Free Image Sources:**
- Unsplash.com (free high-quality photos)
- Pexels.com (free stock photos)
- Pixabay.com (free images)

Search for each destination name + "Sri Lanka" to get accurate photos.

### Step 2: Add Images to Drawable Folder

1. Place downloaded images in: `app/src/main/res/drawable/`
2. Rename files to follow Android naming conventions (lowercase, no spaces):
   - `sigiriya_rock_fortress.jpg`
   - `ella_rock.jpg`
   - `mirissa_beach.jpg`
   - `galle_fort.jpg`
   - `yala_national_park.jpg`
   - `unawatuna_beach.jpg`
   - `udawalawe_national_park.jpg`
   - `arugam_bay.jpg`

3. Recommended image size: 800x600 pixels or larger
4. Format: JPG or WebP (WebP recommended for smaller file size)

### Step 3: Update TravelPlace Model

Modify `TravelPlace.kt` to support both URL and drawable resource:

\`\`\`kotlin
data class TravelPlace(
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val imageUrl: String, // Keep for backward compatibility
    @DrawableRes val imageRes: Int? = null, // Add this field
    val rating: Double,
    val category: String
)
\`\`\`

### Step 4: Update FakeData with Drawable Resources

Update `FakeData.kt`:

\`\`\`kotlin
import com.example.ceyloncompass.R

val sriLankanPlaces = listOf(
    TravelPlace(
        id = 1,
        name = "Sigiriya Rock Fortress",
        description = "...",
        location = "Matale District, Central Province",
        imageUrl = "https://picsum.photos/seed/sigiriya/800/600", // Fallback
        imageRes = R.drawable.sigiriya_rock_fortress, // Primary
        rating = 4.8,
        category = "Heritage"
    ),
    // ... repeat for all places
)
\`\`\`

### Step 5: Update AsyncImage Usage

Modify screens to use drawable resource with URL fallback:

\`\`\`kotlin
AsyncImage(
    model = place.imageRes ?: place.imageUrl, // Try drawable first, then URL
    contentDescription = place.name,
    modifier = Modifier.fillMaxSize(),
    contentScale = ContentScale.Crop
)
\`\`\`

## Alternative Approach: Use Better Online URLs

If you prefer to continue using URLs instead of local resources:

### Option 1: Use Specific Unsplash URLs

Replace the placeholder URLs in `FakeData.kt` with actual Unsplash photo IDs for Sri Lankan destinations:

\`\`\`kotlin
// Sigiriya
imageUrl = "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800&q=80"

// Ella / Tea Country
imageUrl = "https://images.unsplash.com/photo-1580408165845-ddc0f06f5b9b?w=800&q=80"

// Beach (generic tropical beach for Mirissa)
imageUrl = "https://images.unsplash.com/photo-1559827260-dc66d52bef19?w=800&q=80"
\`\`\`

### Option 2: Use Lorem Picsum with Better Seeds

Already implemented in your current code. The seed-based approach ensures consistent images:

\`\`\`kotlin
imageUrl = "https://picsum.photos/seed/sigiriya/800/600"
\`\`\`

## Food Spot Images

Similarly update food spot images in `FakeData.kt`:

1. **Ministry of Crab** - Sri Lankan crab dishes
2. **The Lagoon** - Seafood restaurant
3. **Upali's** - Sri Lankan rice and curry
4. **Galle Fort Hotel Restaurant** - Colonial dining
5. **Hela Bojun** - Street food
6. **The Empire Café** - Colonial café

## Testing

After adding images:

1. Clean and rebuild the project: `Build > Clean Project` then `Build > Rebuild Project`
2. Run the app on an emulator or device
3. Navigate through Home, Explore, and categories to verify all images load correctly
4. Check the Detail screens for each destination

## Troubleshooting

### Images not showing:
- Ensure image files are in the correct `drawable` folder
- Check file names match exactly (case-sensitive on some systems)
- Verify R.drawable.* references are correct
- Clean and rebuild the project

### Images too large:
- Compress images using tools like TinyPNG or ImageOptim
- Use WebP format for better compression
- Target dimensions: 800x600 or 1024x768

### URL images not loading:
- Check internet permissions in AndroidManifest.xml
- Verify Coil dependency is properly configured
- Test URLs in a browser first

## Resources

- **Coil Documentation**: https://coil-kt.github.io/coil/
- **Android Image Resources Guide**: https://developer.android.com/training/displaying-bitmaps
- **Free Image Sources**: Unsplash, Pexels, Pixabay

---

For immediate testing, the app currently uses Picsum placeholders which will show consistent random images for each destination.
