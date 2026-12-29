# Android-lite: PCAPdroid

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 2846 classes
ctorfix: 459 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 522 shared return tails copied onto their paths in 288 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 218 new arrays given a slot of their own
ctorfix: 462 constructors put back in 398 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 2929 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 28
compat: 12 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 70 files from the APK added to app.jar
coverage: 99.8% (46943 of 47055 framework uses), 13 missing classes, 55 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3366 classes, 22125 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.VpnService$Builder (16)
- android.net.VpnService (14)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.view.RoundedCorner (2)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.MediaDrm (1)
- android.net.InetAddresses (1)
- android.security.KeyChain (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; (3)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchConfigurationChanged(Landroid/content/res/Configuration;)V (2)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
verify: 0 of 22125 app methods have code the JVM cannot map
lx: translated and assembled on Linux (14M for both iPhone and Simulator)
autostub: 16 classes generated (29 overrides inherited from the runtime), 52 members added, 0 filled in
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
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to PCAPdroid' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Next' -> the screen changed
- tap 'Traffic inspection' -> nothing changed
- tap 'PCAPdroid' -> nothing changed
- tap 'device' -> nothing changed
- tap 'traffic, extract metadata and' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 33 views measured
- one-view relayout: 0.28 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 3.1 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.emanuelef.remote_capture density 3.0 screen 1170x2289
E/CustomActivityOnCrash: IMPORTANT WARNING! You already have an UncaughtExceptionHandler, are you sure this is correct? If you use a custom UncaughtExceptionHandler, you must initialize it AFTER CustomActivityOnCrash! Installing anyway, but your original handler will not be called.
I/CustomActivityOnCrash: CustomActivityOnCrash has been installed.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PCAPdroid: Build type: UNKNOWN
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome to PCAPdroid has been selected.
D/ProfileInstaller: Installing profile for com.emanuelef.remote_capture
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome to PCAPdroid has been deselected.
D/Log: AppIntroBaseFragm: Slide Privacy first has been selected.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
