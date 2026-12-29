# Missing parts: Clock

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

org.fossify.clock 1.6.0 · converted 2026-12-29 20:25 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52606171224)

**0 Android parts called but not translated; 1 native libraries; 99.6% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Home screen widgets: iPhone widgets (small, medium, large). They show what the app last drew, refreshed when the app draws again or every 15 minutes; a tap opens the app at what was tapped (a button that works quietly on Android, like 'add one', opens the app too). Moving parts (lists that scroll, flipping pages, clocks that tick) show as a still picture. Needs a Mac build (the widget part is Swift).

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.media.MediaDrm.release()` from V1.z.d, com.bumptech.glide.f.p
- `android.view.View.getClipToOutline()` from t0.h.k, t0.h.q
- `android.view.View.getNextFocusForwardId()` from J0.L.b, J0.z0.a
- `android.app.Activity.requestDragAndDropPermissions()` from p.B.a, p.B.b
- `android.graphics.Paint.getTextRunCursor()` from I5.h.b, I5.h.w
- `android.graphics.Paint.isElegantTextHeight()` from E1.d.hashCode, E1.d.toString
- `android.telephony.PhoneNumberUtils.normalizeNumber()` from J5.f.i, f4.f.d
- `android.telephony.PhoneNumberUtils.stripSeparators()` from E4.j.i, f4.f.l
- `android.text.Annotation.<init>` from j5.d.i, com.bumptech.glide.d.d0
- `android.view.KeyEvent.getKeyData()` from o.l.g, o.l.h
- `android.view.ViewParent.onDescendantInvalidated()` from J0.D0.d, I0.h0.q1
- `android.view.ViewParent.requestSendAccessibilityEvent()` from N1.a.r, J0.D.i
- `android.view.ViewStructure.setAutofillId()` from J0.w.onProvideAutofillVirtualStructure, I5.g.B
- `android.view.WindowInsets.getRoundedCorner()` from G1.c.D, G1.c.h
- `android.widget.Magnifier.show()` from y.n0.a, y.p0.a
- `android.widget.TextView.getTextClassifier()` from p.t.getTextClassifier, androidx.appcompat.widget.AppCompatTextView.getTextClassifier
- `android.widget.TextView.setImeHintLocales()` from com.google.android.material.timepicker.ChipTextInputComboView.<init>, com.google.android.material.timepicker.ChipTextInputComboView.onConfigurationChanged
- `android.widget.TextView.setTextClassifier()` from p.t.setTextClassifier, androidx.appcompat.widget.AppCompatTextView.setTextClassifier
- `android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()` from O3.t.c
- `android.app.Activity.onMultiWindowModeChanged()` from b.h.onMultiWindowModeChanged
- `android.app.Notification$Builder.setShortCriticalText()` from u1.l.a
- `android.graphics.Bitmap.createBitmap()` from A2.u.a
- `android.graphics.Bitmap.getGainmap()` from M.m.f
- `android.graphics.Bitmap.setGainmap()` from M.m.s
- `android.graphics.Canvas.drawBitmap()` from U0.j.drawBitmap
- `android.graphics.Canvas.drawColor()` from I5.h.k
- `android.graphics.Canvas.drawDoubleRoundRect()` from I5.h.m
- `android.graphics.Canvas.drawGlyphs()` from G1.c.u
- `android.graphics.Canvas.drawPatch()` from G1.c.s
- `android.graphics.Canvas.drawPatch()` from G1.c.t
- `android.graphics.Canvas.drawPosText()` from U0.j.drawPosText
- `android.graphics.Canvas.drawTextOnPath()` from U0.j.drawTextOnPath
- `android.graphics.Canvas.drawTextRun()` from I5.h.n
- `android.graphics.Canvas.getDrawFilter()` from U0.j.getDrawFilter
- `android.graphics.Canvas.quickReject()` from G1.w0.h
- `android.graphics.Gainmap.<init>` from M.m.x
- `android.graphics.Gainmap.getDisplayRatioForFullHdr()` from M.m.a
- `android.graphics.Gainmap.getEpsilonHdr()` from M.m.B
- `android.graphics.Gainmap.getEpsilonSdr()` from M.m.v
- `android.graphics.Gainmap.getGainmapContents()` from M.m.e
- ... and 104 more (all in gaps.json)

## Android classes the runtime lacks

- android.graphics.Gainmap (16)
- android.widget.Magnifier (10)
- android.media.MediaDrm (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.text.GraphemeClusterSegmentFinder (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ActionMode$Callback2 (1)
- android.view.RoundedCorner (1)
- android.view.ScrollCaptureSession (1)
- android.view.SoundEffectConstants (1)
- android.view.inputmethod.HandwritingGesture (1)
- android.view.inputmethod.JoinOrSplitGesture (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.translation.TranslationRequestValue (1)
- android.view.translation.TranslationResponseValue (1)
- android.view.translation.ViewTranslationResponse (1)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- java.lang.reflect.RecordComponent	1 app classes, e.g. X3.b
- reflection java.lang.Module	1 app classes, e.g. X3.b
- reflection java.util.Optional	1 app classes, e.g. X3.b
- reflection java.lang.reflect.AnnotatedType	1 app classes, e.g. X3.b

## Native libraries

- `libandroidx.graphics.path.so`

```
libandroidx.graphics.path.so: code 7 KB, data 19 KB, 55 pointers, 1 exports, ADRP re-aimed 16, canary loads 0, thread pointer stubs 6, unwind table fixes 0
imports: 7 bound (4 shim), 0 missing
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Clock | package org.fossify.clock | version 1.6.0 | sdk 26-36
converter: ea1452c1e1 | 2026-12-29 20:25 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52606171224
summary: 0 Android parts called but not translated; 1 native libraries; 99.6% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.media.MediaDrm.release()
  android.view.View.getClipToOutline()
  android.view.View.getNextFocusForwardId()
  android.app.Activity.requestDragAndDropPermissions()
  android.graphics.Paint.getTextRunCursor()
  android.graphics.Paint.isElegantTextHeight()
  android.telephony.PhoneNumberUtils.normalizeNumber()
  android.telephony.PhoneNumberUtils.stripSeparators()
  android.text.Annotation.<init>
  android.view.KeyEvent.getKeyData()
  android.view.ViewParent.onDescendantInvalidated()
  android.view.ViewParent.requestSendAccessibilityEvent()
  android.view.ViewStructure.setAutofillId()
  android.view.WindowInsets.getRoundedCorner()
  android.widget.Magnifier.show()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setImeHintLocales()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()
  android.app.Activity.onMultiWindowModeChanged()
  android.app.Notification$Builder.setShortCriticalText()
  android.graphics.Bitmap.createBitmap()
  android.graphics.Bitmap.getGainmap()
  android.graphics.Bitmap.setGainmap()
  android.graphics.Canvas.drawBitmap()
  android.graphics.Canvas.drawColor()
  android.graphics.Canvas.drawDoubleRoundRect()
  android.graphics.Canvas.drawGlyphs()
  android.graphics.Canvas.drawPatch()
  android.graphics.Canvas.drawPatch()
  android.graphics.Canvas.drawPosText()
  android.graphics.Canvas.drawTextOnPath()
  android.graphics.Canvas.drawTextRun()
  android.graphics.Canvas.getDrawFilter()
  android.graphics.Canvas.quickReject()
  android.graphics.Gainmap.<init>
  android.graphics.Gainmap.getDisplayRatioForFullHdr()
  android.graphics.Gainmap.getEpsilonHdr()
  android.graphics.Gainmap.getEpsilonSdr()
  android.graphics.Gainmap.getGainmapContents()
  ... and 104 more
