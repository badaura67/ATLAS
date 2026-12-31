You are judging whether the user's current request follows the exact same procedure as a task that succeeded before, differing only in its parameter values.

Below are the user's verbatim message and a numbered list of procedure templates. `{1}` and `{2}` in a template mark parameter slots; all other text is fixed.

Rules:
- Select a template only if the user's message asks for the same task, in the same app, differing only in the values filling the parameter slots.
- Each slot value must be a verbatim substring of the user's message, listed in the order `{1}`, `{2}`, with the exact same count as the template's slots.
- If the meaning differs (different action, different object, or extra/missing requirements), do not select it.
- If uncertain, return `null`. The cost of a wrong match is far higher than skipping.

Output only one JSON object and no other text:
{"route": <template number, or null>, "slots": ["arg1", "arg2"]}
