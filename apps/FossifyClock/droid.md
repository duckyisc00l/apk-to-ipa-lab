# Android-lite: FossifyClock

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 5361 classes
ctorfix: 35 interface-method calls fixed in 22 classes
ctorfix: 870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 240 with too small a max stack
ctorfix: 874 constructors put back in 837 classes
app classes: 5471 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 17 missing methods rewritten, 2 without helper, 2 classes absent from the rt
java resources: 611 files from the APK added to app.jar
coverage: 98.5% (44516 of 45171 framework uses), 70 missing classes, 256 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.provider.ContactsContract$Data (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.media.RingtoneManager (6)
- android.provider.DocumentsContract (6)
- android.app.AppOpsManager (5)
- android.app.role.RoleManager (5)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.widget.TextClock (5)
- android.app.TimePickerDialog (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
autostub: 113 classes generated (105 overrides inherited from the runtime), 257 members added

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
- android.widget.TextClock.<init>
- android.widget.TextClock.setFormat24Hour()
- android.widget.TextClock.setFormat12Hour()
- android.media.RingtoneManager.getDefaultUri()
- android.media.RingtoneManager.getRingtone()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 88 views measured
- one-view relayout: 0.31 ms, 60 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.widget.TextClock.<init>
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/EventBus: No subscribers registered for event class q5.e
D/EventBus: No subscribers registered for event class O5.g
droid-missing: android.widget.TextClock.setFormat24Hour()
droid-missing: android.widget.TextClock.setFormat12Hour()
W/RecyclerView: No adapter attached; skipping layout
droid-missing: android.media.RingtoneManager.getDefaultUri()
droid-missing: android.media.RingtoneManager.getRingtone()
droid-crash: uncaught on Thread-1: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null
	at f4.f.y(Unknown Source)
	at j5.e.c(Unknown Source)
	at m5.h.onCreate(Unknown Source)
	at android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(SQLiteOpenHelper.java:66)
	at android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(SQLiteOpenHelper.java:36)
	at m5.h.<init>(Unknown Source)
	at j5.e.l(Unknown Source)
	at j5.e.f(Unknown Source)
	at I5.j.a(Unknown Source)
	at J0.u.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-5: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null
	at f4.f.y(Unknown Source)
	at j5.e.c(Unknown Source)
	at m5.h.onCreate(Unknown Source)
	at android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(SQLiteOpenHelper.java:66)

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextClock.setFormat24Hour() (2)
- android.widget.TextClock.setFormat12Hour() (2)
- android.widget.TextClock.<init> (2)
- android.media.RingtoneManager.getRingtone() (2)
- android.media.RingtoneManager.getDefaultUri() (2)

## Errors the runtime caught (the app kept going)
- uncaught on Thread-5: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null (2)
- uncaught on Thread-2: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null (2)
- uncaught on Thread-1: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null (2)
- uncaught on Thread-6: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null (1)
