---
name: qq
display: QQ
packages: ["com.tencent.mobileqq"]
aliases: ["QQ", "Mobile QQ", "Tencent QQ"]
open: QQ
description: Instant messaging, group chats, voice and video calls, and file transfers
---
## Overview
QQ is Tencent's instant messaging app, Android package name `com.tencent.mobileqq`, offering friend and group chats, voice and video calls, file transfers, and social feeds.

## Interface
When signed out or when the session has expired, launching the app opens the account-and-password sign-in page, with options for Forgot Password, Phone Login, Other Sign-In Methods, and Sign Up. An expired session may also trigger a security alert reading "Identity verification failed, please sign in again".

## Features
- **Messages**: Send text, images, and other messages to friends or group chat members.
- **Voice & Video**: Supports one-on-one and group voice and video calls.
- **Contacts**: Manage friends and group chats; conversations and contacts are separate sections.
- **Files**: Supports file transfer and viewing computer files on mobile.
- **Account**: The sign-in page offers account/password, phone number, and other sign-in options.

## Known Behaviors
When multiple QQ users or cloned app instances exist on the device, even an explicit launch may first bring up the system app chooser dialog. An expired login prevents access to the Messages screen; this is not a result of search or chat functionality itself.
