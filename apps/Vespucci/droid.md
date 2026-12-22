# Android-lite: Vespucci

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2187 files in the APK, 0 under names that start with a dot, 3 apktool left out, taken from the APK
own APK kept for native code: 23M
dex2jar: 2 dex files -> 7185 classes
ctorfix: 4 interface-method calls fixed in 1 classes
ctorfix: 1165 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1197 shared return tails copied onto their paths in 754 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 595 new arrays given a slot of their own
ctorfix: 2 package-private classes used from other packages made public
ctorfix: 1165 constructors put back in 1087 classes
app classes: 7380 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 339
compat: 20 missing methods rewritten, 13 without helper, 5 classes absent from the rt
java resources: 171 files from the APK added to app.jar
coverage: 99.8% (63019 of 63176 framework uses), 30 missing classes, 65 missing members
type limit: already in MobiVM's compiler
sootcheck: 7817 classes, 46998 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (22)
- android.graphics.PathDashPathEffect$Style (7)
- android.location.GpsStatus$NmeaListener (3)
- android.location.OnNmeaMessageListener (3)
- android.media.ToneGenerator (3)
- android.net.http.SslCertificate (3)
- android.os.DropBoxManager$Entry (3)
- android.view.ScrollFeedbackProvider (3)
- android.app.ApplicationExitInfo (2)
- android.graphics.PathDashPathEffect (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.net.http.SslError (2)
- android.os.DropBoxManager (2)
- android.text.method.SingleLineTransformationMethod (2)
- dalvik.system.InMemoryDexClassLoader (2)
- android.app.AppComponentFactory (1)
- android.drm.DrmManagerClient (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.media.MediaScannerConnection (1)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:127.0.0.1</string></array>
</dict></plist>
```
verify: 0 of 46998 app methods have code the JVM cannot map
lx: translated and assembled on Linux (7.0M for both iPhone and Simulator)
autostub: 39 classes generated (37 overrides inherited from the runtime), 68 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.util.function.Function, java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 5 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.graphics.PathDashPathEffect.<init>
- SQLiteStatement.simpleQueryForBlobFileDescriptor
- android.location.LocationManager.removeNmeaListener()

## Exploring (taps on the app's screens)
- tap 'GPS/GNSS…' -> opened a dialog
- tap 'Transfer…' -> the screen changed
- tap 'Preferences' -> opened PrefEditor
- tap 'Tools…' -> opened a menu or pop-up
- tap 'Find place…' -> opened a dialog
- tap 'Help' -> opened a dialog
- tap '© OpenStreetMap contributors,' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 136 views measured
- one-view relayout: 0.24 ms, 32 views measured

## Speed on the bench (taps)
- tap response: median 13.2 ms, worst 62.3 ms over 7 taps
- frame rate after taps: 59.7 fps (3 of 630 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 1000 ms)
- location updates stopped
- location updates started (accuracy 0 m, every 1000 ms)
- open https://wiki.osmfoundation.org/wiki/Terms_of_Use

## Log (last 200 lines)
```
D/Main: showActionBar
D/Main: setupLockButton mode MODE_EASYEDIT
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/Main: onResume
D/SavingHelper: preparing to load edit.state
D/LoadThread: file not found edit.state
D/SavingHelper: load thread finished
D/Main: updateActionbarEditMode
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/Main: restarting element action mode
D/EasyEditManager: Trying to restart null
D/Main: showGPS: true
D/Main: triggerMenuInvalidation called
D/ImageryOffsetUtils: applyImageryOffsets
D/Main: setupLockButton mode MODE_EASYEDIT
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/ThemeUtils: themed color not found

## Not covered yet: Android parts the app called while running (calls)
- android.location.LocationManager.removeNmeaListener() (1)
- android.graphics.PathDashPathEffect.<init> (1)
- SQLiteStatement.simpleQueryForBlobFileDescriptor (1)
