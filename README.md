# KD MUSIC starter project

This is a native Android (Kotlin + Jetpack Compose + Media3) starter for KD MUSIC.

## Build a free debug APK using GitHub Actions
1. Create a GitHub account and a new **public** repository named `kd-music`.
2. Upload the contents of this folder to the repository (keep the `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build KD MUSIC APK** and press **Run workflow** (or push to `main`).
5. Open the completed workflow run, scroll to **Artifacts**, and download `KD-MUSIC-debug-apk`.
6. Extract the ZIP; install `app-debug.apk` on your Android phone.

## Important
- This is a UI + player starter, not a complete commercial music catalogue.
- The search currently filters the demo/category entries in the app. A real Indian-song search catalogue requires a licensed music API/provider.
- To play audio, add a direct HTTPS stream URL for audio you own or are licensed to stream. The first demo entry intentionally has no URL yet.
- Next development steps: connect a licensed catalogue/search API, implement a proper playback queue, favorites persistence, playlists, lyrics, and media-session/notification controls.
- GitHub Actions free usage has account and runner limits. No paid builder is required, but internet hosting/catalogue costs may apply later.
