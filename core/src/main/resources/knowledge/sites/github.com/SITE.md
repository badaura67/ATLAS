---
name: github.com
display: GitHub
description: Code hosting and collaboration platform for browsing repositories, code, issues, and pull requests
domains: ["github.com"]
aliases: ["GitHub", "github"]
apps: ["github"]
open: github.com
mode: desktop
---
## What it is
A code hosting and collaboration platform where repositories contain source code, documentation, Issues, and Pull requests.

## Pages and URLs
- Repository: `https://github.com/<owner>/<repo>`.
- Issues and Pull requests live at `/issues` and `/pulls` under the repository URL.
- Search: `https://github.com/search?q=<url-encoded-query>&type=repositories`; also supports code, issues, and other scopes.

## Features
- **Repositories**: Public repositories normally allow browsing files, READMEs, commits, branches, issues, and pull requests without signing in; private repositories require an authorized account.
- **Star**: Located near the top right of a repository page to bookmark and show support (requires sign-in). Displays `Starred` when already starred by the current account, distinguishing starred state clearly.
- **Account**: Visible content and actions depend on account permissions; button labels follow the selected UI language.

## Known behavior
- Missing repositories, private repositories, or repositories without access may show a generic Page Not Found message.
- Star counts may use abbreviated formats such as `1.2k`.
