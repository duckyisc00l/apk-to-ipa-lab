# Missing parts: Home Check

lab.homecheck 1.0 · converted 2026-12-21 22:15 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50911984496)

**0 Android parts called but not translated; 100.0% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Home screen widgets: iPhone widgets (small, medium, large). They show what the app last drew, refreshed when the app draws again or every 15 minutes; a tap opens the app at what was tapped (a button that works quietly on Android, like 'add one', opens the app too). Moving parts (lists that scroll, flipping pages, clocks that tick) show as a still picture. Needs a Mac build (the widget part is Swift).
- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## iPhone build

IPA built.

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0, steps 9 ok / 0 failed, expects 2 passed / 0 failed
    app: com.duckyisc00l.homecheck (HomeCheck)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.homecheck: 26422
    launched (try 1)
    ## input steps
    input tool: axe v2.3.0-dirty
    screen: 375x667 points (steps may give X and Y in points or as 50%)
    shot app
    groupfiles start: 3 widget picture(s) from Containers/Shared/AppGroup/8D0F73EF-3155-4E4C-8823-186EB08EC1DC; {"id":12,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.3750,"y":0.5497,"w":0.2500,"h":0.0812}]}{"id":11,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.3750,"y":0.6118,"w":0.2500,"h":0.1824}]}{"id":10,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.2324,"y":0.6118,"w":0.5353,"h":0.1824}]}
    open com.duckyisc00l.homecheck://lab-widget?id=10&n=1
      answered Open (at 255 364)
    open com.duckyisc00l.homecheck://lab-widget?id=10&n=0
    shot after-widget-taps

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Home Check | package lab.homecheck | version 1.0 | sdk 21-34
converter: 1ea279cba2 | 2026-12-21 22:15 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50911984496
summary: 0 Android parts called but not translated; 100.0% of Android uses covered; IPA built
iphone-parts:
  Home screen widgets
  Share target
end
```
