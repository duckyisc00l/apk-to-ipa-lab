# Missing parts: Unreal USPSA Match

Stopped by: native code (Unreal) that the Linux test run can't load. Fixable: yes on iPhone where the native-code translation covers that library.

com.vagabondtours.shooter3d 1.0 · converted 2026-12-30 05:55 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689903131)

**0 Android parts called but not translated; 3 errors caught; 6 native libraries; 99.0% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Errors the runtime caught

- start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.graphics.Region.<init>` from androidx.core.graphics.RegionKt.and, androidx.core.graphics.RegionKt.minus
- `android.graphics.RegionIterator.next()` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt$iterator$1.next
- `android.graphics.drawable.Drawable.createFromXmlInner()` from androidx.appcompat.graphics.drawable.StateListDrawable.inflateChildElements, androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.parseItem
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.media.RemoteControlClient.setPlaybackState()` from android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.setPlaybackState, android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.setRccState
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer.checkOtherMembers, androidx.core.content.IntentSanitizer$Api31Impl.checkOtherMembers
- `android.content.Context.checkCallingOrSelfUriPermission()` from androidx.documentfile.provider.DocumentsContractApi19.canRead, androidx.documentfile.provider.DocumentsContractApi19.canWrite
- `android.content.res.Resources.getValue()` from com.google.android.gms.common.internal.ViewUtils.getXmlAttributeString, androidx.appcompat.widget.ResourcesWrapper.getValue
- `android.database.CursorWindow.getLong()` from com.google.android.gms.common.data.DataHolder.getBoolean, com.google.android.gms.common.data.DataHolder.getLong
- `android.graphics.Color.convert()` from androidx.core.graphics.ColorKt.convertTo, androidx.core.graphics.ColorUtils$Api26Impl.compositeColors
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.RegionIterator.<init>` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt.forEach
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.media.RemoteControlClient$MetadataEditor.putLong()` from android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.buildRccMetadata, android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi19.buildRccMetadata
- `android.service.media.MediaBrowserService$Result.detach()` from androidx.media.MediaBrowserServiceCompatApi21$ResultWrapper.detach, androidx.media.MediaBrowserServiceCompatApi26$ResultWrapper.detach
- `android.service.media.MediaBrowserService$Result.sendResult()` from androidx.media.MediaBrowserServiceCompatApi21$ResultWrapper.sendResult, androidx.media.MediaBrowserServiceCompatApi26$ResultWrapper.sendResult
- `android.view.InputDevice.getVibratorManager()` from com.epicgames.unreal.GameActivity.AndroidThunkJava_GetInputDeviceInfo, com.epicgames.unreal.GameActivity.AndroidThunkJava_SetInputDeviceVibrators
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey, androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.stop
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.getTextClassifier, androidx.appcompat.widget.AppCompatEditText.getTextClassifier
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.setTextClassifier, androidx.appcompat.widget.AppCompatEditText.setTextClassifier
- `android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities
- `android.accessibilityservice.AccessibilityServiceInfo.loadDescription()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.loadDescription
- `android.app.Activity.getMediaController()` from android.support.v4.media.session.MediaControllerCompatApi21.getMediaController
- `android.app.Activity.isLaunchedFromBubble()` from androidx.core.app.ActivityCompat$Api31Impl.isLaunchedFromBubble
- `android.app.Activity.onSaveInstanceState()` from com.epicgames.unreal.GameActivity.onSaveInstanceState
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.core.view.DragAndDropPermissionsCompat$Api24Impl.requestDragAndDropPermissions
- `android.app.Activity.setEnterSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setEnterSharedElementCallback
- `android.app.Activity.setExitSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setExitSharedElementCallback
- `android.app.Activity.setLocusContext()` from androidx.core.app.ActivityCompat$Api30Impl.setLocusContext
- `android.app.Activity.setMediaController()` from android.support.v4.media.session.MediaControllerCompatApi21.setMediaController
- `android.app.ActivityManager.getLauncherLargeIconSize()` from androidx.core.graphics.drawable.IconCompat.addToShortcutIntent
- `android.app.ActivityOptions.setPendingIntentBackgroundActivityLaunchAllowed()` from androidx.core.app.ActivityOptionsCompat$Api33Impl.setPendingIntentBackgroundActivityLaunchAllowed
- `android.app.AppComponentFactory.instantiateActivity()` from androidx.core.app.CoreComponentFactory.instantiateActivity
- `android.app.AppComponentFactory.instantiateApplication()` from androidx.core.app.CoreComponentFactory.instantiateApplication
- `android.app.AppComponentFactory.instantiateProvider()` from androidx.core.app.CoreComponentFactory.instantiateProvider
- `android.app.AppComponentFactory.instantiateReceiver()` from androidx.core.app.CoreComponentFactory.instantiateReceiver
- `android.app.AppComponentFactory.instantiateService()` from androidx.core.app.CoreComponentFactory.instantiateService
- `android.app.AppOpsManager.noteProxyOp()` from androidx.core.app.AppOpsManagerCompat$Api23Impl.noteProxyOp
- `android.app.Fragment.dump()` from com.google.android.gms.common.api.internal.zzb.dump
- ... and 234 more (all in gaps.json)

