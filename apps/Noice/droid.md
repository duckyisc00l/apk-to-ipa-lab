# Android-lite: Noice

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5832 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 800 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 800 constructors put back in 757 classes
app classes: 5979 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 7 missing methods rewritten, 8 without helper, 7 classes absent from the rt
java resources: 101 files from the APK added to app.jar
coverage: 98.7% (50067 of 50735 framework uses), 58 missing classes, 303 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.MediaDrm (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.system.Os (9)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppComponentFactory (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.KeyCharacterMap (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.system.OsConstants (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.app.ActivityOptions (3)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:trynoice.com</string></array>
</dict></plist>
```
autostub: 107 classes generated (92 overrides inherited from the runtime), 278 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.Intent.filterHashCode()
- android.view.KeyCharacterMap.load()
- android.media.AudioAttributes.getFlags()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 32 views measured
- one-view relayout: 0.59 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.ashutoshgngwr.noice density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.content.Intent.filterHashCode()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: android.view.KeyCharacterMap.load()
droid-crash: posted: java.lang.NullPointerException: Cannot invoke "android.view.KeyCharacterMap.getKeyboardType()" because the return value of "android.view.KeyCharacterMap.load(int)" is null
	at e.k0.K(Unknown Source)
	at e.k0.x(Unknown Source)
	at e.w.run(Unknown Source)
	at lab.droid.Droid.guard(Droid.java:270)
	at android.view.View$13.run(View.java:680)
	at lab.droid.Frames.frame(Frames.java:52)
	at lab.droid.Frames$1.run(Frames.java:41)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

D/AlarmInitReceiver: onReceive: rescheduling alarms
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
droid-missing: android.media.AudioAttributes.getFlags()
droid-crash: uncaught on main: java.lang.ClassCastException: class android.os.Bundle cannot be cast to class android.media.MediaMetadata (android.os.Bundle and android.media.MediaMetadata are in unnamed module of loader 'app')
	at android.media.MediaMetadata$1.createFromParcel(MediaMetadata.java:40)
	at android.media.MediaMetadata$1.createFromParcel(MediaMetadata.java:40)
	at g2.u0.E(Unknown Source)
	at g2.s0.D(Unknown Source)
	at g2.s0.i(Unknown Source)
	at g2.e0.O(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.view.KeyCharacterMap.load() (2)
- android.media.AudioAttributes.getFlags() (2)
- android.content.Intent.filterHashCode() (2)

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.ClassCastException: class android.os.Bundle cannot be cast to class android.media.MediaMetadata (android.os.Bundle and android.media.MediaMetadata are in unnamed module of (2)
- posted: java.lang.NullPointerException: Cannot invoke "android.view.KeyCharacterMap.getKeyboardType()" because the return value of "android.view.KeyCharacterMap.load(int)" is null (2)
