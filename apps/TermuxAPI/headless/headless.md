SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.net.LocalServerSocket.<init>
- android.net.LocalServerSocket.accept()
- android.net.LocalServerSocket.close()

## Exploring (taps on the app's screens)
- tap 'Termux:API' -> nothing changed
- tap 'DISABLE LAUNCHER ICON' -> opened a menu or pop-up
- tap 'ENABLE LAUNCHER ICON' -> opened a menu or pop-up
- tap 'Termux:API is a plugin app for' -> nothing changed
- tap 'executes termux-api package co' -> nothing changed
- tap 'more info.' -> nothing changed
- tap 'The Termux:API app requires `t' -> nothing changed
- tap 'Note that if Termux:API app cr' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 24 views measured
- one-view relayout: 0.05 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 2.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- open https://github.com/termux/termux-api-package

## Log (last 200 lines)
```
droid: start com.termux.api density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/TermuxAPIApplication: AppInit
droid-missing: android.net.LocalServerSocket.<init>
droid-missing: android.net.LocalServerSocket.accept()
droid-missing: android.net.LocalServerSocket.close()
E/TermuxAPI.SocketListener: Error listening for connections:
java.lang.NullPointerException: Cannot invoke "android.net.LocalSocket.getInputStream()" because "<local13>" is null
	at com.termux.api.SocketListener.lambda$createSocketListener$0(Unknown Source)
	at com.termux.api.SocketListener.$r8$lambda$qvO8Cnx5JnDkvJoxqKKq302kAdQ(Unknown Source)
	at com.termux.api.SocketListener$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TermuxAPI.SharedProperties: Not loading properties since file is null
D/ProfileInstaller: Installing profile for com.termux.api
I/TermuxAPI.TermuxAPIMainActivity: Disabling Termux:API app launcher icon
droid-toast: Disabling Termux:API app launcher icon
I/TermuxAPI.TermuxAPIMainActivity: Enabling Termux:API app launcher icon
droid-toast: Enabling Termux:API app launcher icon
headless: open https://github.com/termux/termux-api-package
```
