# Android-lite: Lightning

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3040 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 3040 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 361 files from the APK added to app.jar
coverage: 98.3% (34439 of 35050 framework uses), 46 missing classes, 176 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.PreferenceFragment (108)
- android.preference.PreferenceActivity (26)
- android.transition.TransitionSet (20)
- android.transition.Transition (17)
- android.app.SearchableInfo (15)
- android.app.DownloadManager$Request (10)
- android.widget.TabHost (10)
- android.app.AppComponentFactory (6)
- android.media.browse.MediaBrowser (6)
- android.net.http.SslError (6)
- android.service.media.MediaBrowserService (6)
- android.view.KeyCharacterMap (6)
- android.widget.VideoView (6)
- android.media.browse.MediaBrowser$MediaItem (5)
- android.net.MailTo (5)
- android.preference.CheckBoxPreference (5)
- android.preference.Preference (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.KeyCharacterMap$KeyData (5)
- android.webkit.SslErrorHandler (5)
- android.widget.GridLayout (5)
- android.net.http.SslCertificate (4)
autostub: 83 classes generated (62 overrides inherited from the runtime), 152 members added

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
- system service android.app.DownloadManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.05 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start acr.browser.lightning density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service android.app.DownloadManager
droid-crash: start acr.browser.lightning.MainActivity: i.c
	at acr.browser.lightning.y.e.i(Unknown Source)
	at acr.browser.lightning.y.q.get(Unknown Source)
	at acr.browser.lightning.a0.f.get(Unknown Source)
	at e.c.a.get(Unknown Source)
	at acr.browser.lightning.z.f0.get(Unknown Source)
	at e.c.d.get(Unknown Source)
	at acr.browser.lightning.y.c0.a(Unknown Source)
	at acr.browser.lightning.browser.activity.BrowserActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```

## Not covered yet: Android parts the app called while running (calls)
- system service android.app.DownloadManager (2)

## Errors the runtime caught (the app kept going)
- start acr.browser.lightning.MainActivity: i.c (2)
