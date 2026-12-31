---
name: weibo.com
display: Weibo
domains: ["weibo.com"]
aliases: ["Weibo", "weibo", "Sina Weibo"]
apps: ["weibo"]
open: weibo.com
mode: desktop
description: Social media platform to search recent events, user posts, and engagement metrics by keyword and date
---
## What it is
A public Chinese social media platform of short user posts with repost, comment, and like counts. Useful for tracking recent events and user complaints.

## Pages and URLs
- Search: `https://s.weibo.com/weibo?q=<url-encoded-keyword>&xsort=hot` (`xsort=hot` sorts by popularity).
- Date filter: append `timescope=custom:YYYY-MM-DD:YYYY-MM-DD`.

## Features
- **Search**: Result cards include author, publish time, text, and repost/comment/like counts.
- **Original posts**: Click through for the full text, author, and counters. Reposts trace back to the original poster.
- **Mobile app**: Opens into the current screen; see app knowledge `weibo` for details.

## Known behavior
- Top results sorted by popularity often include marketing accounts and repost aggregators.
- Repost and like counts measure reach, not the number of people experiencing the same issue.
