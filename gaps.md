# Missing parts: Amethyst

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

com.vitorpamplona.amethyst 1.22.2 · converted 2026-12-28 16:38 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52336890046)

**0 Android parts called but not translated; 9 native libraries; 97.0% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## Phone-wide jobs iPhone keeps to Apple

The app keeps its other features; these jobs can't be done by any iPhone app.

- Reading other apps' notifications: not allowed on iPhone.
- Quick settings tile: iPhone's Control Center takes no tiles from this app.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.graphics.Movie.height()` from no8.W, quf.b
- `android.graphics.Movie.width()` from no8.W, quf.b
- `android.health.connect.datatypes.Record.getMetadata()` from kxk.f, kxk.g
- `android.media.AudioManager.setBluetoothScoOn()` from rr3.a, as3.w
- `android.media.MediaDrm.release()` from jdp.close, jdp.k
- `android.media.MediaMuxer.<init>` from no8.W, l6r.f
- `android.media.MediaMuxer.addTrack()` from ng8.C, ng8.m0
- `android.media.MediaMuxer.release()` from no8.W, l6r.f
- `android.media.MediaMuxer.start()` from ng8.C, no8.c0
- `android.media.MediaMuxer.stop()` from no8.W, l6r.f
- `android.media.MediaMuxer.writeSampleData()` from ng8.C, no8.c0
- `android.opengl.GLException.<init>` from org.webrtc.EglBase14Impl.createEglContext, org.webrtc.EglBase14Impl.createSurfaceInternal
- `android.view.View.dispatchGenericMotionEvent()` from pl8.run, tt0.dispatchGenericMotionEvent
- `android.view.View.getKeepScreenOn()` from nja.c, sk.dispose
- `android.app.PictureInPictureParams$Builder.setActions()` from com.vitorpamplona.amethyst.ui.call.CallActivity.w, com.vitorpamplona.amethyst.ui.screen.loggedIn.nests.room.activity.NestActivity.v
- `android.app.RemoteAction.<init>` from com.vitorpamplona.amethyst.ui.call.CallActivity.w, com.vitorpamplona.amethyst.ui.screen.loggedIn.nests.room.activity.NestActivity.v
- `android.media.audiofx.AcousticEchoCanceler.create()` from i93.u, org.webrtc.audio.WebRtcAudioEffects.enable
- `android.media.audiofx.NoiseSuppressor.create()` from i93.u, org.webrtc.audio.WebRtcAudioEffects.enable
- `android.view.DragEvent.getClipDescription()` from bvk.W0, gpp.W0
- `android.view.View.getClipToOutline()` from tcb.R, tcb.g
- `android.view.View.getRootSurfaceControl()` from ejj.w, r2n.h
- `android.view.textclassifier.TextClassification.getIntent()` from cfn.f, o11.onMenuItemClick
- `android.view.textclassifier.TextClassification.getLabel()` from p11.a, lfj.a
- `android.webkit.RenderProcessGoneDetail.didCrash()` from x53.onRenderProcessGone, nqg.onRenderProcessGone
- `android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()` from erd.c, erd.d
- `android.app.Activity.requestDragAndDropPermissions()` from dr9.s, m81.onDragEvent
- `android.app.Notification$ProgressStyle.addProgressPoint()` from yvh.a, xvh.d
- `android.app.Notification$ProgressStyle.addProgressSegment()` from yvh.b, xvh.e
- `android.app.PictureInPictureParams$Builder.setSourceRectHint()` from cnb.M, e0.n
- `android.app.RemoteAction.getActionIntent()` from bvp.onMenuItemClick, kmo.a
- `android.app.RemoteAction.getTitle()` from p11.a, fzn.n
- `android.content.Context.sendBroadcast()` from dtl.D, dtl.y
- `android.graphics.Movie.duration()` from no8.W, quf.draw
- `android.graphics.Movie.isOpaque()` from quf.getOpacity, wga.a
- `android.graphics.Movie.setTime()` from no8.W, quf.draw
- `android.graphics.Paint.getTextRunCursor()` from p34.b, p34.x
- `android.graphics.Paint.isElegantTextHeight()` from ewj.hashCode, ewj.toString
- `android.hardware.camera2.params.DynamicRangeProfiles.getSupportedProfiles()` from f5.q, ni8.a
- `android.health.connect.datatypes.Device$Builder.build()` from v4.q, v4.u
- `android.health.connect.datatypes.units.Energy.getInCalories()` from wxk.a, qrq.b
- ... and 260 more (all in gaps.json)

## Android classes the runtime lacks

