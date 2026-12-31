---
name: toutiao
display: Toutiao
packages: ["com.ss.android.article.news"]
aliases: ["Toutiao", "toutiao"]
sites: []
open: Toutiao
description: News feed, short videos, and shopping mall
---
## Overview
Toutiao is a news and information app, package name `com.ss.android.article.news`. It features an article/image feed, vertical short videos, and an in-app mall.

## Interface
Bottom tabs: Home, Video, center `+` (Post), Mall, and rightmost Profile (labeled "Not signed in" when logged out).
- **Home**: Top has a search bar (rotating through trending search terms) and "Doubao AI" on the right. Below is a channel bar: Following, Recommended, Hot List, Discover, Local City, Video, etc., with a "Listen toggle" at the far right. The feed shows articles with title, source, and comment count.
- **Video**: Fullscreen vertical videos navigated by swiping up/down. The top bar has search, channels (Following, Featured, Recommended, Short Dramas), post, and more menu. The right rail has creator avatar (with follow), like, comment, save, and share.
- **Mall**: Top channels are Live, Mall, and National Subsidies. Below are the product search bar, shortcuts for Cart, My Orders, Check-In, Coupons, Followed Stores, and Shopping Messages, followed by a product feed.
- **Profile**: When logged out, tapping opens the sign-in screen with "Settings" in the top right.

## Features
- **Search**: Tap the Home search bar to enter. The top row has Back, input field, camera icon, and "Search" button. Below are recommended keywords, search history (with delete), "Suggested Searches", "Toutiao Hot List", and "Movie & TV Trending". At the bottom are toggles for "AI Search", "Voice Search", and "Incognito Search Mode".
- **Settings**: Includes Scan QR, Privacy Settings, Dark Mode, Senior Mode, Font Size, Article Swipe Mode, Auto Reading Mode, Clear Cache, Audio Settings, Playback & Network Settings, Push Notifications, and Safe Browsing. Accessible from the top right of the sign-in screen when logged out.

## Known Behaviors
- When launched signed out, a login page appears ("One-tap Login" via Douyin, plus "Other Login Methods"). Tap "Close" in the top left to dismiss it; Home and Video remain browsable without signing in.
- On launch, an in-app notification prompt may appear asking whether to allow Toutiao to send notifications, with buttons "Always Allow" and "Not Now".
- The accessibility label of the search bar reflects the currently rotating hot keyword, not user input. The input box on the search page also pre-fills a suggested keyword.
- In the Home feed, article titles are often split into one element per character; the full title string sits on the outer clickable parent container.
- Entering the Mall may trigger a large check-in cash popup ("Link Douyin to claim") with an `×` close button underneath; this popup is unreadable in the element tree.
- The Mall screen's element tree exposes mostly only the top channels and bottom tabs; the search bar, shortcuts, and products must be read visually. When logged out, product prices are partially hidden with a bottom prompt reading "Sign in to view price".
