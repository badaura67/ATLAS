# Gmail Search Syntax

Enter operators in the top search bar, or URL-encode them after `#search/` in the URL. Separate multiple terms with spaces to require all of them.

| What to match | Syntax |
|---|---|
| Location | `in:inbox`, `in:sent`, `in:drafts`, `in:trash`; `in:anywhere` also searches Spam and Trash |
| Status | `is:unread`, `is:starred`, `is:important` |
| Labels and categories | `label:work`, `category:promotions`, `category:social` |
| Sender, recipient, CC | `from:alice@example.com`, `to:`, `cc:` |
| Subject | `subject:invoice` |
| Attachments | `has:attachment`; `filename:pdf` by attachment name or type |
| Size | `larger:5M`, `smaller:1M` |
| Relative time | `newer_than:7d`, `older_than:30d`; units `d` (days), `m` (months), `y` (years) |
| Absolute date | `after:2026/02/01`, `before:2026/03/01` |
| Match either | `from:alice OR from:bob` |
| Exclude | `-from:noreply@` |
| Grouping | `(from:alice OR from:bob) subject:meeting` |
| Exact phrase | `"exact phrase"` |

Example: Unread emails from the past day excluding promotions: `is:unread newer_than:1d -category:promotions`
