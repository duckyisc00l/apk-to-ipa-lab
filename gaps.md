# Missing parts: Charadas

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

com.feliarroyo.charades 2026.12.02 · converted 2026-12-30 05:52 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689881302)

**0 Android parts called but not translated; 8 native libraries; 99.7% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.content.Context.checkCallingOrSelfUriPermission()` from com.yasirkula.unity.NativeFilePickerSAFEntry.canRead, com.yasirkula.unity.NativeFilePickerSAFEntry.canWrite
- `android.app.Fragment.shouldShowRequestPermissionRationale()` from com.yasirkula.unity.NativeFilePickerPermissionFragment.onRequestPermissionsResult
- `android.content.Intent.createChooser()` from com.yasirkula.unity.NativeShareFragment.onCreate
- `android.content.pm.ResolveInfo$DisplayNameComparator.<init>` from com.yasirkula.unity.NativeShareCustomShareDialog.onCreateDialog
- `android.media.AudioManager.startBluetoothSco()` from com.unity3d.player.HFPStatus.requestHFPStat
- `android.media.AudioManager.stopBluetoothSco()` from com.unity3d.player.HFPStatus.a
- `android.view.PixelCopy.request()` from com.unity3d.player.v.a
- `android.widget.TextView.onSelectionChanged()` from com.unity3d.player.H.onSelectionChanged

## Android classes the runtime lacks

- android.content.pm.ResolveInfo$DisplayNameComparator (1)
- android.view.PixelCopy (1)

## Java parts missing on iPhone

- NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x2
- NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x2
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x2
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x2

## Native libraries

- `libAdaptivePerformanceAndroid.so`
- `libAdaptivePerformanceHint.so`
- `libAdaptivePerformanceThermalHeadroom.so`
- `libAndroidCpuUsage.so`
- `lib_burst_generated.so`
- `libil2cpp.so`
- `libmain.so`
- `libunity.so`

```
libAdaptivePerformanceAndroid.so: code 7 KB, data 8 KB, 14 pointers, 12 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 0, unwind table fixes 0
libAdaptivePerformanceHint.so: code 11 KB, data 8 KB, 30 pointers, 18 exports, ADRP re-aimed 74, canary loads 0, thread pointer stubs 2, unwind table fixes 0
libAdaptivePerformanceThermalHeadroom.so: code 6 KB, data 6 KB, 9 pointers, 3 exports, ADRP re-aimed 13, canary loads 0, thread pointer stubs 0, unwind table fixes 0
libAndroidCpuUsage.so: code 2 KB, data 4 KB, 8 pointers, 11 exports, ADRP re-aimed 18, canary loads 0, thread pointer stubs 2, unwind table fixes 0
lib_burst_generated.so: code 101 KB, data 6 KB, 82 pointers, 104 exports, ADRP re-aimed 261, canary loads 0, thread pointer stubs 0, unwind table fixes 0
libil2cpp.so: code 38559 KB, data 5232 KB, 264276 pointers, 2359 exports, ADRP re-aimed 285412, canary loads 0, thread pointer stubs 1148, unwind table fixes 4490
libmain.so: code 3 KB, data 4 KB, 20 pointers, 8 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
libunity.so: code 16625 KB, data 1302 KB, 28053 pointers, 6 exports, ADRP re-aimed 33328, canary loads 0, thread pointer stubs 2460, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 5038 instructions moved to stubs that keep it per thread
imports: 412 bound (239 shim), 8 missing: AThermal_acquireManager AThermal_getCurrentThermalStatus AThermal_getThermalHeadroom AThermal_registerThermalStatusListener AThermal_releaseManager AThermal_unregisterThermalStatusListener __system_property_read gethostbyaddr
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Charadas | package com.feliarroyo.charades | version 2026.12.02 | sdk 22-34
converter: b52d989cbc | 2026-12-30 05:52 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689881302
summary: 0 Android parts called but not translated; 8 native libraries; 99.7% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.content.Context.checkCallingOrSelfUriPermission()
  android.app.Fragment.shouldShowRequestPermissionRationale()
  android.content.Intent.createChooser()
  android.content.pm.ResolveInfo$DisplayNameComparator.<init>
  android.media.AudioManager.startBluetoothSco()
  android.media.AudioManager.stopBluetoothSco()
  android.view.PixelCopy.request()
  android.widget.TextView.onSelectionChanged()
missing-classes:
  android.content.pm.ResolveInfo$DisplayNameComparator (1)
  android.view.PixelCopy (1)
java:
  NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x2
  NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x2
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x2
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x2
native:
  libAdaptivePerformanceAndroid.so
  libAdaptivePerformanceHint.so
  libAdaptivePerformanceThermalHeadroom.so
  libAndroidCpuUsage.so
  lib_burst_generated.so
  libil2cpp.so
  libmain.so
  libunity.so
end
```
