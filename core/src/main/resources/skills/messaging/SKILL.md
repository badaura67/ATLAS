---
name: messaging
display: Messages & Email
description: Read chats and emails, draft replies, send them to the right recipient, and confirm delivery
aliases: ["send message", "reply to message", "send email", "check unread"]
apps: ["wechat", "feishu"]
sites: ["instagram.com"]
terms: ["send message", "reply", "email", "chat", "group", "unread", "forward", "draft"]
---
## Entry Point

First confirm whether the user wants to read, draft, or send, plus which app and account to use. Use the exact app the user named; if it won't open or isn't logged in, report that honestly.

## Steps

1. **Read**: Check the conversation list or inbox first, open the right thread, and read the full body. Scroll up for earlier context when needed, paying attention to sender, timestamp, group members, and attachments. Judge unread status by the red dot or badge count in the list.
2. **Identify the recipient**: Locate the recipient by remark/alias, nickname, group name, or email address. When multiple contacts, groups, or official accounts share a name, open their profiles to verify. For email, use the real address from contacts or prior threads.
3. **Draft**: Write according to the user's intent. If the user only asked for a draft, return it and stop there; if they asked to send, proceed directly without asking again.
4. **Send**: Open the right chat or compose screen, enter the message and attach any files, then double-check both the recipient and full text before sending.
5. **Confirm**: After sending, find the sent message bubble in the thread—or the email in Sent—and check that there is no failed-to-send indicator.

## Common Pitfalls

- Search results often contain multiple accounts with the same name; check avatars and remark names carefully so you don't message the wrong person.
- An empty input box does not guarantee delivery; on poor networks a message may stay stuck on "Sending" or show a red exclamation mark. If you don't see it sent, check the thread state before retrying so you don't double-send.
- Some keyboards or input settings treat Enter as Send—use the newline key or enter paragraphs separately for multi-line messages.
- Previews in the conversation list show only the opening snippet, not the full message.

## How to Verify (Evidence)

For reading: every key point and timestamp comes from the opened chat or email body. For sending: the message appears as sent in the thread (or in Sent for email) with the right recipient and text.

## When to Stop and Hand Off

Hand off to the user when login or a verification code is required, or when the recipient or message content is ambiguous and requires the user to choose.
