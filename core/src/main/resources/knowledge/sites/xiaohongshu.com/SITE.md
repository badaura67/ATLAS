---
name: xiaohongshu.com
display: Xiaohongshu
domains: ["xiaohongshu.com", "xhslink.com"]
aliases: ["Xiaohongshu", "REDnote", "XHS", "xiaohongshu", "xhs"]
apps: ["xiaohongshu"]
open: xiaohongshu.com
mode: desktop
description: Photo and video note community for searching notes and reading content, engagement stats, and comments
---
## What it is
A user-generated note community featuring image and video posts, mixed with ads and recommendation requests.

## Pages and URLs
- Search: `https://www.xiaohongshu.com/search_result?keyword=<url-encoded-keyword>&source=web_explore_feed`.
- Note detail: `/explore/<note-id>` with an `xsec_token` query parameter; pages fail to open without the token.
- `xhslink.com` hosts shortened share links.

## Features
- **Search**: Returns cards with title, author, like count, cover image, note type (image or video), and link. The first viewport holds ~20 items, and scrolling two or three times loads ~50-60. Usually requires an active signed-in session.
- **Note detail**: Body text, publish time, IP region, like/save/comment counts, and comments (author, text, likes). Clicking a card in search opens a detail overlay; card URLs include `xsec_token`.
- **Mobile app**: See app knowledge `xiaohongshu`.

## Known behavior
- Cards without a title display the opening snippet of the body text instead.
- Comments initially load only the first page; a comment count of 0 is the only true indicator of zero comments.
- Abbreviated counts like "12k" / "1.2W" are displayed verbatim as rendered.
- Publish time and update time are separate fields; some notes display only the latter.
- Search results mix in ad cards alongside organic notes.
- During high load, a "network busy" error may appear and usually clears after retrying a few seconds later.
