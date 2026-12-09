# Android-lite: WiFiAnalyzer

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 1587 classes
ctorfix: 283 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 81 with too small a max stack
ctorfix: 285 constructors put back in 256 classes
app classes: 1642 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 72 files from the APK added to app.jar
coverage: 98.6% (26107 of 26477 framework uses), 30 missing classes, 181 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.RoundedCorner (4)
- android.widget.ExpandableListView (4)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.net.wifi.ScanResult$InformationElement (2)
- android.system.Os (2)
- android.widget.BaseExpandableListAdapter (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.net.wifi.WifiSsid (1)
autostub: 41 classes generated (68 overrides inherited from the runtime), 179 members added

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
- android.widget.ExpandableListView.<init>
- android.widget.BaseExpandableListAdapter.<init>
- android.widget.ExpandableListView.setAdapter()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

## Not covered yet: Android parts the app called while running (calls)
- android.widget.ExpandableListView.setAdapter() (1)
- android.widget.ExpandableListView.<init> (1)
- android.widget.BaseExpandableListAdapter.<init> (1)

## Errors the runtime caught (the app kept going)
- start com.vrem.wifianalyzer.MainActivity: java.lang.StackOverflowError (1)
- start com.vrem.wifianalyzer.MainActivity (again, x2): java.lang.StackOverflowError (1)
- posted: le: lateinit property navigationMenuController has not been initialized (1)
- posted (again, x3): le: lateinit property navigationMenuController has not been initialized (1)
- posted (again, x2): le: lateinit property navigationMenuController has not been initialized (1)
- destroy: le: lateinit property navigationMenuController has not been initialized (1)
- destroy (again, x3): le: lateinit property navigationMenuController has not been initialized (1)
- destroy (again, x2): le: lateinit property navigationMenuController has not been initialized (1)
