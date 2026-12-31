---
name: qqmail
display: QQ Mail
packages: ["com.tencent.androidqqmail"]
aliases: ["QQ Mail", "QQMail", "qqmail"]
sites: []
open: QQ Mail
description: Send and receive emails across multiple signed-in accounts, with Notepad, Calendar, and Cloud Drive
---
## Overview
QQ Mail is an email app, package name `com.tencent.androidqqmail`. Multiple email accounts can be signed in and managed together. It also includes Contacts, Notepad, Calendar, Cloud Drive, and Attachment Manager.

## Interface
There is no bottom navigation bar. Opening the app lands on the "Mailbox" folders page:
- Top left is the avatar button (element label "Back"), which opens the "My Mailbox" page containing the account profile card (with "Edit"), the "My Accounts" list, "Add Account", and "Settings".
- Top right is `+` (element label "Compose email, settings, and more"), which opens a menu with Compose, New Note, Scan Document, Settings, and Time Messenger.
- Below the title is the search bar.
- The list is grouped into: "Common Folders" (All Inboxes, All Unread, All Sent, All Starred), "Outbox", "My Mailboxes" (one row per signed-in account), and "My Apps" (Contacts, Cloud Drive, Attachment Manager, etc.). Unread counts appear on the right side of each row.

## Features
- **Email List**: Tap a folder on the home screen to open it. The top bar has Back, the title "All Accounts" (a dropdown to switch accounts), and a Compose button. Below that is a row with the folder dropdown (e.g., "All Inboxes"), "Unread", and "Manage". Each row shows the sender, date, subject, and snippet; unread messages have a blue dot.
- **Search**: Tap the home search bar to enter. At the top are the input field and "Cancel". Below, "Search specific content" restricts search to Mail, Contacts, Notepad, Calendar, Cloud Drive, or Documents.
- **Settings**: Open from the `+` menu or the "My Mailbox" page. At the top are signed-in accounts (each with "Upgrade") and "Add Account". Below are New Mail Alerts, General, Mail, Storage, a "Privacy" group (Personal Info & Permissions, Personal Info Collection List, Third-Party Info Sharing List), Gesture Password & Fingerprint, and Help & Feedback.

## Known Behaviors
- On first launch after an app update, several feature intro slides appear with a "Skip" button in the top right.
- When an account's session expires, a dialog pops up reading "Login expired, please re-verify account", with "Cancel" and "Settings" buttons.
- Tapping the home search bar by element node may not respond; tapping directly on the "Search" text inside the bar opens the search page.
- The element tree contains hidden labels not visible on screen: each folder row on Home includes "Mark all read" and "Hide from home", and each email row includes "Mark as read / Mark as unread", "Reject", and "Delete" (swipe-left actions).
- The top item in the inbox list may be a promoted entry labeled "Ad", which is not an actual email.
