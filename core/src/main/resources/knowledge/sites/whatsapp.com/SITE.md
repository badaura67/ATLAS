---
name: whatsapp.com
display: WhatsApp
domains: ["whatsapp.com", "web.whatsapp.com"]
aliases: ["WhatsApp", "Whats App", "whatsapp", "WA"]
apps: ["whatsapp"]
open: whatsapp.com
mode: desktop
description: Instant messaging; web client reads chats/history and sends messages after QR-code linking
---
## What it is
A global instant messaging service. The web client at `web.whatsapp.com` shares the same account as the mobile and desktop apps.

## Pages and URLs
Web entry: `https://web.whatsapp.com/`. When unlinked, displays a QR code to scan using WhatsApp's "Linked devices" feature on the phone. Once signed in, the chat list, search, and new-chat button sit on the left, with the active chat pane on the right. UI language follows the browser.

## Features
- **Reading**: The chat list shows title and latest message; opening a chat shows full messages, timestamps, and group senders.
- **Sending**: Type in the bottom composer for existing chats, or click New chat / search contacts to start a conversation.

## Known behavior
QR-code device linking and phone-number SMS verification are separate flows. With newer multi-device linking, the phone does not always need to stay online.
