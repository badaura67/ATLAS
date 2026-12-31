# prompts/: prompts bundled with the app

All fixed text seen by the model lives here rather than being hardcoded in source files; everything is loaded through `core.prompt.Prompts` / `core.prompt.Feedback`.
`{{name}}` placeholders inside the text are filled by the calling code (limits, allowed values, on-screen names, etc.), and a missing placeholder raises an error immediately.

## Layers

| Directory | What it is | Where it goes | Who reads it |
|---|---|---|---|
| `system/identity.md` | P0 identity and stance: act on the user's behalf, stay within user authorization, observe before acting, don't pretend, say when you don't know | Start of the system prompt | `SystemPrompt.identity()` |
| `system/principles.md` | P1 general principles: whose words count, how to carry out tasks, answering with evidence, handling obstacles, finding things, safety; applies across all screens and capabilities | Immediately after identity | `SystemPrompt.identity()` |
| `persona/layer.md` | Fixed wrapper around the user persona: persona can change tone/length/wording/format, cannot change evidence, safety, authorization, confirmation, or tool rules, and is not a user message nor can it authorize actions; the body is written by the user and goes into the `<persona>` block | After principles and general rules, before capability descriptions | `PersonaPrompt.layer()` |
| `persona/style.md` | Fixed sentences corresponding to persona options (base style, warmth, enthusiasm, emoji, headings and lists, response length, progress notes), one key per `option.value`; describes only how to speak, not what can be done | Inside the persona block, before the user's instructions | `PersonaPrompt.layer()` |
| `capabilities/` | P2 capability descriptions, one section per capability; `general.md` holds general tools (reporting failure, asking follow-ups, confirmations) and overall rules for ending a task, always appended after principles since general tools are always present; `groups.md` lists which entry tool opens each tool group (only listing groups whose entry is provided in this task); `handover.md` covers handing control to the user and checking before ordering/sending once a screen group is expanded; phone, web, and sandbox sections are appended only after their group expands; `app-access.md` holds app-access rules, appended after the phone section only when the user has disabled apps | System prompt | `SystemPrompt.assemble()` |
| `tools/` | P3 description for each tool (the `description` in tool definitions): how to use it, arguments, how to handle results; when several tools share one template, the tool specifies `promptFile` | Tool definition | Each tool |
| `entries/` | Short description of an entry tool while its group is collapsed (one or two sentences: what it does and which tools appear after calling it); replaced with the full text from `tools/` once expanded, keeping parameters unchanged | Tool definition | `ToolRegistry` |
| `feedback/` | Feedback sent to the model from tool results and the main loop: hints, error messages (`failure.<code>`), reminders, and source labels for reference material; one key per entry | Tool results, context messages | Tools, `AgentLoop` |
| `roles/` | Prompts for internal roles: describing a screen, locating elements, memory extraction, route matching, skill drafting, turning a demonstration into a skill, app knowledge supplements, judging outcome after delivering an answer, mini app `ai` actions, extracting mini app data-source parameters from notifications, and drafting improvement suggestions for mini apps | Each role's own request | Each role |

App/site knowledge and skills do not live here; see `knowledge/` and `skills/`.

## Where things go

- Higher layers are more general and neutral: `system/` never mentions specific tools, apps, or technologies; rules that apply only to one capability go into that capability's section.
- Anything tied to a specific tool (how to use it, parameter meanings, how to handle its results) goes into `tools/<tool>.md`, not `system/`.
- Rules that hold only when a capability is present go into `capabilities/<capability>.md`, gated on the same switch as that tool group.
  When a line in a section requires a tool from another capability, prefix it with `<!-- needs: tool_name -->`: the line is kept only when that tool is provided.
- `system/` never names any tool (enforced by tests; ordinary English words like `tap` and `back` don't count).
- Explanatory text inside tool results goes into `feedback/tools.md`, and messages sent by the main loop itself go into `feedback/loop.md`; keys are unique across both files, and every key must be referenced in code.
- Each feedback entry is self-contained: no leading or trailing whitespace, and code never concatenates it with extra text (`+` or string templates); to compose entries, put the separator inside the template and pass the other entry via `{{placeholder}}`.
- Within a task, the system prompt changes only when a tool group expands (so prompt cache invalidation happens at most once per group); values that change every turn (step count, time, current app) never go into these fixed texts.

## Format

- `tools/`, `system/`, `capabilities/`, `roles/`: each file is a single raw block, trimmed of leading and trailing whitespace when loaded.
- `feedback/*.md`: may start with a `<!-- description -->` comment; each entry begins on its own line with `## key` (keys use only lowercase letters, digits, `_`, and `.`),
  followed by the raw text up to the next entry; it may span multiple lines, and leading/trailing blank lines are ignored (so put separator newlines inside the template).

## Size

UTF-8 byte sizes per layer are recorded in the golden file `core/src/test/resources/prompt-surface/sizes.txt` as a reference without a hard cap:
every change's growth shows up in the commit diff. Before adding content, check whether old text can be removed; when a change noticeably increases size, explain why in the commit.

## After editing

All text seen by the model has golden snapshots: `core/src/test/resources/prompt-surface/` (system prompts, tool definitions, feedback, roles) and
`loop-snapshots/` (message sequences replayed with a fake model). Regenerate intentional changes with `./gradlew :core:test -PupdateSnapshots`
and review them in the commit; for changes that affect model behavior, run an evaluation comparison first. `prompt_version` in run records is a digest of the task's system prompt plus tool definitions,
used to distinguish prompt versions when comparing eval results.

## Tool names

- Phone and web each have a matching set of screen tools (`phone_*`, `web_*`, with identical verbs and parameters); matching verbs share the `tools/<verb>.md` template, with `{{verb}}` replaced by that set's tool name;
  when one screen needs its own instructions, add `tools/<screen>_<verb>.md`.
- `capabilities/general.md` never names any capability-specific tool (enforced by tests); "which channel to choose" lives in `channels.md`, appended only when more than one screen is available.
- Every tool name mentioned in knowledge, skills, or prompts must be currently registered (enforced by tests). Old names from before a rename are mapped to new names by `LegacyNames`
  only when reading legacy artifacts (saved routes, run records, personal skills and procedures); if the model calls an old name, it is told the new name rather than having the call executed.
