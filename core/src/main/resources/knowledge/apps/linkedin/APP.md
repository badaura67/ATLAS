---
name: linkedin
display: LinkedIn
packages: ["com.linkedin.android"]
aliases: ["LinkedIn", "linkedin", "Linkedin"]
sites: []
open: LinkedIn
description: Professional networking and job-hunting app
---
## Overview
LinkedIn is a professional networking app, package name `com.linkedin.android`.

## Known Behaviors
- When signed out, opening the app shows a welcome screen with intro carousel cards, "Sign in with email", and "New to LinkedIn? Join now".
- A Google Sign-In bottom sheet ("Sign in to LinkedIn" / "Continue as...") may appear over the welcome screen first. Because that sheet belongs to Google services, it is not exposed in the accessibility tree—dismiss it with the "X" button at the top right.
