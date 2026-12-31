---
name: y.qq.com
display: QQ Music
description: QQ Music web site for songs, artists, playlists, music videos, and charts
domains: ["y.qq.com"]
aliases: ["QQ Music", "QQMusic"]
apps: ["qqmusic"]
open: y.qq.com
mode: desktop
---
## What it is
QQ Music provides Music Hall, My Music, artists, new releases, charts, categorized playlists, music videos (MVs), and digital albums.

## Pages and URLs
- Home: `https://y.qq.com/`.
- Chart detail: `https://y.qq.com/n/ryqq/toplist/<numeric-chart-id>` (e.g., `62` is Rising Chart, `27` is New Songs Chart).
- Artist page: `https://y.qq.com/n/ryqq/singer/<artist-mid>`.
- Category playlists: `https://y.qq.com/n/ryqq/category`.
- MV listings: `https://y.qq.com/n/ryqq/mvList`; MV chart: `https://y.qq.com/n/ryqq/mv_toplist`.

## Features
- **Charts**: Public chart pages list chart name, update time, song count, rank, track title, and artist; some charts also display rank movement or popularity deltas.
- **Artists and playlists**: Artist pages gather tracks by artist, and category playlists organize playlists by theme.
- **Playback and membership**: Full playback depends on licensing, sign-in, and subscription status; restricted tracks display VIP or similar badges.

## Known behavior
Much of the site loads dynamically, so an initial read may show only a spinner, sign-in prompt, or VIP banner before chart text renders. Numeric IDs in chart detail URLs identify the chart page, not a song rank.
