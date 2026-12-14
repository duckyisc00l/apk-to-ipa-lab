# Android-lite: FossifyFiles

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6022 classes
ctorfix: 99 interface-method calls fixed in 43 classes
ctorfix: 786 constructors put back in 743 classes
app classes: 6020 (dropped 2 that the runtime provides)
compat: 22 missing methods rewritten, 2 without helper, 18 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 95.6% (50385 of 52683 framework uses), 160 missing classes, 400 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (235)
- android.content.ContentProviderOperation$Builder (192)
- android.view.accessibility.AccessibilityRecord (72)
- android.widget.AutoCompleteTextView (60)
- android.view.ViewStructure (48)
- android.provider.DocumentsContract (47)
- android.content.ContentProviderOperation (44)
- android.provider.ContactsContract$Data (43)
- android.graphics.RenderNode (34)
- android.app.SearchableInfo (31)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (30)
- android.graphics.ColorSpace (25)
- android.graphics.ColorSpace$Named (25)
- android.transition.Transition (22)
- android.view.FocusFinder (22)
- android.graphics.fonts.Font$Builder (20)
- android.text.Selection (20)
- android.view.inputmethod.CursorAnchorInfo$Builder (19)
- android.graphics.Gainmap (17)
- android.graphics.Typeface$CustomFallbackBuilder (17)
- android.transition.TransitionSet (16)
- android.view.inputmethod.ExtractedText (16)
verify: stack sizes recomputed in 214 classes
stack sizes recomputed in 214 classes; verify: 0 of 39207 app methods have code the JVM cannot map
autostub: 226 classes generated (248 overrides inherited from the runtime), 399 members added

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
droid: start org.fossify.filemanager density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.filemanager
```
