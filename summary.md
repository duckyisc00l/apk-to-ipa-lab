# Device check

Mac: 15.8.3, Xcode 16.4, arm64

iOS versions here: iOS 18.5 iOS 18.6 iOS 26.0 iOS 26.1 iOS 26.2 

## phone

- **qAntennaPod** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - start: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - 2026-12-29 15:03:14.917 qAntennaPod[5141:23461] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 15:03:14.147 qAntennaPod[5141:23573] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **qParti** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - 2026-12-29 15:05:26.080 qParti[13119:41382] droid: content frame 0,20 375x647 of 375x667 points
  - log: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **qShorey** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - 2026-12-29 15:07:20.692 qShorey[18465:55008] droid: content frame 0,20 375x647 of 375x667 points
  - log: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)

## reader (-LabScreenReader YES)

- **qAntennaPod** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - start: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - 2026-12-29 15:08:59.363 qAntennaPod[23165:66831] droid: content frame 0,20 375x647 of 375x667 points
  - log: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **qParti** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 19 elements, 2 texts, 5 controls (3 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 19 elements, 2 texts, 5 controls (3 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 15:10:35.345 qParti[28423:79917] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 15:10:34.937 qParti[28423:80044] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **qShorey** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 19 elements, 2 texts, 4 controls (2 with no name, 1 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 19 elements, 2 texts, 4 controls (2 with no name, 1 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 15:12:05.927 qShorey[33124:91889] droid: content frame 0,20 375x647 of 375x667 points
  - log: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)

