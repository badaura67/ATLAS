---
name: x
display: X
packages: ["com.twitter.android"]
aliases: ["X", "Twitter", "twitter"]
open: X
description: "Social platform: posts, trends, and direct messages"
---
## Overview
X is a social media platform, package name `com.twitter.android`. Content is organized around posts; users can follow accounts, post, repost, send DMs, and chat with Grok. The web version is `x.com`.

## Interface
Bottom navigation has five tabs: Home, Explore, Grok, Notifications, and Messages, with a floating compose-post button in the bottom right.

Home has tabs for "For you", "Following", and "Add". Each post card includes reply, repost, like, views, bookmark, and share actions. Ads labeled "Ad" appear inside the feed. The top "Show navigation drawer" button opens the drawer containing Profile, Premium, Communities, History, Lists, Spaces, Creator Studio, Automation, Settings and Privacy, Help Center, and Display.

The Explore page has a search bar at the top, followed by tabs for "Explore", "Trending", "News", "Sports", and "Entertainment". Trends are grouped by region or topic (e.g., "Business & Finance trends", "Trending in Singapore"), each with a more-options menu on the right.

Profile pages have "Posts", "Replies", "Reposts", "Videos", and "Articles" tabs, with share and edit profile actions in the top right.

## Features
- **Search**: Opened from the Explore search bar, showing recent searches and clear option. Results are organized into "Top", "Latest", "People", "Media", and "Lists", with filters for From, Date posted, Language, Post activity, Exclude replies, and Apply.
- **View Post**: Tapping a post opens the detail page with Follow button, author, post options, view count beside the timestamp, and reply, repost, like, bookmark, and share controls. The reply bar says "Post your reply" and supports photos, GIFs, or opening the full composer. A Grok "Explain this post" option also appears.
- **Create Post**: The floating button opens a fullscreen composer where you can switch accounts and set "Everyone can reply" at the top. Bottom options include photos, camera, start a Space, GIF, poll, location tagging, content disclosure, and add another post. The Post button stays disabled when content is empty.
- **Notifications**: Tabs for "All", "Mentions", and "Verified"; displays a "Notifications are disabled" banner when muted, with notification settings in the top right.
- **Messages**: The conversation list has an "All" dropdown and search at the top, and a New Message button at the bottom right. When empty, it shows "Your inbox is empty" with suggested accounts and Sync Contacts.
- **Grok**: Accessible from the bottom tab; provides a chat interface with new chat, chat history, Voice mode, and Auto mode.
- **Video**: Tapping a video opens the fullscreen player with pause, playback speed (1x), hide controls, picture-in-picture floating player, fullscreen toggle, and a bottom seek bar.

## Known Behaviors
Home feed ads display verified business badges and visually resemble regular posts. The post composer is a fullscreen page where the system Back button does not dismiss it—use the close button in the top left instead.
