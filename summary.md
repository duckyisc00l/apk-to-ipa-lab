# Device check

Mac: 26.7.3, Xcode 26.6, arm64

iOS versions here: iOS 26.2 iOS 26.4 iOS 26.5 

## se (iPhone SE lab)

- **bAntennaPod** (iPhone SE lab): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: no tree (Expecting value: line 1 column 1 (char 0))
  - 2026-12-29 19:17:28.180 bAntennaPod[4818:20003] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 19:17:27.654 bAntennaPod[4818:20220] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **bFossifyNotes** (iPhone SE lab): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 19:22:07.960 bFossifyNotes[13358:43172] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 19:22:01.042 bFossifyNotes[13358:43392] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError

## phone

- **bAntennaPod** (iPhone SE lab): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 36 elements, 3 texts, 6 controls (0 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 19:24:58.630 bAntennaPod[18910:60237] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 19:24:58.548 bAntennaPod[18910:60280] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
- **bFossifyNotes** (iPhone SE lab): PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed
  - main: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - start: ax: 34 elements, 2 texts, 5 controls (1 with no name, 0 smaller than 24 pt), 0 off the 375x667 screen
  - 2026-12-29 19:27:18.811 bFossifyNotes[22945:71515] droid: content frame 0,20 375x647 of 375x667 points
  - log: 2026-12-29 19:27:18.284 bFossifyNotes[22945:71644] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
  - log: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
  - log: Exception occurred: java/lang/NoSuchFieldError

