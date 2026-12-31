---
name: google-maps
display: Google Maps
packages: ["com.google.android.apps.maps"]
aliases: ["Google Maps", "maps", "Maps"]
sites: ["maps.google.com"]
open: Google Maps
description: Map navigation, route planning, place search, and nearby discovery
---
## Overview
Google Maps is Google's mapping and navigation app, package name `com.google.android.apps.maps`. See `maps.google.com` for website knowledge. It offers global map browsing, place search, multi-modal route planning, and live turn-by-turn voice navigation.

## Interface
At the top is the global search bar ("Search here"), with microphone and account avatar icons on the right. Below it are quick category chips (Restaurants, Gas, Groceries, Coffee, Hotels, etc.).
- **Map Controls**: Top right has the Layers button (Default, Satellite, Terrain, Transit, Traffic); middle-lower right has the compass and the "Recenter / My location" target icon.
- **Bottom Navigation**: Contains "Explore", "Go", "Saved", "Contribute", and "Updates".
- **Place Details Sheet**: Tapping a map pin or selecting a search result slides up a half-screen card showing the place name, rating and review count, open/closed status, category, Directions, Start, Call, Save, and Share. Drag upward to expand detailed opening hours, website, menu, user photos, and popular times.
- **Route Planning Panel**: Top has two inputs (origin defaults to "Your location", destination is the target place); below are travel mode icons (Driving, Transit, Walking, Rideshare, Cycling). Each mode shows recommended routes, estimated duration, distance, and traffic colors (green clear, yellow slow, red congested).
- **Turn-by-Turn Navigation**: Tapping the green "Start" button opens full-screen dark HUD navigation showing the next turn arrow and distance at the top, remaining time, ETA, and distance at the bottom, and mute, route search, and a red "Exit (X)" button on the right.

## Features
- **Clear Stale Sheets and Overlays**:
  - If the app reopens on a previous place card or route panel covering the map, tap the top-left Back arrow "<-" or drag the top handle of the half-screen sheet downward to collapse it and return to global search.
- **Place Search and Details**:
  - Type a business name, building, or full address into the search bar and tap the target match in the dropdown list.
  - To inspect full opening hours or phone number, swipe up to expand the place details sheet and tap the "Hours" dropdown arrow to view Monday-Sunday hours.
- **Multi-Modal Route Comparison**:
  - Tap the blue "Directions" button to open route planning, then switch between Transit, Walking, or Driving icons as needed.
  - In Transit mode, tap a route option to expand detailed transfer stops, departure times, walking directions, and fare info.
- **Start and Stop Navigation**:
  - Tap "Start" for live guidance; if you only need written turn instructions without starting navigation, tap "Steps" to view the full step-by-step list.
  - **Exit Navigation**: On the HUD screen, tap the bottom-left or bottom-right "X" button and confirm "Exit navigation". Never perform unrelated tasks while still inside active navigation.

## Known Behaviors
- **Location Permission and GPS Prompts**: When precise location is not granted or system GPS is off, a system dialog asking you to turn on device location often appears; tap "OK" or "While using the app".
- **Overlapping Map Pins and Multiple Results**: Searching dense commercial areas shows multiple red pins; swipe left or right across the bottom card to cycle through results.
- **Offline Map Prompts**: During unstable connectivity or initial long-distance routing, an "Offline maps" download prompt may appear; tap "Not now" / "Later" to skip.
