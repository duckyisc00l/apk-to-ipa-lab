# Android-lite: MuPDF

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
own APK kept for native code: 484K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 1447 classes
ctorfix: 477 shared return tails copied onto their paths in 320 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 39 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 1447 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 681
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 21 files from the APK added to app.jar
coverage: 99.4% (21754 of 21887 framework uses), 15 missing classes, 78 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1884 classes, 13116 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.telephony.mbms.ServiceInfo (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.os.NetworkOnMainThreadException (1)
- android.view.DragAndDropPermissions (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.pm.ResolveInfo.specificIndex:I (4)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; (3)
- android.text.TextPaint.isElegantTextHeight()Z (3)
- android.content.ClipData.newIntent(Ljava/lang/CharSequence;Landroid/content/Intent;)Landroid/content/ClipData; (2)
- android.os.ParcelFileDescriptor.fromDatagramSocket(Ljava/net/DatagramSocket;)Landroid/os/ParcelFileDescriptor; (2)
verify: 0 of 13116 app methods have code the JVM cannot map
lx: translated and assembled on Linux (24M for both iPhone and Simulator)
autostub: 27 classes generated (12 overrides inherited from the runtime), 75 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query file://

## Exploring (taps on the app's screens)
- tap 'Cannot open document' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 12 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.0 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- Files picker [application/pdf, application/vnd.ms-xpsdocument, application/oxps, application/x-cbz, application/vnd.comicbook+zip, application/epub+zip, application/x-fictionbook, application/x-mobipocket-ebook, application/octet-stream]: picked test.txt
- Files picker [application/pdf, application/vnd.ms-xpsdocument, application/oxps, application/x-cbz, application/vnd.comicbook+zip, application/epub+zip, application/x-fictionbook, application/x-mobipocket-ebook, application/octet-stream]: picked test.txt

## Log (last 200 lines)
```
droid: start com.artifex.mupdf.viewer.app density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
headless: Files picker [application/pdf, application/vnd.ms-xpsdocument, application/oxps, application/x-cbz, application/vnd.comicbook+zip, application/epub+zip, application/x-fictionbook, application/x-mobipocket-ebook, application/octet-stream]: picked test.txt
I/MuPDF: OPEN URI file:///tmp/wide/MuPDF/out/headless/data/cache/picked/test.txt
I/MuPDF:   MAGIC (Intent) null
droid-missing: ContentResolver.query file://
I/MuPDF:   NAME null
I/MuPDF:   SIZE -1
I/MuPDF:   MAGIC (Resolved) null
I/MuPDF:   MAGIC (Filename) null
I/MuPDF: Opening document file:///tmp/wide/MuPDF/out/headless/data/cache/picked/test.txt
I/MuPDF:   Opening document from memory buffer of size 28
E/MuPDF: Error opening document buffer: java.lang.RuntimeException: missing file type
headless: Files picker [application/pdf, application/vnd.ms-xpsdocument, application/oxps, application/x-cbz, application/vnd.comicbook+zip, application/epub+zip, application/x-fictionbook, application/x-mobipocket-ebook, application/octet-stream]: picked test.txt
I/MuPDF: OPEN URI file:///tmp/wide/MuPDF/out/headless/data/cache/picked/test.txt
I/MuPDF:   MAGIC (Intent) null
I/MuPDF:   NAME null
I/MuPDF:   SIZE -1
I/MuPDF:   MAGIC (Resolved) null
I/MuPDF:   MAGIC (Filename) null
I/MuPDF: Opening document file:///tmp/wide/MuPDF/out/headless/data/cache/picked/test.txt
I/MuPDF:   Opening document from memory buffer of size 28
E/MuPDF: Error opening document buffer: java.lang.RuntimeException: missing file type

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query file:// (2)
