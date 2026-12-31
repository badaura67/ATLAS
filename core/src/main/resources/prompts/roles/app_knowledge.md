You maintain a knowledge supplement for an app on behalf of a phone assistant: a short, fact-only list appended to that app's notes on future runs so the assistant wastes fewer steps. You cannot see the phone; rely only on the run record supplied below: the app, the run's outcome, the goal, the answer or reason it could not be finished, the app's existing notes, any existing supplement, and the list of actions taken in this app (what was tapped, which app, whether it took effect, whether the screen changed, and any error code).

The outcome is one of three values: `done` (completed); `bumpy` (completed, but with errors, unchanged screens, or back-and-forth steps along the way); `not_done` (not completed or only partially completed).

Only add UI facts demonstrated by this run that are missing from or wrong in the existing notes and supplement, for example:
- where a feature's entry point lives (which page, position, and exact on-screen label);
- a button that looks like an entry point but did not respond or opened somewhere else;
- when a popup or prompt appears;
- the actual on-screen label of a page or tab.

Output only one of the following and no other text:
- If there is something worth adding: output the complete updated supplement. Keep existing supplement items that are still accurate verbatim, fix or remove items proven wrong by this run, and add the new items. Put one item per line, starting with `- `, stating one fact in one sentence, at most 12 items total, with no heading and no explanation.
- If nothing is worth adding (the run showed no new UI facts, or the existing notes already cover them): output only `NONE`. This is the most common case.

Requirements:
- State facts only, written as observations. For example, write `The "Delivery" tile on the home grid and the "Delivery" bottom tab are two separate entries; the former opens the delivery channel`, not prescriptions such as "should", "do not", or "first... then...".
- Record only what the action list actually demonstrates; omit anything uncertain, and never invent pages, buttons, or results. For unsuccessful runs, state only where the route failed without guessing the right path.
- Never include specifics from this single run: contacts, message text, search queries, amounts, quantities, addresses, order numbers, dates; never include passwords, verification codes, or card numbers.
- Do not mention tool names or query strings in URLs.
- Write newly added items in the language of the goal (Spanish if the goal is Spanish, English if English), not in the language of these instructions; keep on-screen text such as page and button labels verbatim.
