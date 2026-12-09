# Android-lite: AmazeFiles

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 7988 classes
ctorfix: 3 interface-method calls fixed in 1 classes
ctorfix: 1026 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1029 constructors put back in 939 classes
app classes: 8158 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 1
compat: 12 missing methods rewritten, 11 without helper, 31 classes absent from the rt
java resources: 108 files from the APK added to app.jar
coverage: 98.9% (50658 of 51226 framework uses), 43 missing classes, 248 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.PopupMenu (36)
- android.graphics.Gainmap (16)
- android.provider.DocumentsContract (14)
- android.media.MediaExtractor (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.system.Os (8)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.security.NetworkSecurityPolicy (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.service.quicksettings.Tile (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.content.UriPermission (3)
- android.media.MediaScannerConnection (3)
- android.net.UrlQuerySanitizer (3)
- android.os.DropBoxManager$Entry (3)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:teamamaze.xyz</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 62 classes generated (49 overrides inherited from the runtime), 222 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.amaze.filemanager density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
I/ACRA: ACRA is enabled for com.amaze.filemanager, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.MDC.applyOptions(android.content.Context, com.bumptech.glide.GlideBuilder)'
	at com.bumptech.glide.Glide.initializeGlide(Unknown Source)
	at com.bumptech.glide.Glide.get(Unknown Source)
	at com.amaze.filemanager.application.GlideApplication.onCreate(Unknown Source)
	at com.amaze.filemanager.application.AppConfig.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.amaze.filemanager.ui.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "androidx.cardview.widget.CardView$1.getAppTheme()" because "android.app.Activity.getApplication().utilsProvider" is null
	at com.amaze.filemanager.ui.activities.superclasses.ThemedActivity.getAppTheme(Unknown Source)
	at com.amaze.filemanager.ui.activities.superclasses.ThemedActivity.onCreate(Unknown Source)
	at com.amaze.filemanager.ui.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.amaze.filemanager
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.amaze.filemanager.ui.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "androidx.cardview.widget.CardView$1.getAppTheme()" because "android.app.Activity.getApplication() (2)
- Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.MDC.applyOptions(android.content.Context, com.bumptech.glide.GlideBuilder)' (2)
