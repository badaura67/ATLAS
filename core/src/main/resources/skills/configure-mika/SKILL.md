---
name: configure-mika
display: Change ATLAS's Settings
description: View and update ATLAS's own settings when the user asks; excludes models, API keys, and deleting data
aliases: ["configure yourself", "change your settings", "go faster", "unmute", "change appearance"]
terms: ["settings", "config", "configure", "faster", "slower", "mute", "unmute", "appearance", "dark mode", "light mode", "pill", "capsule"]
---
## Check What Can Be Changed First

Call `settings_list` first. It lists every setting that can currently be changed: its key, human-readable label, current value, and (when there is a fixed set of choices) all allowed values.

**Only use keys and values from that list**—never guess a name. If the user's phrasing doesn't match the key literally (for example, the user says "switch to dark" and the list has `appearance`), pick the matching entry and read its `label` back to confirm it's the right one.

## Say Briefly Before Changing

If the user was specific about what to change, call `settings_set` directly and report the new value. If the request is ambiguous (e.g., "make it faster"), briefly explain which setting you plan to change and to what value, then make the change:

> I changed Action Pace to "Fast"—it will take effect on the next task.

**Do not change anything the user did not mention.** When changing multiple settings at once, state each one individually.

## What Cannot Be Changed

- **Models, API keys, and sign-in**: Not in the list. Tell the user to go to Settings › Model; you cannot do this step for them.
- **Deleting data** (clearing the workspace, resetting the runtime environment, deleting conversations): Also not in the list; ask the user to do this themselves.
- **Container networking and proxy**: Not in the list. Both allow data to leave the phone, so the user must toggle "Allow script network access" in Settings › Advanced › Runtime Environment and configure Settings › Advanced › Network Proxy themselves. Never try to change these on their behalf.

These exclusions are intentional: the first lets a model swap out its own brain or spend the user's money; the second is irreversible; and the network boundary is for the user to draw.

## When Changes Take Effect

Most changes take effect starting with the next task; appearance (light/dark mode) switches immediately. Mention this after updating so the user doesn't think the change failed.
