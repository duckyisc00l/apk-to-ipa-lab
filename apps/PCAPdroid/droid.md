# Android-lite: PCAPdroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 2846 classes
ctorfix: 459 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 462 constructors put back in 398 classes
app classes: 2929 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 28
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 70 files from the APK added to app.jar
coverage: 98.8% (46484 of 47060 framework uses), 34 missing classes, 261 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.net.VpnService$Builder (16)
- android.transition.TransitionSet (16)
- android.net.VpnService (14)
- android.provider.DocumentsContract (11)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.system.Os (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.content.UriPermission (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.view.RoundedCorner (2)
- android.drm.DrmManagerClient (1)
autostub: 45 classes generated (64 overrides inherited from the runtime), 231 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.emanuelef.remote_capture density 3.0 screen 1170x2289
E/CustomActivityOnCrash: IMPORTANT WARNING! You already have an UncaughtExceptionHandler, are you sure this is correct? If you use a custom UncaughtExceptionHandler, you must initialize it AFTER CustomActivityOnCrash! Installing anyway, but your original handler will not be called.
I/CustomActivityOnCrash: CustomActivityOnCrash has been installed.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'int com.emanuelef.remote_capture.CaptureService.initLogger(java.lang.String, int)'
	at com.emanuelef.remote_capture.CaptureService.initLogger(Native Method)
	at com.emanuelef.remote_capture.Log.init(Unknown Source)
	at com.emanuelef.remote_capture.PCAPdroid.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-crash: start com.emanuelef.remote_capture.activities.MainActivity: android.view.InflateException: Error inflating class com.google.android.material.tabs.TabLayout: java.lang.NullPointerException: Cannot read the array length because "<parameter1>[<local4>]" is null
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$include(LayoutInflater.java:164)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:119)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at com.emanuelef.remote_capture.activities.BaseActivity.setContentView(Unknown Source)
	at com.emanuelef.remote_capture.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.emanuelef.remote_capture.activities.MainActivity: android.view.InflateException: Error inflating class com.google.android.material.tabs.TabLayout: java.lang.NullPointerException: Cannot read (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: 'int com.emanuelef.remote_capture.CaptureService.initLogger(java.lang.String, int)' (2)
