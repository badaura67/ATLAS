---
name: google-calendar
display: Google Calendar
packages: ["com.google.android.calendar"]
aliases: ["Google Calendar", "Calendar"]
sites: ["calendar.google.com"]
open: Google Calendar
description: "Scheduling and time management: event creation, multiple calendar views, and reminders"
---
## Overview
Google Calendar is Google's official scheduling and time-management app, package name `com.google.android.calendar`. See `calendar.google.com` for website knowledge. It supports creating events, tracking tasks, and viewing schedules on mobile.

## Interface
The top bar has the hamburger menu on the left, the current month title in the center (tap to expand the mini-calendar and jump to a date), and a "Today" button (calendar icon with today's date), search magnifying glass, and account avatar on the right.
- **Navigation Drawer**: Switch between primary views: "Schedule" (continuous agenda), "Day", "3 Days", "Week", and "Month". Below are checkboxes for each Google account and its sub-calendars (Personal events, Work, Tasks, Birthdays, Public holidays).
- **Floating Create Button (+)**: Colorful "+" button at the bottom right; tapping reveals "Event" and "Task" options.
- **Event Detail Page**: Tapping any event block opens a full-screen view showing title, start/end time, location, Google Meet link, guest list (with RSVP status: Accepted / Maybe / Declined), and notes. Top bar has an Edit pencil icon and a three-dot menu containing Delete.

## Features
- **Switch Views to Inspect Schedules**:
  - To inspect a specific day's schedule, switch to "Day" or "Schedule" view in the side drawer and scroll vertically along the timeline to check details and conflicts.
- **Create a New Event**:
  - Tap "+" at the bottom right, select "Event", and enter a title at the top.
  - **Time Settings**: Events are not all-day by default. For timed events, adjust the start and end time pickers; for all-day events, turn on the "All-day" toggle.
  - **Add Location and Notification**: Enter an address in "Add location" and configure a reminder (e.g., 10 minutes before or 1 day before) in "Add notification".
  - Tap "Save" in the top right to finish creating the event.
- **Delete or Edit Recurring Events**:
  - Open the event card, tap the top-right three-dot menu, and select "Delete". For recurring events, a confirmation dialog prompts: "This event", "This and following events", or "All events"—select accurately according to the task instructions.

## Known Behaviors
- **Multiple Accounts and Hidden Calendars**: If multiple Google accounts are signed in, events may live in different work or personal calendars. If an expected event is missing from the main view, open the side drawer and verify that the target calendar checkbox is enabled.
- **Permission Prompt**: First launch may request the system permission to read and write calendar data.
