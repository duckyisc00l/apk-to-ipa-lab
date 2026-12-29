# Android-lite: URLCheck

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 177 classes
ctorfix: 8 shared return tails copied onto their paths in 3 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 4 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 177 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 9 files from the APK added to app.jar
coverage: 99.3% (2035 of 2050 framework uses), 4 missing classes, 1 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 614 classes, 2887 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.UrlQuerySanitizer (5)
- android.net.UrlQuerySanitizer$ParameterValuePair (4)
- android.service.quicksettings.TileService (4)
- android.content.Intent$ShortcutIconResource (1)

## Missing methods and fields in classes the runtime has (uses)
- android.widget.Switch.setThumbResource(I)V (1)

## Missing uses by package
- android.net: 9
- android.service.quicksettings: 4
- android.content: 1
- android.widget: 1
verify: 0 of 2887 app methods have code the JVM cannot map
autostub: 5 classes generated (2 overrides inherited from the runtime), 1 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable @android:mipmap/sym_def_app_icon = @android:mipmap/sym_def_app_icon (not in the build)

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 22 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 2.4 ms, worst 2.4 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.trianguloy.urlchecker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: drawable @android:mipmap/sym_def_app_icon = @android:mipmap/sym_def_app_icon (not in the build)
```

## Not covered yet: Android parts the app called while running (calls)
- drawable @android:mipmap/sym_def_app_icon = @android:mipmap/sym_def_app_icon (not in the build) (2)
