# Android-lite: SignalGenerator

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 34 classes
ctorfix: 1 shared return tails copied onto their paths in 1 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 34 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.9% (929 of 930 framework uses), 1 missing classes, 0 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.Intent$ShortcutIconResource (1)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
- android.content: 1
verify: 0 of 2396 app methods have code the JVM cannot map
autostub: 1 classes generated (1 overrides inherited from the runtime), 0 members added, 0 filled in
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

## Missing Android features hit
- BitmapShader

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 34 views measured
- one-view relayout: 0.18 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.siggen density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
audio: pcm stream 48000 Hz, 1 ch, buffer 1920 frames
droid-missing: BitmapShader
audio: pcm peak 1.0 after 3 writes
```

## Not covered yet: Android parts the app called while running (calls)
- BitmapShader (2)
missing parts: 1 Android part called but not translated; 99.9% of Android uses covered
