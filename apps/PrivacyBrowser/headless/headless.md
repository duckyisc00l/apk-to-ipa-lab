SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.webkit.WebView.enableSlowWholeDocumentDraw()
- WebView web page (shown as its address)
- android.webkit.WebView.getCertificate()

## Exploring (taps on the app's screens)
- tap 'Navigation Drawer' -> the screen changed
- tap 'JavaScript' -> the screen changed
- tap 'Favorite Icon' -> opened a dialog
- tap 'Add tab' -> the screen changed
- tap 'Home' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 92 views measured
- one-view relayout: 0.11 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.stoutner.privacybrowser.standard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.webkit.WebView.enableSlowWholeDocumentDraw()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
droid-missing: WebView web page (shown as its address)
D/ProfileInstaller: Installing profile for com.stoutner.privacybrowser.standard
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.webkit.WebView.getCertificate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus c5{acdb094 id 7f09039d}
droid: focus c5{acdb094 id 7f09039d}
droid: focus c5{acdb094 id 7f09039d}
droid: focus c5{acdb094 id 7f09039d}
```
