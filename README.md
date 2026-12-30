# APK to IPA

Turn an Android app into an iPhone app. Give it an APK (or XAPK, APKM, APKS, AAB) and it hands back an unsigned
IPA you can sideload. It's made for developers who want their app on iPhone but don't know how to convert it, so it's
one tap: no porting, no Mac needed, and no AI in the conversion.

> **Preview.** This is an early release. Many apps work, some partly, and some can't work at all (see
> [What can't work](#what-cant-work)). Everything so far has been tested in the iPhone Simulator and on the lab's
> Linux test bench; real-iPhone testing is still to come.

> **Your copy is public unless you make it private.** On a public copy of this repo, anyone can download the APKs
> you send to it and the IPAs it builds. Send only apps you're allowed to share, or see
> [Keeping it private](#keeping-it-private).

## Status

<!-- status:start -->
_Last updated 2026-12-30. Not yet confirmed on a real iPhone: every number here comes from the iPhone Simulator or the lab's Linux test bench._

- **Android apps (Java/Kotlin):** of 210 open-source apps tried on the Linux test bench, 196 show their first screen (93%) and 186 run with no error logged (89%). Median tap response 2 ms, 60 fps (the bench's own timing, not an iPhone's).
- Flutter: 8 of 9 test apps run in the iPhone Simulator. React Native: 5 of 5.
- Unity: converted by the one-tap converter (Dec 30). All 6 test games start in the iPhone Simulator from it: Pendulum, Jump Ball and Capybara Adventure play, the 32-bit Flappy Bird reaches its Get Ready screen, and Charades and Sandwired were only watched starting. Capybara keeps playing past Game Over (watched for 14 minutes) now that its ads start.
- Unreal Engine 5: converted by the one-tap converter (Dec 30). Horse Poker plays a full hand in the iPhone Simulator from it; USPSA Match starts there and plays on the Linux test bench.
- Godot: Dice Roller and Merge 2048 play in the iPhone Simulator. Godot, GameMaker and LÖVE games are converted by the one-tap converter.
- Unity games now draw through Metal in the Simulator: 26 to 55 fps there (Pendulum 26, Charades and Sandwired about 53, Flappy Bird 51). Godot and other engines still draw only a few frames a second in the Simulator; real speed needs a real iPhone.

The full app-by-app results are on the `r-droid-wide` branch (droid wide 35).
<!-- status:end -->

## Start here

There are three ways to convert. All of them run on **your own copy** of this repo and your own free GitHub
Actions minutes, so your apps and IPAs stay yours.

1. **With an app, no GitHub pages or terminal:** APK2IPA for Windows, APK to IPA for Linux, or APK Lab for iPhone.
   See **[APPS-TUTORIAL.md](APPS-TUTORIAL.md)**, with a picture of every step.
2. **From GitHub, by hand:** fork the repo, then **Actions → apk-lab → Run workflow**. See
   **[TUTORIAL.md](TUTORIAL.md)**, which starts from nothing and takes about ten minutes to set up.
3. **From a script or an AI agent:** `agent/apk2ipa.py` and its MCP server (below).

The IPA comes back from the same run: the download link is at the top of the run's summary page, the file is under
**Artifacts**, and it is also released as `<App>-ipa-<run>`. Install it like any sideloaded app (SideStore, AltStore,
LiveContainer, TrollStore and so on).

## What converts

| Kind of app | How it's converted | One tap? |
|---|---|---|
| Android apps in Java or Kotlin (views or Jetpack Compose) | the app's own code runs on the lab's Android-lite runtime, compiled for iPhone | yes |
| Web apps (Cordova, Capacitor, HTML5) | the app's pages go in an iPhone web-view shell | yes |
| Godot games | the game's data goes in a prebuilt Godot iPhone build | yes |
| GameMaker games | the game's data runs on the open-source Butterscotch runner | yes |
| LÖVE games | `game.love` runs on LÖVE's own iPhone build | yes |
| Unity and Unreal games | the game's own code and its engine's native code are translated (32-bit Unity games are recompiled to 64-bit), on the same runtime | yes |
| Flutter, React Native and libGDX apps | the app's own code and its engine's native code are translated, on the same runtime | yes |
| Anything else | detected; the run names the route that handles it | no |

Package handling: split packages (XAPK, APKM, APKS) are merged into one APK, an AAB becomes bundletool's universal
APK, and an XAPK's OBB game data goes inside the app. The format is read from the file itself, not its name.

### Android features that become iPhone features

Where Android uses a Google or system service, the converted app uses Apple's own one:

- **Google sign-in, billing, push and maps:** Sign in with Apple, StoreKit, Apple push (APNs), MapKit, and Core
  Location for location. These need your own Apple developer setup (App Store Connect products, push certificate,
  Sign in with Apple on your server, signing); the missing-parts report lists what each app needs.
- **Google ads (AdMob):** swapped for Google's own iPhone ads kit, with your iPhone ad codes. See
  [TUTORIAL.md](TUTORIAL.md#apps-with-google-ads-admob).
- **Keyboards, home-screen widgets and share targets:** an iPhone keyboard, WidgetKit widgets and the share sheet.
- **VPN apps:** Android's VPN service becomes an iPhone VPN (a Network Extension packet tunnel, shown in Settings >
  VPN). **It needs a paid Apple developer account:** iPhone only switches a VPN on when the IPA is signed with a
  paid account whose profiles have the Network Extensions capability. With a free Apple ID (SideStore, AltStore) the
  app installs and opens, but its VPN can't be added. See [TUTORIAL.md](TUTORIAL.md#vpn-apps-paid-account-needed).
- **Camera, video and media players:** camera2, CameraX, VideoView and Media3/ExoPlayer go through Apple's camera
  and video frameworks.
- **Offline switch:** the app runs as if the phone were in airplane mode, so apps and games with an offline mode use it.

### The missing-parts report

Every run comes with a report of what didn't translate: Android parts the runtime doesn't have yet, errors it caught,
native code, and Google services. Its first line says in plain words what stopped the app, if anything. It can be
emailed to you, and it ends with a block of text you can send back so those parts get added.

**Sharing a report with the developer (optional, off by default):** to help get the missing parts into the translator,
turn on **Offer to share each report with the developer** in the app's Settings (Windows, Linux or APK Lab for
iPhone). After a conversion the app shows the report exactly as it would go, and **Open on GitHub** fills in a new
issue on [duckyisc00l/apk-to-ipa-lab](https://github.com/duckyisc00l/apk-to-ipa-lab/issues) for you to read and
submit yourself, or close. Only that text goes: the app's name, package and the parts list, with links, email
addresses and user names taken out. Your app, the IPA and your tokens never do. Issues are public and show your
GitHub name. Runs started from the Actions tab of your own copy have the same link at the bottom of the run's page.
The text is in `<Name>-report-for-developer.txt` next to the IPA, made by `ci/report/share.py`.

**AI fill-in (optional, off by default):** the conversion never uses AI. If you want, a model of your choice can write
the missing parts for your build, with your own API key in a secret named `AI_API_KEY`. See
[TUTORIAL.md](TUTORIAL.md#optional-ai-fill-in).

## What can't work

Some apps can't be converted, by this tool or any other:

- **Copy protection (DRM)**, such as protected video streams.
- **Play Integrity and SafetyNet:** apps that refuse to run unless Google confirms the phone is a genuine Android device.
- **Anti-cheat** in games.
- **Google's server-side checks:** Google sign-in tokens checked by the app's server, and Play purchase validation.
  These are **flagged in the report, never faked**: the app's developer moves them to Apple's versions on their server.
- **Jobs iPhone doesn't let an app take:** home-screen launchers, default SMS and phone apps, accessibility services,
  root tools and apps that reach Android's hidden system parts. Launchers, SMS, dialler and accessibility apps still
  convert as ordinary apps.
- **Apps with their own browser engine** (Tor Browser, Firefox's Gecko): iPhone apps must use Apple's WebKit.

## Your own copy

Fork this repo (or copy it), keep the name `apk-to-ipa-lab`, open its **Actions** tab once and allow workflows, and
it works as is. Keep it public: on GitHub's free plan, public repos get Actions minutes and storage for free. Mind that in a public copy, the apps you send and the IPAs it builds are public downloads too, so send only apps you're allowed to share, or keep your copy private (fewer free Actions minutes). Every
workflow uses its own repo's releases, and the web route borrows this lab's prebuilt shell until your copy builds its
own (`fast-shell`).

## Keeping it private

In a public copy, the apps you send and the IPAs it builds can be downloaded by anyone. Two ways to keep an app to
yourself:

- **A private copy on GitHub.** A fork of a public repo can't be made private, so use GitHub's **Import repository**
  (the **+** at the top right) with this repo's address, and choose **Private**. Conversions then work the same way.
  The catch is Actions minutes: private repos get 2,000 free minutes a month on GitHub's free plan, and macOS minutes
  count ten times over, so one big game can use them up.
- **On your own PC.** The Windows and Linux apps convert Java/Kotlin apps and web apps on the PC itself, with no Mac,
  and the app never goes to GitHub. Other kinds (games, Flutter, React Native) can't be converted on the PC yet: the
  app asks before it sends one to your lab online. On the PC there's no iPhone Simulator test run. If you turn on the
  AI fill-in, the missing parts and the code that calls them go to the AI provider you picked.

## From a script or an AI agent

`agent/apk2ipa.py` starts a conversion, waits, and prints JSON (standard-library Python, nothing to install). It
uses **your own** GitHub token from `GH_TOKEN`, `GITHUB_TOKEN` or `gh auth token`; nothing is stored. The token
needs Actions and Contents write access on the lab it runs.

Which lab it runs on: `--repo owner/name` (MCP: the `repo` argument), else `APK2IPA_REPO`, else **your own**
`apk-to-ipa-lab` (found from the token's account), else this original lab, which only its owner's token can run.
So an agent with your token uses your copy without being told.

```
python3 agent/apk2ipa.py convert fdroid:org.example.app --wait
python3 agent/apk2ipa.py convert ./MyGame.xapk          # a local file is uploaded to the inbox release first
python3 agent/apk2ipa.py status <run id>                # ok, ipa_url, release_url, format, engine, or why it failed
python3 agent/apk2ipa.py list
```

`agent/apk2ipa_mcp.py` is the same as an MCP server (stdio), with the tools `convert_apk`,
`get_conversion_status`, `wait_for_conversion` and `list_conversions`:

```
claude mcp add apk2ipa -e GH_TOKEN=<your token> -- python3 /path/to/apk-to-ipa-lab/agent/apk2ipa_mcp.py
# a lab under another name: add  -e APK2IPA_REPO=you/your-lab
```

Any MCP client works the same way: command `python3`, argument the script's path, `GH_TOKEN` in its environment.
An agent calls `convert_apk`, then `get_conversion_status` until `done` is true; `ipa_url` is the IPA. Each run's
`deliver` job also leaves one JSON line (a check-run annotation titled `apk2ipa-result`) for other tools to read.

## Use it on apps you're allowed to

Convert your own apps, or apps whose licence lets you. A converted app keeps its own licence and copyright, and the
lab doesn't remove copy protection or licence checks. If you publish a converted app, you're the one publishing it:
check its licence, and Apple's and Google's terms for the services it uses.

## What's in the repo

- `.github/workflows/`: the converter (`apk-lab` is the front door; `route-*` are the routes) and the test workflows.
- `ci/`: the converter's code. `ci/droid/runtime` is the Android-lite runtime, `ci/natives` the native-code work,
  `ci/bundle` the package handling, `ci/report` the reports.
- `agent/`: the script and MCP server. `windows/` and `linux/`: the desktop apps.
- `r-*` branches hold test reports only. App and game files are never committed to this repo.
- The status numbers above come from `docs/status.json`; `python3 ci/report/readme_status.py --survey` refreshes them.

## Licence

The lab is under the [MIT licence](LICENSE). A few files come from other projects and keep their own licences; they're
listed in [THIRD_PARTY.md](THIRD_PARTY.md), along with what that means for the apps you convert. One of them matters
most: the GameMaker route's runner (`ci/gamemaker/ios/ios_runner.c`) is based on AGPL-3.0 code, so treat that file,
and IPAs from the GameMaker route, as AGPL-3.0.
