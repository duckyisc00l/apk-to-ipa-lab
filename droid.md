# Android-lite: HomeCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 12 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 0 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 12 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (52 of 52 framework uses), 0 missing classes, 0 missing members
sootcheck: 449 classes, 2297 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2297 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-app` -> saved 01-app.png
- `widgets 02-widget` -> ok (3 widget pictures)
- `tapwidget 10 1` -> ok
- `wait 800` -> ok
- `widgets 03-after-add` -> ok (3 widget pictures)
- `tapwidget 10 0` -> ok
- `wait 800` -> ok
- `shot 04-opened` -> saved 04-opened.png
- `expect text:Count: 1` -> PASS

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 11 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.homecheck density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget lab_homecheck_CountWidget-small drawn 510x510 px, 2 place(s) to tap, in 502 ms
droid: widget lab_homecheck_CountWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 27 ms
droid: widget lab_homecheck_CountWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 53 ms
droid: widget tap 10 place 1
droid: widget lab_homecheck_CountWidget-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget lab_homecheck_CountWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 14 ms
droid: widget lab_homecheck_CountWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 26 ms
droid: widget tap 10 place 0
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 100.0% of Android uses covered
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Home Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
iPhone extensions: widgets share
reach: 2658 methods, under 60000: every class is kept
MobiVM heap: 8601m
Simulator build: exit 0 in 204 s
appex: widget extension com.duckyisc00l.homecheck.widgets added (1 widget, small, medium and large)
appex: share sheet entry com.duckyisc00l.homecheck.share "Save to Home Check" added (101 MB, a copy of the app's program)
iPhone build: exit 0 in 194 s
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-ryjhcqu3/Payload/HomeCheck.app/PlugIns/Share.appex: replacing existing signature
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-ryjhcqu3/Payload/HomeCheck.app: replacing existing signature
appex: widget extension com.duckyisc00l.homecheck.widgets added (1 widget, small, medium and large)
appex: share sheet entry com.duckyisc00l.homecheck.share "Save to Home Check" added (47 MB, a copy of the app's program)
total 71024
drwxr-xr-x   5 runner  staff       160 Dec 21 22:24 .
drwxr-xr-x  16 runner  staff       512 Dec 21 22:21 ..
drwxrwxrwx  10 runner  staff       320 Dec 21 22:24 HomeCheck.app
drwxrwxrwx   3 runner  staff        96 Dec 21 22:24 HomeCheck.app.dSYM
-rw-r--r--   1 runner  staff  35340442 Dec 21 22:24 HomeCheck.ipa
missing parts: 0 Android parts called but not translated; 100.0% of Android uses covered; IPA built
