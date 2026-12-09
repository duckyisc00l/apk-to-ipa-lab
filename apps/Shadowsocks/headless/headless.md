SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging
- android.app.AppOpsManager.permissionToOp()
- system service android.app.AppOpsManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.shadowsocks density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-crash: provider androidx.startup.InitializationProvider: androidx.startup.StartupException: java.lang.ExceptionInInitializerError
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.discoverAndInitialize(Unknown Source)
	at androidx.startup.InitializationProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError
	at androidx.room.RoomDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase_Impl.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at androidx.room.Room.getGeneratedImplementation(Unknown Source)
	at androidx.room.RoomDatabase$Builder.build(Unknown Source)
	at androidx.work.impl.WorkDatabase.create(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.initialize(Unknown Source)
	at androidx.work.WorkManager.initialize(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	... 9 more
Caused by: java.lang.reflect.InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collections$SynchronizedCollection.mutex accessible: module java.base does not "opens java.util" to unnamed module @7137feef
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:354)
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:297)
	at java.base/java.lang.reflect.Field.checkCanSetAccessible(Field.java:178)
	at java.base/java.lang.reflect.Field.setAccessible(Field.java:172)
	at j$.util.DesugarCollections.<clinit>(Unknown Source)
	... 28 more

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 18.2.1 for com.github.shadowsocks
droid-missing: ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging
W/DynamiteModule: Failed to retrieve remote module version.
E/DynamiteModule: Failed to load IDynamiteLoader from GmsCore: com.google.android.gms.chimera.container.DynamiteLoaderImpl
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:51 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Failed to load IDynamiteLoader from GmsCore: com.google.android.gms.chimera.container.DynamiteLoaderImpl
droid-missing: android.app.AppOpsManager.permissionToOp()
droid-missing: system service android.app.AppOpsManager
E/FA: Task exception on worker thread: java.lang.NullPointerException: Cannot invoke "android.app.AppOpsManager.noteProxyOpNoThrow(String, String)" because the return value of "android.content.Context.getSystemService(java.lang.Class)" is null: com.google.android.gms.measurement.internal.zzav.zza(Unknown Source)
E/FA: Persisted config not initialized. Not logging error/warn
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class j$.util.DesugarCollections
	at androidx.room.RoomDatabase.<init>(Unknown Source)
	at com.github.shadowsocks.database.PublicDatabase.<init>(Unknown Source)
	at com.github.shadowsocks.database.PublicDatabase_Impl.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at androidx.room.Room.getGeneratedImplementation(Unknown Source)
	at androidx.room.RoomDatabase$Builder.build(Unknown Source)
	at com.github.shadowsocks.database.PublicDatabase$Companion$instance$2.invoke(Unknown Source)
	at com.github.shadowsocks.database.PublicDatabase$Companion$instance$2.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at com.github.shadowsocks.database.PublicDatabase$Companion.getInstance(Unknown Source)
	at com.github.shadowsocks.database.PublicDatabase$Companion.getKvPairDao(Unknown Source)
	at com.github.shadowsocks.preference.DataStore.<clinit>(Unknown Source)
	at com.github.shadowsocks.Core.init(Unknown Source)
	at com.github.shadowsocks.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.reflect.InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collections$SynchronizedCollection.mutex accessible: module java.base does not "opens java.util" to unnamed module @7137feef [in thread "main"]
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:354)
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:297)
	at java.base/java.lang.reflect.Field.checkCanSetAccessible(Field.java:178)
	at java.base/java.lang.reflect.Field.setAccessible(Field.java:172)
	at j$.util.DesugarCollections.<clinit>(Unknown Source)
	at androidx.room.RoomDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase_Impl.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at androidx.room.Room.getGeneratedImplementation(Unknown Source)
	at androidx.room.RoomDatabase$Builder.build(Unknown Source)
	at androidx.work.impl.WorkDatabase.create(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.initialize(Unknown Source)
	at androidx.work.WorkManager.initialize(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.discoverAndInitialize(Unknown Source)
	at androidx.startup.InitializationProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	... 1 more

droid-crash: start com.github.shadowsocks.MainActivity: java.lang.RuntimeException: can't create activity com.github.shadowsocks.MainActivity
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NoClassDefFoundError: Could not initialize class j$.util.DesugarCollections
	at androidx.fragment.app.FragmentManager.<init>(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.<init>(Unknown Source)
	at androidx.fragment.app.FragmentHostCallback.<init>(Unknown Source)
	at androidx.fragment.app.FragmentHostCallback.<init>(Unknown Source)
	at androidx.fragment.app.FragmentActivity$HostCallbacks.<init>(Unknown Source)
	at androidx.fragment.app.FragmentActivity.<init>(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.<init>(Unknown Source)
	at com.github.shadowsocks.MainActivity.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.reflect.InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collections$SynchronizedCollection.mutex accessible: module java.base does not "opens java.util" to unnamed module @7137feef [in thread "main"]
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:354)
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:297)
	at java.base/java.lang.reflect.Field.checkCanSetAccessible(Field.java:178)
	at java.base/java.lang.reflect.Field.setAccessible(Field.java:172)
	at j$.util.DesugarCollections.<clinit>(Unknown Source)
	at androidx.room.RoomDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase_Impl.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at androidx.room.Room.getGeneratedImplementation(Unknown Source)
	at androidx.room.RoomDatabase$Builder.build(Unknown Source)
	at androidx.work.impl.WorkDatabase.create(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.initialize(Unknown Source)
	at androidx.work.WorkManager.initialize(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.discoverAndInitialize(Unknown Source)
	at androidx.startup.InitializationProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	... 1 more

```
