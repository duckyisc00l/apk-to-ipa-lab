SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- WebView web page (shown as its address)
- WebView JavaScript

## Exploring (taps on the app's screens)
- tap 'All the world's knowledge' -> nothing changed
- tap 'Wikipedia is a free online enc' -> nothing changed
- tap 'million articles collaborative' -> nothing changed
- tap 'maintained in more than 300 la' -> nothing changed
- tap 'community of volunteers.' -> nothing changed
- tap 'Learn more about Wikipedia' -> opened PageActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.10 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.wikipedia density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: >>> MainActivity.HOME.show
D/org.wikipedia: Executing recurring task, remote-config-refresher. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, dailyEventTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, talkOfflineCleanupTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, categoriesTableCleanupTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, generateRecommendedReadingListTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: >>> InitialOnboardingActivity.show
D/org.wikipedia: Successfully deleted Category data older than 2 years
D/org.wikipedia: Executing recurring task, remote-config-refresher. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, dailyEventTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Skipping recurring task, talkOfflineCleanupTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, categoriesTableCleanupTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, generateRecommendedReadingListTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: 2 events sent successfully (202)
D/ProfileInstaller: Installing profile for org.wikipedia
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: 1 events sent successfully (202)
W/Chip: Do not set the background; Chip manages its own background drawable.
D/org.wikipedia: >>> PageActivity.show
D/org.wikipedia: Skipping recurring task, remote-config-refresher. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, dailyEventTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, talkOfflineCleanupTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, categoriesTableCleanupTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, generateRecommendedReadingListTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Loaded page Wikipedia:About from backstack
droid-missing: WebView web page (shown as its address)
droid-missing: WebView JavaScript
D/org.wikipedia: >>> PageActivity.page_toolbar_button_show_overflow_menu.tooltip
D/org.wikipedia: >>> InitialOnboardingActivity.show
D/org.wikipedia: 2 events sent successfully (202)
```
