# Android-lite: FeatKore

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5222 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1717 shared return tails copied onto their paths in 1061 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 215 with too small a max stack, 172 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5218 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 84 classes absent from the rt
java resources: 74 files from the APK added to app.jar
coverage: 99.8% (43559 of 43659 framework uses), 12 missing classes, 72 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5655 classes, 35536 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (6)
- android.media.VolumeProvider (3)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
verify: 0 of 35536 app methods have code the JVM cannot map
autostub: 20 classes generated (35 overrides inherited from the runtime), 74 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 53 (javax.jmdns.JmDNS, javax.jmdns.impl.DNSStatefulObject, javax.jmdns.impl.DNSTaskStarter, javax.jmdns.impl.JmDNSImpl, javax.jmdns.impl.util.NamedThreadFactory, javax.jmdns.impl.DNSCache ...)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `tap text:NEXT` -> ok
- `wait 4000` -> ok
- `shot 02-search` -> saved 02-search.png
- `dump 02-search` -> saved 02-search.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 19 views measured
- one-view relayout: 0.11 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.xbmc.kore density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.xbmc.kore
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 99.8% of Android uses covered
