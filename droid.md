# Android-lite: wTuta

android.jar: /tmp/android-34.jar
assets: 3402 files in the APK, 0 under names that start with a dot
own APK kept for native code: 22M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4600 classes
ctorfix: 260 interface-method calls fixed in 145 classes
ctorfix: 120 super calls on indirect superinterfaces routed through a direct one in 60 classes
ctorfix: 586 shared return tails copied onto their paths in 345 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 260 with too small a max stack, 87 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4595 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 396
compat: 28 missing methods rewritten, 2 without helper, 4 classes absent from the rt
java resources: 67 files from the APK added to app.jar
coverage: 99.4% (12951 of 13031 framework uses), 18 missing classes, 32 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.webkit.WebMessage (3)
- android.content.AbstractThreadedSyncAdapter (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.print.PrintAttributes$Builder (2)
- android.webkit.WebMessagePort (2)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.net.MailTo (1)
- android.print.PrintManager (1)
- android.security.keystore.KeyPermanentlyInvalidatedException (1)
- android.util.EventLog (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.webkit.WebMessagePort$WebMessageCallback (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 30711 app methods have code the JVM cannot map
autostub: 27 classes generated (7 overrides inherited from the runtime), 36 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- WebView web page (shown as its address)
- WebView JavaScript

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 9 views measured
- one-view relayout: 0.03 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tutao.tutanota density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: App started
D/AndroidThemeFacade: changeTheme: light
D/TutaPushNotificationService: onCreate
D/LooperThread: LooperThread is started
D/LooperThread: LooperThread is started
D/SSE: Starting SSE connection
D/SSE: sse info not available skip reconnect
D/TutaPushNotificationService: onStartCommand, sender: MainActivity#setupPushNotifications
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: WebView web page (shown as its address)
D/MainActivity: see if should override https://assets.tutanota.com/index-app.html?theme=%7B%22surface%22%3A%22%23ffffff%22%2C%22themeId%22%3A%22light-fallback%22%2C%22surface_container%22%3A%22%23f6f6f6%22%7D&platformId=android
D/MainActivity: onStart
droid-missing: WebView JavaScript
D/NetworkObserver: onAvailable
D/SSE: Connection state changed. Is connected? true. Connection is null? true. Has active job listening for push notifications? false
D/SSE: ConnectionRef not available, schedule connect because of network state change
D/NetworkObserver: Seeing if notifications should reconnect, networkConnected=true
D/SSE: Starting SSE connection
D/SSE: Connection state changed. Is connected? true. Connection is null? true. Has active job listening for push notifications? false
D/SSE: ConnectionRef not available, schedule connect because of network state change
D/SSE: sse info not available skip reconnect
D/SSE: Starting SSE connection
D/SSE: sse info not available skip reconnect
D/TutaPushNotificationService: onStartJob
D/TutaPushNotificationService: sse storage updated 0
D/MainActivity: invalidateAlarms
D/SSE: Disconnect sse client

## Not covered yet: Android parts the app called while running (calls)
- WebView web page (shown as its address) (2)
- WebView JavaScript (2)
