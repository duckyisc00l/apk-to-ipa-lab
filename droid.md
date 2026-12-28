# Android-lite: rEkklesia

android.jar: /tmp/android-34.jar
assets: 5 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.2M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 10291 classes
ctorfix: 74 interface-method calls fixed in 47 classes
ctorfix: 22 super calls on indirect superinterfaces routed through a direct one in 22 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1100 shared return tails copied onto their paths in 893 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 472 with too small a max stack, 260 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 10287 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 11; native methods with no stand-in: 526
compat: 24 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 212 files from the APK added to app.jar
coverage: 99.5% (48037 of 48282 framework uses), 29 missing classes, 92 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.text.RuleBasedCollator (14)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.NumberFormat$Field (11)
- android.icu.util.ULocale$Builder (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.icu.text.NumberingSystem (7)
- android.media.ExifInterface (7)
- android.os.MemoryFile (6)
- android.graphics.BitmapRegionDecoder (5)
- android.os.SharedMemory (5)
- android.icu.util.MeasureUnit (4)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.media.ThumbnailUtils (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.icu.lang.UCharacter (2)
- android.icu.text.Collator (2)
- android.icu.util.Measure (2)
- android.graphics.drawable.ColorStateListDrawable (1)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:ekklesia.gr</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 4 classes
stack sizes recomputed in 4 classes; verify: 0 of 63292 app methods have code the JVM cannot map
autostub: 41 classes generated (55 overrides inherited from the runtime), 93 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Handler: com.facebook.react.common.JavascriptException: Error: Cannot find native module 'ExpoApplication', stack:
- droid-crash: Handler: com.facebook.react.common.JavascriptException: Invariant Violation: "main" has not been registered. This can happen if:

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 9 views measured
- one-view relayout: 0.10 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ekklesia.gr density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/SoLoader: Initializing SoLoader: 0
W/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]]
I/SoLoader: init finish: 4 SO sources prepared
W/SoLoader: SoLoader initialized: 8
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/SoLoader: SoLoader already initialized
W/SoLoader: SoLoader already initialized
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.U
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.b
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.d
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.c
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Handler: com.facebook.react.common.JavascriptException: Invariant Violation: "main" has not been registered. This can happen if: (2)
- Handler: com.facebook.react.common.JavascriptException: Error: Cannot find native module 'ExpoApplication', stack: (2)
