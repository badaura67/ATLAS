---
name: documents
display: Work with PDFs
description: Extract text from PDFs, read specific pages, inspect metadata, split or merge PDFs, and share the result
aliases: ["read PDF", "PDF to text", "merge PDF", "split PDF"]
terms: ["PDF", "document", "extract text", "by page", "merge", "split", "scanned"]
---
## Entry Point

Check where the document is first:
- Public web URL: open with `web_navigate`; if the built-in browser renders it directly, reading the page is enough.
- User-sent attachment: located in `/workspace/inbox/`.
- File downloaded from the web: located in `/workspace/downloads/`; check download history with `web_downloads`.

## Steps

1. For text-based PDFs, run `scripts/extract_pdf.py` via `run_bundled_script` with `source` set to `skills/documents` and file paths relative to `/workspace`:
   - Full text: `args: ["inbox/a.pdf"]`
   - Specific pages (1-indexed; supports `3`, `1-5`, `1,4,7-9`): `args: ["inbox/a.pdf", "--pages", "1-5"]`
   - Metadata (title, author, page count as JSON): `args: ["inbox/a.pdf", "--metadata"]`
   - Long documents saved to text first: `args: ["inbox/a.pdf", "--out", "a.txt"]`, then read in chunks with `read_file` or search keywords with `search_files`.
   - Password-protected PDFs: add `--password` followed by the password.
2. Output marks each page with `--- page N ---`; cite page numbers using those markers.
3. To split, merge, or extract pages, run a short Python snippet using `pypdf` via `run_command`; save new files under `/workspace`.
4. Deliver finished files to the user with `share_file`.

## Common Pitfalls

- Exit code 3 with a message saying no extractable text means it is a scanned image PDF; there is no local OCR, so either inspect page images or inform the user. When only some pages lack text, the script reports those pages separately.
- Text extracted from tables and multi-column layouts is often out of order—verify numbers against the original page before quoting them.
- Page ranges past the end of the document fail immediately; check page count with `--metadata` first.

## How to Verify (Evidence)

Extracted text matches the script output with accurate page numbers cited; any output file shared via `share_file` succeeds and has the expected page count and content (re-run `--metadata` on the new file to confirm page count).

## When to Stop and Hand Off

Ask the user before proceeding if the document requires a password they haven't given, or if they need to choose which pages to keep or in what order to merge them.
