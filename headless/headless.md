SUMMARY: PASS

## Steps
- `wait 1000` -> ok
- `shot 01-keyboard` -> saved 01-keyboard.png
- `dump 01-keyboard` -> saved 01-keyboard.tree.txt
- `tapdrawn H` -> ok
- `field H` -> PASS
- `shot 02-after-h` -> saved 02-after-h.png
- `dump 02-after-h` -> saved 02-after-h.tree.txt
- `tapdrawn i` -> ok
- `field Hi` -> PASS
- `newfield 4` -> ok (keyboard 723 px tall)
- `shot 03-number-field` -> saved 03-number-field.png
- `dump 03-number-field` -> saved 03-number-field.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 16 views measured
- one-view relayout: 0.06 ms, 14 views measured

## Notes (system actions)
- vibrate 15
- vibrate 15

## Log (last 200 lines)
```
droid: start rkr.simplekeyboard.inputmethod density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/p2: Loading subtypes: 
W/l: No editor info for this field. Bug?
droid: keyboard rkr.simplekeyboard.inputmethod.latin.LatinIME started
I/LatinIME: Starting input. Cursor position = 0,0 Restarting = false
I/LatinIME: Update Selection. Cursor position = 0,0
bench: keyboard height 723 px
I/LatinIME: Update Selection. Cursor position = 1,1
I/LatinIME: Update Selection. Cursor position = 2,2
I/RichInputConnection: Clearing text caches.
I/LatinIME: Starting input. Cursor position = 0,0 Restarting = false
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
I/LatinIME: Update Selection. Cursor position = 0,0
```
