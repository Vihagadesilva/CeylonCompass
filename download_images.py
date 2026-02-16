"""
Image Downloader Script for CeylonCompass App

This script helps you download accurate images for Sri Lankan destinations
and food spots from Unsplash and save them to your Android project's drawable folder.

Requirements:
- Python 3.6+
- requests library: pip install requests

Usage:
1. Install requests: pip install requests
2. Run: python download_images.py
3. Images will be saved to: app/src/main/res/drawable/
"""

import os
import requests
import sys

# Unsplash query URLs - these will redirect to appropriate images
DESTINATION_IMAGES = {
    "sigiriya_rock_fortress.jpg": "https://source.unsplash.com/800x600/?sigiriya,srilanka,rock",
    "ella_rock.jpg": "https://source.unsplash.com/800x600/?ella,srilanka,tea,mountains",
    "mirissa_beach.jpg": "https://source.unsplash.com/800x600/?beach,tropical,turquoise",
    "galle_fort.jpg": "https://source.unsplash.com/800x600/?fort,colonial,architecture",
    "yala_national_park.jpg": "https://source.unsplash.com/800x600/?leopard,safari,wildlife",
    "unawatuna_beach.jpg": "https://source.unsplash.com/800x600/?tropical,beach,palm",
    "udawalawe_national_park.jpg": "https://source.unsplash.com/800x600/?elephant,safari,wildlife",
    "arugam_bay.jpg": "https://source.unsplash.com/800x600/?surf,beach,waves",
}

FOOD_IMAGES = {
    "ministry_of_crab.jpg": "https://source.unsplash.com/800x600/?crab,seafood,gourmet",
    "the_lagoon.jpg": "https://source.unsplash.com/800x600/?seafood,restaurant,fine-dining",
    "upalis.jpg": "https://source.unsplash.com/800x600/?curry,asian,food",
    "galle_fort_hotel.jpg": "https://source.unsplash.com/800x600/?colonial,restaurant,elegant",
    "hela_bojun.jpg": "https://source.unsplash.com/800x600/?street,food,asian",
    "empire_cafe.jpg": "https://source.unsplash.com/800x600/?cafe,colonial,tea",
}

def download_image(url, filepath):
    """Download an image from URL and save to filepath"""
    try:
        print(f"Downloading {os.path.basename(filepath)}...")
        response = requests.get(url, timeout=30, allow_redirects=True)
        response.raise_for_status()
        
        with open(filepath, 'wb') as f:
            f.write(response.content)
        
        print(f"✓ Saved {os.path.basename(filepath)} ({len(response.content)} bytes)")
        return True
    except Exception as e:
        print(f"✗ Failed to download {os.path.basename(filepath)}: {e}")
        return False

def main():
    # Determine the drawable directory path
    script_dir = os.path.dirname(os.path.abspath(__file__))
    drawable_dir = os.path.join(script_dir, "app", "src", "main", "res", "drawable")
    
    # Create drawable directory if it doesn't exist
    os.makedirs(drawable_dir, exist_ok=True)
    
    print(f"CeylonCompass Image Downloader")
    print(f"=" * 50)
    print(f"Target directory: {drawable_dir}\n")
    
    # Download destination images
    print("Downloading Destination Images...")
    print("-" * 50)
    dest_success = 0
    for filename, url in DESTINATION_IMAGES.items():
        filepath = os.path.join(drawable_dir, filename)
        if download_image(url, filepath):
            dest_success += 1
    
    print()
    
    # Download food images
    print("Downloading Food Spot Images...")
    print("-" * 50)
    food_success = 0
    for filename, url in FOOD_IMAGES.items():
        filepath = os.path.join(drawable_dir, filename)
        if download_image(url, filepath):
            food_success += 1
    
    # Summary
    print()
    print("=" * 50)
    print(f"Download Complete!")
    print(f"Destinations: {dest_success}/{len(DESTINATION_IMAGES)} successful")
    print(f"Food Spots: {food_success}/{len(FOOD_IMAGES)} successful")
    print()
    print("Next Steps:")
    print("1. Review downloaded images in: " + drawable_dir)
    print("2. Replace any unsatisfactory images with your own")
    print("3. Follow IMAGE_GUIDE.md to update FakeData.kt")
    print("4. Rebuild your Android project")

if __name__ == "__main__":
    try:
        import requests
    except ImportError:
        print("Error: 'requests' library not found.")
        print("Please install it using: pip install requests")
        sys.exit(1)
    
    main()
