# Android-lite: Moshidon

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 4480 classes
ctorfix: 136 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 268 shared return tails copied onto their paths in 169 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 142 new arrays given a slot of their own
ctorfix: 137 constructors put back in 121 classes
app classes: 4510 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 24 files from the APK added to app.jar
coverage: 99.8% (33892 of 33958 framework uses), 11 missing classes, 25 missing members
type limit: already in MobiVM's compiler
sootcheck: 4947 classes, 26375 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Movie (8)
- android.app.BroadcastOptions (6)
- android.media.ExifInterface (5)
- android.app.assist.AssistContent (4)
- android.icu.text.BreakIterator (3)
- android.view.textclassifier.TextLanguage (3)
- android.view.textclassifier.TextLanguage$Request$Builder (2)
- android.media.MediaScannerConnection (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.Context.sendBroadcast(Landroid/content/Intent;Ljava/lang/String;Landroid/os/Bundle;)V (2)
- android.view.View.overScrollBy(IIIIIIIIZ)Z (2)
- android.widget.MultiAutoCompleteTextView.onTextContextMenuItem(I)Z (2)
- android.widget.Switch.setThumbDrawable(Landroid/graphics/drawable/Drawable;)V (2)
- android.widget.TextView.clearComposingText()V (2)
- android.widget.Toolbar.getNavigationIcon()Landroid/graphics/drawable/Drawable; (2)
- android.app.Activity.onProvideAssistContent(Landroid/app/assist/AssistContent;)V (1)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (1)
- android.app.DialogFragment.isStateSaved()Z (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 26375 app methods have code the JVM cannot map
autostub: 14 classes generated (6 overrides inherited from the runtime), 30 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?colorM3SurfaceVariant (a theme attribute the theme doesn't set)
- drawable ?appkitToolbarBackground (a theme attribute the theme doesn't set)
- drawable ?colorM3OutlineVariant (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Moshidon' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 45 views measured
- one-view relayout: 0.32 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 1.3 ms, worst 1.3 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.joinmastodon.android.moshinda density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PushSubscriptionManager: tryRegisterFCM: no token found or app was updated. Trying to get push token...
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
droid-missing: drawable ?colorM3SurfaceVariant (a theme attribute the theme doesn't set)
droid-missing: drawable ?appkitToolbarBackground (a theme attribute the theme doesn't set)
droid-missing: drawable ?colorM3OutlineVariant (a theme attribute the theme doesn't set)
I/PushSubscriptionManager: Successfully registered for FCM
```

## Not covered yet: Android parts the app called while running (calls)
- drawable ?colorM3SurfaceVariant (a theme attribute the theme doesn't set) (2)
- drawable ?colorM3OutlineVariant (a theme attribute the theme doesn't set) (2)
- drawable ?appkitToolbarBackground (a theme attribute the theme doesn't set) (2)
