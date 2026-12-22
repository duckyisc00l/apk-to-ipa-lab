SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-app` -> saved 01-app.png
- `widgets 02-widget` -> ok (3 widget pictures)
- `tapwidget 10 1` -> ok
- `wait 800` -> ok
- `widgets 03-after-add` -> ok (3 widget pictures)
- `tapwidget 10 0` -> ok
- `wait 800` -> ok
- `shot 04-opened` -> saved 04-opened.png
- `expect text:Count: 1` -> PASS

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 11 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.homecheck density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget lab_homecheck_CountWidget-small drawn 510x510 px, 2 place(s) to tap, in 198 ms
droid: widget lab_homecheck_CountWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 37 ms
droid: widget lab_homecheck_CountWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 62 ms
droid: widget tap 10 place 1
droid: widget lab_homecheck_CountWidget-small drawn 510x510 px, 2 place(s) to tap, in 18 ms
droid: widget lab_homecheck_CountWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 26 ms
droid: widget lab_homecheck_CountWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget tap 10 place 0
```
