# Android-lite: EchoesOfTheEngine

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 328K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1571 classes
ctorfix: 419 shared return tails copied onto their paths in 256 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 27 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 12 newer members added to java/util/Locale
app classes: 1570 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 53
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.2% (14593 of 14713 framework uses), 13 missing classes, 63 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.InputDevice$MotionRange (11)
- android.bluetooth.BluetoothGatt (9)
- android.app.AppComponentFactory (6)
- android.bluetooth.BluetoothDevice (6)
- android.bluetooth.BluetoothGattCharacteristic (6)
- android.bluetooth.BluetoothGattDescriptor (4)
- android.bluetooth.BluetoothGattService (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.bluetooth.BluetoothGattCallback (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)Landroid/graphics/drawable/Drawable; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:*</string></array>
</dict></plist>
```
verify: 0 of 10224 app methods have code the JVM cannot map
autostub: 18 classes generated (6 overrides inherited from the runtime), 61 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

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
native frames: 1501 in SDLSurface 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.love2d.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GameActivity: started
D/GameActivity: new gamePath: 
V/SDL: Device: iphone
V/SDL: Model: iPhone
V/SDL: onCreate()
V/SDL: onStart()
V/SDL: onResume()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
V/SDL: onConfigurationChanged()
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
V/SDL: surfaceCreated()
V/SDL: surfaceChanged()
V/SDL: Window size: 2289x1170
V/SDL: Device size: 2289x1170
V/SDL: Running main function SDL_main from library liblove.so
D/GameActivity: called getGamePath(), game path = 
D/GameActivity: fallback to lovegame folder
D/GameActivity: lovegame directory: 
V/SDL: onWindowFocusChanged(): true
V/SDL: setOrientation() requestedOrientation=10 width=800 height=600 resizable=true hint=
V/SDL: surfaceChanged()
V/SDL: Window size: 1170x2289
V/SDL: Device size: 1170x2289
V/SDL: onConfigurationChanged()
V/SDL: setOrientation() requestedOrientation=10 width=800 height=600 resizable=true hint=
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
