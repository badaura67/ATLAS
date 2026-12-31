---
name: wechat
display: WeChat
packages: ["com.tencent.mm"]
aliases: ["WeChat", "weixin", "wechat"]
sites: []
open: WeChat
pace: careful
description: Chats, Official Accounts, and social features
---
## Overview
WeChat is a messaging and social app, package name `com.tencent.mm`.

## Interface
The primary structure usually consists of Chats, Contacts, Discover, and Me, though exact layouts vary by app version, account state, and font settings. Top search returns contacts, group chats, chat history, Mini Programs, and Official Accounts grouped by category.

## Features
- **Conversations**: Unread badges, pinned chats, drafts, Service Notifications, and regular messages share the same list and are easy to confuse. Contact display names, alias remarks, group names, and avatars can look similar; the header inside the chat identifies the true recipient. Text sitting in the input box is only a draft—a message is sent only after your own bubble appears in the conversation. Group chat messages show the sender name.
- **Official Accounts**: Content is separate from personal chats.

## Known Behaviors
- The chat list and conversation screens use custom rendering, so on some devices the accessibility tree may be unreadable (`treeQuality=unusable`): nodes are empty, making screen reading, element tapping, typing, and scrolling unavailable, forcing a fallback to screenshot + visual coordinate tapping. This relates to WeChat's "Accessibility Mode" being off by default.
- Enabling WeChat's Accessibility Mode significantly improves readability: toggle the accessibility options under "Me → Settings → General → Accessibility" (exact menu names vary by version). Once enabled, most list and chat controls become readable.
- When the element tree is empty or taps do nothing, first verify that the right window/screen is active and no system dialog is blocking it (such as a cloned-app chooser like "Select an app to use"), rather than repeatedly tapping nearby coordinates.

## Common Workflows
- **Post to Moments**: Open "Discover" at the bottom, tap "Moments", then tap the top-right camera icon to choose photos or long-press it for text-only posts. See `references/send-moments.md` for every menu label before publishing.
