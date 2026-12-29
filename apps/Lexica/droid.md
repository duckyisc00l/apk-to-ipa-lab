# Android-lite: Lexica

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 6064 classes
ctorfix: 2420 shared return tails copied onto their paths in 1337 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 270 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 6064 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 10 files from the APK added to app.jar
coverage: 99.4% (56634 of 56972 framework uses), 35 missing classes, 123 missing members
type limit: already in MobiVM's compiler
sootcheck: 6708 classes, 48036 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.app.SharedElementCallback (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
- android.database.AbstractWindowedCursor (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
verify: 0 of 48036 app methods have code the JVM cannot map
autostub: 48 classes generated (40 overrides inherited from the runtime), 120 members added, 0 filled in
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
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'English (US)' -> opened ChooseLexiconActivity
- tap 'Sprint' -> opened ChooseGameModeActivity
- tap 'High Score' -> opened HighScoresActivity
- tap 'New Game' -> opened GameActivity
- tap 'Multiplayer' -> opened NewMultiplayerActivity
- tap 'About' -> nothing changed
- tap 'Preferences' -> opened SettingsActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 24 views measured
- one-view relayout: 0.56 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 19.3 ms, worst 120.8 ms over 7 taps
- frame rate after taps: 58.9 fps (12 of 630 frames dropped)

## Notes (system actions)
- open https://github.com/lexica/lexica

## Log (last 200 lines)
```
droid: start com.serwylo.lexica density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_US" in case we don't find any better match.
D/Util: No exact match, and no match for only the language code, so the best option is matching the smae language code with a different country code: "en_US"
I/MigrateScoresFromPrefs: Sorry, we need to clear your current game. Apologies if you had a wonderful game going, it is just too difficult to migrate this to the new game mode system. Hopefully the improvements gained by this new structure make it worth it! Thanks.
I/MigrateScoresFromPrefs: Creating default game modes.
I/MigrateScoresFromPrefs: Inserting game mode: Sprint
I/MigrateScoresFromPrefs: Inserting game mode: Marathon
I/MigrateScoresFromPrefs: Inserting game mode: Beginner
I/MigrateScoresFromPrefs: Inserting game mode: Letter Points
I/MigrateScoresFromPrefs: Looking through legacy preferences to find high scores and migrate to the database.
I/MigrateScoresFromPrefs: Cannot record other stats like max possible score for that run because they are not available in the older version of Lexica.
I/GameModeRepository: No current game mode stored (perhaps first run?). Choosing the first game mode from the list of modes.
I/GameModeRepository: Remembering the current game mode: Game Mode [id: 1, type: SPRINT]
D/Util: Searching for lexicon that best matches the locale: "en"
D/Util: Found matching language code "en". Will now check country code.
D/Util: Found matching language, but different country. Remembering "en_GB" in case we don't find any better match.

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
