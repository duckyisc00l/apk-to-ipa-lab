SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.pm.ShortcutInfo$Builder.<init>
- android.content.pm.ShortcutInfo$Builder.setShortLabel()
- android.content.pm.ShortcutInfo$Builder.setIntents()
- android.content.pm.ShortcutInfo$Builder.setIcon()
- android.content.pm.ShortcutInfo$Builder.setLongLabel()
- android.content.pm.ShortcutInfo$Builder.setRank()
- android.content.pm.ShortcutInfo$Builder.setLongLived()
- android.content.pm.ShortcutInfo$Builder.setExcludedFromSurfaces()
- android.content.pm.ShortcutInfo$Builder.build()
- system service android.content.pm.ShortcutManager
- android.content.res.Resources.obtainAttributes()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.oxycblt.auxio density 3.0 screen 1170x2289
droid-missing: android.content.pm.ShortcutInfo$Builder.<init>
droid-missing: android.content.pm.ShortcutInfo$Builder.setShortLabel()
droid-missing: android.content.pm.ShortcutInfo$Builder.setIntents()
droid-missing: android.content.pm.ShortcutInfo$Builder.setIcon()
droid-missing: android.content.pm.ShortcutInfo$Builder.setLongLabel()
droid-missing: android.content.pm.ShortcutInfo$Builder.setRank()
droid-missing: android.content.pm.ShortcutInfo$Builder.setLongLived()
droid-missing: android.content.pm.ShortcutInfo$Builder.setExcludedFromSurfaces()
droid-missing: android.content.pm.ShortcutInfo$Builder.build()
droid-missing: system service android.content.pm.ShortcutManager
droid-crash: Application.onCreate: java.lang.NullPointerException: Cannot invoke "android.content.pm.ShortcutManager.addDynamicShortcuts(java.util.List)" because the return value of "android.content.Context.getSystemService(java.lang.Class)" is null
	at androidx.core.content.pm.ShortcutManagerCompat.addDynamicShortcuts(Unknown Source)
	at org.oxycblt.auxio.Auxio.onCreate(Unknown Source)
	at lab.droid.Droid$3.run(Droid.java:61)
	at lab.droid.Droid.guard(Droid.java:247)
	at lab.droid.Droid.start(Droid.java:61)
	at lab.droid.headless.Main.main(Main.java:23)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.content.res.Resources.obtainAttributes()
droid-crash: start org.oxycblt.auxio.MainActivity: android.view.InflateException: Error inflating class androidx.fragment.app.FragmentContainerView: java.lang.RuntimeException: Exception inflating org.oxycblt.auxio:navigation/outer line -1
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:224)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.oxycblt.auxio.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$7.run(Droid.java:141)
	at lab.droid.Droid.guard(Droid.java:247)
	at lab.droid.Droid.launch(Droid.java:128)
	at lab.droid.Droid.start(Droid.java:65)
	at lab.droid.headless.Main.main(Main.java:23)
Caused by: java.lang.RuntimeException: Exception inflating org.oxycblt.auxio:navigation/outer line -1
	at androidx.navigation.NavInflater.inflate(Unknown Source)
	at coil3.ImageLoader$Builder$$ExternalSyntheticLambda1.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at androidx.navigation.fragment.NavHostFragment.getNavHostController$navigation_fragment_release(Unknown Source)
	at androidx.navigation.fragment.NavHostFragment.onCreate(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.create(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execSingleAction(Unknown Source)
	at androidx.fragment.app.FragmentContainerView.<init>(Unknown Source)
	at androidx.fragment.app.FragmentLayoutInflaterFactory.onCreateView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onCreateView(Unknown Source)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:220)
	... 10 more
Caused by: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null
	at androidx.navigation.NavDestination.onInflate(Unknown Source)
	at androidx.navigation.NavGraph.onInflate(Unknown Source)
	at androidx.navigation.NavInflater.inflate(Unknown Source)
	... 24 more

D/ProfileInstaller: Installing profile for org.oxycblt.auxio
```
