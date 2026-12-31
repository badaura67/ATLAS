---
name: instagram
display: Instagram
packages: ["com.instagram.android"]
aliases: ["Instagram", "instagram", "IG", "ins"]
sites: ["instagram.com"]
open: Instagram
pace: careful
description: "Photo and Reels short-video social app: feed, stories, explore, and direct messages"
---
## Overview
Instagram is a global photo and short-video social platform app, package name `com.instagram.android`. See `instagram.com` for website knowledge. Because the platform enforces strict anti-automation limits, keep actions moderately paced (`pace: careful`).

## Interface
The bottom navigation has five tabs: "Home" (Feed), "Search and Explore" (Explore), "+" (Create), "Reels", and "Profile".
- **Home (Feed)**: Top left shows the Instagram logo; top right has Notifications (heart) and Direct Messages (paper airplane / Messenger icon). Below is the horizontal Stories avatar bar above the single-column photo/video feed.
- **Post Card**: Top row shows author avatar, username, location, and three-dot menu; middle shows a single photo, multi-photo Carousel (dot indicators underneath), or video; below are Like (heart), Comment (bubble), Share (paper airplane), and Save (bookmark), followed by like count, Caption, and "View all X comments".
- **Explore Page**: Grid of trending photos and short videos with a global search bar at the top.
- **Reels Screen**: Full-screen vertical video feed with Like, Comment, Share, Save, and original audio controls stacked on the right.
- **Direct Messages (DM)**: Opened from the paper airplane icon at the top right of the Home tab; shows recent conversation threads, active follower bubbles, and a search bar.

## Features
- **Avoid Stale State and Return Up the Stack**:
  - When reopening the app inside full-screen Reels playback or a deep DM thread, the bottom navigation bar may be hidden. Tap the top-left Back arrow "<-" or press system Back to return to the Home feed.
- **Browse Stories**:
  - Tap a profile circle to open Stories. Each frame advances automatically after a few seconds; tap the right half of the screen to skip forward, tap the left half to go back, or swipe down from the top to close.
- **Browse Multi-Photo Carousels**:
  - On Carousel posts with dot indicators, **swipe left horizontally** across the media area to view subsequent photos or videos.
- **Interact and Comment**:
  - Double-tap the image or tap the heart icon to like. Tap the comment bubble to open the comment sheet, type a reply in the bottom input, and tap "Post".

## Known Behaviors
- **Screenshot Protection and Black Screens (`FLAG_SECURE`)**:
  - Most regular feed and public post screens render normally in screenshots on most devices, so screenshot capture and visual inspection can proceed as usual.
  - However, in DM Vanish Mode, View Once media, or strict privacy modes on some devices, the system enables `FLAG_SECURE`, causing screenshots to appear completely black.
  - **Do not treat a black screenshot as a crash or freeze**: switch to reading accessibility text nodes (`interfaces`) to inspect UI elements and text, or press Back to leave the protected screen. Screenshotting View Once media inside DMs may also notify the other user, so avoid it unless necessary.
- **Rate Limiting (`pace: careful`)**: Rapid liking, fast repeated scrolling, or sending many DMs in a short time triggers "Try Again Later" action blocks. Leave pauses between actions.
- **DM Entry Is Not in the Bottom Bar**: Instagram has no standalone DM tab in the bottom navigation; DMs are fixed at the top right of the Home tab. If you are on another tab, switch to the first "Home" tab first to reach DMs.
- **Save Login Info and Contact Sync Prompts**: After login or updates, full-screen prompts such as "Save your login info?" or "Find Facebook friends" often appear; tap "Not Now" to dismiss.
- **Full-Screen Post Composer**: Tapping the center "+" opens the full-screen camera or gallery picker; tap the top-left "X" to cancel and exit.
