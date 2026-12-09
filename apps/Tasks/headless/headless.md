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
	at org.tasks.preferences.Preferences.<init>(Unknown Source)
	at org.tasks.DaggerTasksApplication_HiltComponents_SingletonC$SingletonCImpl.getPreferences(Unknown Source)
	at org.tasks.Hilt_TasksApplication.onCreate(Unknown Source)
	at org.tasks.TasksApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.todoroo.astrid.activity.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class org.tasks.preferences.AppPreferencesKt
	at org.tasks.preferences.TaskDefaultSettings.<init>(Unknown Source)
	at org.tasks.preferences.Preferences.<init>(Unknown Source)
	at org.tasks.DaggerTasksApplication_HiltComponents_SingletonC$SingletonCImpl.getPreferences(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity$2.onContextAvailable(Unknown Source)
	at androidx.activity.ComponentActivity.onCreate(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onCreate(Unknown Source)
	at com.todoroo.astrid.activity.MainActivity.onCreate$com$todoroo$astrid$activity$Hilt_MainActivity(Unknown Source)
	at com.todoroo.astrid.activity.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.IncompatibleClassChangeError: class kotlinx.serialization.json.internal.StreamingJsonEncoder cannot inherit from final class org.slf4j.helpers.Util [in thread "main"]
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
	at org.tasks.preferences.Preferences.<init>(Unknown Source)
	at org.tasks.DaggerTasksApplication_HiltComponents_SingletonC$SingletonCImpl.getPreferences(Unknown Source)
	at org.tasks.Hilt_TasksApplication.onCreate(Unknown Source)
	at org.tasks.TasksApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	... 1 more

D/ProfileInstaller: Installing profile for org.tasks
```
