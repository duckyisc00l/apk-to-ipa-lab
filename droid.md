# Android-lite: FossifyGalleryFlat

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7237 classes
ctorfix: 98 interface-method calls fixed in 44 classes
ctorfix: 965 constructors put back in 919 classes
app classes: 7233 (dropped 4 that the runtime provides)
compat: 27 missing methods rewritten, 3 without helper, 21 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 96.1% (59185 of 61610 framework uses), 191 missing classes, 423 missing members
## Missing Android classes (uses)
- android.content.ContentProviderOperation$Builder (195)
- android.view.accessibility.AccessibilityNodeInfo (190)
- android.view.accessibility.AccessibilityRecord (62)
- android.view.ViewStructure (48)
- android.provider.DocumentsContract (47)
- android.content.ContentProviderOperation (45)
- android.provider.ContactsContract$Data (43)
- android.widget.AutoCompleteTextView (41)
- android.graphics.RenderNode (34)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (30)
- android.graphics.BitmapRegionDecoder (28)
- android.graphics.ColorSpace (28)
- android.graphics.ColorSpace$Named (25)
- android.transition.Transition (22)
- android.view.FocusFinder (22)
- android.graphics.fonts.Font$Builder (20)
- android.text.Selection (20)
- android.view.TextureView (19)
- android.view.inputmethod.CursorAnchorInfo$Builder (18)
- android.graphics.Typeface$CustomFallbackBuilder (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
verify: stack sizes recomputed in 286 classes
stack sizes recomputed in 286 classes; verify: 0 of 47520 app methods have code the JVM cannot map
autostub: 273 classes generated (305 overrides inherited from the runtime), 424 members added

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
droid: start org.fossify.gallery density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.gallery
```
autostub: 273 classes generated (305 overrides inherited from the runtime), 424 members added
app: Gallery 1.14.3 (50), orientation any
Simulator build: exit 0 in 734 s
iPhone build: exit 0 in 640 s
total 68544
drwxr-xr-x   5 runner  staff       160 Dec 14 19:24 .
drwxr-xr-x  10 runner  staff       320 Dec 14 19:14 ..
drwxrwxrwx  12 runner  staff       384 Dec 14 19:24 FossifyGalleryFlat.app
drwxrwxrwx   3 runner  staff        96 Dec 14 19:24 FossifyGalleryFlat.app.dSYM
-rw-rw-rw-   1 runner  staff  34973432 Dec 14 19:24 FossifyGalleryFlat.ipa
