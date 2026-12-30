# Android-lite: AdAway

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 6 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6047 classes
ctorfix: 3 interface-method calls fixed in 3 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1558 shared return tails copied onto their paths in 893 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 364 with too small a max stack, 108 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
java library: 29 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 6042 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 3
compat: 23 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.7% (38301 of 38408 framework uses), 10 missing classes, 65 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6686 classes, 41104 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.FrameMetrics (16)
- android.app.ApplicationExitInfo (5)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.ActivityManager$ProcessErrorStateInfo (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.security.KeyChain (1)
- android.view.PixelCopy (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)
- android.view.Window.removeOnFrameMetricsAvailableListener(Landroid/view/Window$OnFrameMetricsAvailableListener;)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier; (2)
- android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
verify: 0 of 41104 app methods have code the JVM cannot map
lx: assembling on Linux failed (the Mac tries again):   add x31, x31, lx1_dp26f77@PAGEOFF                 ^ 
lx-error: lx.s:31720:9: error: Could not find incbin file 'lx1.text.bin.37'
lx-error: lx.s:31721:9: error: Could not find incbin file 'lx1.text.bin.38'
lx-error: lx.s:31722:9: error: Could not find incbin file 'lx1.text.bin.39'
lx-error: lx.s:31723:9: error: Could not find incbin file 'lx1.text.bin.40'
lx-lib: libc++_shared.so: code 966 KB, data 71 KB, 3747 pointers, 2281 exports, ADRP re-aimed 2463, canary loads 0, thread pointer stubs 509, unwind table fixes 1
lx-lib:   note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
lx-lib: libcrypto.so: code 2367 KB, data 188 KB, 10127 pointers, 4398 exports, ADRP re-aimed 2639, canary loads 0, thread pointer stubs 0, unwind table fixes 0
lx-lib:   note: x18 (cleared by Apple's kernel): 469 instructions moved to stubs that keep it per thread; 24 left as they were (pc-relative outside the library); 48 left as they were (newer Arm extension, never run on Apple chips); 39 left as they were (SVE/SME, never run on Apple chips); 58 left as they we
lx-lib:   note: 25 data labels inside pointers, set from the data start
lx-lib: libsentry.so: code 1141 KB, data 53 KB, 4302 pointers, 216 exports, ADRP re-aimed 2751, canary loads 0, thread pointer stubs 754, unwind table fixes 1
lx-lib:   note: x18 (cleared by Apple's kernel): 3 instructions moved to stubs that keep it per thread
lx-lib: libsentry-android.so: code 12 KB, data 1 KB, 57 pointers, 11 exports, ADRP re-aimed 57, canary loads 0, thread pointer stubs 2, unwind table fixes 0
lx-lib: libssl.so: code 503 KB, data 56 KB, 2748 pointers, 495 exports, ADRP re-aimed 913, canary loads 0, thread pointer stubs 0, unwind table fixes 0
autostub: 17 classes generated (25 overrides inherited from the runtime), 70 members added, 0 filled in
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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.3 ms, 66 views measured
- one-view relayout: 3.21 ms, 55 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.adaway density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/Sentry: io.sentry.auto-init read: false
I/Sentry: Retrieving auto-init from AndroidManifest.xml
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b870924c-d016-4993-b70f-66b8c6eaffc0, tags={ org.adaway.model.update.ApkUpdateService$ApkUpdateWorker } ]
D/ProfileInstaller: Installing profile for org.adaway
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 7 native libraries; 99.7% of Android uses covered
java library: 14 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 17 classes generated (25 overrides inherited from the runtime), 70 members added, 0 filled in
app: AdAway 6.1.4 (60104), orientation any
icon: lab-appicon.png, with an asset catalog
iPhone extensions: widgets vpn
reach: 43199 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx.s:32066:17: error: invalid operand for instruction
  add x31, x31, lx1_dp26f77@PAGEOFF
                ^
native libraries: translation failed, the app is built without them
licences: notices for 4 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 8601m
classes unchanged since the last x86_64-simulator build: 0 of 3147 (no earlier build here)
Simulator build: exit 0 in 479 s
appex: widget extension com.duckyisc00l.adaway.widgets added (0 widgets, small, medium and large; 1 Control Center control; Live Activities on)
appex: VPN extension com.duckyisc00l.adaway.vpn added for org.adaway.vpn.VpnService (121 MB, a copy of the app's program); it switches on only with a paid Apple developer account's signing (Network Extensions)
classes unchanged since the last arm64 build: 0 of 3147 (no earlier build here)
iPhone build: exit 0 in 500 s
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-obqgbyr4/Payload/AdAway.app/PlugIns/VPN.appex: replacing existing signature
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-obqgbyr4/Payload/AdAway.app: replacing existing signature
appex: widget extension com.duckyisc00l.adaway.widgets added (0 widgets, small, medium and large; 1 Control Center control; Live Activities on)
appex: VPN extension com.duckyisc00l.adaway.vpn added for org.adaway.vpn.VpnService (53 MB, a copy of the app's program); it switches on only with a paid Apple developer account's signing (Network Extensions)
IPA: debug symbols moved out to AdAway-symbols.zip (46.6 MB -> 33.9 MB)
total 94736
drwxr-xr-x   6 runner  staff       192 Dec 30 03:14 .
drwxr-xr-x  17 runner  staff       544 Dec 30 03:05 ..
-rw-r--r--   1 runner  staff  12677007 Dec 30 03:14 AdAway-symbols.zip
drwxrwxrwx  17 runner  staff       544 Dec 30 03:13 AdAway.app
drwxrwxrwx   3 runner  staff        96 Dec 30 03:12 AdAway.app.dSYM
-rw-r--r--   1 runner  staff  33903322 Dec 30 03:14 AdAway.ipa
missing parts: 0 Android parts called but not translated; 7 native libraries; 99.7% of Android uses covered; IPA built
