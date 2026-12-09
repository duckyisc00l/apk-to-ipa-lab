# Android-lite: Olauncher

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 1833 classes
ctorfix: 281 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 126 with too small a max stack
ctorfix: 283 constructors put back in 260 classes
app classes: 1896 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 82 files from the APK added to app.jar
coverage: 98.4% (28543 of 29020 framework uses), 39 missing classes, 182 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.app.usage.UsageEvents$Event (20)
- android.content.pm.LauncherActivityInfo (20)
- android.content.pm.LauncherApps (20)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.app.AppOpsManager (6)
- android.app.WallpaperManager (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.admin.DevicePolicyManager (4)
- android.app.usage.UsageEvents (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.accessibilityservice.AccessibilityService (3)
- android.content.pm.LauncherApps$PinItemRequest (3)
- android.content.pm.LauncherApps$ShortcutQuery (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.InputMethodSubtype (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
autostub: 50 classes generated (46 overrides inherited from the runtime), 182 members added

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 270 s, heap 48 of 2048 MB; main thread RUNNABLE
    	at app//X.T.k(Unknown Source)
    	at app//X.L.z(Unknown Source)
    	at app//X.L.T(Unknown Source)
    	at app//X.L.y(Unknown Source)
    	at app//O.b.run(Unknown Source)
    	at app//android.os.Handler$Task.run(Handler.java:32)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
    	at app//lab.droid.headless.Main.main(Main.java:24)

## Linux test run (headless Android-lite)
exit 137
	at app//O.b.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 180 s, heap 37 of 2048 MB; main thread RUNNABLE
	at app//X.T.k(Unknown Source)
	at app//X.L.z(Unknown Source)
	at app//X.L.T(Unknown Source)
	at app//X.L.y(Unknown Source)
	at app//O.b.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 210 s, heap 110 of 2048 MB; main thread RUNNABLE
	at app//X.T.k(Unknown Source)
	at app//X.L.z(Unknown Source)
	at app//X.L.T(Unknown Source)
	at app//X.L.y(Unknown Source)
	at app//O.b.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 240 s, heap 22 of 2048 MB; main thread RUNNABLE
	at app//X.T.k(Unknown Source)
	at app//X.L.z(Unknown Source)
	at app//X.L.T(Unknown Source)
	at app//X.L.y(Unknown Source)
	at app//O.b.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 270 s, heap 48 of 2048 MB; main thread RUNNABLE
	at app//X.T.k(Unknown Source)
	at app//X.L.z(Unknown Source)
	at app//X.L.T(Unknown Source)
	at app//X.L.y(Unknown Source)
	at app//O.b.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)

## Not covered yet: Android parts the app called while running (calls)
- system service device_policy (1)
- android.widget.TextClock.<init> (1)

## Errors the runtime caught (the app kept going)
- start app.olauncher.MainActivity: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: null cannot be cast to non-null type android.app.admin.DevicePolicyMana (1)
