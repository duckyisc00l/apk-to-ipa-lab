SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.res.Resources.parseBundleExtra()
- system service android.content.pm.LauncherApps

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.neamar.kiss density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.content.res.Resources.parseBundleExtra()
droid-missing: system service android.content.pm.LauncherApps
droid-crash: start fr.neamar.kiss.MainActivity: android.view.InflateException: xml/preferences_appearance <fr.neamar.kiss.preference.IconPackSelectPreference>: Error inflating class fr.neamar.kiss.preference.IconPackSelectPreference
	at androidx.preference.PreferenceInflater.createItem(Unknown Source)
	at androidx.preference.PreferenceInflater.createItemFromTag(Unknown Source)
	at androidx.preference.PreferenceInflater.rInflate(Unknown Source)
	at androidx.preference.PreferenceInflater.rInflate(Unknown Source)
	at androidx.preference.PreferenceInflater.inflate(Unknown Source)
	at androidx.preference.PreferenceManager.inflateFromResource(Unknown Source)
	at androidx.preference.PreferenceManager.setDefaultValues(Unknown Source)
	at fr.neamar.kiss.settings.SettingsFragment.setDefaultValues(Unknown Source)
	at fr.neamar.kiss.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	... 15 more
Caused by: java.lang.NullPointerException: Cannot invoke "android.content.pm.LauncherApps.getApplicationInfo(String, int, android.os.UserHandle)" because the return value of "fr.neamar.kiss.db.DBHelper.getSystemService(android.content.Context, java.lang.Class)" is null
	at fr.neamar.kiss.utils.PackageManagerUtils.getApplicationInfo(Unknown Source)
	at fr.neamar.kiss.IconsHandler.cacheClearIfStale(Unknown Source)
	at fr.neamar.kiss.IconsHandler.<init>(Unknown Source)
	at fr.neamar.kiss.KissApplication.getIconsHandler(Unknown Source)
	at fr.neamar.kiss.preference.IconPackSelectPreference.setEntries$1(Unknown Source)
	at fr.neamar.kiss.preference.IconPackSelectPreference.<init>(Unknown Source)
	... 20 more

```