## Android classes the runtime lacks

- android.opengl.GLES31 (32)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.service.media.MediaBrowserService (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.os.ProfilingResult (8)
- android.app.AppComponentFactory (7)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.service.media.MediaBrowserService$Result (6)
- android.graphics.RegionIterator (5)
- android.database.AbstractWindowedCursor (4)
- android.location.GpsStatus (4)
- android.view.RoundedCorner (4)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.hardware.HardwareBuffer (2)
- android.icu.text.DateTimePatternGenerator (2)
- android.location.GnssStatus$Callback (2)
- android.media.MediaMetadataEditor (2)
- android.media.VolumeProvider (2)
- android.net.Proxy (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.media.browse.MediaBrowser$ItemCallback (1)
- android.media.browse.MediaBrowser$SubscriptionCallback (1)
- android.os.NetworkOnMainThreadException (1)
- android.service.media.MediaBrowserService$BrowserRoot (1)
- android.telephony.SubscriptionManager (1)
- ... and 6 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- NO HELPER  java/lang/StringBuilder.isEmpty()Z  x1
- class not in rt  java/lang/instrument/Instrumentation  x1

## Google Play services

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| One Tap / Identity sign-in | not mapped: fails cleanly | use the Google Sign-In client, which becomes Sign in with Apple |

## Native libraries

- `libGPUCounters.so`
- `libUnreal.so`
- `libheapprofd_standalone_client.so`
- `libpsoservice.so`
- `libswappy.so`
- `libvkquality.so`

```
libGPUCounters.so: code 1001 KB, data 43 KB, 2606 pointers, 3 exports, ADRP re-aimed 2597, canary loads 0, thread pointer stubs 64, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
libUnreal.so: code 194132 KB, data 20282 KB, 1372248 pointers, 28 exports, ADRP re-aimed 759304, canary loads 1898, thread pointer stubs 161290, unwind table fixes 3
  note: lookup tables of distances into the writable data (switches that pick a pointer): 1 re-aimed
  note: x18 (cleared by Apple's kernel): 3830 instructions moved to stubs that keep it per thread; 48 left as they were (newer Arm extension, never run on Apple chips); 39 left as they were (SVE/SME, never run on Apple chips); 21 left as they were (pc-relative outside the library); 58 left as they were (an instruction clang won't assemble for iOS (newer Arm extension)); 1 left as they were (it moves the stack pointer)
  note: code over 96 MB: 43594 stubs placed before it and 121526 after, within reach of their jumps
libheapprofd_standalone_client.so: code 759 KB, data 106 KB, 1710 pointers, 9 exports, ADRP re-aimed 852, canary loads 0, thread pointer stubs 679, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
libpsoservice.so: code 255 KB, data 38 KB, 1828 pointers, 387 exports, ADRP re-aimed 502, canary loads 0, thread pointer stubs 7, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
libswappy.so: code 499 KB, data 54 KB, 2162 pointers, 59 exports, ADRP re-aimed 2282, canary loads 0, thread pointer stubs 254, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
libvkquality.so: code 379 KB, data 41 KB, 2077 pointers, 728 exports, ADRP re-aimed 629, canary loads 0, thread pointer stubs 15, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
imports: 607 bound (427 shim), 46 missing: ASharedMemory_create ASharedMemory_getSize ASharedMemory_setProt _Unwind_DeleteException _Unwind_GetIP _Unwind_GetLanguageSpecificData _Unwind_GetRegionStart _Unwind_RaiseException _Unwind_Resume _Unwind_SetGR _Unwind_SetIP __memrchr_chk __system_property_read_callback __system_property_set glBindVertexBuffer glDispatchComputeIndirect glDrawArraysIndirect glDrawElementsIndirect glGetProgramResourceIndex glTexStorage2DMultisample glVertexAttribBinding glVertexAttribFormat glVertexAttribIFormat glVertexBindingDivisor msync sigqueue vkCreateDescriptorSetLayout vkCreateDevice vkCreateGraphicsPipelines vkCreatePipelineCache vkCreatePipelineLayout vkCreateRenderPass vkCreateShaderModule vkDestroyDescriptorSetLayout vkDestroyDevice vkDestroyInstance vkDestroyPipeline vkDestroyPipelineCache vkDestroyPipelineLayout vkDestroyRenderPass
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Unreal USPSA Match | package com.vagabondtours.shooter3d | version 1.0 | sdk 26-34
converter: b52d989cbc | 2026-12-30 05:55 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52689903131
summary: 0 Android parts called but not translated; 3 errors caught; 6 native libraries; 99.0% of Android uses covered
verdict: Stopped by: native code (Unreal) that the Linux test run can't load. Fixable: yes on iPhone where the native-code translation covers that library.
errors:
  start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib x3
reached-not-called:
  android.graphics.Region.<init>
  android.graphics.RegionIterator.next()
  android.graphics.drawable.Drawable.createFromXmlInner()
  android.location.GpsStatus.getSatellites()
  android.media.RemoteControlClient.setPlaybackState()
  android.content.ClipData$Item.getHtmlText()
  android.content.Context.checkCallingOrSelfUriPermission()
  android.content.res.Resources.getValue()
  android.database.CursorWindow.getLong()
  android.graphics.Color.convert()
  android.graphics.Paint.isElegantTextHeight()
  android.graphics.RegionIterator.<init>
  android.location.GpsSatellite.getPrn()
  android.media.RemoteControlClient$MetadataEditor.putLong()
  android.service.media.MediaBrowserService$Result.detach()
  android.service.media.MediaBrowserService$Result.sendResult()
  android.view.InputDevice.getVibratorManager()
  android.view.KeyEvent.getKeyData()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()
  android.accessibilityservice.AccessibilityServiceInfo.loadDescription()
  android.app.Activity.getMediaController()
  android.app.Activity.isLaunchedFromBubble()
  android.app.Activity.onSaveInstanceState()
  android.app.Activity.requestDragAndDropPermissions()
  android.app.Activity.setEnterSharedElementCallback()
  android.app.Activity.setExitSharedElementCallback()
  android.app.Activity.setLocusContext()
  android.app.Activity.setMediaController()
  android.app.ActivityManager.getLauncherLargeIconSize()
  android.app.ActivityOptions.setPendingIntentBackgroundActivityLaunchAllowed()
  android.app.AppComponentFactory.instantiateActivity()
  android.app.AppComponentFactory.instantiateApplication()
  android.app.AppComponentFactory.instantiateProvider()
  android.app.AppComponentFactory.instantiateReceiver()
  android.app.AppComponentFactory.instantiateService()
  android.app.AppOpsManager.noteProxyOp()
  android.app.Fragment.dump()
  ... and 234 more
missing-classes:
  android.opengl.GLES31 (32)
  android.media.RemoteControlClient$MetadataEditor (18)
  android.location.GnssStatus (15)
  android.media.RemoteControlClient (13)
  android.media.browse.MediaBrowser (13)
  android.icu.text.DateFormat$HourCycle (10)
  android.view.WindowInsetsAnimationController (10)
  android.service.media.MediaBrowserService (9)
  android.view.DisplayCutout$Builder (9)
  android.view.FrameMetrics (9)
  android.location.GpsSatellite (8)
  android.os.ProfilingResult (8)
  android.app.AppComponentFactory (7)
  android.media.browse.MediaBrowser$MediaItem (6)
  android.service.media.MediaBrowserService$Result (6)
  android.graphics.RegionIterator (5)
  android.database.AbstractWindowedCursor (4)
  android.location.GpsStatus (4)
  android.view.RoundedCorner (4)
  android.location.GnssMeasurementsEvent$Callback (3)
  android.telephony.mbms.ServiceInfo (3)
  android.accessibilityservice.AccessibilityServiceInfo (2)
  android.app.GrammaticalInflectionManager (2)
  android.hardware.HardwareBuffer (2)
  android.icu.text.DateTimePatternGenerator (2)
  android.location.GnssStatus$Callback (2)
  android.media.MediaMetadataEditor (2)
  android.media.VolumeProvider (2)
  android.net.Proxy (2)
  android.text.method.SingleLineTransformationMethod (2)
  ... and 16 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  NO HELPER  java/lang/StringBuilder.isEmpty()Z  x1
  class not in rt  java/lang/instrument/Instrumentation  x1
native:
  libGPUCounters.so
  libUnreal.so
  libheapprofd_standalone_client.so
  libpsoservice.so
  libswappy.so
  libvkquality.so
end
```
