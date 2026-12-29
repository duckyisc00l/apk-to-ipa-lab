SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'file:///tmp/wide/Diar…' -> nothing changed
- tap 'Diary' -> nothing changed
- tap 'Android personal diary.' -> nothing changed
- tap '• Entries saved in plain text' -> nothing changed
- tap '• Browse entries' -> nothing changed
- tap '• English, Catalan, Spanish, I' -> nothing changed
- tap 'German, French, Polish, Brazil' -> nothing changed
- tap 'and simplified Chinese' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 18 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 1.4 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.diary density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 53 ms
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 31 ms
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 53 ms
```
