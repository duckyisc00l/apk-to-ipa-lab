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
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.04 ms, 8 views measured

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
I/MuPDF: OPEN URI file:///home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/picked/test.txt
I/MuPDF:   MAGIC (Intent) null
droid-missing: ContentResolver.query file://
I/MuPDF:   NAME null
I/MuPDF:   SIZE -1
I/MuPDF:   MAGIC (Resolved) null
I/MuPDF:   MAGIC (Filename) null
I/MuPDF: Opening document file:///home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/picked/test.txt
I/MuPDF:   Opening document from memory buffer of size 28
E/MuPDF: Error opening document buffer: java.lang.RuntimeException: missing file type
headless: Files picker [application/pdf, application/vnd.ms-xpsdocument, application/oxps, application/x-cbz, application/vnd.comicbook+zip, application/epub+zip, application/x-fictionbook, application/x-mobipocket-ebook, application/octet-stream]: picked test.txt
I/MuPDF: OPEN URI file:///home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/picked/test.txt
I/MuPDF:   MAGIC (Intent) null
I/MuPDF:   NAME null
I/MuPDF:   SIZE -1
I/MuPDF:   MAGIC (Resolved) null
I/MuPDF:   MAGIC (Filename) null
I/MuPDF: Opening document file:///home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/picked/test.txt
I/MuPDF:   Opening document from memory buffer of size 28
E/MuPDF: Error opening document buffer: java.lang.RuntimeException: missing file type
```
