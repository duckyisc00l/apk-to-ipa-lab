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