missing-classes:
  android.graphics.Gainmap (16)
  android.widget.Magnifier (10)
  android.media.MediaDrm (5)
  android.graphics.drawable.AnimatedImageDrawable (4)
  android.provider.BlockedNumberContract$BlockedNumbers (4)
  android.telephony.PhoneNumberUtils (4)
  android.text.Annotation (4)
  android.view.ScrollFeedbackProvider (3)
  android.view.inputmethod.DeleteRangeGesture (3)
  android.view.inputmethod.SelectRangeGesture (3)
  android.view.translation.ViewTranslationRequest$Builder (3)
  android.accessibilityservice.AccessibilityServiceInfo (2)
  android.graphics.drawable.AnimatedStateListDrawable (2)
  android.graphics.text.PositionedGlyphs (2)
  android.view.ScrollCaptureTarget (2)
  android.view.inputmethod.DeleteGesture (2)
  android.view.inputmethod.InsertGesture (2)
  android.view.inputmethod.RemoveSpaceGesture (2)
  android.view.inputmethod.SelectGesture (2)
  android.graphics.drawable.ColorStateListDrawable (1)
  android.graphics.text.TextRunShaper (1)
  android.text.GraphemeClusterSegmentFinder (1)
  android.text.style.TtsSpan$Builder (1)
  android.text.style.TtsSpan$VerbatimBuilder (1)
  android.view.ActionMode$Callback2 (1)
  android.view.RoundedCorner (1)
  android.view.ScrollCaptureSession (1)
  android.view.SoundEffectConstants (1)
  android.view.inputmethod.HandwritingGesture (1)
  android.view.inputmethod.JoinOrSplitGesture (1)
  ... and 5 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  java.lang.reflect.RecordComponent	1 app classes, e.g. X3.b
  reflection java.lang.Module	1 app classes, e.g. X3.b
  reflection java.util.Optional	1 app classes, e.g. X3.b
  reflection java.lang.reflect.AnnotatedType	1 app classes, e.g. X3.b
native:
  libandroidx.graphics.path.so
iphone-parts:
  Home screen widgets
end
```
