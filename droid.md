# Android-lite: FossifyNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5156 classes
ctorfix: 32 interface-method calls fixed in 20 classes
ctorfix: 784 constructors put back in 748 classes
app classes: 5154 (dropped 2 that the runtime provides)
compat: 13 missing methods rewritten, 2 without helper, 2 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 95.8% (42383 of 44245 framework uses), 152 missing classes, 360 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (228)
- android.view.accessibility.AccessibilityRecord (72)
- android.view.ViewStructure (48)
- android.provider.DocumentsContract (44)
- android.widget.AutoCompleteTextView (37)
- android.text.StaticLayout$Builder (36)
- android.graphics.RenderNode (32)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (29)
- android.text.TextDirectionHeuristics (27)
- android.graphics.ColorSpace (25)
- android.graphics.ColorSpace$Named (25)
- android.text.Selection (23)
- android.view.FocusFinder (22)
- android.graphics.fonts.Font$Builder (20)
- android.view.inputmethod.CursorAnchorInfo$Builder (18)
- android.graphics.Typeface$CustomFallbackBuilder (17)
- android.graphics.Gainmap (16)
- android.view.inputmethod.ExtractedText (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.view.autofill.AutofillValue (12)
- android.graphics.fonts.FontFamily$Builder (10)
- android.text.StaticLayout (10)
verify: stack sizes recomputed in 176 classes
stack sizes recomputed in 176 classes; verify: 0 of 29399 app methods have code the JVM cannot map
autostub: 216 classes generated (237 overrides inherited from the runtime), 360 members added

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

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.notes density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.fossify.notes
```
