# Missing parts: Lab Check

lab.droid.check 1.2 · converted 2026-12-15 13:15 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49548489710)

**0 Android parts called but not translated; 100.0% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## iPhone build

IPA built.

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0
    app: com.duckyisc00l.labcheckwide (LabCheckWide)
    simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.labcheckwide: 28106
    launched (try 1)
    RESULT: still running after 30s
    ## first distinct errors (app output, then system log)
    sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
    sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
    sim-applog.log:33: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
    sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
    sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
    sim-applog.log:130: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
    sim-applog.log:195: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003751080: associating with audio session (0x0), error -10879

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Lab Check | package lab.droid.check | version 1.2 | sdk 21-34
converter: 9b9cb2f78f | 2026-12-15 13:15 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49548489710
summary: 0 Android parts called but not translated; 100.0% of Android uses covered; IPA built
end
```