- android.health.connect.datatypes.NutritionRecord (87)
- android.health.connect.datatypes.NutritionRecord$Builder (45)
- android.media.MediaMuxer (39)
- android.media.MediaDrm (37)
- android.opengl.GLException (19)
- android.graphics.Movie (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.ImageWriter (13)
- android.os.SharedMemory (13)
- android.app.RemoteAction (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.view.textclassifier.TextClassification (12)
- android.app.Notification$ProgressStyle (11)
- android.health.connect.datatypes.BloodPressureRecord (11)
- android.health.connect.datatypes.ExerciseSessionRecord (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.health.connect.datatypes.Metadata$Builder (8)
- android.media.EncoderProfiles (8)
- android.media.projection.MediaProjection (8)
- android.health.connect.ReadRecordsRequestUsingFilters$Builder (7)
- android.health.connect.datatypes.ExerciseSessionRecord$Builder (7)
- android.health.connect.datatypes.PlannedExerciseSessionRecord (7)
- android.health.connect.datatypes.SkinTemperatureRecord (7)
- android.widget.Magnifier$Builder (7)
- android.window.SurfaceSyncGroup (7)
- android.hardware.camera2.CameraExtensionCharacteristics (6)
- android.health.connect.datatypes.Device$Builder (6)
- android.health.connect.datatypes.HeartRateRecord (6)
- android.health.connect.datatypes.Metadata (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.notification.NotificationListenerService (6)
- android.view.SurfaceControlViewHost (6)
- android.graphics.BitmapRegionDecoder (5)
- ... and 231 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- NO HELPER  java/nio/channels/DatagramChannel.bind(Ljava/net/SocketAddress;)Ljava/nio/channels/DatagramChannel;  x1
- NO HELPER  java/nio/channels/DatagramChannel.setOption(Ljava/net/SocketOption;Ljava/lang/Object;)Ljava/nio/channels/DatagramChannel;  x3
- class not in rt  javax/microedition/khronos/egl/EGL10  x45
- class not in rt  javax/microedition/khronos/egl/EGLContext  x2
- java.nio.file.Files	1 app classes, e.g. bq9

## Native libraries

- `libandroidx.graphics.path.so`
- `libarti_android.so`
- `libdatastore_shared_counter.so`
- `libimage_processing_util_jni.so`
- `libjingle_peerconnection_so.so`
- `libsecp256k1-jni.so`
- `libsqliteJni.so`
- `libsurface_util_jni.so`
- `libzxingcpp_android.so`

```
libandroidx.graphics.path.so: code 6 KB, data 19 KB, 56 pointers, 1 exports, ADRP re-aimed 12, canary loads 0, thread pointer stubs 6, unwind table fixes 0
libarti_android.so: code 5062 KB, data 278 KB, 13593 pointers, 8 exports, ADRP re-aimed 6940, canary loads 0, thread pointer stubs 0, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 4 instructions moved to stubs that keep it per thread
libdatastore_shared_counter.so: code 23 KB, data 20 KB, 23 pointers, 11 exports, ADRP re-aimed 29, canary loads 2, thread pointer stubs 0, unwind table fixes 0
libimage_processing_util_jni.so: code 28 KB, data 17 KB, 61 pointers, 8 exports, ADRP re-aimed 96, canary loads 0, thread pointer stubs 12, unwind table fixes 0
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 4
libjingle_peerconnection_so.so: code 11134 KB, data 704 KB, 10085 pointers, 222 exports, ADRP re-aimed 10173, canary loads 0, thread pointer stubs 1081, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 4 instructions moved to stubs that keep it per thread
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 41
libsecp256k1-jni.so: code 1371 KB, data 8 KB, 74 pointers, 122 exports, ADRP re-aimed 74, canary loads 0, thread pointer stubs 134, unwind table fixes 0
libsqliteJni.so: code 1027 KB, data 47 KB, 1796 pointers, 291 exports, ADRP re-aimed 754, canary loads 0, thread pointer stubs 0, unwind table fixes 0
libsurface_util_jni.so: code 2 KB, data 4 KB, 12 pointers, 1 exports, ADRP re-aimed 10, canary loads 0, thread pointer stubs 1, unwind table fixes 0
libzxingcpp_android.so: code 1594 KB, data 77 KB, 2995 pointers, 2039 exports, ADRP re-aimed 1952, canary loads 0, thread pointer stubs 671, unwind table fixes 12
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
imports: 333 bound (194 shim), 0 missing
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Amethyst | package com.vitorpamplona.amethyst | version 1.22.2 | sdk 26-37
converter: a2fb370154 | 2026-12-28 16:38 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52336890046
summary: 0 Android parts called but not translated; 9 native libraries; 97.0% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.graphics.Movie.height()
  android.graphics.Movie.width()
  android.health.connect.datatypes.Record.getMetadata()
  android.media.AudioManager.setBluetoothScoOn()
  android.media.MediaDrm.release()
  android.media.MediaMuxer.<init>
  android.media.MediaMuxer.addTrack()
  android.media.MediaMuxer.release()
  android.media.MediaMuxer.start()
  android.media.MediaMuxer.stop()
  android.media.MediaMuxer.writeSampleData()
  android.opengl.GLException.<init>
  android.view.View.dispatchGenericMotionEvent()
  android.view.View.getKeepScreenOn()
  android.app.PictureInPictureParams$Builder.setActions()
  android.app.RemoteAction.<init>
  android.media.audiofx.AcousticEchoCanceler.create()
  android.media.audiofx.NoiseSuppressor.create()
  android.view.DragEvent.getClipDescription()
  android.view.View.getClipToOutline()
  android.view.View.getRootSurfaceControl()
  android.view.textclassifier.TextClassification.getIntent()
  android.view.textclassifier.TextClassification.getLabel()
  android.webkit.RenderProcessGoneDetail.didCrash()
  android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()
  android.app.Activity.requestDragAndDropPermissions()
  android.app.Notification$ProgressStyle.addProgressPoint()
  android.app.Notification$ProgressStyle.addProgressSegment()
  android.app.PictureInPictureParams$Builder.setSourceRectHint()
  android.app.RemoteAction.getActionIntent()
  android.app.RemoteAction.getTitle()
  android.content.Context.sendBroadcast()
  android.graphics.Movie.duration()
  android.graphics.Movie.isOpaque()
  android.graphics.Movie.setTime()
  android.graphics.Paint.getTextRunCursor()
  android.graphics.Paint.isElegantTextHeight()
  android.hardware.camera2.params.DynamicRangeProfiles.getSupportedProfiles()
  android.health.connect.datatypes.Device$Builder.build()
  android.health.connect.datatypes.units.Energy.getInCalories()
  ... and 260 more
missing-classes:
  android.health.connect.datatypes.NutritionRecord (87)
  android.health.connect.datatypes.NutritionRecord$Builder (45)
  android.media.MediaMuxer (39)
  android.media.MediaDrm (37)
  android.opengl.GLException (19)
  android.graphics.Movie (18)
  android.media.EncoderProfiles$VideoProfile (17)
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.media.AudioRecordingConfiguration (16)
  android.hardware.biometrics.BiometricPrompt$CryptoObject (14)
  android.media.metrics.PlaybackMetrics$Builder (14)
  android.media.ImageWriter (13)
  android.os.SharedMemory (13)
  android.app.RemoteAction (12)
  android.media.EncoderProfiles$AudioProfile (12)
  android.view.textclassifier.TextClassification (12)
  android.app.Notification$ProgressStyle (11)
  android.health.connect.datatypes.BloodPressureRecord (11)
  android.health.connect.datatypes.ExerciseSessionRecord (10)
  android.widget.Magnifier (10)
  android.hardware.biometrics.BiometricPrompt$Builder (8)
  android.health.connect.datatypes.Metadata$Builder (8)
  android.media.EncoderProfiles (8)
  android.media.projection.MediaProjection (8)
  android.health.connect.ReadRecordsRequestUsingFilters$Builder (7)
  android.health.connect.datatypes.ExerciseSessionRecord$Builder (7)
  android.health.connect.datatypes.PlannedExerciseSessionRecord (7)
  android.health.connect.datatypes.SkinTemperatureRecord (7)
  android.widget.Magnifier$Builder (7)
  android.window.SurfaceSyncGroup (7)
  ... and 241 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  NO HELPER  java/nio/channels/DatagramChannel.bind(Ljava/net/SocketAddress;)Ljava/nio/channels/DatagramChannel;  x1
  NO HELPER  java/nio/channels/DatagramChannel.setOption(Ljava/net/SocketOption;Ljava/lang/Object;)Ljava/nio/channels/DatagramChannel;  x3
  class not in rt  javax/microedition/khronos/egl/EGL10  x45
  class not in rt  javax/microedition/khronos/egl/EGLContext  x2
  java.nio.file.Files	1 app classes, e.g. bq9
native:
  libandroidx.graphics.path.so
  libarti_android.so
  libdatastore_shared_counter.so
  libimage_processing_util_jni.so
  libjingle_peerconnection_so.so
  libsecp256k1-jni.so
  libsqliteJni.so
  libsurface_util_jni.so
  libzxingcpp_android.so
iphone-parts:
  Share target
kept-to-apple:
  Reading other apps' notifications
  Quick settings tile
end
```
