# Neon Flip

A 4×4 offline Lights Out puzzle game wrapped in a lightweight Android WebView app.

## Current features
- Progressive levels with limited-move challenges every fifth level
- Daily puzzle
- Free-play random puzzles
- Hint system based on precomputed optimal solutions
- Local progress saving
- Sound, vibration, pause, restart, and win feedback
- No ad or analytics SDK included

## Build a debug APK
1. Push this repository to GitHub (include the hidden `.github` folder).
2. Open the **Actions** tab and run **Build APK** (or push a commit).
3. Download the `neonflip-apk` artifact and install the APK on an Android test device.

The workflow uses Java 17 and Gradle 8.11.1. Android Studio can also open this project.

## Prepare a signed Play Store bundle
1. Create a release keystore and store it somewhere safe. Do not commit it.
2. Base64-encode the keystore file and add these GitHub repository Actions secrets: `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, and `ANDROID_KEY_PASSWORD`.
3. Run **Build signed Play Store AAB** from GitHub Actions.
4. Download `neonflip-release-aab` and upload it to Play Console internal testing.

See `store/PLAY-STORE-CHECKLIST.md` before publishing. A privacy policy template is in `store/privacy-policy-template.html`; replace its support-email and effective-date placeholders and publish it at a public HTTPS URL.

## Important release notes
- The debug workflow creates a test APK, not a Play Store-ready signed release.
- The signed AAB workflow requires your own keystore and the four GitHub secrets above.
- Re-check Play Console's current target API and policy requirements before release.
- Ads are not connected. Do not claim ad monetisation until an ad SDK, consent handling, and policy disclosures have actually been implemented.

## Manual game checks
1. Tap a corner, edge, and centre tile: 3, 4, and 5 tiles should flip.
2. Use Hint and tap the highlighted tile; repeat until solved.
3. Close and reopen mid-level, then press Play: the board should restore.
4. On level 5, run out of moves and verify Retry works.
5. Check mute, vibration, Back button, Pause, and airplane mode.
