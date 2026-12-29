SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.ActivityManager.isBackgroundRestricted()
- android.view.WindowManager.addCrossWindowBlurEnabledListener()
- EGL window surface on android.graphics.SurfaceTexture
- android.view.inspector.WindowInspector.getGlobalWindowViews()
- android.content.Context.bindIsolatedService()
- android.view.PixelCopy.request()

## Exploring (taps on the app's screens)
- tap 'Fast' -> nothing changed
- tap 'Telegram' -> nothing changed
- tap 'Switch to night theme' -> the screen changed
- tap 'Switch to day theme' -> the screen changed
- tap 'The world's fastest messaging' -> nothing changed
- tap 'It is free and secure.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 47 views measured
- one-view relayout: 0.09 ms, 35 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 1047.7 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start org.forkgram.messenger density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/TFOSS: Starting push service...
droid-missing: android.app.ActivityManager.isBackgroundRestricted()
droid-missing: android.view.WindowManager.addCrossWindowBlurEnabledListener()
headless: GL context ES 2
droid-missing: EGL window surface on android.graphics.SurfaceTexture
droid-missing: android.view.inspector.WindowInspector.getGlobalWindowViews()
droid: 2 widget provider(s) drawing their iPhone widgets
droid-missing: android.content.Context.bindIsolatedService()
droid: widget org_telegram_messenger_ChatsWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 33 ms
droid: widget org_telegram_messenger_ChatsWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
droid: widget org_telegram_messenger_ChatsWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
D/ProfileInstaller: Installing profile for org.forkgram.messenger
droid-missing: android.view.PixelCopy.request()
```
