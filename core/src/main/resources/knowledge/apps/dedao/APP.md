---
name: dedao
display: Dedao
packages: ["com.luojilab.player"]
aliases: ["Dedao", "dedao", "Dedao App"]
sites: []
open: Dedao
description: Knowledge courses, audiobooks, e-books, and a learning community
---
## Overview
Dedao is a knowledge-learning app, package name `com.luojilab.player`. It offers paid courses, audiobooks, e-books, livestreams, and a learning community.

## Interface
Bottom tabs: Home, Listen & Read, Knowledge City, Study, and Profile on the far right (displays "Not logged in" when signed out). Most tabs have a search bar at the top with points, recent study, messages, or settings icons on the right.
- **Home**: To the right of the search bar are Growth Tasks/Points Exchange, Recent Study, and Message Center. Below are channels such as Recommended, Courses, Long Talks, and AI Learning Circle (sometimes with event channels). The Recommended feed has promo banners, a row of shortcuts (Dedao Rankings, Dedao Courses, Listen & Read, Dedao Points, All Categories, etc.), featured columns, and livestream previews.
- **Listen & Read**: Top tabs include My Membership, Audiobooks, and E-books. Content features an audiobook membership banner, new releases, expert book talks, featured classics, knowledge maps, category shortcuts, followed by Daily New Releases and Major New Books.
- **Knowledge City**: Community feed split into Video, Following, and Recommended. Each post shows the author, timestamp, body text (expandable via "Expand"), repost, comment, like, and share actions.
- **Study**: Your personal learning content; when signed out, it only displays "Log In / Sign Up".
- **Profile**: Avatar (tap to log in/sign up), credits, today's study time, badges, and certificates; "My Account" (account balance, coupons, orders, cart, memberships, event tickets, points); "My Content" (notes, recent study, downloads, favorites/lists, subscription notifications); and Invite Friends. The gear icon at top right opens Settings.

## Features
- **Search**: Tap the top search bar to open. Contains an input box, voice button, and "Cancel", followed by search history (with delete), and ranking tabs for Hot Searches, Discover, Courses, Audiobooks, and E-books.
- **Settings**: Account/Binding Settings, Address Management, Security Center, Identity Verification, Privacy Settings, Background Playback Optimization, Dark Mode, Notifications, Quick Notes, App Update, Add Home Screen Widget, Release Notes, Clear Cache, and About Us.

## Known Behaviors
- When signed out, launching first opens the phone login page (SMS code, password login, WeChat login); tapping Back at top left skips it so you can browse without signing in.
- Full-screen promotional ads frequently pop up after launch, with an unlabeled close button at the bottom (resource ID `close`).
- The first time you switch to certain tabs, onboarding tooltips (e.g., showing where Recent Study moved) may block taps; dismiss the tooltip before switching.
- Suggested terms in the search bar rotate, causing the element's label to change—tapping by element can trigger a stale-element error, so tap by coordinates instead.
- Top-right icons (points, recent study, settings) mostly lack text labels and only expose resource IDs, such as `settingImageView` for Settings.
- The active bottom tab cannot be determined from the accessibility tree alone; inspect the screenshot.
