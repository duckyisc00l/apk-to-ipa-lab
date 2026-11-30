SUMMARY: PASS. launched, still running, crash reports 0, steps 18 ok / 0 failed, expects 0 passed / 0 failed

app: com.example.touchdemo (TouchDemo)
simulator: iPhone SE 1A85B48F-CECD-47A0-955A-506ACA3DE106
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture x86_64):	Mach-O 64-bit executable x86_64
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture arm64):	Mach-O 64-bit executable arm64
com.example.touchdemo: 18601
launched (try 1)
## input steps
input tool: axe v2.2.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
tap 50% 70%
tap 50% 70%
ui a11y: TouchDemo | Joystick | Jump | Run | Start | SimulatePad | pad
shot 00-start
tap 50% 30.5%
tap 25% 25%
tap 50% 6%
shot 01-tap-click
hold 75% 40% 1.0s
shot 02-longpress-rightclick
swipe 20%,15% -> 80%,45%
shot 03-drag
tap 50% 70%
shot 04-bar-tap-ignored
hold 36% 85.9% 0.6s
hold 24% 79.2% 0.6s
hold 12% 85.9% 0.6s
hold 24% 92.7% 0.6s
shot 05-joystick
tap 83.5% 90.4%
hold 65% 85.2% 0.5s
tap 50% 92.7%
shot 06-buttons
hold 32.5% 81.1% 0.6s
tap 89.3% 61%
shot 07-hidden
tap 50% 25%
shot 08-back
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-applog.log:2: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:67: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:68: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:75: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
## last lines of the app's output
2026-11-30 17:38:54.159 TouchDemo[18601:54546] TCENGINE mouse button=1 down=1 x=159.6 y=119.6
2026-11-30 17:38:54.258 TouchDemo[18601:54546] TCENGINE mouse button=1 down=0 x=159.6 y=119.6
2026-11-30 17:38:57.441 TouchDemo[18601:54546] TCENGINE mouse button=1 down=1 x=79.4 y=88.1
2026-11-30 17:38:57.543 TouchDemo[18601:54546] TCENGINE mouse button=1 down=0 x=79.4 y=88.1
2026-11-30 17:39:08.598 TouchDemo[18601:54546] TCENGINE mouse button=2 down=1 x=239.8 y=173.4
2026-11-30 17:39:09.379 TouchDemo[18601:54546] TCENGINE mouse button=2 down=0 x=239.8 y=173.4
2026-11-30 17:39:15.932 TouchDemo[18601:54546] TCENGINE mouse button=1 down=1 x=64.0 y=31.7
2026-11-30 17:39:17.366 TouchDemo[18601:54546] TCENGINE mouse button=1 down=0 x=256.0 y=202.4
2026-11-30 17:39:26.889 TouchDemo[18601:54546] TCENGINE key vk=39 down=1
2026-11-30 17:39:27.705 TouchDemo[18601:54546] TCENGINE key vk=39 down=0
2026-11-30 17:39:29.389 TouchDemo[18601:54546] TCENGINE key vk=38 down=1
2026-11-30 17:39:30.206 TouchDemo[18601:54546] TCENGINE key vk=38 down=0
2026-11-30 17:39:31.858 TouchDemo[18601:54546] TCENGINE key vk=37 down=1
2026-11-30 17:39:32.807 TouchDemo[18601:54546] TCENGINE key vk=37 down=0
2026-11-30 17:39:34.408 TouchDemo[18601:54546] TCENGINE key vk=40 down=1
2026-11-30 17:39:35.308 TouchDemo[18601:54546] TCENGINE key vk=40 down=0
2026-11-30 17:39:40.027 TouchDemo[18601:54546] TCENGINE key vk=32 down=1
2026-11-30 17:39:40.131 TouchDemo[18601:54546] TCENGINE key vk=32 down=0
2026-11-30 17:39:41.095 TouchDemo[18601:54546] TCENGINE key vk=16 down=1
2026-11-30 17:39:41.861 TouchDemo[18601:54546] TCENGINE key vk=16 down=0
2026-11-30 17:39:42.896 TouchDemo[18601:54546] TCENGINE key vk=13 down=1
2026-11-30 17:39:42.999 TouchDemo[18601:54546] TCENGINE key vk=13 down=0
2026-11-30 17:39:46.447 TouchDemo[18601:54546] TCENGINE key vk=38 down=1
2026-11-30 17:39:46.448 TouchDemo[18601:54546] TCENGINE key vk=39 down=1
2026-11-30 17:39:47.265 TouchDemo[18601:54546] TCENGINE key vk=38 down=0
2026-11-30 17:39:47.265 TouchDemo[18601:54546] TCENGINE key vk=39 down=0
2026-11-30 17:39:49.209 TouchDemo[18601:54546] TCDEMO controls hidden=1
2026-11-30 17:39:52.800 TouchDemo[18601:54546] TCDEMO controls hidden=0
2026-11-30 17:39:52.802 TouchDemo[18601:54546] TCENGINE mouse button=1 down=1 x=159.6 y=88.1
2026-11-30 17:39:52.904 TouchDemo[18601:54546] TCENGINE mouse button=1 down=0 x=159.6 y=88.1
## app's system log (last lines, full in sim-applog.log)
2026-11-30 17:39:46.957 Df TouchDemo[18601:d512] (Foundation) TCENGINE key vk=38 down=0
2026-11-30 17:39:46.957 Df TouchDemo[18601:d512] (Foundation) TCENGINE key vk=39 down=0
2026-11-30 17:39:48.889 Df TouchDemo[18601:d512] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.example.touchdemo-default
2026-11-30 17:39:48.890 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d38870; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:39:48.890 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:39:48.890 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x104e90630>; contextId: 0xBF19471F
2026-11-30 17:39:48.893 A  TouchDemo[18601:d512] (UIKitCore) send control actions
2026-11-30 17:39:48.893 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d38870; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:39:48.894 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:39:48.894 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x104e90630>; contextId: 0xBF19471F
2026-11-30 17:39:48.894 A  TouchDemo[18601:d512] (UIKitCore) send control actions
2026-11-30 17:39:48.900 Df TouchDemo[18601:d512] (Foundation) TCDEMO controls hidden=1
2026-11-30 17:39:48.900 A  TouchDemo[18601:d512] (UIKitCore) send control actions
2026-11-30 17:39:48.906 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d38870; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-11-30 17:39:52.489 Df TouchDemo[18601:d512] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.example.touchdemo-default
2026-11-30 17:39:52.490 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d38870; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:39:52.490 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:39:52.490 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x104e90630>; contextId: 0xBF19471F
2026-11-30 17:39:52.490 Df TouchDemo[18601:d512] (Foundation) TCDEMO controls hidden=0
2026-11-30 17:39:52.491 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d38870; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:39:52.491 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:39:52.491 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x104e90630>; contextId: 0xBF19471F
2026-11-30 17:39:52.491 Df TouchDemo[18601:d512] (Foundation) TCENGINE mouse button=1 down=1 x=159.6 y=88.1
2026-11-30 17:39:52.506 Df TouchDemo[18601:d512] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d38870; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-11-30 17:39:52.593 Df TouchDemo[18601:d512] (Foundation) TCENGINE mouse button=1 down=0 x=159.6 y=88.1
