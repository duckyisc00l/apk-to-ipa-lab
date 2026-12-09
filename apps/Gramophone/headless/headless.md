SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- drawable @drawable/album_art
- android.widget.TextView.setMarqueeRepeatLimit()
- android.view.View.setHorizontalFadingEdgeEnabled()
- drawable @drawable/play_anim

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.akanework.gramophone density 3.0 screen 1170x2289
droid: application class org.akanework.gramophone.logic.GramophoneApplication failed: java.lang.NoSuchMethodError: 'void org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions(java.lang.String[])'
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/MainActivity: onCreate(Intent { act=android.intent.action.MAIN cmp=org.akanework.gramophone/.ui.MainActivity })
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable @drawable/album_art
droid-missing: android.widget.TextView.setMarqueeRepeatLimit()
droid-missing: android.view.View.setHorizontalFadingEdgeEnabled()
droid-missing: drawable @drawable/play_anim
droid-crash: start org.akanework.gramophone.ui.MainActivity: android.view.InflateException: Error inflating class org.akanework.gramophone.ui.components.PlayerBottomSheet: android.view.InflateException: Error inflating class org.akanework.gramophone.ui.components.PreviewBottomSheet: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButton: android.content.res.Resources$NotFoundException: Drawable @drawable/play_anim
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at org.akanework.gramophone.ui.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.view.InflateException: Error inflating class org.akanework.gramophone.ui.components.PreviewBottomSheet: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButton: android.content.res.Resources$NotFoundException: Drawable @drawable/play_anim
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:96)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)
	at android.view.View.inflate(View.java:388)
	at org.akanework.gramophone.ui.components.PlayerBottomSheet.<init>(Unknown Source)
	at org.akanework.gramophone.ui.components.PlayerBottomSheet.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 15 more
Caused by: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButton: android.content.res.Resources$NotFoundException: Drawable @drawable/play_anim
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:96)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)
	at android.view.View.inflate(View.java:388)
	at org.akanework.gramophone.ui.components.PreviewBottomSheet.<init>(Unknown Source)
	at org.akanework.gramophone.ui.components.PreviewBottomSheet.<init>(Unknown Source)
	at org.akanework.gramophone.ui.components.PreviewBottomSheet.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 30 more
Caused by: android.content.res.Resources$NotFoundException: Drawable @drawable/play_anim
	at android.content.res.Resources.getDrawable(Resources.java:63)
	at android.content.Context.getDrawable(Context.java:33)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)
	at okio.Okio.getDrawable(Unknown Source)
	at androidx.tracing.Trace.getDrawable(Unknown Source)
	at com.google.android.material.button.MaterialButton.<init>(Unknown Source)
	at com.google.android.material.button.MaterialButton.<init>(Unknown Source)
	at jdk.internal.reflect.GeneratedConstructorAccessor1.newInstance(Unknown Source)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 46 more

D/ProfileInstaller: Installing profile for org.akanework.gramophone
```
