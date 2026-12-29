# Missing parts: Binary Eye

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

de.markusfisch.android.binaryeye 1.77.4 · converted 2026-12-29 19:59 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52601673811)

**0 Android parts called but not translated; 3 native libraries; 99.4% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## Phone-wide jobs iPhone keeps to Apple

The app keeps its other features; these jobs can't be done by any iPhone app.

- Quick settings tile: iPhone's Control Center takes no tiles from this app.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.drm.DrmManagerClient.release()` from a20.close, ol0.o
- `android.media.MediaDrm.release()` from a20.close, ol0.o
- `android.net.wifi.WifiManager.removeNetworkSuggestions()` from cv1.m, g2.b
- `android.app.Activity.requestDragAndDropPermissions()` from r7.a, r7.b
- `android.graphics.Paint.isElegantTextHeight()` from x21.hashCode, x21.toString
- `android.hardware.camera2.params.DynamicRangeProfiles.getSupportedProfiles()` from f2.j, z20.c
- `android.media.ToneGenerator.<init>` from r11.d, cu0.h
- `android.media.ToneGenerator.release()` from cu0.h, cu0.t0
- `android.net.wifi.WifiEnterpriseConfig.setAnonymousIdentity()` from up0.a, up0.b
- `android.net.wifi.WifiEnterpriseConfig.setEapMethod()` from up0.a, up0.b
- `android.net.wifi.WifiEnterpriseConfig.setIdentity()` from up0.a, up0.b
- `android.net.wifi.WifiEnterpriseConfig.setPassword()` from up0.a, up0.b
- `android.net.wifi.WifiEnterpriseConfig.setPhase2Method()` from up0.a, up0.b
- `android.view.KeyEvent.getKeyData()` from qv0.g, qv0.h
- `android.view.WindowInsets.getRoundedCorner()` from ch.l, ch.s
- `android.widget.TextView.getTextClassifier()` from h7.getTextClassifier, p8.getTextClassifier
- `android.widget.TextView.setTextClassifier()` from h7.setTextClassifier, p8.setTextClassifier
- `android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()` from ru0.b
- `android.app.Activity.onMultiWindowModeChanged()` from androidx.activity.a.onMultiWindowModeChanged
- `android.content.ClipDescription.setExtras()` from b2.m
- `android.content.Intent$ShortcutIconResource.fromContext()` from k51.onClick
- `android.content.pm.ComponentInfo.getIconResource()` from kk1.a
- `android.content.res.Resources.parseBundleExtra()` from l31.d
- `android.graphics.drawable.AnimatedStateListDrawable.addTransition()` from av0.a
- `android.graphics.drawable.Drawable.createFromXmlInner()` from bq.a
- `android.graphics.drawable.DrawableContainer$DrawableContainerState.getChild()` from ls.s
- `android.graphics.drawable.DrawableContainer$DrawableContainerState.getChildCount()` from ls.s
- `android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()` from k2.b
- `android.graphics.drawable.Icon.getResPackage()` from bs.f
- `android.graphics.drawable.Icon.getUri()` from bs.m
- `android.graphics.drawable.Icon.setTintMode()` from mh1.a
- `android.graphics.text.PositionedGlyphs.getFont()` from ch.f
- `android.graphics.text.PositionedGlyphs.glyphCount()` from ch.a
- `android.graphics.text.TextRunShaper.shapeTextRun()` from ch.g
- `android.hardware.camera2.CameraDevice.createReprocessableCaptureSession()` from jm.n
- `android.hardware.camera2.CameraDevice.createReprocessableCaptureSessionByConfigurations()` from km.n
- `android.hardware.camera2.params.DynamicRangeProfiles.getProfileCaptureRequestConstraints()` from z20.a
- `android.hardware.camera2.params.SessionConfiguration.getInputConfiguration()` from og1.e
- `android.hardware.camera2.params.SessionConfiguration.setInputConfiguration()` from og1.h
- `android.media.ImageWriter.dequeueInputImage()` from v3.c
- ... and 42 more (all in gaps.json)

## Android classes the runtime lacks

