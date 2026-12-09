# Android-lite: Markor

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 8986 classes
ctorfix: 15 interface-method calls fixed in 9 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 791 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 791 constructors put back in 777 classes
app classes: 9121 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 28 missing methods rewritten, 10 without helper, 63 classes absent from the rt
java resources: 238 files from the APK added to app.jar
coverage: 98.0% (75727 of 77272 framework uses), 118 missing classes, 462 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (59)
- android.transition.Transition (52)
- android.app.SearchableInfo (31)
- android.widget.ListPopupWindow (30)
- android.provider.DocumentsContract (26)
- android.media.browse.MediaBrowser (21)
- android.print.PrintAttributes$Builder (21)
- android.app.ActivityOptions (18)
- android.transition.TransitionSet (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.widget.TabHost (15)
- android.icu.text.DateFormat$HourCycle (14)
- android.view.ContentInfo$Builder (14)
- android.widget.ExpandableListView (14)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.service.media.MediaBrowserService (10)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 173 classes generated (138 overrides inherited from the runtime), 419 members added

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
- android.view.Window.setEnterTransition()
- android.view.Window.setExitTransition()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 29 views measured
- one-view relayout: 0.68 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.gsantner.markor density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.Window.setEnterTransition()
droid-missing: android.view.Window.setExitTransition()
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/net.gsantner.markor.activity.MainActivity: Child fragments null in onSaveInstanceState()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Main View has been selected.
D/ProfileInstaller: Installing profile for net.gsantner.markor
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.setExitTransition() (2)
- android.view.Window.setEnterTransition() (2)
