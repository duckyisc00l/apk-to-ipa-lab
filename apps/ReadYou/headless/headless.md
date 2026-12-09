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
	at me.ash.reader.infrastructure.preference.SettingsProvider.$r8$lambda$KqdvADQJhlYIym5OVKF3X0cbXJY(Unknown Source)
	at me.ash.reader.infrastructure.preference.SettingsProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at me.ash.reader.infrastructure.preference.SettingsProvider.ProvidesSettings(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.onCreate$lambda$9$lambda$8(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.$r8$lambda$h20L473nzA9QCYHF_CwWNYAElP0(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity$$ExternalSyntheticLambda5.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt.AccountSettingsProvider$lambda$6(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt.$r8$lambda$cF7DHBqYMPmam_2nl66F_8Lk76E(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt.AccountSettingsProvider(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.onCreate$lambda$9(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.$r8$lambda$1joPxqYl8eBNsf9c3SeP6FcUj78(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.ui.platform.ComposeView.Content(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.CompositionLocalsKt.ProvideCommonCompositionLocals(Unknown Source)
	at androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1$1$3.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1$1.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.Expect_jvmKt.invokeComposable(Unknown Source)
	at androidx.compose.runtime.ComposerImpl.doCompose_aFTiNEg(Unknown Source)
	at androidx.compose.runtime.CompositionImpl.composeContent(Unknown Source)
	at androidx.compose.runtime.Recomposer.composeInitial$runtime(Unknown Source)
	at androidx.compose.runtime.CompositionImpl.setContent(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1.invoke(Unknown Source)
	at androidx.compose.ui.platform.AndroidComposeView.setOnViewTreeOwnersAvailable(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.setContent(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.onStateChanged(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry$ObserverWithState.dispatchEvent(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.sync(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.moveToState(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(Unknown Source)
	at androidx.lifecycle.ReportFragment$Companion.dispatch$lifecycle_runtime(Unknown Source)
	at androidx.lifecycle.ReportFragment$LifecycleCallbacks.onActivityPostCreated(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:83)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start me.ash.reader.infrastructure.android.MainActivity: java.lang.NullPointerException: Cannot invoke "android.app.WallpaperManager.getWallpaperColors(int)" because "<parameter1>" is null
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
	at me.ash.reader.infrastructure.preference.SettingsProvider.$r8$lambda$KqdvADQJhlYIym5OVKF3X0cbXJY(Unknown Source)
	at me.ash.reader.infrastructure.preference.SettingsProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at me.ash.reader.infrastructure.preference.SettingsProvider.ProvidesSettings(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.onCreate$lambda$9$lambda$8(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.$r8$lambda$h20L473nzA9QCYHF_CwWNYAElP0(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity$$ExternalSyntheticLambda5.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt.AccountSettingsProvider$lambda$6(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt.$r8$lambda$cF7DHBqYMPmam_2nl66F_8Lk76E(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at me.ash.reader.infrastructure.preference.AccountSettingsKt.AccountSettingsProvider(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.onCreate$lambda$9(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity.$r8$lambda$1joPxqYl8eBNsf9c3SeP6FcUj78(Unknown Source)
	at me.ash.reader.infrastructure.android.MainActivity$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.ui.platform.ComposeView.Content(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.CompositionLocalsKt.ProvideCommonCompositionLocals(Unknown Source)
	at androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1$1$3.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1$1.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.internal.Expect_jvmKt.invokeComposable(Unknown Source)
	at androidx.compose.runtime.ComposerImpl.doCompose_aFTiNEg(Unknown Source)
	at androidx.compose.runtime.CompositionImpl.composeContent(Unknown Source)
	at androidx.compose.runtime.Recomposer.composeInitial$runtime(Unknown Source)
	at androidx.compose.runtime.CompositionImpl.setContent(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1.invoke(Unknown Source)
	at androidx.compose.ui.platform.AndroidComposeView.setOnViewTreeOwnersAvailable(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.setContent(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.onStateChanged(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry$ObserverWithState.dispatchEvent(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.sync(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.moveToState(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(Unknown Source)
	at androidx.lifecycle.ReportFragment$Companion.dispatch$lifecycle_runtime(Unknown Source)
	at androidx.lifecycle.ReportFragment$LifecycleCallbacks.onActivityPostCreated(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:83)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bcfb6c3a-0a67-450a-911f-ee084832e642, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.SyncWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=bcfb6c3a-0a67-450a-911f-ee084832e642, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 551a7763-7355-4f59-be58-71d0b9f957beJob ID 3
D/WM-GreedyScheduler: Starting work for 551a7763-7355-4f59-be58-71d0b9f957be
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=551a7763-7355-4f59-be58-71d0b9f957be, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=551a7763-7355-4f59-be58-71d0b9f957be, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.ReaderWorker
I/WM-WorkerWrapper: Worker result RETRY for Work [ id=bcfb6c3a-0a67-450a-911f-ee084832e642, tags={ me.ash.reader.domain.service.SyncWorker,SYNC_TAG,ONETIME_WORK_TAG } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=551a7763-7355-4f59-be58-71d0b9f957be, generation=0) is already enqueued for processing
D/WM-Processor: Processor bcfb6c3a-0a67-450a-911f-ee084832e642 executed; reschedule = true
D/WM-SystemJobService: bcfb6c3a-0a67-450a-911f-ee084832e642 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=551a7763-7355-4f59-be58-71d0b9f957be, tags={ me.ash.reader.domain.service.ReaderWorker,READER_TAG,ONETIME_WORK_TAG } ]
I/WM-WorkerWrapper: Setting status to enqueued for ae994a83-03ad-4c75-812a-8ff7421ecf25
D/WM-GreedyScheduler: Cancelling work ID bcfb6c3a-0a67-450a-911f-ee084832e642
D/WM-SystemJobScheduler: Scheduling work ID bcfb6c3a-0a67-450a-911f-ee084832e642Job ID 4
D/WM-SystemJobScheduler: Scheduling work ID ae994a83-03ad-4c75-812a-8ff7421ecf25Job ID 5
D/WM-GreedyScheduler: Starting work for ae994a83-03ad-4c75-812a-8ff7421ecf25
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ae994a83-03ad-4c75-812a-8ff7421ecf25, generation=0)
D/WM-Processor: Processor 551a7763-7355-4f59-be58-71d0b9f957be executed; reschedule = false
D/WM-SystemJobService: 551a7763-7355-4f59-be58-71d0b9f957be executed on JobScheduler
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ae994a83-03ad-4c75-812a-8ff7421ecf25, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 551a7763-7355-4f59-be58-71d0b9f957be
D/WM-Processor: Work WorkGenerationalId(workSpecId=ae994a83-03ad-4c75-812a-8ff7421ecf25, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.WidgetUpdateWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ae994a83-03ad-4c75-812a-8ff7421ecf25, tags={ me.ash.reader.domain.service.WidgetUpdateWorker } ]
D/WM-Processor: Processor ae994a83-03ad-4c75-812a-8ff7421ecf25 executed; reschedule = false
D/WM-SystemJobService: ae994a83-03ad-4c75-812a-8ff7421ecf25 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID ae994a83-03ad-4c75-812a-8ff7421ecf25
D/ProfileInstaller: Installing profile for me.ash.reader
```
