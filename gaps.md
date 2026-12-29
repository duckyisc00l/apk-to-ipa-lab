# Missing parts: Pixel Wheels

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

com.agateau.tinywheels.android 1.0.1 · converted 2026-12-29 20:04 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52602590498)

**0 Android parts called but not translated; 3 native libraries; 97.5% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.service.wallpaper.WallpaperService$Engine.getSurfaceHolder()` from com.badlogic.gdx.backends.android.AndroidLiveWallpaperService$AndroidWallpaperEngine.notifySurfaceChanged, com.badlogic.gdx.backends.android.AndroidLiveWallpaperService$AndroidWallpaperEngine.onResume
- `android.content.ClipData.newIntent()` from androidx.core.app.RemoteInput.addDataResultToIntent, androidx.core.app.RemoteInput.addResultsToIntent
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.service.dreams.DreamService.getWindow()` from com.badlogic.gdx.backends.android.AndroidDaydream.createWakeLock, com.badlogic.gdx.backends.android.AndroidDaydream.getApplicationWindow
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer.checkOtherMembers, androidx.core.content.IntentSanitizer$Api31Impl.checkOtherMembers
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.os.ParcelFileDescriptor.fromDatagramSocket()` from androidx.core.net.TrafficStatsCompat.tagDatagramSocket, androidx.core.net.TrafficStatsCompat.untagDatagramSocket
- `android.service.wallpaper.WallpaperService$Engine.isPreview()` from com.badlogic.gdx.backends.android.AndroidLiveWallpaperService$AndroidWallpaperEngine.notifyPreviewState, com.badlogic.gdx.backends.android.AndroidLiveWallpaperService$AndroidWallpaperEngine.onSurfaceChanged
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.stop
- `android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities
- `android.accessibilityservice.AccessibilityServiceInfo.loadDescription()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.loadDescription
- `android.app.Activity.isLaunchedFromBubble()` from androidx.core.app.ActivityCompat$Api31Impl.isLaunchedFromBubble
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.core.view.DragAndDropPermissionsCompat$Api24Impl.requestDragAndDropPermissions
- `android.app.Activity.setEnterSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setEnterSharedElementCallback
- `android.app.Activity.setExitSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setExitSharedElementCallback
- `android.app.Activity.setLocusContext()` from androidx.core.app.ActivityCompat$Api30Impl.setLocusContext
- `android.app.ActivityManager.getLauncherLargeIconSize()` from androidx.core.graphics.drawable.IconCompat.addToShortcutIntent
- `android.app.AppComponentFactory.instantiateActivity()` from androidx.core.app.CoreComponentFactory.instantiateActivity
- `android.app.AppComponentFactory.instantiateApplication()` from androidx.core.app.CoreComponentFactory.instantiateApplication
- `android.app.AppComponentFactory.instantiateProvider()` from androidx.core.app.CoreComponentFactory.instantiateProvider
- `android.app.AppComponentFactory.instantiateReceiver()` from androidx.core.app.CoreComponentFactory.instantiateReceiver
- `android.app.AppComponentFactory.instantiateService()` from androidx.core.app.CoreComponentFactory.instantiateService
- `android.app.AppOpsManager.noteProxyOp()` from androidx.core.app.AppOpsManagerCompat$Api23Impl.noteProxyOp
- `android.app.GrammaticalInflectionManager.getApplicationGrammaticalGender()` from androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl.getApplicationGrammaticalGender
- `android.app.GrammaticalInflectionManager.setRequestedApplicationGrammaticalGender()` from androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl.setRequestedApplicationGrammaticalGender
- `android.app.Notification.getLocusId()` from androidx.core.app.NotificationCompat$Api29Impl.getLocusId
- `android.app.Notification$Builder.setLocusId()` from androidx.core.app.NotificationCompatBuilder$Api29Impl.setLocusId
- `android.app.SharedElementCallback$OnSharedElementsReadyListener.onSharedElementsReady()` from androidx.core.app.ActivityCompat$Api23Impl.onSharedElementsReady
- `android.content.ClipData$Item.<init>` from androidx.core.app.ShareCompat.migrateExtraStreamToClipData
- `android.content.ClipData$Item.getTextLinks()` from androidx.core.content.IntentSanitizer$Api31Impl.checkOtherMembers
- `android.content.ClipDescription.<init>` from androidx.core.view.ContentInfoCompat.buildClipData
- `android.content.Intent.getIdentifier()` from androidx.core.content.IntentSanitizer$Api29Impl.getIdentifier
- `android.content.Intent.getParcelableArrayExtra()` from androidx.core.content.IntentCompat$Api33Impl.getParcelableArrayExtra
- `android.content.Intent.getSourceBounds()` from androidx.core.content.IntentSanitizer.sanitize
- `android.content.Intent.makeMainSelectorActivity()` from androidx.core.content.IntentCompat.makeMainSelectorActivity
- `android.content.Intent$ShortcutIconResource.fromContext()` from androidx.core.graphics.drawable.IconCompat.addToShortcutIntent
- `android.content.pm.PackageManager.hasSigningCertificate()` from androidx.core.content.pm.PackageInfoCompat$Api28Impl.hasSigningCertificate
- `android.graphics.Bitmap.getHardwareBuffer()` from androidx.core.graphics.BitmapCompat$Api31Impl.getHardwareBitmapConfig
- `android.graphics.Color.convert()` from androidx.core.graphics.ColorUtils$Api26Impl.compositeColors
- `android.graphics.Color.getModel()` from androidx.core.graphics.ColorUtils$Api26Impl.compositeColors
- ... and 135 more (all in gaps.json)

## Android classes the runtime lacks

- android.service.wallpaper.WallpaperService$Engine (22)
- android.location.GnssStatus (15)
- android.service.dreams.DreamService (15)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.service.wallpaper.WallpaperService (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.location.GpsStatus (4)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.icu.text.DateTimePatternGenerator (2)
- android.location.GnssStatus$Callback (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.hardware.HardwareBuffer (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
- android.text.method.Touch (1)
- android.view.DragAndDropPermissions (1)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- class not in rt  java/lang/instrument/Instrumentation  x1
- class not in rt  javax/microedition/khronos/egl/EGL10  x20
- class not in rt  javax/microedition/khronos/egl/EGLContext  x3
- class not in rt  javax/microedition/khronos/opengles/GL10  x9
- javax.microedition.khronos.egl.EGL10	4 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics, com.badlogic.gdx.backends.android.surfaceview.GdxEglConfigChooser, com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20
- javax.microedition.khronos.egl.EGLConfig	2 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics, com.badlogic.gdx.backends.android.surfaceview.GdxEglConfigChooser
- javax.microedition.khronos.egl.EGLContext	1 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics
- javax.microedition.khronos.opengles.GL10	1 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics

## Native libraries

- `libgdx-box2d.so`
- `libgdx-freetype.so`
- `libgdx.so`

```
libgdx-box2d.so: code 223 KB, data 9 KB, 527 pointers, 827 exports, ADRP re-aimed 375, canary loads 0, thread pointer stubs 80, unwind table fixes 0
  note: x18 (cleared by Apple's kernel): 81 instructions moved to stubs that keep it per thread
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 25
libgdx-freetype.so: code 749 KB, data 28 KB, 1561 pointers, 698 exports, ADRP re-aimed 324, canary loads 0, thread pointer stubs 322, unwind table fixes 0
  note: x18 (cleared by Apple's kernel): 1214 instructions moved to stubs that keep it per thread; 1 left as they were (stub not found)
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 7
libgdx.so: code 155 KB, data 4 KB, 51 pointers, 122 exports, ADRP re-aimed 156, canary loads 0, thread pointer stubs 37, unwind table fixes 0
  note: x18 (cleared by Apple's kernel): 455 instructions moved to stubs that keep it per thread
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 4
imports: 45 bound (11 shim), 0 missing
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Pixel Wheels | package com.agateau.tinywheels.android | version 1.0.1 | sdk 19-35
converter: 65847d33fe | 2026-12-29 20:04 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52602590498
summary: 0 Android parts called but not translated; 3 native libraries; 97.5% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.service.wallpaper.WallpaperService$Engine.getSurfaceHolder()
  android.content.ClipData.newIntent()
  android.location.GpsStatus.getSatellites()
  android.service.dreams.DreamService.getWindow()
  android.content.ClipData$Item.getHtmlText()
  android.location.GpsSatellite.getPrn()
  android.os.ParcelFileDescriptor.fromDatagramSocket()
  android.service.wallpaper.WallpaperService$Engine.isPreview()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()
  android.accessibilityservice.AccessibilityServiceInfo.loadDescription()
  android.app.Activity.isLaunchedFromBubble()
  android.app.Activity.requestDragAndDropPermissions()
  android.app.Activity.setEnterSharedElementCallback()
  android.app.Activity.setExitSharedElementCallback()
  android.app.Activity.setLocusContext()
  android.app.ActivityManager.getLauncherLargeIconSize()
  android.app.AppComponentFactory.instantiateActivity()
  android.app.AppComponentFactory.instantiateApplication()
  android.app.AppComponentFactory.instantiateProvider()
  android.app.AppComponentFactory.instantiateReceiver()
  android.app.AppComponentFactory.instantiateService()
  android.app.AppOpsManager.noteProxyOp()
  android.app.GrammaticalInflectionManager.getApplicationGrammaticalGender()
  android.app.GrammaticalInflectionManager.setRequestedApplicationGrammaticalGender()
  android.app.Notification.getLocusId()
  android.app.Notification$Builder.setLocusId()
  android.app.SharedElementCallback$OnSharedElementsReadyListener.onSharedElementsReady()
  android.content.ClipData$Item.<init>
  android.content.ClipData$Item.getTextLinks()
  android.content.ClipDescription.<init>
  android.content.Intent.getIdentifier()
  android.content.Intent.getParcelableArrayExtra()
  android.content.Intent.getSourceBounds()
  android.content.Intent.makeMainSelectorActivity()
  android.content.Intent$ShortcutIconResource.fromContext()
  android.content.pm.PackageManager.hasSigningCertificate()
  android.graphics.Bitmap.getHardwareBuffer()
  android.graphics.Color.convert()
  android.graphics.Color.getModel()
  ... and 135 more
missing-classes:
  android.service.wallpaper.WallpaperService$Engine (22)
  android.location.GnssStatus (15)
  android.service.dreams.DreamService (15)
  android.view.WindowInsetsAnimationController (10)
  android.location.GpsSatellite (9)
  android.view.FrameMetrics (9)
  android.service.wallpaper.WallpaperService (8)
  android.app.AppComponentFactory (7)
  android.icu.text.DateFormat$HourCycle (7)
  android.location.GpsStatus (4)
  android.location.GnssMeasurementsEvent$Callback (3)
  android.telephony.mbms.ServiceInfo (3)
  android.accessibilityservice.AccessibilityServiceInfo (2)
  android.app.GrammaticalInflectionManager (2)
  android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
  android.icu.text.DateTimePatternGenerator (2)
  android.location.GnssStatus$Callback (2)
  android.app.SharedElementCallback (1)
  android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
  android.content.Intent$ShortcutIconResource (1)
  android.hardware.HardwareBuffer (1)
  android.os.NetworkOnMainThreadException (1)
  android.telephony.SubscriptionManager (1)
  android.text.method.Touch (1)
  android.view.DragAndDropPermissions (1)
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  class not in rt  java/lang/instrument/Instrumentation  x1
  class not in rt  javax/microedition/khronos/egl/EGL10  x20
  class not in rt  javax/microedition/khronos/egl/EGLContext  x3
  class not in rt  javax/microedition/khronos/opengles/GL10  x9
  javax.microedition.khronos.egl.EGL10	4 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics, com.badlogic.gdx.backends.android.surfaceview.GdxEglConfigChooser, com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20
  javax.microedition.khronos.egl.EGLConfig	2 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics, com.badlogic.gdx.backends.android.surfaceview.GdxEglConfigChooser
  javax.microedition.khronos.egl.EGLContext	1 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics
  javax.microedition.khronos.opengles.GL10	1 app classes, e.g. com.badlogic.gdx.backends.android.AndroidGraphics
native:
  libgdx-box2d.so
  libgdx-freetype.so
  libgdx.so
end
```
