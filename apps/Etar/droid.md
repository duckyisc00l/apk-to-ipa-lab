# Android-lite: Etar

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 4 dex files -> 10231 classes
ctorfix: 240 interface-method calls fixed in 123 classes
ctorfix: 20 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 218 with too small a max stack
ctorfix: 3 constructors put back in 3 classes
app classes: 10226 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 27 missing methods rewritten, 7 without helper, 21 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 98.0% (87430 of 89175 framework uses), 152 missing classes, 543 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.text.format.Time (46)
- android.provider.CalendarContract$Events (45)
- android.transition.Transition (42)
- android.app.SearchableInfo (32)
- android.widget.ListPopupWindow (30)
- android.text.util.Rfc822Token (28)
- android.provider.CalendarContract$Calendars (27)
- android.transition.TransitionSet (22)
- android.util.MonthDisplayHelper (21)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.provider.CalendarContract$Attendees (15)
- android.text.util.Linkify (14)
- android.view.ContentInfo$Builder (14)
- android.app.ListActivity (13)
- android.content.AsyncTaskLoader (13)
- android.provider.DocumentsContract (12)
- android.app.Notification$ProgressStyle (11)
- android.provider.CalendarContract$CalendarAlerts (11)
- android.text.util.Rfc822Tokenizer (11)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:www.google.com</string></array>
</dict></plist>
```
autostub: 213 classes generated (216 overrides inherited from the runtime), 410 members added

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
- android.content.SearchRecentSuggestionsProvider.<init>
- android.content.SearchRecentSuggestionsProvider.setupSuggestions()
- android.content.SearchRecentSuggestionsProvider.onCreate()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ws.xsoh.etar density 3.0 screen 1170x2289
droid-missing: android.content.SearchRecentSuggestionsProvider.<init>
droid-missing: android.content.SearchRecentSuggestionsProvider.setupSuggestions()
droid-missing: android.content.SearchRecentSuggestionsProvider.onCreate()
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ExtensionsFactory: No custom extensions.
D/ExtensionsFactory: AllInOneMenuExtensions not found in properties file.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/AsyncQuery: operation failed
java.lang.NullPointerException: Cannot invoke "android.net.Uri.getScheme()" because "<parameter1>" is null
	at android.content.ContentResolver.query(ContentResolver.java:46)
	at android.content.AsyncQueryHandler$WorkerHandler.handleMessage(AsyncQueryHandler.java:35)
	at android.os.Handler.dispatchMessage(Handler.java:78)
	at android.os.Handler$Task.run(Handler.java:32)
	at android.os.Looper.loop(Looper.java:39)
	at android.os.HandlerThread.run(HandlerThread.java:14)

droid-crash: start com.android.calendar.AllInOneActivity: java.lang.NullPointerException: Cannot invoke "android.net.Uri.getScheme()" because "<parameter1>" is null
	at android.content.ContentResolver.query(ContentResolver.java:46)
	at com.android.calendar.alerts.UtilsKt.createPerCalendarChannels(Unknown Source)
	at com.android.calendar.alerts.AlertService.createChannels(Unknown Source)
	at com.android.calendar.AllInOneActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for ws.xsoh.etar
```

## Not covered yet: Android parts the app called while running (calls)
- android.content.SearchRecentSuggestionsProvider.setupSuggestions() (2)
- android.content.SearchRecentSuggestionsProvider.onCreate() (2)
- android.content.SearchRecentSuggestionsProvider.<init> (2)

## Errors the runtime caught (the app kept going)
- start com.android.calendar.AllInOneActivity: java.lang.NullPointerException: Cannot invoke "android.net.Uri.getScheme()" because "<parameter1>" is null (2)
