# Android-lite: KISS

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 2 dex files -> 1812 classes
ctorfix: 319 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 319 constructors put back in 286 classes
app classes: 1886 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 97.7% (23437 of 23982 framework uses), 52 missing classes, 201 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.content.pm.LauncherApps (20)
- android.appwidget.AppWidgetHostView (14)
- android.appwidget.AppWidgetHost (12)
- android.content.pm.LauncherActivityInfo (11)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.provider.ContactsContract$Contacts (8)
- android.service.notification.NotificationListenerService (7)
- android.content.pm.LauncherApps$ShortcutQuery (6)
- android.provider.ContactsContract$Data (6)
- android.system.Os (6)
- android.telephony.PhoneNumberUtils (6)
- android.view.KeyCharacterMap (6)
- android.widget.QuickContactBadge (6)
- android.app.ActivityOptions (5)
- android.app.WallpaperManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
autostub: 96 classes generated (59 overrides inherited from the runtime), 181 members added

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

## Not covered yet: Android parts the app called while running (calls)
- system service android.content.pm.LauncherApps (2)
- android.content.res.Resources.parseBundleExtra() (2)

## Errors the runtime caught (the app kept going)
- start fr.neamar.kiss.MainActivity: android.view.InflateException: xml/preferences_appearance <fr.neamar.kiss.preference.IconPackSelectPreference>: Error inflating class fr.neamar.kiss.preference.IconP (2)
