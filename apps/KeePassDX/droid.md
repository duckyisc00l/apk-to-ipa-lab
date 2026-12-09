# Android-lite: KeePassDX

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 18278 classes
ctorfix: 6 interface-method calls fixed in 4 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 18278 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 7
compat: 23 missing methods rewritten, 12 without helper, 48 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 98.1% (84912 of 86566 framework uses), 163 missing classes, 444 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.slice.SliceItem (76)
- android.app.slice.Slice$Builder (70)
- android.transition.Transition (42)
- android.view.inputmethod.InputConnectionWrapper (41)
- android.inputmethodservice.InputMethodService (33)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (25)
- android.transition.TransitionSet (20)
- android.widget.NumberPicker (20)
- android.widget.TabHost (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.os.ParcelUuid (14)
- android.view.ContentInfo$Builder (14)
- android.app.ActivityOptions (13)
- android.media.browse.MediaBrowser (13)
- android.app.assist.AssistStructure$ViewNode (12)
- android.media.RemoteControlClient (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 222 classes generated (177 overrides inherited from the runtime), 363 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 25 views measured
- one-view relayout: 0.40 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kunzisoft.keepass.libre density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 does not have multidex support
I/MultiDex: Installing application
W/MultiDex: MultiDex is not guaranteed to work in SDK version 34: SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version="17.0.21.1+2"
I/MultiDex: MultiDexExtractor(/tmp/wide/KeePassDX/out/work/bundle, /tmp/wide/KeePassDX/out/headless/data/code_cache/secondary-dexes)
E/MultiDex: MultiDex installation failure
java.io.FileNotFoundException: /tmp/wide/KeePassDX/out/work/bundle (Is a directory)
	at java.base/java.io.RandomAccessFile.open0(Native Method)
	at java.base/java.io.RandomAccessFile.open(RandomAccessFile.java:344)
	at java.base/java.io.RandomAccessFile.<init>(RandomAccessFile.java:259)
	at java.base/java.io.RandomAccessFile.<init>(RandomAccessFile.java:213)
	at androidx.multidex.ZipUtil.getZipCrc(Unknown Source)
	at androidx.multidex.MultiDexExtractor.getZipCrc(Unknown Source)
	at androidx.multidex.MultiDexExtractor.<init>(Unknown Source)
	at androidx.multidex.MultiDex.doInstallation(Unknown Source)
	at androidx.multidex.MultiDex.install(Unknown Source)
	at androidx.multidex.MultiDexApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: Application.attachBaseContext: java.lang.RuntimeException: MultiDex installation failed (/tmp/wide/KeePassDX/out/work/bundle (Is a directory)).
	at androidx.multidex.MultiDex.install(Unknown Source)
	at androidx.multidex.MultiDexApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/com.kunzisoft.keepass.activities.stylish.Stylish: Attaching to com.kunzisoft.keepass.libre
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.attachBaseContext: java.lang.RuntimeException: MultiDex installation failed (/tmp/wide/KeePassDX/out/work/bundle (Is a directory)). (2)