- android.net.wifi.WifiConfiguration (45)
- android.net.wifi.WifiEnterpriseConfig (11)
- android.media.ToneGenerator (8)
- android.net.wifi.WifiNetworkSuggestion$Builder (8)
- android.media.ImageWriter (5)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.net.wifi.WifiNetworkSuggestion (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.app.AppComponentFactory (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.text.TextRunShaper (1)
- android.view.PixelCopy (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)

## Native libraries

- `libimage_processing_util_jni.so`
- `libsurface_util_jni.so`
- `libzxingcpp_android.so`

```
libimage_processing_util_jni.so: code 25 KB, data 18 KB, 52 pointers, 6 exports, ADRP re-aimed 107, canary loads 0, thread pointer stubs 11, unwind table fixes 0
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 5
libsurface_util_jni.so: code 2 KB, data 2 KB, 11 pointers, 1 exports, ADRP re-aimed 11, canary loads 0, thread pointer stubs 1, unwind table fixes 0
libzxingcpp_android.so: code 1303 KB, data 59 KB, 1227 pointers, 7 exports, ADRP re-aimed 618, canary loads 0, thread pointer stubs 380, unwind table fixes 19
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
  note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 2
imports: 86 bound (58 shim), 0 missing
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Binary Eye | package de.markusfisch.android.binaryeye | version 1.77.4 | sdk 21-37
converter: 573c50866a | 2026-12-29 19:59 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52601673811
summary: 0 Android parts called but not translated; 3 native libraries; 99.4% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.drm.DrmManagerClient.release()
  android.media.MediaDrm.release()
  android.net.wifi.WifiManager.removeNetworkSuggestions()
  android.app.Activity.requestDragAndDropPermissions()
  android.graphics.Paint.isElegantTextHeight()
  android.hardware.camera2.params.DynamicRangeProfiles.getSupportedProfiles()
  android.media.ToneGenerator.<init>
  android.media.ToneGenerator.release()
  android.net.wifi.WifiEnterpriseConfig.setAnonymousIdentity()
  android.net.wifi.WifiEnterpriseConfig.setEapMethod()
  android.net.wifi.WifiEnterpriseConfig.setIdentity()
  android.net.wifi.WifiEnterpriseConfig.setPassword()
  android.net.wifi.WifiEnterpriseConfig.setPhase2Method()
  android.view.KeyEvent.getKeyData()
  android.view.WindowInsets.getRoundedCorner()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()
  android.app.Activity.onMultiWindowModeChanged()
  android.content.ClipDescription.setExtras()
  android.content.Intent$ShortcutIconResource.fromContext()
  android.content.pm.ComponentInfo.getIconResource()
  android.content.res.Resources.parseBundleExtra()
  android.graphics.drawable.AnimatedStateListDrawable.addTransition()
  android.graphics.drawable.Drawable.createFromXmlInner()
  android.graphics.drawable.DrawableContainer$DrawableContainerState.getChild()
  android.graphics.drawable.DrawableContainer$DrawableContainerState.getChildCount()
  android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()
  android.graphics.drawable.Icon.getResPackage()
  android.graphics.drawable.Icon.getUri()
  android.graphics.drawable.Icon.setTintMode()
  android.graphics.text.PositionedGlyphs.getFont()
  android.graphics.text.PositionedGlyphs.glyphCount()
  android.graphics.text.TextRunShaper.shapeTextRun()
  android.hardware.camera2.CameraDevice.createReprocessableCaptureSession()
  android.hardware.camera2.CameraDevice.createReprocessableCaptureSessionByConfigurations()
  android.hardware.camera2.params.DynamicRangeProfiles.getProfileCaptureRequestConstraints()
  android.hardware.camera2.params.SessionConfiguration.getInputConfiguration()
  android.hardware.camera2.params.SessionConfiguration.setInputConfiguration()
  android.media.ImageWriter.dequeueInputImage()
  ... and 42 more
missing-classes:
  android.net.wifi.WifiConfiguration (45)
  android.net.wifi.WifiEnterpriseConfig (11)
  android.media.ToneGenerator (8)
  android.net.wifi.WifiNetworkSuggestion$Builder (8)
  android.media.ImageWriter (5)
  android.drm.DrmManagerClient (4)
  android.media.MediaDrm (4)
  android.hardware.camera2.params.DynamicRangeProfiles (3)
  android.net.wifi.WifiNetworkSuggestion (3)
  android.view.ScrollFeedbackProvider (3)
  android.accessibilityservice.AccessibilityServiceInfo (2)
  android.graphics.drawable.AnimatedStateListDrawable (2)
  android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
  android.graphics.text.PositionedGlyphs (2)
  android.app.AppComponentFactory (1)
  android.content.Intent$ShortcutIconResource (1)
  android.graphics.text.TextRunShaper (1)
  android.view.PixelCopy (1)
  android.view.RoundedCorner (1)
  android.view.textclassifier.TextClassificationManager (1)
  android.view.textclassifier.TextClassifier (1)
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
native:
  libimage_processing_util_jni.so
  libsurface_util_jni.so
  libzxingcpp_android.so
iphone-parts:
  Share target
kept-to-apple:
  Quick settings tile
end
```
