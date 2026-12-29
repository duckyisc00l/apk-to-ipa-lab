SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to PCAPdroid' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Next' -> the screen changed
- tap 'Traffic inspection' -> nothing changed
- tap 'PCAPdroid' -> nothing changed
- tap 'device' -> nothing changed
- tap 'traffic, extract metadata and' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 33 views measured
- one-view relayout: 0.48 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 62.0 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.emanuelef.remote_capture density 3.0 screen 1170x2289
E/CustomActivityOnCrash: IMPORTANT WARNING! You already have an UncaughtExceptionHandler, are you sure this is correct? If you use a custom UncaughtExceptionHandler, you must initialize it AFTER CustomActivityOnCrash! Installing anyway, but your original handler will not be called.
I/CustomActivityOnCrash: CustomActivityOnCrash has been installed.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PCAPdroid: Build type: UNKNOWN
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome to PCAPdroid has been selected.
D/ProfileInstaller: Installing profile for com.emanuelef.remote_capture
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome to PCAPdroid has been deselected.
D/Log: AppIntroBaseFragm: Slide Privacy first has been selected.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
```
