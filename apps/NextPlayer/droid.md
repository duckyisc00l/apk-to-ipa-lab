# Android-lite: NextPlayer

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 10709 classes
ctorfix: 144 interface-method calls fixed in 74 classes
ctorfix: 1 super calls on indirect superinterfaces routed through a direct one in 1 classes
ctorfix: 1717 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 397 with too small a max stack
ctorfix: 1723 constructors put back in 1647 classes
app classes: 10919 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 40
compat: 21 missing methods rewritten, 8 without helper, 29 classes absent from the rt
java resources: 126 files from the APK added to app.jar
coverage: 97.3% (29169 of 29980 framework uses), 107 missing classes, 272 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.provider.DocumentsContract (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.widget.Magnifier (10)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.hardware.display.DisplayManager (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.os.SharedMemory (7)
- android.system.OsConstants (7)
- android.view.accessibility.CaptioningManager (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.AppOpsManager (6)
- android.app.RemoteAction (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 152 classes generated (139 overrides inherited from the runtime), 273 members added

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
- android.view.WindowInsets.getRoundedCorner()
- ContentResolver.query content://media

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.07 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.anilbeesetti.nextplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.view.WindowInsets.getRoundedCorner()
droid-missing: ContentResolver.query content://media
droid-crash: uncaught on main: java.lang.IllegalStateException: MediaStore returned no cursor for the video query
	at ms1.u(Unknown Source)
	at oq.r(Unknown Source)
	at oq.l(Unknown Source)
	at bv6.h(Unknown Source)
	at uq2.B0(Unknown Source)
	at qi.r(Unknown Source)
	at qi.b(Unknown Source)
	at s22.h(Unknown Source)
	at qh6.n(Unknown Source)
	at ph6.r(Unknown Source)
	at l20.g(Unknown Source)
	at af1.run(Unknown Source)
	at jb2.run(Unknown Source)
	at u17.run(Unknown Source)
	at mv0.run(Unknown Source)
	Suppressed: java.lang.IllegalStateException: MediaStore returned no cursor for the video query
		... 15 more
	Suppressed: ad1: [gr6{Cancelling}@29314cc9, Dispatchers.Main.immediate]

D/ProfileInstaller: Installing profile for dev.anilbeesetti.nextplayer
```

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query content://media (3)
- android.view.WindowInsets.getRoundedCorner() (2)

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.IllegalStateException: MediaStore returned no cursor for the video query (2)
