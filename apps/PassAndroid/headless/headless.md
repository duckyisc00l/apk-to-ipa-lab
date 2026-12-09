SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.graphics.drawable.ShapeDrawable$ShaderFactory.<init>
- android.graphics.drawable.ShapeDrawable.setShaderFactory()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 54 views measured
- one-view relayout: 0.32 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.ligi.passandroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
droid-missing: android.graphics.drawable.ShapeDrawable$ShaderFactory.<init>
droid-missing: android.graphics.drawable.ShapeDrawable.setShaderFactory()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.ligi.passandroid
```
