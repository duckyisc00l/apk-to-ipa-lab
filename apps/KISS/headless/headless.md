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
- full relayout: 0.2 ms, 34 views measured
- one-view relayout: 0.10 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 3.1 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.neamar.kiss density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.content.res.Resources.parseBundleExtra()
I/IconsHandler: Removed 0 cache file(s) from the old path
I/MimeTypeUtils: 4 milliseconds to load 1 supported mime types
I/DataHandler: Connecting to APPS
I/LoadPojos: Starting LoadAppPojos (filter=null)
I/DataHandler: Connecting to CONTACTS
I/LoadPojos: Starting LoadContactsPojos (filter=null)
I/DataHandler: Connecting to SHORTCUTS
I/LoadAppPojos: 2 milliseconds to list apps
droid-missing: ContentResolver.query null
I/LoadContactsPojos: 1 milliseconds to load 0 basic contacts
I/LoadContactsPojos: 1 milliseconds to load 0 raw contacts
I/LoadPojos: Starting LoadShortcutsPojos (filter=null)
I/LoadContactsPojos: 0 milliseconds to load nicknames
I/MimeTypeUtils: 1 milliseconds to load 1 supported mime types
I/LoadContactsPojos: 4 milliseconds to list all 0 contacts
I/ColorResLoaderCreator: Table created, length: 10372
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(Unknown Source)
	at fr.neamar.kiss.UIColors.applyAccentColor(Unknown Source)
	at fr.neamar.kiss.forwarder.OreoShortcuts.applyTheme(Unknown Source)
	at fr.neamar.kiss.forwarder.ForwarderManager.<init>(Unknown Source)
	at fr.neamar.kiss.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Favorites: Dialer resolves to: ComponentInfo{ios/system}
I/Favorites: Contacts resolves to: ComponentInfo{ios/system}
I/Favorites: Browser resolves to: ComponentInfo{ios/system}
I/LoadPojos: Time to run LoadAppPojos: 149ms (filter=null)
I/LoadPojos: Time to run LoadContactsPojos: 147ms (filter=null)
I/LoadPojos: Time to run LoadShortcutsPojos: 146ms (filter=null)
I/MainActivity: All providers are done loading.
D/ProfileInstaller: Installing profile for fr.neamar.kiss
W/RecyclerView: No adapter attached; skipping layout
```
