# Android-lite: OpenTasks

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 4726 classes
ctorfix: 1173 shared return tails copied onto their paths in 700 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 109 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 4726 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 106 files from the APK added to app.jar
coverage: 99.4% (52964 of 53289 framework uses), 45 missing classes, 94 missing members
type limit: already in MobiVM's compiler
sootcheck: 5163 classes, 28930 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.CursorTreeAdapter (18)
- android.print.PrintAttributes$Builder (17)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.app.RemoteAction (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.ListFragment (8)
- android.app.AppComponentFactory (7)
- android.media.browse.MediaBrowser (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.graphics.RegionIterator (5)
- android.media.browse.MediaBrowser$MediaItem (5)
- android.print.PrintAttributes$MediaSize (5)
- android.service.quicksettings.TileService (5)
- android.graphics.pdf.PdfDocument$Page (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.telephony.mbms.ServiceInfo (3)
verify: 0 of 28930 app methods have code the JVM cannot map
autostub: 57 classes generated (42 overrides inherited from the runtime), 91 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- broadcast to org.andstatus.todoagenda android.intent.action.PROVIDER_CHANGED (1)
- android.content.ContentResolver.getSyncAdapterTypes() (1)

## Errors the runtime caught (the app kept going)
- AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read the array length because "<local4>" is null (3)
- start org.dmfs.tasks.TaskListActivity: java.lang.RuntimeException: Broken fragile delegate (2)
