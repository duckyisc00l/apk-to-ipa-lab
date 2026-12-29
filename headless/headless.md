SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- WebView web page (shown as its address)
- WebView JavaScript

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 9 views measured
- one-view relayout: 0.03 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tutao.tutanota density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: App started
D/AndroidThemeFacade: changeTheme: light
D/TutaPushNotificationService: onCreate
D/LooperThread: LooperThread is started
D/LooperThread: LooperThread is started
D/SSE: Starting SSE connection
D/SSE: sse info not available skip reconnect
D/TutaPushNotificationService: onStartCommand, sender: MainActivity#setupPushNotifications
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: WebView web page (shown as its address)
D/MainActivity: see if should override https://assets.tutanota.com/index-app.html?theme=%7B%22surface%22%3A%22%23ffffff%22%2C%22themeId%22%3A%22light-fallback%22%2C%22surface_container%22%3A%22%23f6f6f6%22%7D&platformId=android
D/MainActivity: onStart
droid-missing: WebView JavaScript
D/NetworkObserver: onAvailable
D/SSE: Connection state changed. Is connected? true. Connection is null? true. Has active job listening for push notifications? false
D/SSE: ConnectionRef not available, schedule connect because of network state change
D/NetworkObserver: Seeing if notifications should reconnect, networkConnected=true
D/SSE: Starting SSE connection
D/SSE: Connection state changed. Is connected? true. Connection is null? true. Has active job listening for push notifications? false
D/SSE: ConnectionRef not available, schedule connect because of network state change
D/SSE: sse info not available skip reconnect
D/SSE: Starting SSE connection
D/SSE: sse info not available skip reconnect
D/TutaPushNotificationService: onStartJob
D/TutaPushNotificationService: sse storage updated 0
D/MainActivity: invalidateAlarms
D/SSE: Disconnect sse client
D/ProfileInstaller: Installing profile for de.tutao.tutanota
```
