SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.CursorTreeAdapter.<init>
- android.widget.CursorTreeAdapter.getGroupCount()
- android.widget.CursorTreeAdapter.setGroupCursor()
- broadcast to org.andstatus.todoagenda android.intent.action.PROVIDER_CHANGED

## Exploring (taps on the app's screens)
- tap 'Tasks' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (504 views measured)
- idle main thread: longest task 45 ms, 43 over 16 ms
- full relayout: 0.3 ms, 39 views measured
- one-view relayout: 0.12 ms, 24 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 0.4 ms over 1 taps
- frame rate after taps: 0.0 fps (94 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 12 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 13 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 13 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 16 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 23 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 12 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 21 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 10 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 42 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget org_dmfs_tasks_homescreen_TaskListWidgetProviderLarge-medium drawn 1092x510 px, 2 place(s) to tap, in 20 ms
```
