---
name: xiaoyuzhoufm.com
display: Xiaoyuzhou
domains: ["xiaoyuzhoufm.com"]
aliases: ["Xiaoyuzhou", "Xiaoyuzhou FM"]
apps: []
open: xiaoyuzhoufm.com
mode: desktop
description: Chinese podcast platform; episode pages expose audio URL, title, and duration
---
## What it is
A Chinese podcast platform. Every episode has a public episode page containing its audio URL and metadata.

## Pages and URLs
Episode page: `https://www.xiaoyuzhoufm.com/episode/<id>`, where `<id>` is 20 to 32 lowercase hex characters (`[0-9a-f]{20,32}`).

## Interface
The full episode HTML is roughly 300KB; extract only the three needed fields inside a sandbox using `wget` and `grep -oE`:

```sh
wget -qO- 'https://www.xiaoyuzhoufm.com/episode/<id>' | grep -oE '<meta property="og:audio" content="[^"]+"|"duration":[0-9]+|<meta property="og:title" content="[^"]+"'
```

- `og:audio`: Direct audio file URL, typically hosted under `https://media.xyzcdn.net/`.
- `duration`: Episode duration in seconds.
- `og:title`: Episode title.

## Known behavior
If a page redesign removes `og:audio`, the audio URL cannot be extracted from the HTML.
