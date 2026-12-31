---
name: tiktok
display: TikTok
packages: ["com.zhiliaoapp.musically"]
aliases: ["TikTok", "tiktok"]
open: TikTok
pace: careful
description: "Short video and live social platform: recommendation feed, creation, search, and direct messages"
---
## Overview
TikTok is a globally popular short-video and livestream social app, package name `com.zhiliaoapp.musically`. It is the international counterpart to Douyin. Because it employs strict anti-automation risk controls, browsing actions should maintain a measured pace (`pace: careful`).

## Interface
Bottom navigation contains five tabs: "Home", "Friends", "+" (Create), "Inbox", and "Profile".
- **Home**: Top center switches between "For You", "Following", "Friends", and "LIVE"; top right has the search magnifying glass. The main canvas is a single-column fullscreen vertical video feed.
- **Right Interaction Rail**: Stacked top to bottom are the creator avatar (with a red follow `+` badge), heart Like icon (with like count), bubble Comment icon (with comment count), yellow bookmark Save icon, Share arrow (repost, DM, copy link), and rotating vinyl sound disc at the bottom right.
- **Search**: Accessed via the top-right magnifying glass on Home; supports filtering by "Top", "Users", "Videos", "Sounds", "LIVE", and "Hashtags".
- **Inbox**: Top section displays DM chat threads and active contacts; below are system notifications and activity alerts (likes, comments, new followers).

## Features
- **Fullscreen Swipe Browsing & Pacing**:
  - Swipe up to advance to the next recommended video; swipe down to revisit the previous one.
  - Tap anywhere on the screen to pause or resume playback.
- **Interactions & Reading Comments**:
  - Double-tap the video or tap the right-side heart icon to like.
  - Tap the comment bubble to open the half-screen comment drawer from the bottom; scroll through top comments, like comments, or type in the bottom "Add comment..." box to reply. Swipe the drawer down or tap top-left `×` to dismiss.
- **Following Creators & Sounds**:
  - Tap the `+` badge below the creator avatar to follow directly, or tap the avatar/username to open their profile and browse all posted and pinned videos.
  - Tap the rotating vinyl disc in the bottom right to open the Sound page and view other popular videos using the same background audio.

## Known Behaviors
- **Risk Controls & Rapid-Swipe Throttling**: Rapidly flipping pages or clicking repeatedly within a short window can trigger scroll freezes or puzzle CAPTCHA challenges. Always respect `pace: careful`.
- **Forced Sign-In / Sign-Up Gate**: After browsing several videos while signed out, a non-skippable fullscreen "Log in to TikTok" prompt frequently appears (supporting Google, Facebook, or phone login).
- **Livestreams Mixed into Feed**: Active livestreams occasionally appear inside the For You feed (marked with a red "LIVE" badge and a layout different from standard short videos); swipe up to skip past them.
