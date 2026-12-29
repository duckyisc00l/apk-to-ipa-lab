# Android-lite: Transdroid

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 2245 classes
ctorfix: 406 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 325 shared return tails copied onto their paths in 200 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 108 new arrays given a slot of their own
ctorfix: 406 constructors put back in 373 classes
app classes: 2335 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0; threads given Android's stack size: 1
compat: 8 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.8% (40872 of 40974 framework uses), 13 missing classes, 67 missing members
type limit: already in MobiVM's compiler
sootcheck: 2772 classes, 14767 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.SSLCertificateSocketFactory (5)
- android.widget.SectionIndexer (5)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.app.AppComponentFactory (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.drm.DrmManagerClient (1)
- android.media.MediaDrm (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.text.format.DateUtils.getRelativeDateTimeString(Landroid/content/Context;JJJI)Ljava/lang/CharSequence; (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:*</string></array>
</dict></plist>
```
verify: 0 of 14767 app methods have code the JVM cannot map
autostub: 25 classes generated (20 overrides inherited from the runtime), 64 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.util.stream.Stream)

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
- drawable ?activatable_background (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Help' -> nothing changed
- tap 'Settings' -> opened MainSettingsActivity_
- tap 'torrent client you run at home' -> nothing changed
- tap 'Setting things up can be a bit' -> nothing changed
- tap 'step-by-step guides and promis' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 28 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 26.1 ms over 5 taps
- frame rate after taps: 59.9 fps (1 of 450 frames dropped)

## Notes (system actions)
- open http://www.transdroid.org/download/

## Log (last 200 lines)
```
droid: start org.transdroid.full density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid: 1 widget provider(s) drawing their iPhone widgets
D/ProfileInstaller: Installing profile for org.transdroid.full
headless: open http://www.transdroid.org/download/
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable ?activatable_background (a theme attribute the theme doesn't set)
```

## Not covered yet: Android parts the app called while running (calls)
- drawable ?activatable_background (a theme attribute the theme doesn't set) (2)
