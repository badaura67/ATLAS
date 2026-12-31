---
name: douban.com
display: Douban
description: Rating distributions and short reviews for books, movies, and music, plus group discussion threads
domains: ["douban.com"]
aliases: ["Douban"]
apps: []
open: douban.com
mode: desktop
---
## What it is
A rating and review community for books, movies, and music, with interest-based discussion groups (such as city-specific apartment rental groups).

## Pages and URLs
- Category search: `https://search.douban.com/<book|movie|music>/subject_search?search_text=<url-encoded-title>`. Legacy site-wide search paths do not expose standard links; use category search instead.
- Group topic search: `https://www.douban.com/group/search?cat=1013&q=<url-encoded-keyword>`. Search results are visible without signing in.
- Group topic thread: `https://www.douban.com/group/topic/<topic-id>/`. When signed out, displays a permission error asking you to sign in and retry.

## Features
- **Catalog search**: Book, movie/TV, and music entries. Duplicate titles are common: distinguish movies by release year (original vs. sequel), books by author and edition, and music by artist and album.
- **Ratings and short reviews**: Overall score, rating count, 1-5 star breakdown, and popular short reviews with author, date, helpful votes, and body. Works with the same overall score can have skewed or polarized distributions.
- **Group threads**: Title, post time, body, and reply count. Content is self-reported by the poster; rental posts go stale quickly and include sublets, housing requests, and agents posing as individuals.

## Known behavior
- Choosing the wrong media category returns empty results.
- Group search results mix in loosely related discussions (relationships, home buying, etc.); filter using title and group name.
- To find direct rentals, search `<city> rental` groups; when multiple groups share a name, the one with more members is more active.
