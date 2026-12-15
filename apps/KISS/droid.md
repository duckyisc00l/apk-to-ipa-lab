# Android-lite: KISS

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 1812 classes
ctorfix: 319 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 319 constructors put back in 286 classes
app classes: 1886 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 99.4% (24233 of 24372 framework uses), 28 missing classes, 54 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.notification.NotificationListenerService (7)
- android.telephony.PhoneNumberUtils (6)
- android.widget.QuickContactBadge (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.accessibilityservice.AccessibilityServiceInfo (3)
- android.content.pm.LauncherApps$PinItemRequest (3)
- android.service.notification.NotificationListenerService$Ranking (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityService (2)
- android.content.SyncAdapterType (2)
- android.content.pm.LauncherUserInfo (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.telecom.Call$Details (2)
- android.telecom.CallScreeningService (2)
- android.telecom.CallScreeningService$CallResponse$Builder (2)
- android.app.AppComponentFactory (1)
- android.content.res.loader.ResourcesProvider (1)
verify: 0 of 13055 app methods have code the JVM cannot map
autostub: 43 classes generated (53 overrides inherited from the runtime), 52 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.res.Resources.parseBundleExtra()
- ContentResolver.query null

## Exploring (taps on the app's screens)
- tap 'Display app list' -> the screen changed
- tap 'Menu' -> the screen changed
- tap 'Search anything' -> nothing changed
- tap 'No ads, no tracking' -> nothing changed
- tap 'KISS has no Internet access' -> nothing changed
- tap 'Results that learn' -> nothing changed
- tap 'Your usual pick comes first' -> nothing changed
- tap 'Display history' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 34 views measured
- one-view relayout: 0.13 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.neamar.kiss density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.content.res.Resources.parseBundleExtra()
I/IconsHandler: Removed 0 cache file(s) from the old path
I/MimeTypeUtils: 3 milliseconds to load 1 supported mime types
I/DataHandler: Connecting to APPS
I/LoadPojos: Starting LoadAppPojos (filter=null)
I/DataHandler: Connecting to CONTACTS
I/LoadPojos: Starting LoadContactsPojos (filter=null)
I/LoadAppPojos: 2 milliseconds to list apps
I/DataHandler: Connecting to SHORTCUTS
droid-missing: ContentResolver.query null
I/LoadContactsPojos: 0 milliseconds to load 0 basic contacts
I/LoadContactsPojos: 1 milliseconds to load 0 raw contacts
I/LoadContactsPojos: 0 milliseconds to load nicknames
I/LoadPojos: Starting LoadShortcutsPojos (filter=null)
I/MimeTypeUtils: 0 milliseconds to load 1 supported mime types
I/LoadContactsPojos: 2 milliseconds to list all 0 contacts
I/ColorResLoaderCreator: Table created, length: 10372
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(Unknown Source)
	at fr.neamar.kiss.UIColors.applyAccentColor(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.content.res.Resources.parseBundleExtra() (2)
- ContentResolver.query null (2)
