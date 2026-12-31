---
name: discord
display: Discord
packages: ["com.discord"]
aliases: ["Discord", "discord", "DC"]
open: Discord
description: "Community voice and text chat: servers, channels, direct messages, and friends"
---
## Overview
Discord is a community communication app, package name `com.discord`. Content is organized by servers (Guilds) and channels, and it also supports direct messages (DMs) and voice calls.

## Interface
Bottom navigation typically has four tabs: "Servers", "Messages" (DMs), "Notifications", and "You" (profile). Some versions have a separate Search tab.
- **Servers and Channels Drawer**: On the left is the server rail (with the DM entry at the top, followed by joined server icons, and "+" Add plus "Discover" at the bottom). Tapping a server expands its categories and channel list (`#text channels`, 🔊 voice channels, 📢 announcements, 💬 forums).
- **Chat Screen**: The top bar shows the active channel name (`#channel-name`) or DM recipient, with a Back/drawer menu button on the left and search, notifications, and member list on the right. The bottom input bar has "+" attachments, Nitro Gift, GIF, emoji/stickers, and the text input "Message #...".
- **Messages (DM) Page**: Features search and a "New Message" button at the top, showing friends' online status and recent DM conversations.

## Features
- **Check Current Location (Avoid Stale State)**:
  - Opening the app often restores the last screen you left (such as a deep channel, thread, or DM inside a specific server).
  - **Do not post unrelated messages or run unrelated searches in whatever channel is currently open.** Switch to the bottom "Messages" tab before sending a DM, or tap the top-left Back/drawer button to return to the server list before switching servers.
- **Find and Send Channel Messages**:
  - Select a text channel from the server's channel list.
  - Type text into the bottom input box and tap Send. To reply to a specific message, long-press it and choose "Reply".
- **Search Scope Differences**:
  - The search bar at the top of a channel defaults to searching within the current channel (`in:#...`) or current server.
  - To search globally for users or servers, use the Search/Discover entry in the bottom navigation.
- **Voice Channels**: Tapping a voice channel opens a preview panel; tap "Join Voice" to connect. A persistent green call bar stays at the top—tap the hang-up icon on the top right to disconnect.

## Known Behaviors
- **State Persistence**: Reopening the app leaves you in the last visited channel. Before starting a new task, check the top title and top-left Back button and navigate back to the top level if needed.
- **Read-Only Channels**: In read-only channels (such as announcements or rules), the bottom input turns into a grayed-out "You do not have permission to send messages in this channel". Do not try to type there.
- **Slowmode**: A countdown timer appears below the input box; consecutive messages cannot be sent until it hits zero.
- **New Server Rules Verification**: After joining a new server, the bottom bar often prompts "Complete a few steps before you can talk". Tap "Complete" and accept the rules to unlock messaging.
- **Forums and Threads**: In forum channels, tap a specific post topic first before replying inside it.
- **Full-Screen Media/File Picker**: When "+" opens the media picker, pressing Back usually closes the picker first.
