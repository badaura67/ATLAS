---
name: reddit
display: Reddit
packages: ["com.reddit.frontpage"]
aliases: ["Reddit", "reddit"]
open: Reddit
description: "Community forum: subreddits, posting, voting, threaded comments, and messaging"
---
## Overview
Reddit is a global community forum and content aggregation app, package name `com.reddit.frontpage`. Content is organized into subreddits (prefixed with `r/`), and users earn community reputation (Karma) by posting, upvoting/downvoting, commenting, and interacting.

## Interface
The bottom navigation bar contains five tabs: "Home", "Communities", "+" (Create Post), "Chat", and "Inbox".
- **Home**: At the top left, switch between "Home" (subscribed feed), "Popular", and "Watch" (video feed). On the top right are the search magnifying glass and profile avatar. Post cards show the subreddit name (`r/...`), author, timestamp, title, text or image/video, Upvote/Downvote buttons, comment count, and share button.
- **Communities List**: Shows "Recently Visited", "Your Communities", and "Custom Feeds". Entering a subreddit shows its banner, description, member count, and "Join" button at the top.
- **Post Detail Page**: Tapping a post card opens the full post text or wide media at the top, followed by the comment sort selector (Best, Top, New, Controversial) and a multi-level nested comment tree. Each comment has a vertical collapse line on the left, with voting, "Reply", and share buttons below.
- **Post Composer**: Accessed from the bottom `+` button. At the top is the "Select a community" picker, followed by post type tabs (Text, Images, Video, Link, Poll), title and body inputs, "Add tags and flair", NSFW and Spoiler toggles, and "Next / Post" in the top right.

## Features
- **Browsing & Voting (Upvote/Downvote)**:
  - Posts and comments have up and down arrows: tapping the up arrow (Upvote) turns it orange; tapping the down arrow (Downvote) turns it purple; tapping the active arrow again removes the vote.
- **Create a Post**:
  - Tap `+` on the bottom bar, then search and choose a target community under "Select a community".
  - Enter the required "Title"; depending on the post type, add body text, images, or a link.
  - **Add required Flair**: Many subreddits require post flair. If "Next" or "Post" in the top right is grayed out, tap "Add tags and flair", select an option from the bottom sheet (e.g., Discussion, News), and tap "Apply" to enable posting.
  - Tap "Post" in the top right to publish.
- **Commenting & Nested Replies (Comment & Reply)**:
  - **Comment on a post**: Type in the persistent "Add a comment" field at the bottom of the post detail page and tap the blue paper-plane/arrow button on the right to send.
  - **Reply to a comment**: Tap the "Reply" button with the arrow under a specific comment, write your reply in the sheet, and send to create a nested threaded reply.
  - **Collapse a comment thread**: Tap a comment body or long-press it to collapse the comment and all child replies into a single line for quick skimming.
- **Building Karma**:
  - Karma is split into Post Karma and Comment Karma.
  - New accounts typically build Karma in low-threshold general subreddits (such as `r/AskReddit`, `r/casualiama`, `r/aww`) by leaving helpful, relatable comments on active threads (sorted by Rising or Hot) to earn upvotes, or sharing quality posts in communities that allow new users.
- **Search Scope**:
  - Search from Home searches site-wide. Inside a subreddit, the search bar displays the `r/subreddit` prefix and restricts results to posts and comments in that community.

## Known Behaviors
- **State Persistence**: If you exited while viewing a post or deep inside a comment thread, reopening the app often returns directly to that post. Tap the top-left `←` arrow to navigate back to the subreddit or Home.
- **NSFW / Spoiler Masks**: Sensitive or spoiler-tagged media is blurred by default with an "18+" or "Spoiler" badge. Tap "Yes / View" in the center to unblur it.
- **New Account & Karma Thresholds**: Strict subreddits (such as trading, Q&A, or technical communities) enforce minimum account age or Karma requirements. Posts that do not meet them are automatically removed by AutoModerator, with an explanation sent to Inbox.
- **Rating & Notification Prompts**: In-app cards such as "Rate Reddit" or "Turn on notifications" appear frequently; dismiss them with "Not now" or "No thanks".
