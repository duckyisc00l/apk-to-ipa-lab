# Android-lite: ReadYou

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 2 dex files -> 16338 classes
ctorfix: 302 interface-method calls fixed in 114 classes
ctorfix: 4 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 2763 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 440 with too small a max stack
ctorfix: 2766 constructors put back in 2727 classes
app classes: 16584 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 16 missing methods rewritten, 9 without helper, 11 classes absent from the rt
java resources: 164 files from the APK added to app.jar
coverage: 97.9% (33502 of 34206 framework uses), 68 missing classes, 298 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (13)
- android.app.ActivityOptions (12)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.inputmethod.InputContentInfo (9)
- android.app.RemoteAction (7)
- android.view.KeyCharacterMap (7)
- android.widget.Magnifier$Builder (7)
- android.app.SearchableInfo (6)
- android.security.KeyChain (6)
- android.text.Annotation (6)
- android.app.AppOpsManager (5)
- android.speech.tts.TextToSpeech (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.textclassifier.TextClassifier (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
- android.media.MediaDrm (4)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
autostub: 96 classes generated (92 overrides inherited from the runtime), 300 members added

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
- android.os.Vibrator.areAllPrimitivesSupported()
- android.app.WallpaperManager.getInstance()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 9 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.ash.reader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/RLog: onCreate: androidx.profileinstaller.ProfileInstallerInitializer$Result@2ece4966
E/RLog: Unable to increase cursor window size: kotlin.Unit
D/WM-SystemJobScheduler: Scheduling work ID bcfb6c3a-0a67-450a-911f-ee084832e642Job ID 0
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Starting work for bcfb6c3a-0a67-450a-911f-ee084832e642
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bcfb6c3a-0a67-450a-911f-ee084832e642, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID dcc62907-bdaf-46a2-a3b7-82b7b5b18b40Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 7b1f63e8-3564-4c7b-8573-a05a3f880de8Job ID 2
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid-missing: android.os.Vibrator.areAllPrimitivesSupported()
droid-missing: android.app.WallpaperManager.getInstance()
E/ComposeInternal: Error was captured in composition.
java.lang.NullPointerException: Cannot invoke "android.app.WallpaperManager.getWallpaperColors(int)" because "<parameter1>" is null
	at me.ash.reader.ui.theme.palette.dynamic.WallpaperColorsKt$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at me.ash.reader.ui.theme.palette.dynamic.WallpaperColorsKt.extractTonalPalettesFromUserWallpaper(Unknown Source)
	at me.ash.reader.ui.theme.ThemeKt.AppTheme(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.onCreate$lambda$9$lambda$8$lambda$7$lambda$6(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.$r8$lambda$_nl4jDWNT0Yyk19cfxolwsX_IQ0(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity$$ExternalSyntheticLambda6.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at me.ash.reader.infrastructure.compose.UriHandlerKt.ProvideUriHandler(Unknown Source)
	at me.ash.reader.infrastructure.compose.CompositionLocalsKt.ProvideCompositionLocals(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.onCreate$lambda$9$lambda$8$lambda$7(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.$r8$lambda$PsHxiXY1B6vzXFSN3DA35jb4xiU(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity$$ExternalSyntheticLambda4.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at me.ash.reader.infrastructure.preference.SettingsProvider.ProvidesSettings$lambda$0(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.os.Vibrator.areAllPrimitivesSupported() (2)
- android.app.WallpaperManager.getInstance() (2)

## Errors the runtime caught (the app kept going)
- start me.ash.reader.infrastructure.android.MainActivity: java.lang.NullPointerException: Cannot invoke "android.app.WallpaperManager.getWallpaperColors(int)" because "<parameter1>" is null (1)
