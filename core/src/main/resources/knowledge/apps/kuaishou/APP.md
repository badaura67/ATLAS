---
name: kuaishou
display: Kuaishou
packages: ["com.smile.gifmaker"]
aliases: ["Kuaishou", "kuaishou", "Kwai", "kwai"]
sites: []
open: Kuaishou
pace: careful
description: Short videos, livestreams, direct messages, and Kuaishou Shop
---
## Overview
Kuaishou is a short-video and livestreaming app, package name `com.smile.gifmaker`. It also includes a shopping mall (Kuaishou Shop) and direct messaging.

## Interface
Bottom tabs: Home, Featured, center "Shoot", Messages, and Me.
- **Home**: Top left has the Sidebar button; the center lists channels including Mall, Following, Discover, Local, and Trending (with an edit-channels button on the right); top right has Search ("Find"). Feeds like Discover display two-column video cards.
- **Featured**: Full-screen vertical video feed; swipe up/down to switch videos. The right side stacks author avatar ("Follow"), Like, Comment, Save, Share, and spinning music disc; the bottom shows the author name and caption.
- **Messages**: Top row shows frequent contacts, followed by New Followers, Interaction Messages, DM conversation list, and "People You May Know".
- **Me**: Profile info and Follower/Following/Like counts; shortcuts for Kuaishou Shop, Frequently Watched, Group Buying, Offline Mode, etc.; tabs for Posts, Private, Recommended, Saved, and Liked. Top right has Search and the Sidebar button.

## Features
- **Search**: Tap "Find" at the top right of the Home tab. Top bar has Back, input box, and "Search"; below are search history (with delete), "Search Discovery", and "People to Watch" (with "Refresh"), followed by rankings such as Trending, Top People, Live Rankings, and Shopping Rankings.
- **Home Sidebar**: Scan, Kuaishou Shop, Task Center; System Messages; Common Features (History, Offline Mode, Settings, My Wallet, Drafts); and Tools & Services (Official Support, Youth Mode, Content Preferences, Watch Later, etc.).
- **"Me" Page Sidebar**: My Wallet, My Group Chats, Cart, QR Code, Scan, Share Profile, Offline Mode, and Watch Later, with "Manage Profile" and "Settings" at the bottom.
- **Settings**: Account (Bind Phone Number, Account & Security, Privacy Settings), General (General Settings, Add Widget, Notification Settings, Playback Settings, Block Settings, Go Live, Storage, Dark Mode), and more.

## Known Behaviors
- Launching may land directly on a full-screen video (Featured), while the accessibility tree still reports the "Home" tab as selected—verify using a screenshot.
- A floating red-packet widget (with a counter and close button) frequently sits in the top-left corner over content.
- Entering "Messages" for the first time may display a group-chat intro tooltip; tap "Got it" to dismiss.
- System Messages are located inside the Home sidebar, not inside the "Messages" tab.
- In the Home sidebar, clickable items expose accessibility names formatted as `item_<number>`, while the visible text is in a separate adjacent element.
- The search input field's accessibility label reflects the pre-filled suggested search term.
