# Android-lite: MyExpenses

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 11 dex files -> 34904 classes
ctorfix: 466 interface-method calls fixed in 242 classes
ctorfix: 23 super calls on indirect superinterfaces routed through a direct one in 11 classes
ctorfix: 3337 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 1239 with too small a max stack
ctorfix: 3340 constructors put back in 3223 classes
app classes: 35304 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 307
compat: 38 missing methods rewritten, 102 without helper, 299 classes absent from the rt
java resources: 549 files from the APK added to app.jar
coverage: 98.3% (76811 of 78117 framework uses), 125 missing classes, 364 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.AbstractThreadedSyncAdapter (39)
- android.widget.ExpandableListView (37)
- android.app.SearchableInfo (31)
- android.security.KeyPairGeneratorSpec$Builder (22)
- android.transition.Transition (22)
- android.webkit.ClientCertRequest (19)
- android.view.textclassifier.TextClassification (17)
- android.text.format.Time (16)
- android.transition.TransitionSet (16)
- android.widget.DatePicker (16)
- android.content.SyncResult (15)
- android.provider.CalendarContract$Events (15)
- android.provider.DocumentsContract (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.credentials.GetCredentialException (10)
- android.widget.Magnifier (10)
- android.app.ActivityOptions (9)
- android.nfc.tech.IsoDep (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.inputmethod.InputContentInfo (9)
- android.view.inputmethod.DeleteGesture (8)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 176 classes generated (186 overrides inherited from the runtime), 364 members added

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 30 s, heap 2046 of 2048 MB; main thread RUNNABLE
    	at java.base@17.0.21.1/java.lang.String.valueOf(String.java:4220)
    	at java.base@17.0.21.1/java.lang.StringBuilder.append(StringBuilder.java:173)
    	at app//android.app.Activity.lab$wantsActionBar(Activity.java:59)
    	at app//android.app.Activity.attach(Activity.java:48)
    	at app//lab.droid.Droid$9.run(Droid.java:144)
    	at app//lab.droid.Droid.guard(Droid.java:270)
    	at app//lab.droid.Droid.launch(Droid.java:134)
    	at app//lab.droid.Droid.finished(Droid.java:161)
    	at app//android.app.Activity$2.run(Activity.java:252)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
    	at app//lab.droid.headless.Main.main(Main.java:24)

## Linux test run (headless Android-lite)
exit 1
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x580001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x581001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x582001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x583001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x584001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x585001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x586001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x587001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x588001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x589001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x590001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x591001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x592001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x593001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x594001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x595001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x596001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x597001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x598001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x599001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x600001): java.lang.RuntimeException: Invalid environment
droid-crash: start org.totschnig.myexpenses.activity.OnboardingActivity (again, x601001): java.lang.RuntimeException: Invalid environment
droid-watch: step 'start' running 30 s, heap 2046 of 2048 MB; main thread RUNNABLE
	at java.base@17.0.21.1/java.lang.String.valueOf(String.java:4220)
	at java.base@17.0.21.1/java.lang.StringBuilder.append(StringBuilder.java:173)
	at app//android.app.Activity.lab$wantsActionBar(Activity.java:59)
	at app//android.app.Activity.attach(Activity.java:48)
	at app//lab.droid.Droid$9.run(Droid.java:144)
	at app//lab.droid.Droid.guard(Droid.java:270)
	at app//lab.droid.Droid.launch(Droid.java:134)
	at app//lab.droid.Droid.finished(Droid.java:161)
	at app//android.app.Activity$2.run(Activity.java:252)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "main"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "droid-watch"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "process reaper"

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.totschnig.myexpenses.activity.OnboardingActivity: java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x99001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x98001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x97001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x96001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x95001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x94001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x93001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x92001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x91001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x9001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x90001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x89001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x88001): java.lang.RuntimeException: Invalid environment (1)
- start org.totschnig.myexpenses.activity.OnboardingActivity (again, x87001): java.lang.RuntimeException: Invalid environment (1)
