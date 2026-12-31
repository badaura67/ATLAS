---
name: info-research
display: Research a Topic
description: "Research a topic online: explore angles, trace primary sources, cross-check, and cite sources with dates"
aliases: ["research", "look up", "find out about", "investigate"]
apps: ["xiaohongshu", "zhihu", "bilibili", "weibo"]
sites: ["zhihu.com", "tieba.baidu.com", "weibo.com", "douban.com"]
terms: ["research", "look up", "background", "compare", "reliable", "source", "latest"]
---
## Entry Point

Pin down the exact subject first: full name, region, time frame, and version or model. If there are namesakes or ambiguity, ask the user once—while waiting, research the parts unaffected by the ambiguity. If the user omits a constraint (such as time range), pick a sensible default and state it at the top of your summary.

Start by opening a search engine (e.g., Baidu, Bing) with `web_navigate`, or search inside a relevant app.

## Steps

1. **Explore the landscape**: Run 2–3 broad searches to see what viewpoints exist, which sites cover the topic, and whether there is an authoritative publisher. Use 2–4 keywords for in-app searches instead of full sentences.
2. **Trace primary sources**: For the core facts the user asked about, trace back to the earliest original source: the publisher's own site, official announcements, original documents or papers, or the product/service page itself. Treat news articles and reposts as leads—follow their links or names back to the original.
3. **Check real-world experience and downsides**: Look for firsthand feedback on community and video platforms (e.g., Xiaohongshu, Zhihu, Tieba, Weibo, Bilibili, Douban), and check complaint platforms for issues. Always run a targeted search for negative terms ("issues", "complaints", "cons").
4. **Cross-check**: Verify key claims in the original text of at least two independent sources. When sources conflict, check publication dates and proximity to the event, and report the disagreement explicitly.
5. **Write the findings**: Follow each claim with its source (site or publisher) and date. Separate what sources state from your own inferences. When something couldn't be found, state where you looked and what is still missing.

## Common Pitfalls

- Search snippets are not original text and are often truncated or outdated—open the page with `web_read_page` and note which site it actually lands on.
- The same press release gets syndicated across many sites; multiple links can still be a single source.
- Sponsored posts, reviews with affiliate/purchase links, and anonymous leaks have low reliability—label them when cited.
- The date on a page may be a repost or last-updated date rather than when the event happened.
- No search results, a broken page, or a login wall only means you couldn't read it this time—never treat that as proof something doesn't exist.

## How to Verify (Evidence)

Every claim points back to a page actually read during this session with its source and date; key claims have two independent sources; weak or conflicting points explain why.

## When to Stop and Hand Off

Hand the results back to the user if viewing requires login, or if the next step crosses into booking, purchasing, registering, or any other decision or payment the user must make personally.
