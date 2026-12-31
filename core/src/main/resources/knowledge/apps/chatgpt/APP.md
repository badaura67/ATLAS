---
name: chatgpt
display: ChatGPT
packages: ["com.openai.chatgpt"]
aliases: ["ChatGPT", "chatgpt", "OpenAI"]
open: ChatGPT
description: "Official OpenAI conversational AI: text Q&A, voice chat, and multimodal image recognition"
---
## Overview
ChatGPT is OpenAI's official AI assistant app, package name `com.openai.chatgpt`. It supports natural-language conversation, writing, coding help, image understanding, and real-time voice interaction.

## Interface
The main screen is minimal and divided into a few clear areas:
- **Top Bar**: Two-line hamburger menu on the left (opens the side chat history drawer and settings), active model switcher pill in the center (e.g., "ChatGPT" or a specific model label), and new-chat icon (pen icon) on the right.
- **Sidebar**: Slides out from the left with a chat-history search bar and "New Chat" at the top, past conversation titles grouped by time in the middle, and account info plus the Settings gear at the bottom.
- **Conversation Pane**: Message stream in the center (user prompts aligned right; ChatGPT replies on the left with copy, retry, read-aloud, and feedback icons).
- **Bottom Input Bar**: Includes the "+" attachment button (camera, photo library, document upload, or search), headphone icon (enters real-time Advanced Voice Mode), text input "Message", and upward send-arrow button on the right.

## Features
- **Start a New Chat and Switch History**:
  - Tap the pen icon in the top right to clear the current view and start a new topic.
  - Open the left sidebar and tap a past title to resume that conversation and ask follow-up questions.
- **Type and Send a Prompt**:
  - Enter your question in the bottom input box and tap the send arrow on the right. While generating, this button turns into a black square (Stop icon); tap it to interrupt the response.
- **Multimodal Image Recognition**:
  - Tap "+" on the left of the input box and select "Camera" to take a photo live, or "Photos" to pick a saved screenshot, add a prompt, and send.
- **Advanced Voice Mode (Voice Mode)**:
  - Tap the headphone icon to enter the full-screen animated voice-orb mode, where you can talk to the AI in real time over the microphone without typing. Tap the circular microphone button at the bottom to mute, or tap "X" in the bottom right to exit back to text chat.

## Known Behaviors
- **Full-Screen Voice Overlay**: Voice Mode covers the text chat with a dark animated background; tap "X" to exit before reading text responses again.
- **Model Usage Limit Notices**: Heavy use of advanced reasoning models or free-tier accounts may trigger a notice stating you have reached the model's limit and have been switched to a standard model.
- **Login Verification**: On first launch or when authorization expires, prompts such as "Continue with Google", "Sign in with Apple", or email entry appear as part of standard sign-in security.
