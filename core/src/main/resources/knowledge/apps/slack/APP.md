---
name: slack
display: Slack
packages: ["com.Slack"]
aliases: ["Slack", "slack"]
open: Slack
description: "Workspace communication and collaboration: workspaces, channels, DMs, and thread replies"
---
## Overview
Slack is a team and enterprise workspace communication app, package name `com.Slack`. Content is isolated by Workspace and organized into public/private channels, direct messages (DMs), and threaded discussions (Threads).

## Interface
Bottom navigation typically has four tabs: "Home", "DMs", "Activity", and "You" (some versions also include Catch Up).
- **Home & Workspace Drawer**: Top left displays the active workspace icon and name (tap or swipe right to open the workspace switcher and settings). Center/right holds the search bar or magnifying glass. Below are grouped lists for Unreads, Threads, public channels (`#` prefix), private channels (lock icon 🔒 prefix), externally shared channels, and Canvases.
- **Channel Chat Screen**: Top bar shows channel name, member count, search, and headphones icon (Huddle). The message timeline occupies the middle. At the bottom is the message composer supporting quick text, `@` mentions, emoji reactions, and `+` file attachments.
- **Thread Reply Screen**: Accessed by tapping "X replies" beneath a message in a channel. The header shows "Thread" and the parent channel name, with a follow bell on the right. The bottom composer includes an "Also send to #channel" checkbox.

## Features
- **Confirm Active Workspace & Channel**:
  - Users may belong to multiple company or community workspaces. Always verify the top-left workspace avatar and current channel title after opening the app. If the target channel is in another workspace, tap the top-left avatar to open the sidebar and switch workspaces.
- **Thread Replies**:
  - Team etiquette favors replying inside threads. Long-press a message or tap its reply count below the message card to enter the Thread. Type your reply and send; unless necessary, **do not check "Also send to #channel"** to avoid cluttering the main channel.
- **Sending Messages & Formatting**:
  - The composer supports bold, italic, strikethrough, code blocks, and bulleted lists. Use `@` to mention specific members, or `@here` / `@channel` to notify everyone.
- **Search History**:
  - Global search supports filter operators such as `in:#channel` to restrict by channel, `from:@member` for a specific author, and `has:link` for messages containing links.

## Known Behaviors
- **State Persistence & Deep Threads**: Reopening the app often restores directly into a deep Thread or DM conversation instead of the Home channel list. Tap the top-left `←` arrow step by step to return upward.
- **Accidental Huddle Activation**: The headphones toggle in the top right of a channel opens a live voice Huddle immediately, activating the microphone and chiming. Do not tap it unintentionally.
- **Permissions & Archived Channels**: Channels archived by admins display "This channel is archived" (read-only) at the bottom and block new messages.
- **2FA & SSO Interception**: First-time setup or expired tokens may launch a browser or authenticator app for SSO sign-in.
