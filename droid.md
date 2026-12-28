# Android-lite: fLibreNotes

android.jar: /tmp/android-34.jar
assets: 11 files in the APK, 0 under names that start with a dot
own APK kept for native code: 560K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 938 classes
ctorfix: 186 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 553 shared return tails copied onto their paths in 212 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack, 68 new arrays given a slot of their own
ctorfix: 186 constructors put back in 182 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 969 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 42
compat: 6 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 43 files from the APK added to app.jar
coverage: 98.0% (3642 of 3716 framework uses), 18 missing classes, 23 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.view.SurfaceControl$Builder (7)
- android.view.SurfaceControl$Transaction (6)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.textservice.TextServicesManager (3)
- android.text.style.TtsSpan$Builder (2)
- android.view.AttachedSurfaceControl (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.app.AppComponentFactory (1)
- android.hardware.HardwareBuffer (1)
- android.hardware.SyncFence (1)
- android.text.DynamicLayout (1)
- android.view.DragAndDropPermissions (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 6345 app methods have code the JVM cannot map
autostub: 21 classes generated (14 overrides inherited from the runtime), 25 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1 in k 1170x2289, 64 or more colours on screen

## Missing Android features hit
- system service textservices
- android.view.View.requestUnbufferedDispatch()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.librenotes.app density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service textservices
W/AccessibilityBridge: can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection
W/AccessibilityBridge: can't invoke AccessibiiltyRecord#getSourceNodeId with reflection
W/AccessibilityBridge: can't access childNodeIdsField with reflection
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
E/SecureStorageAndroid: StorageCipher initialization failed
java.security.NoSuchProviderException: No such provider: AndroidKeyStoreBCWorkaround
	at java.base/javax.crypto.Cipher.getInstance(Cipher.java:647)
	at E.a.l(Unknown Source)
	at B.h.<init>(Unknown Source)
	at G.m.a(Unknown Source)
	at U.a.f(Unknown Source)
	at U.a.c(Unknown Source)
	at U.f.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:45)
	at android.os.HandlerThread.run(HandlerThread.java:14)

E/SecureStorageAndroid: StorageCipher initialization failed
java.security.NoSuchProviderException: No such provider: AndroidKeyStoreBCWorkaround
	at java.base/javax.crypto.Cipher.getInstance(Cipher.java:647)
	at E.a.l(Unknown Source)
	at B.h.<init>(Unknown Source)
	at G.m.a(Unknown Source)
	at U.a.f(Unknown Source)
	at U.a.c(Unknown Source)
	at U.a.i(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- system service textservices (2)
- android.view.View.requestUnbufferedDispatch() (2)
