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

## he (-AppleLanguages (he) -AppleLocale he_IL)

- **wFossifyNotes** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:29:20.752 wFossifyNotes[39834:111384] droid: content frame 0,20 375x647 of 375x667 points
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError
  - log: 2026-12-29 13:29:20.335 wFossifyNotes[39834:111497] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **wReadMe** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 30 elements, 2 texts, 5 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 30 elements, 2 texts, 5 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:31:38.161 wReadMe[44933:124560] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:31:37.462 wReadMe[44933:124617] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/face
- **wShorey** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - 2026-12-29 13:33:24.506 wShorey[49772:136850] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:33:24.051 wShorey[49772:136979] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)
- **yParti** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - 2026-12-29 13:35:29.898 yParti[55309:150916] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:35:29.363 yParti[55309:151067] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **zAntennaPod** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - start: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - 2026-12-29 13:37:14.794 zAntennaPod[60281:163555] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:37:13.812 zAntennaPod[60281:163621] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **zFossifyCalendar** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 87 elements, 3 texts, 57 controls (5 with no name, 5 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 87 elements, 3 texts, 57 controls (5 with no name, 5 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:38:42.593 zFossifyCalendar[64359:173810] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:38:41.951 zFossifyCalendar[64359:173858] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError
- **zKeePassDX** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 31 elements, 2 texts, 6 controls (1 with no name, 0 smaller than 24 pt), 1 off the 375x667 screen
  - start: ax: 31 elements, 2 texts, 6 controls (1 with no name, 0 smaller than 24 pt), 1 off the 375x667 screen
  - 2026-12-29 13:40:04.113 zKeePassDX[68386:183824] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:40:03.566 zKeePassDX[68386:183875] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: 2026-12-29 13:40:04.493 zKeePassDX[68386:183824] D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLE

## reader

- **wFossifyNotes** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:41:50.552 wFossifyNotes[72641:194886] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:41:49.420 wFossifyNotes[72641:194989] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError
- **wReadMe** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 30 elements, 2 texts, 5 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 30 elements, 2 texts, 5 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:43:01.722 wReadMe[76296:204141] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:43:01.250 wReadMe[76296:204208] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/face
- **wShorey** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (15 elements, no text, no controls)
  - 2026-12-29 13:44:16.465 wShorey[80026:213641] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:44:16.051 wShorey[80026:213771] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
  - log: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)
- **yParti** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - start: ax: VoiceOver finds NOTHING on this screen (14 elements, no text, no controls)
  - 2026-12-29 13:45:29.698 yParti[84072:223618] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:45:29.321 yParti[84072:223810] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **zAntennaPod** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - start: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 6 off the 375x667 screen
  - 2026-12-29 13:46:39.074 zAntennaPod[87365:231774] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:46:38.467 zAntennaPod[87365:231862] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **zFossifyCalendar** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 87 elements, 3 texts, 57 controls (5 with no name, 5 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 87 elements, 3 texts, 57 controls (5 with no name, 5 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 13:48:06.150 zFossifyCalendar[91730:242976] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:48:05.365 zFossifyCalendar[91730:243184] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError
- **zKeePassDX** (iPhone SE): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 31 elements, 2 texts, 6 controls (1 with no name, 0 smaller than 24 pt), 1 off the 375x667 screen
  - start: ax: 31 elements, 2 texts, 6 controls (1 with no name, 0 smaller than 24 pt), 1 off the 375x667 screen
  - 2026-12-29 13:49:29.813 zKeePassDX[96100:253682] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 13:49:29.180 zKeePassDX[96100:253756] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: 2026-12-29 13:49:30.218 zKeePassDX[96100:253682] D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLE

