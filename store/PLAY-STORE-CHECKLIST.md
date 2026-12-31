# Neon Flip — Play Store release checklist

## Before publishing
- [ ] Replace the developer support email and effective-date placeholders in `privacy-policy-template.html`.
- [ ] Publish the privacy policy at a public HTTPS URL and enter that URL in Play Console.
- [ ] Complete the Play Console Data safety form accurately. Current app code stores game progress locally and contains no ad or analytics SDK; re-check after every dependency or feature change.
- [ ] Complete the content rating questionnaire and target-audience declarations accurately.
- [ ] Check Play Console's current target API requirement before submitting; raise `targetSdk` if required.
- [ ] Test the debug APK on real Android devices, including small screens and recent Android versions.
- [ ] Test fresh install, upgrade, offline mode, restart/resume, daily puzzle rollover, hint, mute, vibration, pause, and back navigation.
- [ ] Review all store screenshots and ensure they match the final build.
- [ ] Create and safely back up a release keystore. Never commit it to Git.
- [ ] Add GitHub Actions secrets: `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`.
- [ ] Run the “Build signed Play Store AAB” workflow and upload the generated AAB to Play Console internal testing.
- [ ] Complete internal testing and fix any crashes or policy issues before production rollout.

## Build outputs
- Debug APK: GitHub Actions → “Build APK” → `neonflip-apk` artifact.
- Signed Android App Bundle: GitHub Actions → “Build signed Play Store AAB” → `neonflip-release-aab` artifact.

## Important
The release workflow cannot sign anything until you create your own keystore and configure the four GitHub repository secrets. Keep an offline backup of the keystore and passwords. If the keystore is lost, future updates can become difficult or impossible.
