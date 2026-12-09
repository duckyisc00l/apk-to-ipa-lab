# Android-lite: Cromite

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 18844 classes
ctorfix: 110 interface-method calls fixed in 70 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 5 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 10341 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 516 with too small a max stack
ctorfix: 10346 constructors put back in 10291 classes
app classes: 19257 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 733
compat: 41 missing methods rewritten, 4 without helper, 15 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 97.6% (129153 of 132389 framework uses), 327 missing classes, 531 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (79)
- android.hardware.camera2.CameraCharacteristics (76)
- android.widget.NumberPicker (66)
- android.app.ActivityOptions (57)
- android.hardware.camera2.CaptureRequest (51)
- android.transition.Transition (51)
- android.media.Image (47)
- android.hardware.camera2.CaptureRequest$Builder (43)
- android.media.ImageReader (39)
- android.view.SurfaceControl$Transaction (37)
- android.nfc.NdefRecord (34)
- android.provider.DocumentsContract (32)
- android.view.inputmethod.InputConnectionWrapper (32)
- android.graphics.pdf.PdfRenderer$Page (26)
- android.media.MediaDrm (26)
- android.media.Image$Plane (23)
- android.transition.ChangeBounds (22)
- android.transition.TransitionManager (22)
- android.graphics.pdf.PdfRendererPreV$Page (21)
- android.media.MediaRouter$RouteInfo (21)
- android.app.RemoteAction (20)
- android.view.ViewStructure$HtmlInfo$Builder (20)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 440 classes generated (335 overrides inherited from the runtime), 531 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.system.Os.chmod()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 1 views measured
- one-view relayout: 0.00 ms, 1 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.cromite.cromite density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=153.0.8010.37 (801003702) minSdkVersion=29 processName=org.cromite.cromite isIsolatedProcess=false splits=<none>
droid-missing: android.system.Os.chmod()
droid-crash: Application.attachBaseContext: java.lang.StackOverflowError
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at c7d.startActivity(Unknown Source)
	at c7d.startActivity(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.system.Os.chmod() (2)

## Errors the runtime caught (the app kept going)
- Application.attachBaseContext: java.lang.StackOverflowError (2)
- start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.StackOverflowError (1)
