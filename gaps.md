# Missing parts: Simple Keyboard

rkr.simplekeyboard.inputmethod 6.9 · converted 2026-12-22 03:38 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50964769503)

**0 Android parts called but not translated; 100.0% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Keyboard: an iPhone keyboard (Settings > General > Keyboard > Keyboards > Add New Keyboard). With Full Access off it can't read the app's own settings or make sounds; iPhone uses its own keyboard for passwords and phone numbers; it can't put pictures or stickers into a text box, open links, or draw key previews above its own area. It carries its own copy of the app's program (about 45 MB more in the IPA), and iPhone stops a keyboard that uses much over about 70 MB of memory, so a keyboard with a big dictionary may close itself.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.inputmethodservice.InputMethodService.dump()` from rkr.simplekeyboard.inputmethod.latin.LatinIME.dump

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Simple Keyboard | package rkr.simplekeyboard.inputmethod | version 6.9 | sdk 24-37
converter: e8b62f59be | 2026-12-22 03:38 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50964769503
summary: 0 Android parts called but not translated; 100.0% of Android uses covered
reached-not-called:
  android.inputmethodservice.InputMethodService.dump()
iphone-parts:
  Keyboard
end
```
