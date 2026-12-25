# Android-lite: PFDicerT

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2159 classes
ctorfix: 904 shared return tails copied onto their paths in 429 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 82 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 2157 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 5 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 99.7% (35015 of 35110 framework uses), 10 missing classes, 74 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2801 classes, 17112 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)Landroid/graphics/drawable/Drawable; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
verify: 0 of 17112 app methods have code the JVM cannot map
autostub: 25 classes generated (32 overrides inherited from the runtime), 72 members added, 0 filled in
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
- full relayout: 0.1 ms, 16 views measured
- one-view relayout: 0.08 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlydicer density 3.0 screen 1170x2289
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/Saving setting: key: IsFirstTimeLaunch, value: false
droid: full screen on
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: full screen off
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: none
download sha1 9b7c38d7dbfa8ab4d81e63f8338e284ab322e259, sha256 f2b4d3f021c3a6207c3c9e75a75fa325b88847bd46b4f99e41e28dc3be8fae7f
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: BE:6C:6B:E4:18:23:35:C1:6E:FF:FD:A2:F1:14:CD:0E:2F:74:CB:7A
signer SHA256: 56:59:45:D2:FF:2E:CB:34:0F:B5:90:EB:23:FE:F0:B8:6C:3B:BC:E9:6B:39:FC:DA:C8:9C:F2:02:98:8C:19:C6
abc limit: methods too big for MobiVM's array-bounds analysis keep their bounds checks
type limit: already in MobiVM's compiler
line fix: line numbers read as MobiVM's Linux library writes them
autostub: 25 classes generated (32 overrides inherited from the runtime), 72 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Dicer 2.0.0 (101), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 18116 methods, under 60000: every class is kept
case fix: no class names that differ only in case
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2704 (no earlier build here)
Simulator build: exit 0 in 142 s
classes unchanged since the last arm64 build: 0 of 2704 (no earlier build here)
