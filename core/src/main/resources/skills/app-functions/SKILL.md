---
name: app-functions
display: Built-in App Functions
description: Call AppFunctions directly on Android 16+ apps instead of tapping through the UI
aliases: ["AppFunctions", "app function", "app functions"]
terms: ["AppFunctions", "app_function", "app function", "no UI", "background execution", "device state"]
---
## Entry Point

Starting with Android 16 (SDK 36), some apps declare functions that can be called directly (`AppFunctions`): the system launches the app in the background, runs the function without opening its UI, and returns the result. Before interacting with an app's UI, check whether it exposes a suitable function; if none fits or the device is below Android 16, operate the UI normally.

## Steps

1. **List functions**: Use `phone_system_command` to run `cmd app_function list-app-functions --package <package_name>`. The output includes each function's id (`<package_name>#<function_name>`), parameters, and return description. If you don't know the package name yet, look it up from the app name first.
2. **Pick a function**: Only pick a function whose description clearly completes this step. Read/lookup functions (`get*`, `search*`, `list*`) can be called directly. Treat functions that mutate data or settings the same as doing it in the UI—never make changes the user didn't ask for.
3. **Execute**: Run `cmd app_function execute-app-function --package <package_name> --function '<function_id>' --parameters '<json_params>'`. Format parameters as single-line JSON matching the description, wrapped in single quotes.
4. **Inspect the result**: Results are structured. If it errors, check the error message, fix the parameters, and retry once; if it still fails, fall back to the UI.

## Common Pitfalls

- If `cmd app_function` doesn't exist or returns an empty list, the phone is below Android 16 or the app doesn't expose any functions—switch directly to the UI instead of retrying different syntax.
- Always pass the full function id (including package name and `#`), and match parameter names and types to the description.
- Functions run purely in the background with no visual change on screen; don't re-run one just because the UI didn't move.
- Never call functions on an app the user has blocked ATLAS from accessing.

## How to Verify (Evidence)

The function call returns success and its payload (or a follow-up read function call) confirms the action took effect; open the app to double-check visually when needed.

## When to Stop and Hand Off

Stop and ask the user when a required parameter is only known by them (account, amount, or ambiguous recipient), or when the call performs an irreversible action like payment or deletion.
