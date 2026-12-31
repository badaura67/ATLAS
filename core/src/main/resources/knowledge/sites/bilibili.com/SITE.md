---
name: bilibili.com
display: Bilibili
domains: ["bilibili.com"]
aliases: ["B-site", "Bilibili", "bilibili"]
apps: ["bilibili"]
open: bilibili.com
mode: desktop
description: Video platform for searching hands-on tests, teardowns, and reviews, and reading comment feedback.
---
## What it is

A Chinese video community covering a wide range of topics. It has strong coverage of electronics teardowns, comparisons, and long-term reviews, and lighter coverage of major appliances, home goods, and baby products. Creators include both independent reviewers and manufacturer-affiliated or sponsored accounts. Also has a mobile app of the same name.

## Pages and URLs

- Search: `https://search.bilibili.com/all?keyword=<keyword>` with a URL-encoded keyword. To constrain publish time, append `pubtime_begin_s` and `pubtime_end_s` as Unix timestamps in seconds.
- Video page: `/video/BV...`. Bangumi anime and column articles do not use BV video URLs.

## Features

- **Video search**: Results include video link, title, and publish date.
- **Video page**: Shows description text and publish time; comments are separate from the main body text.
- **Comments**: Comments render inside a separate shadow DOM, so full-page text reads or outer-page scrolling often miss them. Loaded comments are usually sorted by popularity and include author, body, like count, nested reply count, date, and pinned status; a total comment count is shown separately.

## Known behavior

- Missing comments may mean comments are disabled, there are none, or loading failed.
- Comment API endpoints require request signing, so direct requests outside the page are unreliable.
