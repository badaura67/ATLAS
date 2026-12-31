---
name: mail.google.com
display: Gmail
description: Web Gmail for searching, reading, composing, and labeling email
domains: ["mail.google.com"]
aliases: ["Gmail", "Google Mail"]
apps: ["gmail"]
open: mail.google.com
mode: desktop
---
## What it is
Google's web email client. Requires signing in to a Google account.

## Pages and URLs
Entry: `https://mail.google.com/`. Layout: search bar at top, Compose button plus Inbox, Sent, Drafts, Spam, Trash, and custom labels on the left, and the message list in the center. UI language follows account settings, so button labels may not be in English. Appending `#search/<encoded-query>` after the account URL runs a search directly; the account index (e.g., `u/0`) identifies the signed-in account. See `references/gmail-search-syntax.md` for search operators.

## Features
- **List and search**: Each row shows sender, subject, date, and unread state without the message body. The list is virtually scrolled, removing upper rows as you scroll down, so the number of rows seen in one pass is not the total count in the mailbox.
- **Message body**: Opening a thread shows sender, subject, body, timestamp, and attachments. Opening a message may change its unread status.
- **Compose, reply, forward**: Use Compose for new mail; open the relevant message first to reply or forward. Replies auto-fill recipients and subject. Confirm delivery in Sent; closing the compose window does not prove a message was sent.

## Known behavior
Signing in to a Google account and passing a "Verify it's you" challenge are two separate verification steps.
