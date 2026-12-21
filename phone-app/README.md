# APK Lab for iPhone

A small iPhone app for the lab's one-tap converter. Pick an APK, XAPK, APKM, APKS or AAB (or paste a link,
`gh:owner/repo` or `fdroid:package.id`), tap **Convert**, and the IPA comes back. Nothing is converted on the phone:
the app sends the file to the `inbox` release, starts the `apk-lab` workflow on GitHub, follows its jobs, and
downloads the finished IPA, the same calls `agent/apk2ipa.py` makes.

- **Sign-in:** a GitHub token with `repo` and `workflow`, pasted once. It is kept in the iOS Keychain and only sent to
  api.github.com. The app's **Make a token on GitHub** button opens the token page with those boxes ticked.
- **Getting the IPA:** it downloads by itself when the run finishes (Settings can turn that off), then Share, Files
  (On My iPhone > APK Lab > IPAs), **Install with SideStore** or **Open in LiveContainer**.
- **Opening files:** APK Lab is offered in Files and the share sheet for Android packages ("Open in APK Lab").
- **Another lab:** Settings > Which lab takes `owner/repo` for your own copy.
- **Offline:** Options (or Settings) > **Offline (no internet)** makes the converted app run as a phone in airplane
  mode, so apps and games with an offline mode use it. Licence and sign-in checks still fail, as they would offline.

Build: `.github/workflows/phone-app.yml` makes the unsigned IPA on a Mac runner and runs an end-to-end simulator
check (sign in, send a real APK through the app, wait for the conversion, reopen the app, download the IPA). Each
build is released as `phoneapp-build-N` with screenshots. Install the IPA with SideStore or LiveContainer.
