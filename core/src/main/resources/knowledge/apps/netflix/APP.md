---
name: netflix
display: Netflix
packages: ["com.netflix.mediaclient"]
aliases: ["Netflix", "netflix"]
open: Netflix
description: "Video streaming for movies and TV shows: search titles, select episodes, and manage My List"
---
## Overview
Netflix is a global movie and TV streaming app, package name `com.netflix.mediaclient`. It offers online streaming and offline downloads for movies, TV series, documentaries, and anime.

## Interface
On first launch or when switching back to the app, the "Who's watching?" profile selection screen frequently appears.
- **Home**: Persistent pill navigation at the top for "TV Shows", "Movies", and "Categories", with a cast icon and search magnifying glass on the top right. The hero banner displays a featured title; below are "Continue Watching", "Top Picks", "Today's Top 10", and "My List".
- **Bottom Navigation**: Includes "Home", "New & Hot", and "My Netflix" (which holds downloads and My List).
- **Title Details Page**: Shows a trailer or poster at the top, followed by the title, release year, maturity rating, season count, and resolution (HD/4K), then two large buttons: white "Play" and gray "Download". Lower sections contain episode listings (with a season selector dropdown), similar titles, and cast/crew info.
- **Fullscreen Player**: Tap the screen to reveal controls: center has pause/play, rewind 10s, and fast-forward 10s; below is the seek bar; the bottom toolbar provides "Lock", "Episodes", "Audio & Subtitles", "Speed" (0.5x to 1.5x), and "Next Episode".

## Features
- **Profile Selection**:
  - If the app opens on the profile picker grid, tap the target profile avatar to enter that profile's home screen. If the profile has a 4-digit PIN lock, enter the PIN on the numeric keypad to unlock it.
- **Search Titles & Genres**:
  - Tap the search magnifying glass at the top right and enter the title (Chinese or original English name), actor, or director. Results appear as a poster grid.
- **Select Episodes & Seasons**:
  - Scroll down on a series page to the "Episodes" section, tap the "Season 1" dropdown menu to switch to the target season, then tap a specific episode row to start playback.
- **Configure Audio & Subtitles**:
  - Tap "Audio & Subtitles" in the playback controls to open the selection sheet, pick the desired audio track (e.g., English 5.1) and subtitle language (e.g., Simplified Chinese), then tap Apply in the top right.

## Known Behaviors
- **Black Screen on DRM Captures (FLAG_SECURE)**: Due to digital rights management protection, the video playback area appears completely black in accessibility screenshots. **This is normal protection behavior—do not misinterpret it as a load failure or crash.** Interact with controls using the UI element tree and screen actions.
- **Exiting Playback**: While in fullscreen playback, press the system Back button or tap the top-left back arrow `←` to exit the player and return to the title details page.
- **Offline Download Limits**: Some titles lack a download button due to licensing restrictions. On cellular data, the app may display a "Wi-Fi only" download prompt as a built-in safeguard.
