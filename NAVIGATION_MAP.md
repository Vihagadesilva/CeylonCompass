# Ceylon Compass - App Navigation Map

## Complete Navigation Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     WELCOME SCREEN                          │
│  ┌──────────────────────────────────────────────────────┐   │
│  │                                                      │   │
│  │         🇱🇰 Explore Sri Lanka 🇱🇰                     │   │
│  │                                                      │   │
│  │         Discover the Pearl of                       │   │
│  │         the Indian Ocean                            │   │
│  │                                                      │   │
│  │       ┌────────────────────────┐                    │   │
│  │       │    Get Started  →      │                    │   │
│  │       └────────────────────────┘                    │   │
│  │                                                      │   │
│  └──────────────────────────────────────────────────────┘   │
└──────────────────────┬──────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                   MAIN SCREEN                               │
│                (With Bottom Navigation)                      │
│                                                             │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                                                     │   │
│  │  ┌──────────┐   ┌──────────┐   ┌──────────┐       │   │
│  │  │   🏠     │   │   🧭     │   │   ❤️     │       │   │
│  │  │  HOME    │   │ EXPLORE  │   │  SAVED   │       │   │
│  │  └────┬─────┘   └────┬─────┘   └────┬─────┘       │   │
│  │       │              │              │              │   │
│  └───────┼──────────────┼──────────────┼──────────────┘   │
│          │              │              │                  │
├──────────┼──────────────┼──────────────┼──────────────────┤
│  Bottom Navigation Bar (Always Visible)                   │
│  ┌────────────┬────────────┬────────────┐                 │
│  │   🏠 Home  │ 🧭 Explore │  ❤️ Saved  │                 │
│  └────────────┴────────────┴────────────┘                 │
└─────────────────────────────────────────────────────────────┘
         │              │              │
         │              │              │
    ┌────▼───┐     ┌────▼───┐     ┌───▼────┐
    │        │     │        │     │        │
    │  (1)   │     │  (2)   │     │  (3)   │
    │  HOME  │     │ EXPLORE│     │ SAVED  │
    │ SCREEN │     │ SCREEN │     │ SCREEN │
    │        │     │        │     │        │
    └────┬───┘     └────┬───┘     └───┬────┘
         │              │              │
         │              │              │
         └──────┬───────┴────────┬─────┘
                │                │
                ▼                ▼
    ┌───────────────────────────────────────┐
    │  FULL SCREEN DESTINATIONS             │
    │  (No Bottom Nav)                      │
    │                                       │
    │  ┌─────────────────────────────┐     │
    │  │  CATEGORY LIST SCREEN       │     │
    │  │  (Beaches/Heritage/Wildlife)│     │
    │  └──────────┬──────────────────┘     │
    │             │                         │
    │             ▼                         │
    │  ┌─────────────────────────────┐     │
    │  │  PLACE DETAIL SCREEN        │     │
    │  │  (Full info + Book Now)     │     │
    │  └─────────────────────────────┘     │
    └───────────────────────────────────────┘
```

---

## (1) HOME SCREEN

```
┌─────────────────────────────────────┐
│  Ceylon Compass               ❤️    │  TopAppBar
├─────────────────────────────────────┤
│                                     │
│  Categories                         │  Header
│                                     │
│  ┌─────┐  ┌─────┐  ┌─────┐        │  Horizontal
│  │Beach│  │Herit│  │Wild │        │  Scroll
│  │ es  │  │ age │  │life │        │
│  └─────┘  └─────┘  └─────┘        │
│                                     │
│  Popular Destinations               │  Header
│                                     │
│  ┌─────────────────────────────┐   │
│  │ 🖼️ Sigiriya Rock      [Heritage]│
│  │    ⭐ 4.8  Matale             │   │  Vertical
│  └─────────────────────────────┘   │  Scroll
│  ┌─────────────────────────────┐   │
│  │ 🖼️ Mirissa Beach     [Beaches]│
│  │    ⭐ 4.7  Southern          │   │
│  └─────────────────────────────┘   │
│                                     │
├─────────────────────────────────────┤
│  🏠 Home  │ 🧭 Explore │ ❤️ Saved  │  Bottom Nav
└─────────────────────────────────────┘
```

---

## (2) EXPLORE SCREEN

```
┌─────────────────────────────────────┐
│  Explore Sri Lanka                  │  TopAppBar
├─────────────────────────────────────┤
│                                     │
│  Choose a category to explore       │
│                                     │
│  ┌──────────┐  ┌──────────┐        │
│  │ 🏖️      │  │ 🏛️      │        │  2-Column
│  │ Beaches  │  │ Heritage │        │  Grid
│  │ 3 places │  │ 3 places │        │
│  └──────────┘  └──────────┘        │
│                                     │
│  ┌──────────┐                       │
│  │ 🦁      │                       │
│  │ Wildlife │                       │
│  │ 2 places │                       │
│  └──────────┘                       │
│                                     │
├─────────────────────────────────────┤
│  🏠 Home  │ 🧭 Explore │ ❤️ Saved  │  Bottom Nav
└─────────────────────────────────────┘
```

---

## (3) SAVED SCREEN

```
┌─────────────────────────────────────┐
│  ❤️ Saved Places                    │  TopAppBar
├─────────────────────────────────────┤
│                                     │
│  ┌─────────────────────────────┐   │
│  │ [IMG] Sigiriya               │   │
│  │       Matale District        │   │
│  │       ⭐ 4.8  [Heritage]   │   │  Horizontal
│  └─────────────────────────────┘   │  Cards
│                                     │
│  ┌─────────────────────────────┐   │
│  │ [IMG] Ella Rock              │   │
│  │       Ella, Uva              │   │
│  │       ⭐ 4.6  [Heritage]   │   │
│  └─────────────────────────────┘   │
│                                     │
├─────────────────────────────────────┤
│  🏠 Home  │ 🧭 Explore │ ❤️ Saved  │  Bottom Nav
└─────────────────────────────────────┘
```

---

## FULL SCREEN: Category List

```
┌─────────────────────────────────────┐
│  ← Beaches                          │  TopAppBar
├─────────────────────────────────────┤
│                                     │
│  ┌─────────────────────────────┐   │
│  │         🖼️                  │   │
│  │  Mirissa Beach               │   │
│  │  Southern Province           │   │
│  │  ⭐ 4.7                      │   │
│  └─────────────────────────────┘   │
│                                     │
│  ┌─────────────────────────────┐   │
│  │         🖼️                  │   │
│  │  Unawatuna Beach             │   │
│  │  Galle District              │   │
│  │  ⭐ 4.5                      │   │
│  └─────────────────────────────┘   │
│                                     │
│  ┌─────────────────────────────┐   │
│  │         🖼️                  │   │
│  │  Arugam Bay                  │   │
│  │  Ampara District             │   │
│  │  ⭐ 4.8                      │   │
│  └─────────────────────────────┘   │
│                                     │
└─────────────────────────────────────┘
      NO BOTTOM NAV (Full Screen)
