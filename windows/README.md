# APK to IPA for Windows

Turn Android apps into unsigned iPhone IPAs on your own Windows PC. No Mac, and no GitHub account needed for it.

1. Download **APK2IPA.exe** from the lab's [`windows-app` release](../../../releases/tag/windows-app) and open it.
2. **Converter on this PC** tab: press **Set up converter** (once; it downloads about 1.3 GB). If it says WSL is off,
   press **Turn on WSL**, say yes to the administrator prompt, restart Windows, then press Set up converter.
3. **Convert** tab: drop an APK, XAPK, APKM, APKS or AAB on the box (or press Choose file), then **Convert**.
   The IPA lands in `Documents\APK2IPA` with a missing-parts report beside it. Install it with SideStore, AltStore,
   LiveContainer or TrollStore.

What converts on the PC: Java/Kotlin apps (the Android-lite route) and web apps (Cordova, Capacitor, HTML5). Godot,
GameMaker and LOVE games, and anything else, go to the online converter: the app offers to send them there.

## Converting online, in your own lab

On the **Keys and GitHub** tab, press **Make a token on GitHub** (it opens GitHub's page with the `repo` and
`workflow` boxes ticked), paste the token and press **Sign in**. The app finds your own copy of the lab
(`you/apk-to-ipa-lab`, made with Fork on GitHub) or takes the one you type in **Lab**. Then choose **Online, in my lab
on GitHub** on the Convert tab: the app sends the file to your lab's inbox, runs the converter there and downloads
the IPA when it's done.

## The AI fill-in (optional)

Pick a provider and model under **AI fill-in** and put your key on the **Keys and GitHub** tab. On the PC the key only
goes to the AI step of that conversion; tick **Remember it** to keep it, encrypted for your Windows account. For
online conversions, **Save key to my lab on GitHub** stores it as your lab's `AI_API_KEY` secret, locked on your PC
with the lab's own key first, so GitHub only ever has the locked value.

## How it works

The app keeps its own small Linux in WSL (Ubuntu 24.04, named `APK2IPA`, in `%LOCALAPPDATA%\APK2IPA`), separate from
any Linux you already have, with the lab's translator in it. `ci/local/convert.sh` there does what the online
converter does: it reads the package, translates the app's code onto the Android-lite runtime, runs it once on a test
bench, and compiles it for iPhone with MobiVM, using stand-in Xcode tools (`ci/nomac`): LLVM's Mach-O linker and an
iPhone SDK from theos/sdks. **Remove converter** deletes that Linux. Without a Mac there is no iPhone Simulator test
run; the IPA is the same.

From a terminal: `APK2IPA.exe --setup`, `--status`, `--update`, `--convert app.apk [--out folder] [--name Name]
[--quick] [--ai spec]`, `--remove`, each with `--log file` if you want the output in a file.
