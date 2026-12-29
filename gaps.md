# Missing parts: Kore

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

org.xbmc.kore v3.1.0 · converted 2026-12-29 20:04 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52602586913)

**0 Android parts called but not translated; 99.8% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView
- `android.content.res.Resources.parseBundleExtra()` from androidx.appcompat.widget.ResourcesWrapper.parseBundleExtra, androidx.preference.PreferenceInflater.rInflate
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.media.browse.MediaBrowser.getSessionToken()` from android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21.getSessionToken, android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21.onConnected
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey, androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$501, androidx.appcompat.widget.AppCompatEditText.access$001
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$901, androidx.appcompat.widget.AppCompatEditText.access$101
- `android.app.Activity.onMultiWindowModeChanged()` from androidx.activity.ComponentActivity.onMultiWindowModeChanged
- `android.app.AppComponentFactory.instantiateActivity()` from androidx.core.app.CoreComponentFactory.instantiateActivity
- `android.app.AppComponentFactory.instantiateApplication()` from androidx.core.app.CoreComponentFactory.instantiateApplication
- `android.app.AppComponentFactory.instantiateProvider()` from androidx.core.app.CoreComponentFactory.instantiateProvider
- `android.app.AppComponentFactory.instantiateReceiver()` from androidx.core.app.CoreComponentFactory.instantiateReceiver
- `android.app.AppComponentFactory.instantiateService()` from androidx.core.app.CoreComponentFactory.instantiateService
- `android.app.AppOpsManager.noteProxyOp()` from androidx.core.app.AppOpsManagerCompat$Api23Impl.noteProxyOp
- `android.app.Notification$Builder.setLocusId()` from androidx.core.app.NotificationCompatBuilder$$ExternalSyntheticApiModelOutline9.m
- `android.app.SharedElementCallback$OnSharedElementsReadyListener.onSharedElementsReady()` from androidx.core.app.ActivityCompat$Api23Impl.onSharedElementsReady
- `android.content.pm.ComponentInfo.getIconResource()` from androidx.appcompat.widget.SuggestionsAdapter.getActivityIcon
- `android.content.res.Resources.addLoaders()` from com.google.android.material.color.ResourcesLoaderUtils$$ExternalSyntheticApiModelOutline0.m
- `android.content.res.Resources.getMovie()` from androidx.appcompat.widget.ResourcesWrapper.getMovie
- `android.content.res.Resources.getValue()` from androidx.appcompat.widget.ResourcesWrapper.getValue
- `android.content.res.Resources.getValueForDensity()` from androidx.appcompat.resources.Compatibility$Api15Impl.getValueForDensity
- `android.content.res.Resources.parseBundleExtras()` from androidx.appcompat.widget.ResourcesWrapper.parseBundleExtras
- `android.content.res.loader.ResourcesLoader.addProvider()` from com.google.android.material.color.ColorResourcesLoaderCreator$$ExternalSyntheticApiModelOutline4.m
- `android.content.res.loader.ResourcesProvider.loadFromTable()` from com.google.android.material.color.ColorResourcesLoaderCreator$$ExternalSyntheticApiModelOutline3.m
- `android.graphics.Bitmap.createBitmap()` from androidx.transition.TransitionUtils$$ExternalSyntheticApiModelOutline0.m
- `android.graphics.drawable.AnimatedStateListDrawable.addTransition()` from com.google.android.material.checkbox.MaterialCheckBox.setUpDefaultButtonDrawableAnimationIfNeeded
- `android.graphics.drawable.ColorStateListDrawable.getColorStateList()` from com.google.android.material.appbar.AppBarLayout$DrawableHelperV29$$ExternalSyntheticApiModelOutline2.m
- `android.graphics.drawable.Drawable.onLayoutDirectionChanged()` from com.google.android.material.chip.ChipDrawable.onLayoutDirectionChanged
- `android.graphics.drawable.DrawableContainer$DrawableContainerState.getChild()` from androidx.core.graphics.drawable.DrawableCompat$Api19Impl.getChild
- `android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()` from androidx.core.graphics.drawable.IconCompat$Api30Impl.createWithAdaptiveBitmapContentUri
- `android.graphics.drawable.Icon.getResPackage()` from androidx.core.graphics.drawable.IconCompat$Api28Impl.getResPackage
- `android.graphics.drawable.Icon.getUri()` from androidx.core.graphics.drawable.IconCompat$Api28Impl.getUri
- `android.graphics.drawable.Icon.setTintMode()` from androidx.core.graphics.drawable.IconCompat$Api23Impl.toIcon
- `android.media.VolumeProvider.<init>` from androidx.media.VolumeProviderCompat$2.<init>
- `android.media.VolumeProvider.<init>` from androidx.media.VolumeProviderCompat$1.<init>
- `android.media.VolumeProvider.setCurrentVolume()` from androidx.media.VolumeProviderCompat$Api21Impl.setCurrentVolume
- `android.media.browse.MediaBrowser.<init>` from android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21.<init>
- `android.media.browse.MediaBrowser.connect()` from android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21.connect
- `android.media.browse.MediaBrowser.disconnect()` from android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21.disconnect
- `android.media.browse.MediaBrowser.getExtras()` from android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21.onConnected
- ... and 49 more (all in gaps.json)

## Android classes the runtime lacks

- android.media.browse.MediaBrowser (6)
- android.media.VolumeProvider (3)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Java parts missing on iPhone

- class not in rt  javax/jmdns/JmDNS  x4
- class not in rt  javax/jmdns/NetworkTopologyDiscovery  x1
- class not in rt  javax/jmdns/NetworkTopologyDiscovery$Factory  x2
- class not in rt  javax/jmdns/ServiceEvent  x33
- class not in rt  javax/jmdns/ServiceInfo  x56
- class not in rt  javax/jmdns/ServiceInfo$Fields  x5
- class not in rt  javax/jmdns/ServiceListener  x4
- class not in rt  javax/jmdns/impl/DNSCache  x31
- class not in rt  javax/jmdns/impl/DNSEntry  x169
- class not in rt  javax/jmdns/impl/DNSIncoming  x27
- class not in rt  javax/jmdns/impl/DNSIncoming$MessageInputStream  x44
- class not in rt  javax/jmdns/impl/DNSListener  x2
- class not in rt  javax/jmdns/impl/DNSMessage  x109
- class not in rt  javax/jmdns/impl/DNSOutgoing  x33
- class not in rt  javax/jmdns/impl/DNSOutgoing$MessageOutputStream  x58
- class not in rt  javax/jmdns/impl/DNSQuestion  x26
- class not in rt  javax/jmdns/impl/DNSQuestion$AllRecords  x1
- class not in rt  javax/jmdns/impl/DNSQuestion$DNS4Address  x1
- class not in rt  javax/jmdns/impl/DNSQuestion$DNS6Address  x2
- class not in rt  javax/jmdns/impl/DNSQuestion$HostInformation  x1
- class not in rt  javax/jmdns/impl/DNSQuestion$Pointer  x3
- class not in rt  javax/jmdns/impl/DNSQuestion$Service  x1
- class not in rt  javax/jmdns/impl/DNSQuestion$Text  x1
- class not in rt  javax/jmdns/impl/DNSRecord  x53
- class not in rt  javax/jmdns/impl/DNSRecord$Address  x22
- class not in rt  javax/jmdns/impl/DNSRecord$HostInformation  x2
- class not in rt  javax/jmdns/impl/DNSRecord$IPv4Address  x2
- class not in rt  javax/jmdns/impl/DNSRecord$IPv6Address  x2
- class not in rt  javax/jmdns/impl/DNSRecord$Pointer  x15
- class not in rt  javax/jmdns/impl/DNSRecord$Service  x14
- class not in rt  javax/jmdns/impl/DNSRecord$Text  x4
- class not in rt  javax/jmdns/impl/DNSStatefulObject  x1
- class not in rt  javax/jmdns/impl/DNSStatefulObject$DNSStatefulObjectSemaphore  x7
- class not in rt  javax/jmdns/impl/DNSStatefulObject$DefaultImplementation  x55
- class not in rt  javax/jmdns/impl/DNSTaskStarter  x12
- class not in rt  javax/jmdns/impl/DNSTaskStarter$DNSTaskStarterImpl  x1
- class not in rt  javax/jmdns/impl/DNSTaskStarter$DNSTaskStarterImpl$StarterTimer  x2
- class not in rt  javax/jmdns/impl/DNSTaskStarter$Factory  x28
- class not in rt  javax/jmdns/impl/HostInfo  x97
- class not in rt  javax/jmdns/impl/HostInfo$HostInfoState  x1
- ... and 97 more (all in gaps.json)

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Kore | package org.xbmc.kore | version v3.1.0 | sdk 24-34
converter: 65847d33fe | 2026-12-29 20:04 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52602586913
summary: 0 Android parts called but not translated; 99.8% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.app.Activity.requestDragAndDropPermissions()
  android.content.res.Resources.parseBundleExtra()
  android.graphics.Paint.isElegantTextHeight()
  android.media.browse.MediaBrowser.getSessionToken()
  android.view.KeyEvent.getKeyData()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.app.Activity.onMultiWindowModeChanged()
  android.app.AppComponentFactory.instantiateActivity()
  android.app.AppComponentFactory.instantiateApplication()
  android.app.AppComponentFactory.instantiateProvider()
  android.app.AppComponentFactory.instantiateReceiver()
  android.app.AppComponentFactory.instantiateService()
  android.app.AppOpsManager.noteProxyOp()
  android.app.Notification$Builder.setLocusId()
  android.app.SharedElementCallback$OnSharedElementsReadyListener.onSharedElementsReady()
  android.content.pm.ComponentInfo.getIconResource()
  android.content.res.Resources.addLoaders()
  android.content.res.Resources.getMovie()
  android.content.res.Resources.getValue()
  android.content.res.Resources.getValueForDensity()
  android.content.res.Resources.parseBundleExtras()
  android.content.res.loader.ResourcesLoader.addProvider()
  android.content.res.loader.ResourcesProvider.loadFromTable()
  android.graphics.Bitmap.createBitmap()
  android.graphics.drawable.AnimatedStateListDrawable.addTransition()
  android.graphics.drawable.ColorStateListDrawable.getColorStateList()
  android.graphics.drawable.Drawable.onLayoutDirectionChanged()
  android.graphics.drawable.DrawableContainer$DrawableContainerState.getChild()
  android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()
  android.graphics.drawable.Icon.getResPackage()
  android.graphics.drawable.Icon.getUri()
  android.graphics.drawable.Icon.setTintMode()
  android.media.VolumeProvider.<init>
  android.media.VolumeProvider.<init>
  android.media.VolumeProvider.setCurrentVolume()
  android.media.browse.MediaBrowser.<init>
  android.media.browse.MediaBrowser.connect()
  android.media.browse.MediaBrowser.disconnect()
  android.media.browse.MediaBrowser.getExtras()
  ... and 49 more
missing-classes:
  android.media.browse.MediaBrowser (6)
  android.media.VolumeProvider (3)
  android.content.res.loader.ResourcesLoader (2)
  android.graphics.drawable.AnimatedStateListDrawable (2)
  android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
  android.content.res.loader.ResourcesProvider (1)
  android.graphics.drawable.ColorStateListDrawable (1)
  android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
  android.media.browse.MediaBrowser$ConnectionCallback (1)
  android.view.RoundedCorner (1)
  android.view.textclassifier.TextClassificationManager (1)
  android.view.textclassifier.TextClassifier (1)
java:
  class not in rt  javax/jmdns/JmDNS  x4
  class not in rt  javax/jmdns/NetworkTopologyDiscovery  x1
  class not in rt  javax/jmdns/NetworkTopologyDiscovery$Factory  x2
  class not in rt  javax/jmdns/ServiceEvent  x33
  class not in rt  javax/jmdns/ServiceInfo  x56
  class not in rt  javax/jmdns/ServiceInfo$Fields  x5
  class not in rt  javax/jmdns/ServiceListener  x4
  class not in rt  javax/jmdns/impl/DNSCache  x31
  class not in rt  javax/jmdns/impl/DNSEntry  x169
  class not in rt  javax/jmdns/impl/DNSIncoming  x27
  class not in rt  javax/jmdns/impl/DNSIncoming$MessageInputStream  x44
  class not in rt  javax/jmdns/impl/DNSListener  x2
  class not in rt  javax/jmdns/impl/DNSMessage  x109
  class not in rt  javax/jmdns/impl/DNSOutgoing  x33
  class not in rt  javax/jmdns/impl/DNSOutgoing$MessageOutputStream  x58
  class not in rt  javax/jmdns/impl/DNSQuestion  x26
  class not in rt  javax/jmdns/impl/DNSQuestion$AllRecords  x1
  class not in rt  javax/jmdns/impl/DNSQuestion$DNS4Address  x1
  class not in rt  javax/jmdns/impl/DNSQuestion$DNS6Address  x2
  class not in rt  javax/jmdns/impl/DNSQuestion$HostInformation  x1
  class not in rt  javax/jmdns/impl/DNSQuestion$Pointer  x3
  class not in rt  javax/jmdns/impl/DNSQuestion$Service  x1
  class not in rt  javax/jmdns/impl/DNSQuestion$Text  x1
  class not in rt  javax/jmdns/impl/DNSRecord  x53
  class not in rt  javax/jmdns/impl/DNSRecord$Address  x22
  ... and 112 more
iphone-parts:
  Share target
end
```
