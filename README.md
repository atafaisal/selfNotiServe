# Notification Action Agent - Starter Project

This repository is a starter Android project (Kotlin + Jetpack Compose) that implements an MVP for a Notification Action Agent.
It captures notifications, stores them in Room, and provides suggested actions. LLM integration is pluggable and disabled by default.

## How to build the APK via GitHub Actions (CI)
1. Push this repo to GitHub (create a private repository if you prefer).
2. On GitHub, go to **Settings > Secrets and variables > Actions** and add secrets:
   - `ANDROID_KEYSTORE_BASE64` (optional) — base64 of your release keystore (if producing release APK)
   - `LLM_API_KEY` (optional) — API key for your preferred LLM provider (if you enable cloud processing)
3. Trigger the workflow in `.github/workflows/android-build.yml` by pushing to the `main` branch.
4. The workflow will build the debug APK and upload it as an artifact.

## Build locally
- Open the project in Android Studio (Arctic Fox / Bumblebee or newer).
- Install required SDKs (API 31 recommended).
- Run the app on a device or emulator.

## Notes
- This is a scaffold / starter. The CI workflow builds a debug APK using GitHub Actions.
- The `app` module contains the core Kotlin code. Customize `config` and `secrets.properties` to wire up LLM provider.
