# Android-lite: FossifyFiles

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6022 classes
ctorfix: 99 interface-method calls fixed in 43 classes
ctorfix: 789 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 318 with too small a max stack
ctorfix: 793 constructors put back in 750 classes
app classes: 6147 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 22 missing methods rewritten, 1 without helper, 18 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 98.2% (51756 of 52683 framework uses), 88 missing classes, 274 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (47)
- android.provider.ContactsContract$Data (43)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.graphics.Gainmap (17)
- android.transition.TransitionSet (16)
- android.telephony.PhoneNumberUtils (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.provider.ContactsContract$Contacts (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.system.Os (9)
- android.view.KeyCharacterMap (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.app.role.RoleManager (6)
- android.media.RingtoneManager (6)
- android.system.OsConstants (6)
- android.app.AppOpsManager (5)
- android.icu.text.BreakIterator (5)
- android.provider.ContactsContract$Groups (5)
autostub: 133 classes generated (122 overrides inherited from the runtime), 275 members added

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
- ContentResolver.query content://media
- system service storagestats

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 143 views measured
- one-view relayout: 0.60 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.filemanager density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: ContentResolver.query content://media
droid-missing: system service storagestats
droid-crash: uncaught on Thread-2: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at org.fossify.filemanager.fragments.StorageFragment.getVolumeStorageStats(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.setupFragment$lambda$15(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.l(Unknown Source)
	at x03.invoke(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.a(Unknown Source)
	at l6.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at org.fossify.filemanager.fragments.StorageFragment.getVolumeStorageStats(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.onResume$lambda$20(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.r(Unknown Source)
	at x03.invoke(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.a(Unknown Source)
	at l6.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-7: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at org.fossify.filemanager.fragments.StorageFragment.getVolumeStorageStats(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.onResume$lambda$20(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.r(Unknown Source)
	at x03.invoke(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.a(Unknown Source)
	at l6.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

## Not covered yet: Android parts the app called while running (calls)
- system service storagestats (2)
- ContentResolver.query content://media (2)

## Errors the runtime caught (the app kept going)
- uncaught on Thread-7: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null (2)
- uncaught on Thread-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null (2)
- uncaught on Thread-2: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null (2)
