# Android-lite: VanillaMusic

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 2533 classes
ctorfix: 817 shared return tails copied onto their paths in 489 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 49 with too small a max stack, 74 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 2512 (dropped 21 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0; native methods with no stand-in: 5
compat: 5 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.8% (37854 of 37933 framework uses), 6 missing classes, 62 missing members
type limit: already in MobiVM's compiler
sootcheck: 2949 classes, 18791 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.webkit.WebViewFragment (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.app.FragmentManager.isStateSaved()Z (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier; (2)
- android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V (2)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
- android.content.pm.ComponentInfo.getIconResource()I (1)
- android.content.res.Resources.getMovie(I)Landroid/graphics/Movie; (1)
- android.content.res.Resources.getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.getValueForDensity(IILandroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (1)
verify: 0 of 18791 app methods have code the JVM cannot map
autostub: 11 classes generated (16 overrides inherited from the runtime), 62 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 2 with an error

## Missing Android features hit
- view class fragment
- framework drawable @android:drawable/list_selector_background

## Exploring (taps on the app's screens)
- tap 'ARTISTS' -> nothing changed
- tap 'ALBUMS' -> the screen changed
- tap 'TRACKS' -> the screen changed
- tap 'PLAYLISTS' -> the screen changed
- tap 'GENRES' -> the screen changed
- tap 'FILES' -> nothing changed; error: droid-crash: onItemClick: java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
- tap 'Play all' -> nothing changed
- tap '..' -> nothing changed; error: droid-crash: onItemClick (again, x2): java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
- errors after taps: 2

## Errors after taps (first line of each)
- droid-crash: onItemClick: java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
- droid-crash: onItemClick (again, x2): java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 42 views measured
- one-view relayout: 0.04 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 3.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ch.blinkenlights.android.vanilla density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: focus android.widget.EditText{6ae5aa72 id 7d012a6b}
droid-missing: view class fragment
droid-missing: framework drawable @android:drawable/list_selector_background
W/VanillaMusic: Failed to load state
java.io.FileNotFoundException: /tmp/wide/VanillaMusic/out/headless/data/files/state (No such file or directory)
	at java.base/java.io.FileInputStream.open0(Native Method)
	at java.base/java.io.FileInputStream.open(FileInputStream.java:216)
	at java.base/java.io.FileInputStream.<init>(FileInputStream.java:157)
	at android.content.Context.openFileInput(Context.java:187)
	at ch.blinkenlights.android.vanilla.PlaybackService.loadState(Unknown Source)
	at ch.blinkenlights.android.vanilla.PlaybackService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Services.get(Services.java:29)
	at lab.droid.Services$2.run(Services.java:41)

## Not covered yet: Android parts the app called while running (calls)
- view class fragment (2)
- framework drawable @android:drawable/list_selector_background (2)

## Errors the runtime caught (the app kept going)
- onItemClick: java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null (3)
- onItemClick (again, x2): java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null (3)
