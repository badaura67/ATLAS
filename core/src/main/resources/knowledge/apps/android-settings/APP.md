---
name: android-settings
display: Android Settings
packages: ["com.android.settings"]
aliases: ["System Settings", "Phone Settings", "Android Settings", "Settings"]
sites: []
open: Settings
description: Android system settings for managing network, display, permissions, accounts, and device info
---
## Overview
The built-in Android system Settings app, package name `com.android.settings`.

## Interface
The home screen is a categorized list with a search bar at the top; tapping a category opens nested subpages and detail pages. Setting names, categories, and hierarchy vary by Android version and phone manufacturer, and some manufacturers add their own entries. The text and appearance of the Back button vary by page; judge whether you are back on the home screen by the page title and structure.

## Features
- **Search Settings**: The top search bar lets you find settings directly by name.
- **Toggle Settings**: Wi-Fi, Bluetooth, Airplane mode, Location, and similar options. Toggle state is sometimes indicated only by color and position, without explicit "On/Off" text in the UI tree.
- **About Phone**: Model, OS version, and related info; the same page may also contain identifiers such as serial number, IMEI, and device name.
- **Permissions, Developer Options, Accounts, Security, System Updates, Install Sources, Reset**: Changing these actually modifies device state.

## Known Behaviors
Tapping a toggle immediately flips its state, so when you only need to check the current state, read accessibility attributes or inspect a screenshot instead of tapping it.

On Mika's task screen, list items on the Settings home page do not respond to taps on some devices: tested on a Huawei Mate X2 (HarmonyOS 4.2), rows such as "About phone", "Battery", and "System & updates" could not be opened by element or by coordinate tap, whereas the top search bar opened reliably—typing the setting name and tapping the search result opened the page.
