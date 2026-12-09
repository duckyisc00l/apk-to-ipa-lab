# Android-lite: PassAndroid

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 5225 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 5225 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 6 missing methods rewritten, 4 without helper, 14 classes absent from the rt
java resources: 75 files from the APK added to app.jar
coverage: 98.8% (43764 of 44315 framework uses), 49 missing classes, 298 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (10)
- android.transition.TransitionSet (9)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppComponentFactory (6)
- android.view.KeyCharacterMap (6)
- android.print.pdf.PrintedPdfDocument (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.print.PrintDocumentInfo$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.text.util.Linkify (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.graphics.pdf.PdfRenderer$Page (3)
- android.text.PrecomputedText (3)
- android.view.ContentInfo (3)
- android.webkit.SafeBrowsingResponse (3)
- android.webkit.TracingController (3)
- android.app.TimePickerDialog (2)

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
autostub: 92 classes generated (57 overrides inherited from the runtime), 269 members added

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
- android.graphics.drawable.ShapeDrawable$ShaderFactory.<init>
- android.graphics.drawable.ShapeDrawable.setShaderFactory()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 54 views measured
- one-view relayout: 0.32 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.ligi.passandroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
droid-missing: android.graphics.drawable.ShapeDrawable$ShaderFactory.<init>
droid-missing: android.graphics.drawable.ShapeDrawable.setShaderFactory()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.ligi.passandroid
```

## Not covered yet: Android parts the app called while running (calls)
- android.graphics.drawable.ShapeDrawable.setShaderFactory() (2)
- android.graphics.drawable.ShapeDrawable$ShaderFactory.<init> (2)
