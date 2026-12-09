# Android-lite: FossifyNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 5156 classes
ctorfix: 32 interface-method calls fixed in 20 classes
ctorfix: 788 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 239 with too small a max stack
ctorfix: 792 constructors put back in 756 classes
app classes: 5262 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 13 missing methods rewritten, 1 without helper, 2 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 98.4% (43543 of 44245 framework uses), 75 missing classes, 259 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (44)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.provider.ContactsContract$Data (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppOpsManager (5)
- android.app.role.RoleManager (5)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.content.UriPermission (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.BaseInputConnection (4)
autostub: 115 classes generated (106 overrides inherited from the runtime), 260 members added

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
- full relayout: 0.2 ms, 16 views measured
- one-view relayout: 0.17 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.notes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: uncaught on Thread-1: android.database.sqlite.SQLiteException: [SQLITE_ERROR_MISSING_COLLSEQ] An SQL statement could not be prepared because a collating sequence named in that SQL statement could not be located (no such collation sequence: UNICODE) (code 1): , while compiling: SELECT * FROM notes ORDER BY title COLLATE UNICODE ASC
	at android.database.sqlite.SQLiteDatabase.error(SQLiteDatabase.java:145)
	at android.database.sqlite.SQLiteDatabase.prepare(SQLiteDatabase.java:66)
	at android.database.sqlite.SQLiteProgram.<init>(SQLiteProgram.java:12)
	at android.database.sqlite.SQLiteQuery.<init>(SQLiteQuery.java:3)
	at android.database.sqlite.SQLiteDirectCursorDriver.query(SQLiteDirectCursorDriver.java:7)
	at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:177)
	at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:174)
	at u2.b.j(Unknown Source)
	at v2.e.n(Unknown Source)
	at v2.e.getColumnCount(Unknown Source)
	at j2.x.g(Unknown Source)
	at j2.x.f(Unknown Source)
	at j2.x.l(Unknown Source)
	at C5.b.j(Unknown Source)
	at o2.b.r(Unknown Source)
	at o2.b.h(Unknown Source)
	at l2.q.r(Unknown Source)
	at l2.q.h(Unknown Source)
	at j2.x.y(Unknown Source)
	at H4.z.z(Unknown Source)
	at l2.r.H(Unknown Source)
	at o2.c.r(Unknown Source)
	at o2.c.h(Unknown Source)
	at j2.x.y(Unknown Source)
	at H4.z.z(Unknown Source)
	at o2.d.r(Unknown Source)
	at o2.d.h(Unknown Source)
	at l2.E.r(Unknown Source)
	at l2.E.h(Unknown Source)
	at H4.a.i0(Unknown Source)
	at l2.G.r(Unknown Source)
	at l4.a.g(Unknown Source)
	at H4.F.run(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on Thread-2: android.database.sqlite.SQLiteException: [SQLITE_ERROR_MISSING_COLLSEQ] An SQL statement could not be prepared because a collating sequence named in that SQL statement could not (2)
- uncaught on Thread-1: android.database.sqlite.SQLiteException: [SQLITE_ERROR_MISSING_COLLSEQ] An SQL statement could not be prepared because a collating sequence named in that SQL statement could not (2)
