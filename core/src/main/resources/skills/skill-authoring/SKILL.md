---
name: skill-authoring
display: Write a Skill
description: "Use when the user wants to create, import, or edit a skill (a reusable workflow for a class of tasks): how to write it, check for duplicates, and save it"
aliases: ["create skill", "new skill", "write a skill", "save skill", "import skill", "edit skill", "skill"]
terms: ["skill", "workflow", "process", "steps", "template", "always do it this way", "save as skill", "import", "rewrite"]
---
## When to Write One

- Write a skill only when the user explicitly asks to "create a skill", "save this workflow", "import this as a skill", or "edit a skill". If they are just discussing an approach or asking whether something is possible, answer first—do not save anything on your own.
- A skill describes how to handle a recurring type of task, not a one-off fact or preference. Something like "I don't eat cilantro" belongs in memory, not in a skill.
- The only tool that writes a skill is `skill_save`. If it isn't available in this session, tell the user plainly that you can't save it right now—never claim it was saved.

## Check Existing Skills First

1. Search once with `skill_search` using terms for this type of task.
2. If a `personal` skill already covers it: read the full text with `skill_read`, edit based on it, and save using the same `name` and the `version` you read. Don't create a duplicate skill for the same type of task.
3. If only a built-in skill matches: built-ins cannot be edited. If the user wants a different workflow, save a new personal skill under a different name and tell the user which one will be followed going forward.

## Clarify Before Writing

If the user gives only a vague request (e.g., "make me a skill for ordering coffee"), use `ask_user` to clarify the one or two details that matter most: which app or website, where to stop, and any fixed requirements. List the key points you're about to save in a few lines for confirmation, then save. If the user has already laid out the workflow clearly or pasted the full text, skip asking.

## How to Write It

Each skill is a single document: YAML frontmatter plus five sections using these exact headings, kept under 4,000 characters total:

```
---
name: order-coffee
display: Order Coffee
description: Use when the user wants to order a coffee for delivery or pickup
aliases: ["order coffee", "buy a coffee"]
---
## Entry Point
## Steps
## Common Pitfalls
## How to Verify
## When to Stop and Hand Off
```

- `name`: lowercase English letters, digits, and hyphens describing the task type; `display`: a short human-readable name.
- `description`: one sentence saying *when* to use it; put alternate phrasings the user might say in `aliases`. Discovery depends entirely on these two fields.
- Entry Point: where to start (which app, website, or search). Steps: short numbered sentences, one action per step, naming buttons and pages—never screen coordinates.
- Parameterize anything that varies per run (person, amount, address, message text) as `<param>` or "the contact the user specifies"—never hardcode it.
- Common Pitfalls: where execution tends to go wrong and how to avoid it. How to Verify: where to see evidence that it succeeded. When to Stop and Hand Off: points requiring login, payment, confirmation, or a user choice.
- Use backticks only for tool names—not app names or button labels. Never include passwords, verification codes, card numbers, or other people's private information.
- Shorter is better: don't explain things the model already knows; capture only what is specific to this workflow and its pitfalls.

## Importing External Skills

- If the user gives a link (GitHub repo or directory, SKILL.md URL, zip, or `owner/repo`): call `skill_import` with `source` copied verbatim from the user. It saves the skill as-is (along with scripts and reference files) into Settings › Skills for immediate trial. Report what was added and let the user know they can disable or delete individual skills there; do not rewrite imported skills. If the repo contains many skills, the result will list them—ask the user which ones they want, then call `skill_import` again with `skills`.
- You can also mention that the user can paste a link or pick a file/folder themselves under Settings › Skills › Import Skill.
- Only when the user pastes raw notes or a procedure, or explicitly asks to "rewrite this as a ATLAS skill", reformat it into the structure above and save with `skill_save`. Preserve the core workflow, drop irrelevant parts (commands for other software, tools unavailable on a phone), and fill in any missing sections briefly from intent. Strip out any credentials or passwords from the original text.

## Saving and Reporting Back

1. Save with `skill_save`: pass the full document in `markdown`, and copy the user's request verbatim in `quote`.
2. It is only saved if the result returns `ok`. Tell the user what the result says: the skill name, whether it was newly created or updated, that it appears under Settings › Skills, and that ATLAS will try it first next time a matching task comes up.
3. If saving fails, fix the issue based on the error and try once more; if it still fails, report honestly that it wasn't saved and why—never say it was created.
4. Renaming and deleting aren't supported here: ask the user to delete the old skill in Settings › Skills. To rename one, save a new copy under the new name and ask the user to delete the old one.

## How to Verify

`skill_save` returns `ok` with the intended skill name, and your reply matches the result on both the name and whether it was created or updated.
