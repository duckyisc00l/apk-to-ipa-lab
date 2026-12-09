SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.TableLayout.<init>
- android.widget.TableRow.<init>
- android.widget.TableRow$LayoutParams.<init>
- drawing onto a bitmap decoded from an image

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 87 views measured
- one-view relayout: 0.06 ms, 24 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tobiasbielefeld.solitaire density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.widget.TableLayout.<init>
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.widget.TableRow.<init>
droid-missing: android.widget.TableRow$LayoutParams.<init>
droid-missing: drawing onto a bitmap decoded from an image
```
