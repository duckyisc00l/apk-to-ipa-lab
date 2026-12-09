SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 101 views measured
- one-view relayout: 0.24 ms, 17 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.liberty.android.fantastischmemo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid-missing: android.view.View.invalidateOutline()
V/AnyMemoDBOpenHelper: Old version2 new version: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
D/ProfileInstaller: Installing profile for org.liberty.android.fantastischmemo
```
