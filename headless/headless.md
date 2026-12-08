SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nononsenseapps.feeder density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
I/FEEDER_CLEANUP_FILES: Scheduled daily cleanup of orphaned files
I/FEEDER_CLEANUP_FILES: Starting cleanup of orphaned article files
I/FEEDER_CLEANUP_FILES: Completed cleanup of orphaned article files
E/FEEDER_RSS_LOCAL_SYNC: Failed to sync Feeder News: https://news.nononsenseapps.com/index.atom because:
no gojni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
D/ProfileInstaller: Installing profile for com.nononsenseapps.feeder
```
