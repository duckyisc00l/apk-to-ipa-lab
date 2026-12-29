# Android-lite: FeatFossifyClock

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5361 classes
ctorfix: 35 interface-method calls fixed in 22 classes
ctorfix: 870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1381 shared return tails copied onto their paths in 620 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 240 with too small a max stack, 244 new arrays given a slot of their own
ctorfix: 874 constructors put back in 837 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5470 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 22 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 611 files from the APK added to app.jar
coverage: 99.6% (44986 of 45171 framework uses), 35 missing classes, 76 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6114 classes, 34457 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.widget.Magnifier (10)
- android.media.MediaDrm (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.text.GraphemeClusterSegmentFinder (1)
verify: 0 of 34457 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 50 classes generated (76 overrides inherited from the runtime), 77 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `tap text:Alarm` -> ok
- `wait 1500` -> ok
- `shot 02-alarm-tab` -> saved 02-alarm-tab.png
- `swipe 90% 40% 10% 40% 300` -> ok
- `wait 1500` -> ok
- `shot 03-alarm-swiped` -> saved 03-alarm-swiped.png
- `dump 03-alarm-swiped` -> saved 03-alarm-swiped.tree.txt
- `trytap text:OK` -> not there (fine)
- `wait 800` -> ok
- `tap id:alarm_switch` -> ok
- `wait 1500` -> ok
- `trytap text:OK` -> ok
- `wait 1000` -> ok
- `shot 04-alarm-on` -> saved 04-alarm-on.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.4 ms, 102 views measured
- one-view relayout: 0.88 ms, 17 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EventBus: No subscribers registered for event class q5.e
D/EventBus: No subscribers registered for event class O5.g
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 83 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 40 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 69 ms
D/ProfileInstaller: Installing profile for org.fossify.clock
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 1 native libraries; 99.6% of Android uses covered
