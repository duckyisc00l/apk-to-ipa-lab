# Android-lite: Jerboa

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 10966 classes
ctorfix: 72 interface-method calls fixed in 40 classes
ctorfix: 3152 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 344 with too small a max stack
ctorfix: 3157 constructors put back in 3130 classes
app classes: 11106 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 31 missing methods rewritten, 8 without helper, 13 classes absent from the rt
java resources: 113 files from the APK added to app.jar
coverage: 97.5% (25584 of 26253 framework uses), 79 missing classes, 238 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.app.ActivityOptions (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.widget.Magnifier (10)
- android.graphics.BitmapRegionDecoder (9)
- android.app.RemoteAction (8)
- android.hardware.display.DisplayManager (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.TextureView (6)
- android.view.accessibility.CaptioningManager (6)
- android.app.AppOpsManager (5)
- android.text.method.BaseMovementMethod (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.app.ApplicationExitInfo (4)
autostub: 122 classes generated (125 overrides inherited from the runtime), 243 members added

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
- full relayout: 0.1 ms, 18 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.jerboa density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'okhttp3.Headers org.slf4j.MDC.of(java.lang.String[])'
	at okhttp3.internal.Util.<clinit>(Unknown Source)
	at okhttp3.internal.concurrent.TaskRunner.<clinit>(Unknown Source)
	at io.ktor.events.Events.<init>(Unknown Source)
	at okhttp3.OkHttpClient$Builder.<init>(Unknown Source)
	at com.jerboa.api.API.<clinit>(Unknown Source)
	at com.jerboa.JerboaApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.jerboa.MainActivity: java.lang.IncompatibleClassChangeError: class androidx.fragment.app.FragmentManager$FragmentIntentSenderContract cannot inherit from final class org.slf4j.helpers.Util
	at java.base/java.lang.ClassLoader.defineClass1(Native Method)
	at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1017)
	at java.base/java.security.SecureClassLoader.defineClass(SecureClassLoader.java:150)
	at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(BuiltinClassLoader.java:862)
	at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(BuiltinClassLoader.java:760)
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(BuiltinClassLoader.java:681)
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:639)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at androidx.activity.ComponentActivity$$ExternalSyntheticLambda4.onContextAvailable(Unknown Source)
	at androidx.activity.ComponentActivity.onCreate(Unknown Source)
	at com.jerboa.MainActivity.onCreate$androidx$fragment$app$FragmentActivity(Unknown Source)
	at com.jerboa.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.jerboa
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.jerboa.MainActivity: java.lang.IncompatibleClassChangeError: class androidx.fragment.app.FragmentManager$FragmentIntentSenderContract cannot inherit from final class org.slf4j.helpers.Util (2)
- Application.onCreate: java.lang.NoSuchMethodError: 'okhttp3.Headers org.slf4j.MDC.of(java.lang.String[])' (2)
