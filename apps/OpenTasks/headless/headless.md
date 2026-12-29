SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit
- broadcast to org.andstatus.todoagenda android.intent.action.PROVIDER_CHANGED
- android.content.ContentResolver.getSyncAdapterTypes()

## App errors (first line of each)
- droid-crash: start org.dmfs.tasks.TaskListActivity: java.lang.RuntimeException: Broken fragile delegate

## Exploring (taps on the app's screens)
- tap 'Tasks' -> the screen changed
- tap 'Add task' -> opened EditTaskActivity; error: droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read the array length because "<local4>" is null
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read the array length because "<local4>" is null

## Smoothness
- idle layouts: 0 in 1 s (504 views measured)
- idle main thread: longest task 44 ms, 42 over 16 ms
- full relayout: 0.2 ms, 19 views measured
- one-view relayout: 0.15 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 88.5 ms, worst 88.5 ms over 2 taps
- frame rate after taps: 0.0 fps (191 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.content.ContentResolver.getSyncAdapterTypes()
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read the array length because "<local4>" is null
	at org.dmfs.tasks.model.Sources.getAccounts(Unknown Source)
	at org.dmfs.tasks.model.Sources.<init>(Unknown Source)
	at org.dmfs.tasks.model.Sources.getInstance(Unknown Source)
	at org.dmfs.tasks.utils.AsyncModelLoader.doInBackground(Unknown Source)
	at org.dmfs.tasks.utils.AsyncModelLoader.doInBackground(Unknown Source)
	at android.os.AsyncTask$1.call(AsyncTask.java:18)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 47 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 46 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 22 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 13 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid-toast: Empty task not saved.
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 16 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 12 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 40 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 40 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 19 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
```
