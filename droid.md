# Android-lite: LibreOfficeViewer

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 88 files in the APK, 0 under names that start with a dot
own APK kept for native code: 9.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 10958 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 264 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 10958 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 23; native methods with no stand-in: 54
compat: 19 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 99.5% (72280 of 72660 framework uses), 55 missing classes, 171 missing members
sootcheck: 11602 classes, 68210 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.graphics.RegionIterator (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.inspector.PropertyMapper (6)
- android.print.PrintDocumentInfo$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.GrammaticalInflectionManager (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: 0 of 68210 app methods have code the JVM cannot map
autostub: 76 classes generated (57 overrides inherited from the runtime), 168 members added, 0 filled in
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
- ContentResolver.query null://null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 32 views measured
- one-view relayout: 0.28 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.documentfoundation.libreoffice density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: ContentResolver.query null://null
D/LibreOfficeUIActivity: onResume
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ProfileInstaller: Installing profile for org.documentfoundation.libreoffice
```

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query null://null (2)
native code folders in the APK: arm64-v8a (14 files)
autostub: 76 classes generated (57 overrides inherited from the runtime), 168 members added, 0 filled in
app: LibreOffice Viewer 26.2.7.3 (135), orientation any
icon: lab-appicon.png, with an asset catalog
reach: 7784 of 11602 classes (67%), 56714 of 77633 methods (73%) can run; 2692 kept by name
lx: translated c++_shared freebl3 lo-native-code nspr4 nss3 nssckbi nssdbm3 nssutil3 plc4 plds4 smime3 softokn3 sqlite3 ssl3 for MobiVM (15 archives per target)
    libc++_shared.so: code 1298 KB, data 90 KB, 4363 pointers, 2335 exports, ADRP re-aimed 1947, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libnspr4.so: code 347 KB, data 37 KB, 853 pointers, 399 exports, ADRP re-aimed 1012, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libplc4.so: code 20 KB, data 16 KB, 42 pointers, 41 exports, ADRP re-aimed 38, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libplds4.so: code 11 KB, data 20 KB, 29 pointers, 26 exports, ADRP re-aimed 16, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libnssutil3.so: code 233 KB, data 47 KB, 1381 pointers, 246 exports, ADRP re-aimed 303, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libfreebl3.so: code 1309 KB, data 40 KB, 566 pointers, 1 exports, ADRP re-aimed 179, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libnss3.so: code 1590 KB, data 55 KB, 1776 pointers, 922 exports, ADRP re-aimed 1968, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libnssckbi.so: code 489 KB, data 131 KB, 5406 pointers, 1 exports, ADRP re-aimed 112, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libnssdbm3.so: code 190 KB, data 21 KB, 181 pointers, 7 exports, ADRP re-aimed 244, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libsmime3.so: code 225 KB, data 29 KB, 518 pointers, 178 exports, ADRP re-aimed 368, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libsqlite3.so: code 1220 KB, data 41 KB, 1562 pointers, 123 exports, ADRP re-aimed 295, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libsoftokn3.so: code 463 KB, data 34 KB, 858 pointers, 10 exports, ADRP re-aimed 688, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libssl3.so: code 668 KB, data 37 KB, 1399 pointers, 110 exports, ADRP re-aimed 400, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    liblo-native-code.so: code 181213 KB, data 10974 KB, 1014237 pointers, 4991 exports, ADRP re-aimed 254448, canary loads 5, thread pointer stubs 88494, unwind table fixes 7430
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
      note: code over 96 MB: 0 stubs placed before it and 88496 after, within reach of their jumps
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 4
    imports: 436 bound (223 shim), 3 missing: deflateSetDictionary gethostbyaddr getprotobynumber
native libraries: in the iPhone build only (this Mac's Simulator is Intel)
MobiVM heap: 8601m
Simulator build: exit 0 in 327 s
iPhone build: exit 0 in 263 s
total 263232
drwxr-xr-x   5 runner  staff        160 Dec 21 15:30 .
drwxr-xr-x  16 runner  staff        512 Dec 21 15:26 ..
drwxrwxrwx  17 runner  staff        544 Dec 21 15:30 LibreOfficeViewer.app
drwxrwxrwx   3 runner  staff         96 Dec 21 15:30 LibreOfficeViewer.app.dSYM
-rw-rw-rw-   1 runner  staff  129063059 Dec 21 15:30 LibreOfficeViewer.ipa
