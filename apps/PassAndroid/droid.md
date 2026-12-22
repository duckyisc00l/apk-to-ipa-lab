# Android-lite: PassAndroid

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 5225 classes
ctorfix: 1506 shared return tails copied onto their paths in 855 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 175 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 5224 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 0 without helper, 6 classes absent from the rt
java resources: 75 files from the APK added to app.jar
coverage: 99.7% (44176 of 44315 framework uses), 22 missing classes, 87 missing members
type limit: already in MobiVM's compiler
sootcheck: 5661 classes, 30758 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.print.pdf.PrintedPdfDocument (5)
- android.print.PrintDocumentInfo$Builder (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.graphics.pdf.PdfRenderer$Page (3)
- android.webkit.SafeBrowsingResponse (3)
- android.webkit.TracingController (3)
- android.graphics.pdf.PdfRenderer (2)
- android.print.PrintDocumentAdapter$LayoutResultCallback (2)
- android.print.PrintDocumentAdapter$WriteResultCallback (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.AnimatedStateListDrawable (1)
- android.graphics.pdf.PdfDocument$Page (1)
- android.print.PageRange (1)
- android.print.PrintDocumentAdapter (1)
- android.print.PrintManager (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.webkit.TracingConfig$Builder (1)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:*</string><string>applinks:www.eventbrite.com</string><string>applinks:mbk.thy.com</string><string>applinks:passbook.heathrow.com</string><string>applinks:checkin.si.amadeus.net</string><string>applinks:pass-cloud.appspot.com</string><string>applinks:mci.aircanada.com</string><string>applinks:services.aircanada.com</string><string>applinks:m.aircanada.ca</string><string>applinks:www.cathaypacific.com</string><string>applinks:mbp.swiss.com</string><string>applinks:prod.wap.ncrwebhost.mobi</string><string>applinks:www.usairwaysmobile.com</string><string>applinks:mobile.aegeanair.com</string><string>applinks:mobile.virginaustralia.com</string><string>applinks:check-in.virginaustralia.com</string></array>
</dict></plist>
```
verify: 0 of 30758 app methods have code the JVM cannot map
autostub: 38 classes generated (25 overrides inherited from the runtime), 90 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'PassAndroid' -> nothing changed
- tap 'open' -> nothing changed
- tap 'Help' -> opened HelpActivity
- tap 'Open File' -> nothing changed
- tap 'Add Demo-Pass' -> nothing changed
- tap 'Create Pass' -> nothing changed
- tap 'No pass yet"' -> nothing changed
- tap 'You can search your phone for' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 54 views measured
- one-view relayout: 0.27 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 27.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.ligi.passandroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.ligi.passandroid
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
