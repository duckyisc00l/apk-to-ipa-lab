# Android-lite: Notes

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 449 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 449 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 96.1% (1710 of 1780 framework uses), 12 missing classes, 5 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.PreferenceFragment (19)
- android.widget.SearchView (11)
- android.preference.EditTextPreference (8)
- android.provider.DocumentsContract (4)
- android.widget.PopupMenu (4)
- android.preference.PreferenceScreen (3)
- android.print.PrintAttributes$Builder (3)
- android.preference.DialogPreference (2)
- android.preference.Preference (2)
- android.content.Intent$ShortcutIconResource (1)
- android.print.PrintAttributes$MediaSize (1)
- android.print.PrintManager (1)

## Missing methods and fields in classes the runtime has (uses)
- android.widget.EditText.getEditableText()Landroid/text/Editable; (7)
- android.webkit.WebView.createPrintDocumentAdapter(Ljava/lang/String;)Landroid/print/PrintDocumentAdapter; (1)
- android.webkit.WebView.findAll(Ljava/lang/String;)I (1)
- android.webkit.WebView.restoreState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList; (1)
- android.webkit.WebView.saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList; (1)

## Missing uses by package
- android.preference: 34
autostub: 16 classes generated (24 overrides inherited from the runtime), 1 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 17 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.notes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
