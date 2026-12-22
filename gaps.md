# Missing parts: Home Check

lab.homecheck 1.0 · converted 2026-12-22 02:49 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50957265053)

**0 Android parts called but not translated; 100.0% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Home screen widgets: iPhone widgets (small, medium, large). They show what the app last drew, refreshed when the app draws again or every 15 minutes; a tap opens the app at what was tapped (a button that works quietly on Android, like 'add one', opens the app too). Moving parts (lists that scroll, flipping pages, clocks that tick) show as a still picture. Needs a Mac build (the widget part is Swift).
- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Home Check | package lab.homecheck | version 1.0 | sdk 21-34
converter: d2466501ce | 2026-12-22 02:49 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50957265053
summary: 0 Android parts called but not translated; 100.0% of Android uses covered
iphone-parts:
  Home screen widgets
  Share target
end
```
