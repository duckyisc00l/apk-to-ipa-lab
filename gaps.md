# Missing parts: Auxio

org.oxycblt.auxio 4.1.5 · converted 2026-12-15 01:41 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49440236443)

**4 Android parts called but not translated; AI skipped; 2 native libraries; 99.4% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## AI fill-in

Not used: skipped, no API key: add the repository secret AI_API_KEY (claude).

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `android.service.media.MediaBrowserService.<init>` (2x)
- `android.content.Context.registerDeviceIdChangeListener()` (2x)
- `android.service.media.MediaBrowserService.setSessionToken()` (2x)
- `android.service.media.MediaBrowserService.notifyChildrenChanged()` (2x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.transition.Transition.addListener()` from androidx.fragment.app.FragmentTransitionCompat21.scheduleHideFragmentView, androidx.fragment.app.FragmentTransitionCompat21.scheduleRemoveTargets
- `android.media.MediaDrm.release()` from kotlin.ExceptionsKt.closeFinally, androidx.fragment.app.FragmentManager.dispatchDestroy
- `android.transition.Transition.addTarget()` from androidx.fragment.app.FragmentTransitionCompat21.addTarget, androidx.fragment.app.FragmentTransitionCompat21.addTargets
- `android.transition.Transition.removeListener()` from androidx.fragment.app.FragmentTransitionCompat21$3.onTransitionEnd, androidx.fragment.app.FragmentTransitionCompat21$2.onTransitionEnd
- `android.view.RoundedCorner.getRadius()` from com.google.android.material.bottomsheet.BottomSheetBehavior.calculateInterpolationWithCornersRemoved$1, com.google.android.material.bottomsheet.BackportBottomSheetBehavior.calculateInterpolationWithCornersRemoved
- `android.view.inputmethod.InputConnectionWrapper.<init>` from androidx.emoji2.viewsintegration.EmojiInputConnection.<init>, androidx.core.view.inputmethod.InputConnectionCompat$1.<init>
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.media.AudioTrack.isDirectPlaybackSupported()` from coil3.decode.StaticImageDecoderKt.getDirectPlaybackSupportedEncodings, coil3.decode.StaticImageDecoderKt.getMaxSupportedChannelCountForPassthrough
- `android.media.LoudnessCodecController.addMediaCodec()` from androidx.media3.exoplayer.mediacodec.LoudnessCodecController.addMediaCodec, androidx.media3.exoplayer.mediacodec.LoudnessCodecController.setAudioSessionId
- `android.media.MediaCodec.subscribeToVendorParameters()` from androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter.subscribeToVendorParameters, androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter.subscribeToVendorParameters
- `android.media.MediaCodec.unsubscribeFromVendorParameters()` from androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter.unsubscribeFromVendorParameters, androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter.unsubscribeFromVendorParameters
- `android.transition.Transition.getTargets()` from androidx.fragment.app.FragmentTransitionCompat21.addTargets, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- `android.transition.TransitionSet.addTransition()` from androidx.fragment.app.FragmentTransitionCompat21.mergeTransitionsInSequence, androidx.fragment.app.FragmentTransitionCompat21.mergeTransitionsTogether
- `android.transition.TransitionSet.getTransitionAt()` from androidx.fragment.app.FragmentTransitionCompat21.addTargets, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- `android.transition.TransitionSet.getTransitionCount()` from androidx.fragment.app.FragmentTransitionCompat21.addTargets, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey, androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey
- `android.view.ViewParent.requestSendAccessibilityEvent()` from com.google.android.material.slider.BaseSlider.snapThumbToValue, androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView
- `android.view.WindowInsets.getRoundedCorner()` from com.google.android.material.bottomsheet.BottomSheetBehavior.calculateInterpolationWithCornersRemoved$1, com.google.android.material.bottomsheet.BackportBottomSheetBehavior.calculateInterpolationWithCornersRemoved
- `android.widget.RemoteViews.setContentDescription()` from org.oxycblt.auxio.widgets.WidgetProvider.setupCover, org.oxycblt.auxio.widgets.WidgetProvider.update
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatEditText.getTextClassifier, androidx.appcompat.widget.AppCompatTextView.getTextClassifier
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatEditText.setTextClassifier, androidx.appcompat.widget.AppCompatTextView.setTextClassifier
- `android.window.BackEvent.getFrameTimeMillis()` from androidx.navigationevent.NavigationEvent_androidKt.NavigationEvent, androidx.activity.BackEventCompat.<init>
- `android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()` from com.google.android.material.textfield.MaterialAutoCompleteTextView.isPopupRequired
- `android.animation.LayoutTransition.isChangingLayout()` from androidx.viewpager2.widget.AnimateLayoutChangeDetector.hasRunningChangingLayoutTransition
- `android.animation.ObjectAnimator.ofObject()` from androidx.transition.ObjectAnimatorUtils$Api21Impl.ofObject
- `android.app.Activity.onMultiWindowModeChanged()` from androidx.activity.ComponentActivity.onMultiWindowModeChanged
- `android.app.Activity.onPictureInPictureModeChanged()` from androidx.activity.ComponentActivity.onPictureInPictureModeChanged
- `android.app.Activity.onPictureInPictureUiStateChanged()` from androidx.activity.ComponentActivity.onPictureInPictureUiStateChanged
- `android.app.Notification$Builder.setShortCriticalText()` from androidx.core.app.NotificationCompatBuilder$Api36Impl.setShortCriticalText
- `android.app.PictureInPictureUiState.isStashed()` from androidx.core.app.PictureInPictureUiStateCompat$Companion.fromPictureInPictureUiState
- `android.app.PictureInPictureUiState.isTransitioningToPip()` from androidx.core.app.PictureInPictureUiStateCompat$Companion.fromPictureInPictureUiState
- `android.content.ClipData$Item.<init>` from androidx.core.app.NavUtils.migrateExtraStreamToClipData
- `android.content.ContentResolver.openTypedAssetFile()` from coil3.fetch.ContentUriFetcher.fetch
- `android.content.Intent.createChooser()` from androidx.navigation.NavArgsLazy.startChooser
- `android.content.Intent.filterHashCode()` from androidx.navigation.ActivityNavigator$Destination.hashCode
- `android.content.res.Resources.parseBundleExtra()` from androidx.preference.PreferenceInflater.rInflate
- `android.graphics.Bitmap.createBitmap()` from androidx.transition.TransitionUtils$Api28Impl.createBitmap
- `android.graphics.drawable.AnimatedStateListDrawable.addTransition()` from com.google.android.material.checkbox.MaterialCheckBox.refreshButtonDrawable
- `android.graphics.drawable.ColorStateListDrawable.getColorStateList()` from coil3.decode.StaticImageDecoderKt.getColorStateListOrNull
- ... and 166 more (all in gaps.json)

## Android classes the runtime lacks

- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.transition.TransitionSet (11)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.service.media.MediaBrowserService (7)
- android.view.RoundedCorner (7)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.app.PictureInPictureUiState (3)
- android.icu.text.Transliterator (3)
- android.icu.util.Measure (3)
- android.icu.util.MeasureUnit (3)
- android.media.MediaDrm (3)
- android.service.media.MediaBrowserService$Result (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.RouteDiscoveryPreference$Builder (2)
- android.media.browse.MediaBrowser$MediaItem (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.icu.text.MeasureFormat (1)
- android.icu.text.MeasureFormat$FormatWidth (1)
- android.media.AudioRouting (1)
- android.media.MediaDrm$MediaDrmStateException (1)
- android.media.metrics.MediaMetricsManager (1)
- android.service.media.MediaBrowserService$BrowserRoot (1)
- android.telephony.TelephonyDisplayInfo (1)
- android.text.method.MetaKeyKeyListener (1)
- android.transition.TransitionManager (1)
- ... and 2 more (all in gaps.json)

## Java parts missing on iPhone

- java.nio.file.Files	1 app classes, e.g. okio.FileSystem

## Native libraries

- `libffmpegJNI.so`
- `libtagJNI.so`

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Auxio | package org.oxycblt.auxio | version 4.1.5 | sdk 24-36
converter: adae2999b8 | 2026-12-15 01:41 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49440236443
summary: 4 Android parts called but not translated; AI skipped; 2 native libraries; 99.4% of Android uses covered
ai: claude claude-opus-5-5 skipped (no API key: add the repository secret AI_API_KEY (claude))
called-missing:
  android.service.media.MediaBrowserService.<init> x2
  android.content.Context.registerDeviceIdChangeListener() x2
  android.service.media.MediaBrowserService.setSessionToken() x2
  android.service.media.MediaBrowserService.notifyChildrenChanged() x2
reached-not-called:
  android.transition.Transition.addListener()
  android.media.MediaDrm.release()
  android.transition.Transition.addTarget()
  android.transition.Transition.removeListener()
  android.view.RoundedCorner.getRadius()
  android.view.inputmethod.InputConnectionWrapper.<init>
  android.app.Activity.requestDragAndDropPermissions()
  android.graphics.Paint.isElegantTextHeight()
  android.media.AudioTrack.isDirectPlaybackSupported()
  android.media.LoudnessCodecController.addMediaCodec()
  android.media.MediaCodec.subscribeToVendorParameters()
  android.media.MediaCodec.unsubscribeFromVendorParameters()
  android.transition.Transition.getTargets()
  android.transition.TransitionSet.addTransition()
  android.transition.TransitionSet.getTransitionAt()
  android.transition.TransitionSet.getTransitionCount()
  android.view.KeyEvent.getKeyData()
  android.view.ViewParent.requestSendAccessibilityEvent()
  android.view.WindowInsets.getRoundedCorner()
  android.widget.RemoteViews.setContentDescription()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.window.BackEvent.getFrameTimeMillis()
  android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()
  android.animation.LayoutTransition.isChangingLayout()
  android.animation.ObjectAnimator.ofObject()
  android.app.Activity.onMultiWindowModeChanged()
  android.app.Activity.onPictureInPictureModeChanged()
  android.app.Activity.onPictureInPictureUiStateChanged()
  android.app.Notification$Builder.setShortCriticalText()
  android.app.PictureInPictureUiState.isStashed()
  android.app.PictureInPictureUiState.isTransitioningToPip()
  android.content.ClipData$Item.<init>
  android.content.ContentResolver.openTypedAssetFile()
  android.content.Intent.createChooser()
  android.content.Intent.filterHashCode()
  android.content.res.Resources.parseBundleExtra()
  android.graphics.Bitmap.createBitmap()
  android.graphics.drawable.AnimatedStateListDrawable.addTransition()
  android.graphics.drawable.ColorStateListDrawable.getColorStateList()
  ... and 166 more
missing-classes:
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.transition.Transition (17)
  android.media.metrics.PlaybackMetrics$Builder (14)
  android.transition.TransitionSet (11)
  android.view.inputmethod.InputConnectionWrapper (9)
  android.service.media.MediaBrowserService (7)
  android.view.RoundedCorner (7)
  android.media.LoudnessCodecController (6)
  android.media.metrics.PlaybackErrorEvent$Builder (6)
  android.media.metrics.PlaybackSession (6)
  android.text.PrecomputedText$Params$Builder (5)
  android.view.ContentInfo$Builder (5)
  android.view.inputmethod.InputContentInfo (5)
  android.media.metrics.NetworkEvent$Builder (4)
  android.media.metrics.PlaybackStateEvent$Builder (4)
  android.text.PrecomputedText$Params (4)
  android.app.PictureInPictureUiState (3)
  android.icu.text.Transliterator (3)
  android.icu.util.Measure (3)
  android.icu.util.MeasureUnit (3)
  android.media.MediaDrm (3)
  android.service.media.MediaBrowserService$Result (3)
  android.view.ContentInfo (3)
  android.view.ScrollFeedbackProvider (3)
  android.accessibilityservice.AccessibilityServiceInfo (2)
  android.graphics.drawable.AnimatedStateListDrawable (2)
  android.graphics.text.PositionedGlyphs (2)
  android.media.RouteDiscoveryPreference$Builder (2)
  android.media.browse.MediaBrowser$MediaItem (2)
  android.graphics.drawable.ColorStateListDrawable (1)
  ... and 12 more
java:
  java.nio.file.Files	1 app classes, e.g. okio.FileSystem
native:
  libffmpegJNI.so
  libtagJNI.so
end
```
