# Android-lite: MuPDF

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
own APK kept for native code: 480K
dex2jar: 2 dex files -> 1447 classes
ctorfix: 477 shared return tails copied onto their paths in 320 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 39 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 1447 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 681
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 21 files from the APK added to app.jar
coverage: 99.4% (21739 of 21876 framework uses), 16 missing classes, 78 missing members
type limit: already in MobiVM's compiler
sootcheck: 1884 classes, 13116 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.content.pm.PermissionInfo (4)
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
verify: 0 of 13116 app methods have code the JVM cannot map
lx: translated and assembled on Linux (24M for both iPhone and Simulator)
autostub: 28 classes generated (13 overrides inherited from the runtime), 75 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.query file://

## App errors (first line of each)
- droid-crash: start com.artifex.mupdf.viewer.DocumentActivity: java.lang.UnsatisfiedLinkError: cannot load mupdf library:

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 3 views measured

## Notes (system actions)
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
droid-crash: start com.artifex.mupdf.viewer.DocumentActivity: java.lang.UnsatisfiedLinkError: cannot load mupdf library:
java.lang.UnsatisfiedLinkError: no mupdf_java in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.artifex.mupdf.fitz.Context.init(Unknown Source)
	at com.artifex.mupdf.fitz.Context.<clinit>(Unknown Source)
	at com.artifex.mupdf.fitz.Document.<clinit>(Unknown Source)
	at com.artifex.mupdf.viewer.MuPDFCore.<init>(Unknown Source)
	at com.artifex.mupdf.viewer.DocumentActivity.openBuffer(Unknown Source)
	at com.artifex.mupdf.viewer.DocumentActivity.openCore(Unknown Source)
	at com.artifex.mupdf.viewer.DocumentActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query file:// (2)

## Errors the runtime caught (the app kept going)
- start com.artifex.mupdf.viewer.DocumentActivity: java.lang.UnsatisfiedLinkError: cannot load mupdf library: (3)
