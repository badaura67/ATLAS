---
name: weixin.sogou.com
display: Sogou WeChat
domains: ["weixin.sogou.com"]
aliases: ["Sogou WeChat", "Sogou Weixin"]
apps: []
open: weixin.sogou.com
mode: desktop
description: Search WeChat Official Account articles and accounts with summary cards and redirect links
---
## What it is
Sogou's search index for WeChat Official Account content. Results are article summary cards without full article text.

## Pages and URLs
- Article search: `https://weixin.sogou.com/weixin?type=2&query=<url-encoded-keyword>`.
- Use full names or domain-qualified core terms; short generic keywords produce heavy noise.

## Features
- **Official Account article search**: Each card provides an article snippet, account name, and redirect link.

## Known behavior
- Card links are encrypted redirect URLs that expire quickly and may be duplicated across multiple cards; they are not stable article URLs.
- See `references/article-links.md` for distinguishing cards.
