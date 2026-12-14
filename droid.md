# Android-lite: Auxio

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4490 classes
ctorfix: 56 interface-method calls fixed in 36 classes
ctorfix: 592 constructors put back in 550 classes
app classes: 4487 (dropped 3 that the runtime provides)
compat: 16 missing methods rewritten, 1 without helper, 4 classes absent from the rt
java resources: 12 files from the APK added to app.jar
coverage: 96.7% (45343 of 46883 framework uses), 126 missing classes, 357 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (166)
- android.view.accessibility.AccessibilityRecord (42)
- android.widget.AutoCompleteTextView (37)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (30)
- android.os.RemoteCallbackList (21)
- android.graphics.fonts.Font$Builder (20)
- android.text.Selection (20)
- android.text.StaticLayout$Builder (20)
- android.text.TextDirectionHeuristics (19)
- android.graphics.Typeface$CustomFallbackBuilder (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.media.session.MediaSession (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.FocusFinder (13)
- android.content.pm.ShortcutInfo$Builder (12)
- android.graphics.ImageDecoder (12)
- android.graphics.fonts.FontFamily$Builder (12)
- android.location.Location (11)
- android.text.style.StyleSpan (11)
- android.transition.TransitionSet (11)
- android.media.MediaDescription (10)
autostub: 174 classes generated (142 overrides inherited from the runtime), 349 members added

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
      2 droid-missing: system service android.content.pm.ShortcutManager
      2 droid-missing: android.content.res.Resources.obtainAttributes()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.setShortLabel()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.setRank()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.setLongLived()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.setLongLabel()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.setIntents()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.setIcon()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.setExcludedFromSurfaces()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.build()
      2 droid-missing: android.content.pm.ShortcutInfo$Builder.<init>
      2 droid-crash: start org.oxycblt.auxio.MainActivity: android.view.InflateException: Error inflating class androidx.fragment.app.FragmentContainerView: java.lang.RuntimeException: Exception inflating org.oxycblt.auxio:navigation/outer line -1
      2 droid-crash: Application.onCreate: java.lang.NullPointerException: Cannot invoke "android.content.pm.ShortcutManager.addDynamicShortcuts(java.util.List)" because the return value of "android.content.Context.getSystemService(java.lang.Class)" is null
autostub: 174 classes generated (142 overrides inherited from the runtime), 349 members added
app: Auxio 4.1.5 (75), orientation any
Simulator build: exit 1 in 75 s
iPhone build: exit 1 in 80 s
total 0
drwxr-xr-x   2 runner  staff   64 Dec 14 16:45 .
drwxr-xr-x  10 runner  staff  320 Dec 14 16:45 ..
