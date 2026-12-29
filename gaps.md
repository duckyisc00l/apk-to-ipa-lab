# Missing parts: Signal Generator

Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.

org.billthefarmer.siggen 1.37 · converted 2026-12-29 19:22 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52595275082)

**1 Android part called but not translated; 99.9% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `BitmapShader` (2x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.content.Intent$ShortcutIconResource.fromContext()` from org.billthefarmer.siggen.Shortcut.lambda$onCreate$2$org_billthefarmer_siggen_Shortcut

## Android classes the runtime lacks

- android.content.Intent$ShortcutIconResource (1)

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Signal Generator | package org.billthefarmer.siggen | version 1.37 | sdk 23-35
converter: fb2c82b6e8 | 2026-12-29 19:22 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52595275082
summary: 1 Android part called but not translated; 99.9% of Android uses covered
verdict: Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.
called-missing:
  BitmapShader x2
reached-not-called:
  android.content.Intent$ShortcutIconResource.fromContext()
missing-classes:
  android.content.Intent$ShortcutIconResource (1)
end
```
