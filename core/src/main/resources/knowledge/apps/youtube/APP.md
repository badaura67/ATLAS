---
name: youtube
display: YouTube
packages: ["com.google.android.youtube"]
aliases: ["YouTube", "youtube", "YT"]
sites: ["youtube.com"]
open: YouTube
description: Long-form videos, Shorts, channel subscriptions, and playlists
---
## Overview
YouTube is Google's global video streaming app, package name `com.google.android.youtube`. For website knowledge, see `youtube.com`.

## Interface
Bottom navigation typically contains five tabs: "Home", "Shorts", "+" (Create), "Subscriptions", and "You" (profile and library).
- **Home**: Top left displays the YouTube logo; top right has Cast, notification bell, search magnifying glass, and avatar. The feed mixes long-form video cards, Shorts carousels, and community posts.
- **Video Watch Page**: Top half is the video player. Below are the video title, description expand arrow, channel avatar and name, "Subscribe" button, like/dislike, share, Remix, download, and save-to-playlist buttons. Further down is the "Comments" preview card (showing total comment count and top pinned comment).
- **Shorts**: Fullscreen single-column vertical swipe feed, with like, dislike, comment, share, Remix, and rotating audio disc stacked on the right rail.
- **Mini-player**: Swiping down from a long-form watch page or pressing Back minimizes the video into a floating bar or small window at the bottom with play/pause and close buttons.

## Features
- **Handling Residual Playback State**:
  - If the app opens with a previous video still docked in the bottom or bottom-right mini-player, **do not mistake it for fullscreen playback**. To start a new search, tap the top magnifying glass directly; to dismiss the old video, tap the `×` button on the right side of the mini-player.
- **Search & Filtering**:
  - Tap the top magnifying glass to search. After entering keywords, tap the funnel/filter button in the top right to filter by "Upload date" (Last hour, Today, This week, This year), "Type" (Video, Channel, Playlist, Movie), and "Duration" (Under 4 minutes, 4-20 minutes, Over 20 minutes).
- **Playback Controls**:
  - Tap the player window to reveal the control overlay: pause/play, forward 10s, rewind 10s, previous video, and next video.
  - Tap the top-right gear icon to adjust "Quality", "Playback speed" (0.25x to 2x), "Captions (CC)", and "Loop video".
- **Engagement & Saving**:
  - Like/dislike videos, or save to existing or new "Playlists".
  - Tap the "Comments" preview area to pull up the comments drawer from the bottom, where you can post replies or like others' comments.

## Known Behaviors
- **Pre-roll & Mid-roll Ads**: Non-Premium users frequently encounter 5-15 second ads before or during videos. For skippable ads, a "Skip" button appears at the bottom right after 5 seconds—wait until it becomes clickable before tapping. Unskippable ads must play through.
- **Premium Fullscreen Prompts**: First launches or periodic sessions may show a "Try YouTube Premium" overlay; dismiss it via top-left `×` or "Not now".
- **Missing Top Bar in Shorts**: Shorts mode hides the regular search bar and top navigation bar. Tap another bottom tab or press the system Back button to exit Shorts and return to the main interface.
- **System Notification & PiP Permissions**: Leaving a playing video for the first time may trigger system-level Picture-in-Picture or notification permission prompts.
