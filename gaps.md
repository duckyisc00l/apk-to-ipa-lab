# Missing parts: Flappy Bird

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

com.DefaultCompany.FlappyBird 1.0 · converted 2026-12-30 06:00 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689874288)

**0 Android parts called but not translated; 99.8% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.media.AudioManager.startBluetoothSco()` from com.unity3d.player.HFPStatus.requestHFPStat
- `android.media.AudioManager.stopBluetoothSco()` from com.unity3d.player.HFPStatus.c
- `android.view.PixelCopy.request()` from com.unity3d.player.h$a.a

## Android classes the runtime lacks

- android.view.PixelCopy (1)

## Java parts missing on iPhone

- NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x2
- NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x2
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x2
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x2

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Flappy Bird | package com.DefaultCompany.FlappyBird | version 1.0 | sdk 22-30
converter: b52d989cbc | 2026-12-30 06:00 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689874288
summary: 0 Android parts called but not translated; 99.8% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.media.AudioManager.startBluetoothSco()
  android.media.AudioManager.stopBluetoothSco()
  android.view.PixelCopy.request()
missing-classes:
  android.view.PixelCopy (1)
java:
  NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x2
  NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x2
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x2
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x2
end
```
