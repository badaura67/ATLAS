# ATLAS

**An English-first, on-device AI agent for Android powered by Google Gemini (with Vertex AI & 20+ model providers).**

ATLAS is a renamed, fully English derivative of [Mika](https://github.com/wangzan101/Mika) (Apache-2.0), preserving all core capabilities while locking the UI, built-in prompts, skills, app/website knowledge, and runtime messages to English and defaulting to **Google Gemini**.

## Key Changes from Upstream Mika
- **New identity**: Renamed to **ATLAS** (`com.atlas.agent`, v1.0.0) with separate package ID and app resources.
- **Fully English**:
  - UI locked strictly to English (`en`) across Android 10–16 (`values/` only, `locales_config.xml` set to `en`).
  - All built-in prompts (`core/src/main/resources/prompts/`), skills (`core/src/main/resources/skills/`), app & site knowledge (`core/src/main/resources/knowledge/`), and web/mini-app assets translated to English.
  - All user-visible and model-facing runtime strings in `:app` and `:core` (tool labels, errors, status, voice personas, call prompts, and default directives) translated to English.
  - Multilingual screen/safety word detectors are preserved so ATLAS still catches irreversible buttons, logins, and CAPTCHAs across third-party apps.
- **Google Gemini & Google Cloud Vertex AI**:
  - **Google Gemini** (`https://generativelanguage.googleapis.com`) is now the default provider (1M context window, vision enabled).
  - Added a built-in **Google Cloud Vertex AI** OpenAI-compatible preset (`https://{location}-aiplatform.googleapis.com/v1/projects/{project_id}/locations/{location}/endpoints/openapi`) with `{location}` / `{project_id}` validation and direct Cloud Console linking.

## Core Capabilities
- **Virtual-screen Android automation**: Operates apps on a separate background display via wireless debugging / Shizuku + Accessibility + ML Kit / Tesseract OCR.
- **Built-in desktop-class browser**: Persistent WebView browser with logins, downloads, uploads, and script reading.
- **Embedded Linux sandbox**: Runs Python, Node, and shell scripts on-device (arm64 rootfs).
- **AI voice calls**: Standard and real-time voice calling (Gemini Live, OpenAI Realtime, Volcengine), call summaries, and follow-up drafts.
- **Automation, mini-apps & MCP**: Scheduled tasks, persistent memory, custom skills, mini-apps, and remote control via CLI / MCP / Tailscale.

## Building from Source
Requirements: JDK 17+, Android SDK 36 (`compileSdk = 36`, `targetSdk = 35`, `minSdk = 29`), Go 1.22+ (for `libmikats.so`).

```bash
./gradlew :app:assembleDebug
```

The compiled debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Configuring Google Gemini / Vertex AI
1. Install ATLAS on your Android device (Android 12+ recommended for virtual-screen app control; Android 14+ ideal).
2. Open **Settings › Model** — **Gemini** is selected by default. Paste your API key from [Google AI Studio](https://aistudio.google.com/app/apikey).
3. To use **Google Cloud Vertex AI**, pick the **Google Cloud Vertex AI** preset, replace `{location}` and `{project_id}` in the endpoint URL, and enter your Vertex AI OAuth access token / API key.

## License & Attribution
Licensed under [Apache-2.0](LICENSE). See [NOTICE](NOTICE) and [licenses/THIRD_PARTY_NOTICES.md](licenses/THIRD_PARTY_NOTICES.md).

Derived from [wangzan101/Mika](https://github.com/wangzan101/Mika) (Copyright 2026 wangzan101).
