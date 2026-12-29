SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 22 views measured
- one-view relayout: 0.05 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.lifecheck density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/lifecheck: life: created
I/lifecheck: launch 1; saved data first launch (settings 0, file 0, database 0, external file 0, colour null)
I/lifecheck: life: started
I/lifecheck: life: resumed
```
