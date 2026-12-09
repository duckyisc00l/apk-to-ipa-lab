# Android-lite: MuPDF

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 1447 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 1447 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 681
compat: 2 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 21 files from the APK added to app.jar
coverage: 97.6% (21347 of 21876 framework uses), 44 missing classes, 218 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.TransitionSet (20)
- android.widget.TabHost (19)
- android.transition.Transition (17)
- android.app.ActivityOptions (13)
- android.text.util.Linkify (10)
- android.app.ListActivity (9)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.view.KeyCharacterMap (6)
- android.view.KeyCharacterMap$KeyData (6)
- android.view.inputmethod.InputContentInfo (6)
- android.widget.PopupMenu (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params (5)
- android.content.pm.PermissionInfo (4)
- android.view.inputmethod.InputConnectionWrapper (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.hardware.display.DisplayManager (3)
- android.widget.ShareActionProvider (3)
- android.widget.TabWidget (3)
autostub: 77 classes generated (41 overrides inherited from the runtime), 181 members added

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
- ContentResolver.query file://

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.04 ms, 3 views measured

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
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at android.app.Activity.startActivity(Activity.java:235)
	at com.artifex.mupdf.viewer.app.LibraryActivity.onActivityResult(Unknown Source)
	at android.app.Activity.deliverResult(Activity.java:72)
	at lab.droid.links.Links$8$1.run(Links.java:292)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.links.Links$8.run(Links.java:292)
	at lab.droid.Droid.runOnMain(Droid.java:266)

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query file:// (2)

## Errors the runtime caught (the app kept going)
- start com.artifex.mupdf.viewer.DocumentActivity: java.lang.UnsatisfiedLinkError: cannot load mupdf library: (2)
