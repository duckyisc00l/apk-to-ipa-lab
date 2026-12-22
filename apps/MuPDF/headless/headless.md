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
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
java.lang.UnsatisfiedLinkError: no mupdf_java64 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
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
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
java.lang.UnsatisfiedLinkError: no mupdf_java32 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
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
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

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
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

```
