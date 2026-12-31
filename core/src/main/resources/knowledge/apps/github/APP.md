---
name: github
display: GitHub
packages: ["com.github.android"]
aliases: ["GitHub", "github"]
sites: ["github.com"]
open: GitHub
description: "Code hosting and open-source collaboration: repositories, issues, pull requests, and notifications"
---
## Overview
GitHub is the developer code-hosting and collaboration platform app, package name `com.github.android`. See `github.com` for website knowledge.

## Interface
The bottom navigation has four tabs: "Home", "Notifications", "Explore", and "Profile".
- **Home**: Displays "My Work" quick shortcuts for Issues, Pull Requests, Discussions, Repositories, Organizations, and Starred, followed by Pinned repositories below.
- **Repository Page**: Shows repository owner/name and a Branch switcher at the top, with "Code", "Issues", "Pull Requests", and "Discussions" tabs below.
- **Notifications Page**: Organized into Inbox, Saved, and Done; swipe to quickly mark notifications as Done or save for later.
- **Pull Request (PR) and Issue Details**: Shows title, status badge (Open, Merged, Closed), author and timestamp, timeline conversation, Reviewers, and Checks. PR detail pages also include "Files Changed" and "Commits".

## Features
- **Browse Code and Branches**:
  - Inside a repository, tap the branch dropdown to switch to a specific branch or Tag. Browse folders in the file tree and tap source files to view rendered code or Markdown docs.
- **Manage and Reply to Issues/PRs**:
  - Type a reply in the comment box at the bottom of an Issue or PR and tap "Comment" to submit.
  - Maintainers can tap "Close issue" at the bottom to close an issue; on a PR that meets merge requirements with green CI, tap "Merge pull request" and confirm.
- **Two-Factor Authentication (2FA / GitHub Mobile)**:
  - When signing into GitHub on desktop, the mobile app frequently shows a full-screen sign-in verification prompt with a two-digit number match; tap the matching number shown on desktop to approve.

## Known Behaviors
- **State Persistence**: Reopening the app often restores the last viewed Issue or code Diff view. Tap "<-" at the top left to navigate back layer by layer to the repository home page.
- **Collapsed CI Checks**: When a PR's Checks section includes multiple workflows, it only displays a summary (e.g., "13/14 passed"). Tap the row to open the subpage and see which check failed.
- **Merge Strategy Selection**: When tapping "Merge pull request" on a repository supporting multiple strategies, a menu appears with "Create a merge commit", "Squash and merge", and "Rebase and merge"; be sure to pick the intended mode.
