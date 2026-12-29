# Device check

Mac: 15.8.3, Xcode 16.4, arm64

iOS versions here: iOS 18.5 iOS 18.6 iOS 26.0 iOS 26.1 iOS 26.2 

## oldest (oldest iOS)

- **wFossifyNotes** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:14:45.433 wFossifyNotes[4743:18436] droid: content frame 0,20 375x647 of 375x667 points
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError
  - log: 2026-12-29 13:14:45.389 wFossifyNotes[4743:18468] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **wReadMe** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 30 elements, 2 texts, 5 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 30 elements, 2 texts, 5 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:16:53.774 wReadMe[10175:33280] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:16:53.420 wReadMe[10175:33346] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/face
- **wShorey** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - 2026-12-29 13:17:58.830 wShorey[13707:42305] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:17:58.388 wShorey[13707:42354] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)
- **yParti** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - 2026-12-29 13:19:15.229 yParti[17649:52302] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:19:14.791 yParti[17649:52355] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **zAntennaPod** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - start: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - 2026-12-29 13:20:41.609 zAntennaPod[22517:64638] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:20:40.968 zAntennaPod[22517:64711] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **zFossifyCalendar** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 87 elements, 3 texts, 57 controls (5 with no name, 5 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 87 elements, 3 texts, 57 controls (5 with no name, 5 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:22:18.187 zFossifyCalendar[27698:77779] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:22:17.534 zFossifyCalendar[27698:77826] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError
- **zKeePassDX** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 31 elements, 2 texts, 6 controls (1 with no name, 0 smaller than 24 pt), 1 off the 375x667 screen
  - start: ax: 31 elements, 2 texts, 6 controls (1 with no name, 0 smaller than 24 pt), 1 off the 375x667 screen
  - 2026-12-29 13:23:46.958 zKeePassDX[32304:89324] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:23:46.001 zKeePassDX[32304:89617] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: 2026-12-29 13:23:47.168 zKeePassDX[32304:89324] D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED

