---
name: gmail
display: Gmail
packages: ["com.google.android.gm"]
aliases: ["Gmail", "Google Mail", "gmail"]
sites: ["mail.google.com"]
open: Gmail
description: Google's email app for sending/receiving mail, organizing by categories and labels, and meetings
---
## Overview
Gmail is Google's email app, package name `com.google.android.gm`. You can also add and manage other email accounts together.

## Interface
Bottom bar has two tabs: "Mail" and "Meet".
- **Mail**: Top left has the menu button ("Open navigation drawer"), center has the search bar ("Search in mail"), and top right has the profile avatar ("Account and settings"). The list starts with the active inbox name (e.g., "Primary"), followed by summary rows for categories like "Updates" and "Promotions" (with unread counts), then individual emails. A "Compose" button sits at the bottom right.
- **Navigation Drawer**: Inbox categories (Primary, Promotions, Social, Updates); under "All labels" are Starred, Snoozed, Important, Sent, Scheduled, Outbox, Drafts, All mail, Spam, Trash, Manage subscriptions, Create label, and custom labels; under "Google apps" are Calendar and Contacts; at the very bottom are "Settings" and "Help & feedback" (scroll down to see them).
- **Meet**: Offers "New meeting" and "Join with a code".

## Features
- **Email List**: Each email is one row whose accessibility label combines "Unread", sender, subject, and snippet; date and star are separate elements. Tapping the sender avatar selects the email rather than opening it.
- **Search**: Tap the top search bar to open; includes Back button, input field, and filter chips for Labels, From, To, and Has attachment.
- **Account**: Tap the profile avatar to open the account sheet: Manage your Google Account, switch accounts, add another account, manage accounts on this device, and storage usage.
- **Settings**: Accessed from the bottom of the drawer; the top level lists "General settings", one row per account, and "Add account".

## Known Behaviors
- On first launch or after an update, several prompts appear in sequence: a "New look for Gmail" intro ("Got it"), a screen to manage all email addresses ("Take me to Gmail"), the system notification permission dialog ("Don't allow" / "Allow"), a Meet feature intro card ("Learn more" / "Got it"), and a tip banner at the top of the list ("Dismiss").
- The system notification permission dialog is not exposed in the accessibility tree and cannot be dismissed with Back; tap the button on screen directly.
- Entering the "Meet" tab for the first time shows a permission prompt for phone state access ("Cancel" / "Grant access") that is not exposed in the accessibility tree.
- The account sheet is not exposed in the accessibility tree; rely on screenshots.
- When the navigation drawer or search screen is open, the underlying email list remains in the accessibility tree, with drawer items listed after the emails.
- Pressing Back from the main email list exits the app.
