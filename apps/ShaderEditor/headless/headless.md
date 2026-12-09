SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.CompoundButton.getButtonTintMode()
- android.widget.TextView.getFontFeatureSettings()
- Bitmap.getPixels
- Bitmap.setPixels
- Bitmap.compress of a drawn bitmap

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 29 views measured
- one-view relayout: 0.14 ms, 17 views measured

## Notes (system actions)
- GL context ES 3
- GL surface in ShaderView (depth 16, stencil 0)
- GL context ES 2

## Log (last 200 lines)
```
droid: start de.markusfisch.android.shadereditor density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
W/DividerItem: @android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()
droid-missing: android.widget.CompoundButton.getButtonTintMode()
droid-missing: android.widget.TextView.getFontFeatureSettings()
headless: GL context ES 3
headless: GL surface in ShaderView (depth 16, stencil 0)
headless: GL frame 1 (3 GL calls so far)
headless: GL context ES 2
droid-missing: Bitmap.getPixels
droid-missing: Bitmap.setPixels
droid-missing: Bitmap.compress of a drawn bitmap
headless: GL frame 60 (79 GL calls so far)
D/ProfileInstaller: Installing profile for de.markusfisch.android.shadereditor
```
