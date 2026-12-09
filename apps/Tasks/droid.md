# Android-lite: Tasks

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 11881 classes
ctorfix: 284 interface-method calls fixed in 123 classes
ctorfix: 2069 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 666 with too small a max stack
ctorfix: 2073 constructors put back in 2009 classes
app classes: 12073 (dropped 5 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 4; native methods with no stand-in: 191
compat: 33 missing methods rewritten, 14 without helper, 38 classes absent from the rt
java resources: 1575 files from the APK added to app.jar
coverage: 98.2% (48415 of 49312 framework uses), 91 missing classes, 319 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.app.appsearch.GenericDocument$Builder (21)
- android.view.textclassifier.TextClassification (17)
- android.graphics.Movie (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.ApplicationExitInfo (11)
- android.widget.Magnifier (10)
- android.app.appfunctions.ExecuteAppFunctionRequest (9)
- android.app.appsearch.GenericDocument (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.inputmethod.InputContentInfo (9)
- android.provider.DocumentsContract (8)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.speech.tts.TextToSpeech (7)
- android.widget.Magnifier$Builder (7)
- android.app.ActivityOptions (6)
- android.app.RemoteAction (6)
- android.app.AppOpsManager (5)
- android.media.MediaDrm (5)
- android.system.Os (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 123 classes generated (117 overrides inherited from the runtime), 320 members added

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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.tasks density 3.0 screen 1170x2289
droid-crash: Handler: java.lang.AbstractMethodError: Receiver class org.tasks.logging.KermitSlf4jProvider does not define or inherit an implementation of the resolved method 'abstract void initialize()' of interface org.slf4j.spi.SLF4JServiceProvider.
	at org.slf4j.LoggerFactory.bind(LoggerFactory.java:199)
	at org.slf4j.LoggerFactory.performInitialization(LoggerFactory.java:186)
	at org.slf4j.LoggerFactory.getProvider(LoggerFactory.java:496)
	at org.slf4j.LoggerFactory.getILoggerFactory(LoggerFactory.java:482)
	at org.slf4j.LoggerFactory.getLogger(LoggerFactory.java:431)
	at org.slf4j.LoggerFactory.getLogger(LoggerFactory.java:457)
	at org.sqlite.util.LoggerFactory$SLF4JLogger.<init>(LoggerFactory.java:78)
	at org.sqlite.util.LoggerFactory.getLogger(LoggerFactory.java:32)
	at org.sqlite.JDBC.<clinit>(JDBC.java:26)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.headless.JdbcSql.open(JdbcSql.java:25)
	at android.database.sqlite.SQLiteDatabase.open(SQLiteDatabase.java:41)
	at android.database.sqlite.SQLiteDatabase.openDatabase(SQLiteDatabase.java:47)
	at android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(SQLiteOpenHelper.java:52)
	at android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(SQLiteOpenHelper.java:36)
	at org.dmfs.provider.tasks.TaskProvider.onAccountsUpdated(Unknown Source)
	at android.accounts.AccountManager$2.run(AccountManager.java:136)
	at android.os.Handler$Task.run(Handler.java:32)
	at android.os.Looper.loop(Looper.java:39)
	at android.os.HandlerThread.run(HandlerThread.java:14)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.IncompatibleClassChangeError: class kotlinx.serialization.json.internal.StreamingJsonEncoder cannot inherit from final class org.slf4j.helpers.Util
	at java.base/java.lang.ClassLoader.defineClass1(Native Method)
	at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1017)
	at java.base/java.security.SecureClassLoader.defineClass(SecureClassLoader.java:150)
	at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(BuiltinClassLoader.java:862)
	at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(BuiltinClassLoader.java:760)
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(BuiltinClassLoader.java:681)
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:639)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at kotlinx.serialization.json.Json.encodeToString(Unknown Source)
	at org.tasks.preferences.AppPreferencesKt.toAlarmJson(Unknown Source)
	at org.tasks.preferences.AppPreferencesKt.<clinit>(Unknown Source)
	at org.tasks.preferences.TaskDefaultSettings.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Handler: java.lang.AbstractMethodError: Receiver class org.tasks.logging.KermitSlf4jProvider does not define or inherit an implementation of the resolved method 'abstract void initialize()' of interfa (2)
- Application.onCreate: java.lang.IncompatibleClassChangeError: class kotlinx.serialization.json.internal.StreamingJsonEncoder cannot inherit from final class org.slf4j.helpers.Util (2)
- start com.todoroo.astrid.activity.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class org.tasks.preferences.AppPreferencesKt (1)
- start com.todoroo.astri (1)
