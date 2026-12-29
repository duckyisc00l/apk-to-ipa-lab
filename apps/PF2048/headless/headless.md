SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.openInputStream android.resource://org.secuso.privacyfriendly2048
- ContentResolver.openAssetFileDescriptor android.resource

## Exploring (taps on the app's screens)
- tap 'Welcome!' -> nothing changed
- tap 'Learn how to move the numbers!' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'In the following slides you wi' -> nothing changed
- tap 'how to play the Game 2048.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 26 views measured
- one-view relayout: 0.06 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 2.6 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendly2048 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Glide: Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored
droid-missing: ContentResolver.openInputStream android.resource://org.secuso.privacyfriendly2048
droid-missing: ContentResolver.openAssetFileDescriptor android.resource
```
