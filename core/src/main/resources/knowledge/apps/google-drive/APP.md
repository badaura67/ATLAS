---
name: google-drive
display: Google Drive
packages: ["com.google.android.apps.docs"]
aliases: ["Google Drive", "Drive", "drive"]
open: Google Drive
description: "Google cloud storage: view, upload, search, share, and access files offline"
---
## Overview
Google Drive is Google's cloud storage app, package name `com.google.android.apps.docs`. It lets you view and upload files, create new Google Docs/Sheets/Slides, and share files and folders. Editing Google Docs, Google Sheets, and Google Slides opens in separate apps (`com.google.android.apps.docs.editors.docs`, `com.google.android.apps.docs.editors.sheets`, and `com.google.android.apps.docs.editors.slides`).

## Interface
The bottom navigation has four tabs: "Home", "Starred", "Shared", and "Files".
- **Home**: Search bar at the top and account avatar at the top right (tap to switch or manage accounts). The body has two sub-tabs: "Suggested" (files and folders you may need) and "Activity" (recent changes and actions).
- **Starred**: Files and folders you have manually starred.
- **Shared**: Files and folders shared with you, as well as ones you have shared with others.
- **Files**: Full file listing split into two sub-tabs: "My Drive" and "Computers" (files and folders synced from Drive for desktop on your computer).
- **New (+) Button**: Bottom-right "+" button opens Upload, Folder, and creation options for Google Docs, Google Sheets, and Google Slides; Scan is available via the Camera icon at the bottom right.
- Top left has the navigation drawer menu containing "Offline", "Settings", and related entries.
- Each file and folder has a "More actions" (⋮) menu on the right with options like Add to starred, Share, and Make available offline.

## Features
- **Upload Files**: Tap bottom-right "New" -> "Upload", then choose a file from the system file picker. Uploaded files go to "My Drive" unless moved into another folder.
- **Search**: Enter a name or keyword in "Search in Drive" at the top. Results can be narrowed with filter chips such as Type, People, and Modified, and also support advanced operators like `title:`, `type:`, `is:starred`, and `owner:`.
- **Share**: File "More actions" -> "Share", add contacts or copy link; configure Viewer, Commenter, or Editor permissions.
- **Star**: File "More actions" -> "Add to starred"; the item then appears under the "Starred" tab.
- **Offline Access**: File "More actions" -> "Make available offline"; view offline items under "Menu -> Offline".
- **Data Usage**: Menu -> "Settings" -> "Data usage", where you can enable "Transfer files only over Wi-Fi" (shown only when mobile data is available on the device).

## Known Behaviors
- If no Google account is signed in on the device, opening the app prompts you to sign in or select an account; "My Drive" contents are not visible while signed out.
- When multiple Google accounts are signed in, the avatar in the top right of the Home tab is the account switcher; each account has its own separate Drive.
- The "Shared" tab shows both items shared with you and items you shared with others; read the item details to tell them apart.
- Uploaded files count against your Google account storage quota (shared with Gmail, Google Photos, and WhatsApp backups on Android).
- Google Docs, Sheets, and Slides files open in their dedicated editor apps.
