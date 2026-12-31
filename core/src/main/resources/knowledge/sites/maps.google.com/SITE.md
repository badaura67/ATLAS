---
name: maps.google.com
display: Google Maps
description: Look up place details and driving, transit, and walking directions
domains: ["maps.google.com"]
aliases: ["Google Maps"]
apps: ["google-maps"]
open: maps.google.com
mode: desktop
---
## What it is
Google's web maps service for looking up place details and routes, usually without signing in. The resolved URL lives under `google.com/maps`, sharing the `google.com` domain with services like Google Flights.

## Pages and URLs
- Search: `https://www.google.com/maps/search/<encoded-query>`.
- Directions: `https://www.google.com/maps/dir/<encoded-origin>/<encoded-destination>`.

## Features
- **Places**: Name, address, rating and review count, open status, full opening hours, and phone number. Opening hours and phone number must be expanded in the detail pane to view.
- **Directions**: Open the directions panel, enter origin and destination, and switch travel modes (driving, transit, walking, etc.). Each mode lists multiple route options with duration, distance, roads or transit lines, and notes.

## Known behavior
- Having a place name in the URL does not guarantee that place is selected on screen; many branches share names, so confirm the displayed name, address, and city.
- Pressing Enter directly in the origin or destination field may select the current location, a recent search, or another branch with the same name; picking from the autocomplete list is more reliable.
- Switching travel modes or selecting another route card reloads the pane, so previously read values belong to the prior state.
