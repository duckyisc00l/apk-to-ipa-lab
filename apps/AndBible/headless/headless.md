SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: onReceive: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: onReceive (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: onReceive (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 19 views measured
- one-view relayout: 0.23 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.bible.android.activity density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/BibleApplication: BibleApplication:onCreate, AndBible version 5.1.1117#385a9b424 fdroid standard release (29/08/26 12:55:09) running on API 34
E/Slf4jAndroidLogger: Missing resource: Locale=en name=And Bible package=org.crosswire.jsword.JSMsg [MsgBase:obtainString:-1] Thread[main,5,main]
E/BibleApplication: Couldn't figure out SQLite version due to error: 
java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at net.bible.android.BibleApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

I/BibleApplication: SQLite version: 
I/SwordInit: enableDefaultAndManualInstallFolder: manual folders enabled!
I/net.bible.service.sword.SwordEnvironmentInitialisation: Main JSword path:file:/tmp/wide/AndBible/out/headless/data/external/files/
I/BibleApplication: Finished all Upgrading
I/ProgressNotificatnMngr: Initializing
I/ProgressNotificatnMngr: Finished Initializing
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/Base-StartupActivity: StartupActivity.onCreate
D/Event: No subscribers registered for event class net.bible.android.control.event.apptobackground.AppToBackgroundEvent
D/Event: No subscribers registered for event class de.greenrobot.event.NoSubscriberEvent
I/LightSensor: check for a light sensor
I/LightSensor: Finished check for a light sensor
I/Base-StartupActivity: applyTheme: nightMode = false
I/Base-StartupActivity: onCreate
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Base-StartupActivity: onCreate: loading state: null
I/HistoryManager: Registering HistoryManager with EventBus
I/Base-StartupActivity: onStart
I/Base-StartupActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false}]
I/Base-StartupActivity: onPause: net.bible.android.activity.StartupActivity@5965d37
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=true, returningFromCalculator=false}]
I/Base-StartupActivity: onStop
D/Event: No subscribers registered for event class net.bible.android.control.event.apptobackground.AppToBackgroundEvent
D/Event: No subscribers registered for event class de.greenrobot.event.NoSubscriberEvent
I/Base-StartupActivity: StartupActivity.onCreate
D/Event: No subscribers registered for event class net.bible.android.control.event.apptobackground.AppToBackgroundEvent
D/Event: No subscribers registered for event class de.greenrobot.event.NoSubscriberEvent
I/Base-StartupActivity: applyTheme: nightMode = false
I/Base-StartupActivity: onCreate
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Base-StartupActivity: onCreate: loading state: Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false, androidx.lifecycle.BundlableSavedStateRegistry.key=Bundle[{androidx.lifecycle.internal.SavedStateHandlesProvider=Bundle[{}], android:support:lifecycle=Bundle[{}]}]}]
I/Base-StartupActivity: onStart
I/Base-StartupActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: onDestroy
I/Base-StartupActivity: checkWebView: WebView version com.android.webview 130.0.6723.58
I/DbContainer: backupDatabaseIfNeeded
I/ErrorReportControl: Trying to save screenshot
E/BibleApplication: App crashed due to exception
java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at net.bible.service.cloudsync.SyncableDatabaseAccessor.getWritableDb(Unknown Source)
	at okio.Options$Companion.dropTriggers(Unknown Source)
	at net.bible.service.db.DatabaseContainer.<init>(Unknown Source)
	at net.bible.service.db.DatabaseContainer$Companion.getInstance(Unknown Source)
	at net.bible.service.common.CommonUtils$initializeAppCoroutine$2.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at de.greenrobot.event.AsyncPoster.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@31bcf236, Dispatchers.Main.immediate]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at net.bible.android.BibleApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

I/ErrorReportControl: Trying to save logcat
I/ErrorReportControl: logBasicInfo
I/ErrorReportControl: OS:Linux ver 7.0.0-1021-aws
I/ErrorReportControl: Java:Eclipse Adoptium ver 17.0.21.1
I/ErrorReportControl: Java home:/usr/lib/jvm/temurin-17-jdk-amd64
I/ErrorReportControl: User dir:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab Timezone:Etc/UTC
I/CommonUtils: Free space :95227801600
I/CommonUtils: Megs available on internal memory :90816
I/ErrorReportControl: App id: net.bible.android.activity
Version: 5.1.1117#385a9b424 fdroid standard release (29/08/26 12:55:09)
Android version: 14
Android SDK version: 34
Manufacturer: Apple
Hardware: apple
Product: iphone
Device: iphone
Brand: Apple
Model: iPhone
Storage Mb free: 90816
WebView version: 130.0.6723.58
SQLITE version: 
Used heap memory in Mb: 65
Max heap memory in Mb: 2048


droid-crash: uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at net.bible.service.cloudsync.SyncableDatabaseAccessor.getWritableDb(Unknown Source)
	at okio.Options$Companion.dropTriggers(Unknown Source)
	at net.bible.service.db.DatabaseContainer.<init>(Unknown Source)
	at net.bible.service.db.DatabaseContainer$Companion.getInstance(Unknown Source)
	at net.bible.service.common.CommonUtils$initializeAppCoroutine$2.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at de.greenrobot.event.AsyncPoster.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@31bcf236, Dispatchers.Main.immediate]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at net.bible.android.BibleApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid: 5 widget provider(s) drawing their iPhone widgets
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid-crash: onReceive: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at net.bible.service.cloudsync.SyncableDatabaseAccessor.getWritableDb(Unknown Source)
	at okio.Options$Companion.dropTriggers(Unknown Source)
	at net.bible.service.db.DatabaseContainer.<init>(Unknown Source)
	at net.bible.service.db.DatabaseContainer$Companion.getInstance(Unknown Source)
	at net.bible.service.common.CommonUtils.initializeApp(Unknown Source)
	at net.bible.android.activity.SpeakWidgetManager$AbstractSpeakWidget.onReceive(Unknown Source)
	at net.bible.android.activity.SpeakWidgetManager$AbstractButtonSpeakWidget.onReceive(Unknown Source)
	at lab.droid.Broadcasts$2.run(Broadcasts.java:75)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Broadcasts.receive(Broadcasts.java:75)
	at lab.droid.Broadcasts.access$000(Broadcasts.java:14)
	at lab.droid.Broadcasts$1.run(Broadcasts.java:58)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:71)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at net.bible.android.BibleApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid-crash: onReceive (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid-crash: onReceive (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid: widget drawing (no widget placed yet) net.bible.android.activity.SpeakWidgetManager$SmallSpeakControlWidget: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid: widget drawing (no widget placed yet) net.bible.android.activity.SpeakWidgetManager$MiddleSpeakControlWidget: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid: widget drawing (no widget placed yet) net.bible.android.activity.SpeakWidgetManager$LargeSpeakControlWidget: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid: widget drawing (no widget placed yet) net.bible.android.activity.SpeakWidgetManager$SpeakTextControlWidget: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
W/CommonUtils: Logcat could not be run
I/DbContainer: backupDatabaseIfNeeded
droid: widget drawing (no widget placed yet) net.bible.android.activity.SpeakWidgetManager$SpeakBookmarkWidget: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
D/ProfileInstaller: Installing profile for net.bible.android.activity
```
