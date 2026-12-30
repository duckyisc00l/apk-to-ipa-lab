# Missing parts: Sandwired

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

com.patyczak232323.jangs 1.3.2 · converted 2026-12-30 05:53 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689888448)

**0 Android parts called but not translated; 5 native libraries; 98.5% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.media.AudioManager.startBluetoothSco()` from com.unity3d.player.HFPStatus.requestHFPStat, org.fmod.FmodAndroidAudioManager.startBluetoothSco
- `android.media.AudioManager.stopBluetoothSco()` from com.unity3d.player.HFPStatus.a, org.fmod.FmodAndroidAudioManager.stopBluetoothSco
- `android.app.ApplicationExitInfo.getDefiningUid()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$5
- `android.app.ApplicationExitInfo.getDescription()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$1
- `android.app.ApplicationExitInfo.getImportance()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$7
- `android.app.ApplicationExitInfo.getPackageUid()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$6
- `android.app.ApplicationExitInfo.getPid()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$3
- `android.app.ApplicationExitInfo.getProcessName()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m
- `android.app.ApplicationExitInfo.getProcessStateSummary()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m
- `android.app.ApplicationExitInfo.getPss()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$1
- `android.app.ApplicationExitInfo.getRealUid()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m
- `android.app.ApplicationExitInfo.getReason()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$2
- `android.app.ApplicationExitInfo.getRss()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m
- `android.app.ApplicationExitInfo.getStatus()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$1
- `android.app.ApplicationExitInfo.getTimestamp()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$2
- `android.app.ApplicationExitInfo.getTraceInputStream()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m
- `android.view.PixelCopy.request()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m
- `android.view.View.releasePointerCapture()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m$1
- `android.view.View.requestPointerCapture()` from bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0.m
- `android.widget.TextView.onSelectionChanged()` from com.unity3d.player.Y.onSelectionChanged

## Android classes the runtime lacks

- android.app.ApplicationExitInfo (15)
- android.view.PixelCopy (1)

## Java parts missing on iPhone

- NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.findSpecial(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x1
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x1
- NO HELPER  java/lang/invoke/MethodHandles.lookup()Ljava/lang/invoke/MethodHandles$Lookup;  x1
- NO HELPER  java/lang/invoke/MethodType.methodType(Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/invoke/MethodType;  x1

## Native libraries

- `libc++_shared.so`
- `libil2cpp.so`
- `libmain.so`
- `libswappywrapper.so`
- `libunity.so`

```
libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
libil2cpp.so: code 30578 KB, data 4474 KB, 200873 pointers, 2416 exports, ADRP re-aimed 220468, canary loads 0, thread pointer stubs 1585, unwind table fixes 2981
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
libmain.so: code 19 KB, data 20 KB, 21 pointers, 1 exports, ADRP re-aimed 15, canary loads 0, thread pointer stubs 1, unwind table fixes 0
libswappywrapper.so: code 201 KB, data 32 KB, 680 pointers, 479 exports, ADRP re-aimed 1136, canary loads 0, thread pointer stubs 83, unwind table fixes 0
libunity.so: code 11456 KB, data 1275 KB, 20827 pointers, 7 exports, ADRP re-aimed 31589, canary loads 0, thread pointer stubs 1796, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 2021 instructions moved to stubs that keep it per thread
imports: 425 bound (262 shim), 2 missing: __system_property_read process_vm_readv
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Sandwired | package com.patyczak232323.jangs | version 1.3.2 | sdk 23-35
converter: b52d989cbc | 2026-12-30 05:53 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689888448
summary: 0 Android parts called but not translated; 5 native libraries; 98.5% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.media.AudioManager.startBluetoothSco()
  android.media.AudioManager.stopBluetoothSco()
  android.app.ApplicationExitInfo.getDefiningUid()
  android.app.ApplicationExitInfo.getDescription()
  android.app.ApplicationExitInfo.getImportance()
  android.app.ApplicationExitInfo.getPackageUid()
  android.app.ApplicationExitInfo.getPid()
  android.app.ApplicationExitInfo.getProcessName()
  android.app.ApplicationExitInfo.getProcessStateSummary()
  android.app.ApplicationExitInfo.getPss()
  android.app.ApplicationExitInfo.getRealUid()
  android.app.ApplicationExitInfo.getReason()
  android.app.ApplicationExitInfo.getRss()
  android.app.ApplicationExitInfo.getStatus()
  android.app.ApplicationExitInfo.getTimestamp()
  android.app.ApplicationExitInfo.getTraceInputStream()
  android.view.PixelCopy.request()
  android.view.View.releasePointerCapture()
  android.view.View.requestPointerCapture()
  android.widget.TextView.onSelectionChanged()
missing-classes:
  android.app.ApplicationExitInfo (15)
  android.view.PixelCopy (1)
java:
  NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x1
  NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x1
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.findSpecial(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x1
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x1
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x1
  NO HELPER  java/lang/invoke/MethodHandles.lookup()Ljava/lang/invoke/MethodHandles$Lookup;  x1
  NO HELPER  java/lang/invoke/MethodType.methodType(Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/invoke/MethodType;  x1
native:
  libc++_shared.so
  libil2cpp.so
  libmain.so
  libswappywrapper.so
  libunity.so
end
```
