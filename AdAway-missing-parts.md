# Missing parts: AdAway

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

org.adaway 6.1.4 · converted 2026-12-30 02:51 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52665886726)

**0 Android parts called but not translated; 7 native libraries; 99.7% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- VPN: an iPhone VPN (a Network Extension packet tunnel that runs the app's own VPN service; it shows in Settings > VPN). PAID ACCOUNT NEEDED: iPhone only switches it on when the IPA is signed with a paid Apple developer account whose profiles have the Network Extensions capability (packet-tunnel-provider) for the app and its .vpn extension. With a free Apple ID (SideStore, AltStore) the app installs but its VPN can't be added. VPN for some apps only (addAllowedApplication) needs a managed iPhone, so every app goes through it. iPhone stops a packet tunnel that uses much over 50 MB of memory, and the tunnel carries its own copy of the app's program (about 45 MB more in the IPA). The app can't bind to its VPN service (it runs in another process); its broadcasts come back to the app about once a second while the VPN is on. A VPN whose code is Go or C (WireGuard, OpenVPN) also needs its native library to translate.

## Phone-wide jobs iPhone keeps to Apple

The app keeps its other features; these jobs can't be done by any iPhone app.

- Quick settings tile: iPhone's Control Center takes no tiles from this app.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.view.FrameMetrics.getMetric()` from io.sentry.android.core.internal.util.SentryFrameMetricsCollector.getFrameCpuDuration, io.sentry.android.core.internal.util.SentryFrameMetricsCollector.getFrameStartTimestamp
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from io.sentry.android.core.internal.util.SentryFrameMetricsCollector$WindowFrameMetricsManager.removeOnFrameMetricsAvailableListener, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView
- `android.content.res.Resources.parseBundleExtra()` from androidx.appcompat.widget.ResourcesWrapper.parseBundleExtra, androidx.preference.PreferenceInflater.rInflate
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey, androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$501, androidx.appcompat.widget.AppCompatEditText.access$001
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$901, androidx.appcompat.widget.AppCompatEditText.access$101
- `android.app.Activity.onMultiWindowModeChanged()` from androidx.activity.ComponentActivity.onMultiWindowModeChanged
- `android.app.ActivityManager.getProcessesInErrorState()` from io.sentry.android.core.ANRWatchDog.isProcessNotResponding
- `android.app.AppComponentFactory.instantiateActivity()` from androidx.core.app.CoreComponentFactory.instantiateActivity
- `android.app.AppComponentFactory.instantiateApplication()` from androidx.core.app.CoreComponentFactory.instantiateApplication
- `android.app.AppComponentFactory.instantiateProvider()` from androidx.core.app.CoreComponentFactory.instantiateProvider
- `android.app.AppComponentFactory.instantiateReceiver()` from androidx.core.app.CoreComponentFactory.instantiateReceiver
- `android.app.AppComponentFactory.instantiateService()` from androidx.core.app.CoreComponentFactory.instantiateService
- `android.app.AppOpsManager.noteProxyOp()` from androidx.core.app.AppOpsManagerCompat$Api23Impl.noteProxyOp
- `android.app.ApplicationExitInfo.getImportance()` from io.sentry.android.core.AnrV2Integration$AnrProcessor$$ExternalSyntheticApiModelOutline0.m
- `android.app.ApplicationExitInfo.getReason()` from androidx.work.impl.utils.ForceStopRunnable$$ExternalSyntheticApiModelOutline2.m
- `android.app.ApplicationExitInfo.getTimestamp()` from androidx.work.impl.utils.ForceStopRunnable$$ExternalSyntheticApiModelOutline3.m
- `android.app.ApplicationExitInfo.getTraceInputStream()` from io.sentry.android.core.AnrV2Integration$AnrProcessor$$ExternalSyntheticApiModelOutline2.m
- `android.app.Notification$Builder.setLocusId()` from androidx.core.app.NotificationCompatBuilder$Api29Impl.setLocusId
- `android.app.SharedElementCallback$OnSharedElementsReadyListener.onSharedElementsReady()` from androidx.core.app.ActivityCompat$Api23Impl.onSharedElementsReady
- `android.content.res.Resources.getMovie()` from androidx.appcompat.widget.ResourcesWrapper.getMovie
- `android.content.res.Resources.getValue()` from androidx.appcompat.widget.ResourcesWrapper.getValue
- `android.content.res.Resources.getValueForDensity()` from androidx.appcompat.widget.ResourcesWrapper.getValueForDensity
- `android.content.res.Resources.parseBundleExtras()` from androidx.appcompat.widget.ResourcesWrapper.parseBundleExtras
- `android.database.AbstractWindowedCursor.hasWindow()` from androidx.room.util.DBUtil.query
- `android.database.Cursor.getNotificationUris()` from androidx.sqlite.db.SupportSQLiteCompat$Api29Impl.getNotificationUris
- `android.database.Cursor.setNotificationUris()` from androidx.sqlite.db.SupportSQLiteCompat$Api29Impl.setNotificationUris
- `android.graphics.Bitmap.createBitmap()` from androidx.transition.TransitionUtils$$ExternalSyntheticApiModelOutline0.m
- `android.graphics.drawable.AnimatedStateListDrawable.addTransition()` from com.google.android.material.checkbox.MaterialCheckBox.setUpDefaultButtonDrawableAnimationIfNeeded
- `android.graphics.drawable.Drawable.onLayoutDirectionChanged()` from com.google.android.material.chip.ChipDrawable.onLayoutDirectionChanged
- `android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()` from androidx.core.graphics.drawable.IconCompat$Api30Impl.createWithAdaptiveBitmapContentUri
- `android.graphics.drawable.Icon.getResPackage()` from androidx.core.graphics.drawable.IconCompat$Api28Impl.getResPackage
- `android.graphics.drawable.Icon.getUri()` from androidx.core.graphics.drawable.IconCompat$Api28Impl.getUri
- `android.graphics.drawable.Icon.setTintMode()` from androidx.core.graphics.drawable.IconCompat$Api23Impl.toIcon
- `android.os.Debug.startMethodTracingSampling()` from io.sentry.android.core.AndroidProfiler.start
- `android.security.KeyChain.createInstallIntent()` from org.adaway.util.WebServerUtils.installCertificate
- `android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress()` from androidx.emoji2.text.EmojiProcessor.handleOnKeyDown
- `android.view.DisplayCutout.<init>` from androidx.core.view.DisplayCutoutCompat$Api28Impl.createDisplayCutout
- ... and 36 more (all in gaps.json)

## Android classes the runtime lacks

- android.view.FrameMetrics (16)
- android.app.ApplicationExitInfo (5)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.ActivityManager$ProcessErrorStateInfo (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.security.KeyChain (1)
- android.view.PixelCopy (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)

## Native libraries

- `libc++_shared.so`
- `libcrypto.so`
- `libsentry-android.so`
- `libsentry.so`
- `libssl.so`
- `libtcpdump_exec.so`
- `libwebserver_exec.so`

## iPhone build

IPA built.

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 0 failed
    app: com.duckyisc00l.adaway (AdAway)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.adaway: 38025
    launched (try 1)
    ## input steps
    input tool: axe v2.4.1-dirty
    screen: 375x667 points (steps may give X and Y in points or as 50%)
    shot welcome
    tap 74% 66%
    shot after-vpn-pick
    swipe 90%,50% -> 10%,50%
    shot page-2
    swipe 90%,50% -> 10%,50%

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: AdAway | package org.adaway | version 6.1.4 | sdk 26-33
converter: 87e7c62e9a | 2026-12-30 02:51 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52665886726
summary: 0 Android parts called but not translated; 7 native libraries; 99.7% of Android uses covered; IPA built
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.view.FrameMetrics.getMetric()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.app.Activity.requestDragAndDropPermissions()
  android.content.res.Resources.parseBundleExtra()
  android.graphics.Paint.isElegantTextHeight()
  android.view.KeyEvent.getKeyData()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.app.Activity.onMultiWindowModeChanged()
  android.app.ActivityManager.getProcessesInErrorState()
  android.app.AppComponentFactory.instantiateActivity()
  android.app.AppComponentFactory.instantiateApplication()
  android.app.AppComponentFactory.instantiateProvider()
  android.app.AppComponentFactory.instantiateReceiver()
  android.app.AppComponentFactory.instantiateService()
  android.app.AppOpsManager.noteProxyOp()
  android.app.ApplicationExitInfo.getImportance()
  android.app.ApplicationExitInfo.getReason()
  android.app.ApplicationExitInfo.getTimestamp()
  android.app.ApplicationExitInfo.getTraceInputStream()
  android.app.Notification$Builder.setLocusId()
  android.app.SharedElementCallback$OnSharedElementsReadyListener.onSharedElementsReady()
  android.content.res.Resources.getMovie()
  android.content.res.Resources.getValue()
  android.content.res.Resources.getValueForDensity()
  android.content.res.Resources.parseBundleExtras()
  android.database.AbstractWindowedCursor.hasWindow()
  android.database.Cursor.getNotificationUris()
  android.database.Cursor.setNotificationUris()
  android.graphics.Bitmap.createBitmap()
  android.graphics.drawable.AnimatedStateListDrawable.addTransition()
  android.graphics.drawable.Drawable.onLayoutDirectionChanged()
  android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()
  android.graphics.drawable.Icon.getResPackage()
  android.graphics.drawable.Icon.getUri()
  android.graphics.drawable.Icon.setTintMode()
  android.os.Debug.startMethodTracingSampling()
  android.security.KeyChain.createInstallIntent()
  android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress()
  android.view.DisplayCutout.<init>
  ... and 36 more
missing-classes:
  android.view.FrameMetrics (16)
  android.app.ApplicationExitInfo (5)
  android.database.AbstractWindowedCursor (2)
  android.graphics.drawable.AnimatedStateListDrawable (2)
  android.app.ActivityManager$ProcessErrorStateInfo (1)
  android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
  android.security.KeyChain (1)
  android.view.PixelCopy (1)
  android.view.textclassifier.TextClassificationManager (1)
  android.view.textclassifier.TextClassifier (1)
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
native:
  libc++_shared.so
  libcrypto.so
  libsentry-android.so
  libsentry.so
  libssl.so
  libtcpdump_exec.so
  libwebserver_exec.so
iphone-parts:
  VPN
kept-to-apple:
  Quick settings tile
end
```
