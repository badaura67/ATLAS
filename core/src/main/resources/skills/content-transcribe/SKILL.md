---
name: content-transcribe
display: Turn Content into Text
description: "Turn videos, podcasts, or articles into text: summaries, chapters, quotes, or full article rewrites"
aliases: ["summarize video", "summarize podcast", "article summary", "extract subtitles", "transcribe"]
apps: ["bilibili", "xiaohongshu"]
sites: ["youtube.com", "xiaoyuzhoufm.com"]
terms: ["summary", "summarize", "transcribe", "transcript", "subtitles", "captions", "podcast", "chapters", "key points", "quotes"]
---
## Entry Point

First confirm which output format the user wants: full transcript, summary, chapter list, key quotes, or a rewritten article. If unspecified, write a 5–10 sentence summary.

Pull text from where the content lives: read page body text for articles; grab captions or description transcripts for videos; check the episode page for a transcript or show notes for podcasts. When only audio is available, transcribe it with `audio_transcribe` (from `/workspace/inbox/` or a downloaded file). If that tool isn't available, it means the user hasn't configured a transcription model—ask them for a transcript or subtitle file instead.

## Steps

1. **Get the full text**: Read page content with `web_read_page`; read user-provided subtitle or transcript files from `/workspace/inbox/` with `read_file`; transcribe audio-only media with `audio_transcribe`.
2. **Read in chunks**: For long content, read in overlapping segments, deduplicate the overlap once finished, and make sure nothing is skipped from start to finish.
3. **Format as requested**: Read `references/transcript-output-formats.md` before writing for templates and examples of each format. For a summary: 1–2 sentence overview; 3–8 topics in chronological order, each with an approximate start time and 2–3 sentences; finish with notable ideas, figures, and any books or works mentioned.
4. **Write in the source content's language** unless the user asks for another language.
5. **Cross-check**: Re-read against the source to verify order, make sure no topic was dropped, and confirm every timestamp and quote appears in the source text.

## Common Pitfalls

- Captions only contain speech—charts, demos, and on-screen text aren't included, so never imply you viewed the visuals.
- Auto-generated captions often have typos and broken sentences; verify proper nouns, names, and numbers against context or the description.
- Mark estimated timestamps with "approx." (e.g., "approx. minute 23") rather than claiming exact seconds.
- Flag inaudible or missing sections explicitly instead of filling in guesses.

## How to Verify (Evidence)

The output covers the entire source from start to finish, and every quote and timestamp can be located in the fetched transcript, captions, or body text.

## When to Stop and Hand Off

If the content requires login or payment, or it is audio-only and `audio_transcribe` is unavailable or fails, explain what is missing and ask the user to provide a transcript.
