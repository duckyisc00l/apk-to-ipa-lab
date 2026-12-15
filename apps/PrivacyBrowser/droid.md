# Android-lite: PrivacyBrowser

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 302 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1670 classes
ctorfix: 274 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 64 with too small a max stack
ctorfix: 276 constructors put back in 242 classes
app classes: 1729 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 14 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 68 files from the APK added to app.jar
coverage: 99.3% (41214 of 41486 framework uses), 24 missing classes, 55 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.http.SslCertificate (78)
- android.net.http.SslCertificate$DName (60)
- android.database.MergeCursor (7)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.net.http.SslError (4)
- android.text.PrecomputedText$Params (4)
- android.view.RoundedCorner (4)
- android.webkit.SslErrorHandler (4)
- android.app.PictureInPictureUiState (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.webkit.HttpAuthHandler (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.MediaDrm (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.print.PrintManager (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.SoundEffectConstants (1)
verify: 0 of 12135 app methods have code the JVM cannot map
autostub: 31 classes generated (58 overrides inherited from the runtime), 55 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "rm": an iPhone app can't start other programs (8)
- android.webkit.WebView.getCertificate() (2)
- android.webkit.WebView.enableSlowWholeDocumentDraw() (2)
- WebView web page (shown as its address) (2)
