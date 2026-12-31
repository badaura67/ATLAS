---
name: spotify
display: Spotify
packages: ["com.spotify.music"]
aliases: ["Spotify", "spotify"]
open: Spotify
description: "Music and podcast streaming: track playback, playlists, search, and library"
---
## Overview
Spotify is a music and podcast streaming app, package name `com.spotify.music`. It supports global tracks, albums, custom and curated playlists, and podcasts.

## Interface
Bottom navigation typically has three tabs: "Home", "Search", and "Your Library" (some versions have four, adding "Create").
- **Home**: Top left has the avatar (settings and profile), center has "All", "Music", and "Podcasts" filter pills. The main area shows a grid of recently played albums/playlists and a personalized recommendation feed.
- **Search**: Top has the "What do you want to listen to?" search bar; tapping it opens the text input screen. Below are browse category tiles (Pop, Podcasts, Charts, etc.).
- **Your Library**: Top pills filter by "Playlists", "Podcasts", "Artists", and "Albums", showing Liked Songs, custom playlists, and followed podcasts. The top-right `+` button creates a new playlist.
- **Mini-Player Bar**: Floats above the bottom navigation bar, displaying current cover art, track title, artist, and play/pause button.
- **Fullscreen Player**: Large cover art on top, song/artist name and plus/heart save icon in the middle, and progress bar, shuffle, previous, play/pause, next, and repeat icons below. Swipe up to expand live synced lyrics.

## Features
- **Preventing Fullscreen Overlay Obstruction**:
  - If the fullscreen player was open when the app was last closed, reopening may land directly on the fullscreen cover view, **covering the bottom navigation bar**. Tap the top-left downward collapse arrow `v` or swipe down from the top first to shrink it into the mini-player bar so Search and Your Library become visible.
- **Targeted Search & Playback**:
  - Enter a song or artist name in Search. On the results page, use the top filter pills ("Songs", "Artists", "Playlists", "Albums") to avoid tapping the wrong item type in mixed results.
  - Tap an artist to open their artist page, which lists "Popular" top tracks at the top.
- **Managing Playlists & Likes**:
  - Tap the three-dot menu beside a track to "Add to playlist", "Add to Liked Songs", "View artist", or "View album".
  - In "Your Library", tap `+`, enter a playlist name, and tap "Create" to make a new playlist.
- **Device Connect**: The device icon (speaker/monitor) on the mini-player or fullscreen player switches audio output between this phone, Bluetooth headphones, and Wi-Fi speakers.

## Known Behaviors
- **Free Tier Restrictions**: On mobile, Free accounts tapping a track usually play in "Shuffle" mode rather than playing an arbitrary non-recommended track directly. Hourly skips are capped (typically 6 per hour), after which the Next button becomes grayed out.
- **Audio/Video Ads**: Free accounts receive unskippable fullscreen ads between skips or during playback; scrubbing is disabled while ads play.
- **Premium Upgrade Prompts**: Fullscreen promos such as "Try 1 month free" or "Upgrade to Premium" appear frequently; dismiss them via the top-right `×` or bottom "Not now / Skip" button.
- **Offline Downloads**: Downloading songs/playlists for offline listening requires Premium; on Free accounts the download toggle is disabled or triggers a paywall prompt.