```

---

## FULL SCREEN: Place Detail

```
┌─────────────────────────────────────┐
│ ←                                   │
│         🖼️                         │
│      HERO IMAGE                     │
│      (Full Width)                   │
│                                     │
├─────────────────────────────────────┤
│                                     │
│  Sigiriya Rock Fortress             │
│  Matale District, Central Province  │
│                                     │
│  ⭐ 4.8 / 5.0      [Heritage]      │
│                                     │
│  About                              │
│  An ancient rock fortress and       │
│  palace ruin located in the heart   │
│  of Sri Lanka. This UNESCO World    │
│  Heritage Site features...          │
│                                     │
│  ┌──────────────────────────────┐  │
│  │ Highlights                   │  │
│  │ ✓ UNESCO World Heritage Site │  │
│  │ ✓ Perfect for Photography    │  │
│  │ ✓ Local Guide Available      │  │
│  │ ✓ Family Friendly            │  │
│  └──────────────────────────────┘  │
│                                     │
│                  [💰 Book Now] ←FAB │
└─────────────────────────────────────┘
      NO BOTTOM NAV (Full Screen)
```

---

## Navigation State Flow

```
APP LAUNCH
    │
    ▼
┌──────────┐
│ Welcome  │
└────┬─────┘
     │ (Get Started)
     ▼
┌──────────────────────────┐
│  Main Screen - Home Tab  │ ←───┐
└────┬─────────────────────┘     │
     │                            │
     ├─ Tap Explore Tab ─────────┤
     ├─ Tap Saved Tab ───────────┤
     │                            │
     │ (Click Category)           │
     ▼                            │
┌──────────────┐                  │
│ Category     │                  │
│ List         │                  │
└────┬─────────┘                  │
     │ (Click Place)              │
     ▼                            │
┌──────────────┐                  │
│ Place        │                  │
│ Detail       │                  │
└────┬─────────┘                  │
     │ (Back)                     │
     └────────────────────────────┘
```

---

## Bottom Nav Behavior

### Tab Switching
```
Current: Home Tab
    │
    ▼ (Tap Explore)
Save Home State (scroll position, etc.)
    │
    ▼
Switch to Explore Tab
    │
    ▼
Restore Explore State (if previously visited)
```

### Navigation Stack Management
```
User Path: Home → Beaches → Place Detail → Back

Stack Evolution:
1. [Home]
2. [Home, CategoryList(Beaches)]
3. [Home, CategoryList(Beaches), PlaceDetail(3)]
4. [Home, CategoryList(Beaches)]  ← Back pressed
5. [Home]                          ← Back pressed
6. [Exit App]                      ← Back pressed
```

---

## Summary

**3 Levels of Navigation:**

1. **Bottom Navigation** (Persistent)
   - Home, Explore, Saved tabs
   - Always visible on main screens
   - Quick switching with state preservation

2. **Full Screen Overlays** (Temporary)
   - Category Lists
   - Place Details
   - Clear back navigation

3. **Top-Level Actions**
   - Welcome (entry point)
   - Back to system (exit)

This creates a clear, intuitive navigation hierarchy for users! 🎯
