# Wide survey: 9 apps

Of the 9 apps built with Android's own Java/Kotlin (this runtime's route), **9** show a screen on the Linux bench (100%) and **9** run with no error logged (100%).

Past the first screen, the bench tapped **53** buttons, rows and tabs in **9** apps (never ones that pay, send, delete or sign in): **19** opened a screen, dialog or menu, and **0** caused an error (0 apps had an error after a tap).

## Speed on the bench

Across **9** apps the bench tapped: median tap response **1 ms** (slowest app 12 ms); frame rate after taps **60.0 fps** median, lowest 0.0 fps. These are the Linux bench's own numbers (its JVM, not an iPhone), kept to compare rounds.

Nothing slower than last round.

## Where apps stop

| Stage | Apps |
|---|---|
| screen shown, clean | 9 |

## What the apps are built with

- **5** Jetpack Compose
- **4** Java/Kotlin views

## Native code libraries the apps ship (by apps; the native-code work covers these)

- **4** libandroidx.graphics.path.so  _(AuroraStore, Droidify, Gramophone, NeoStore)_
- **1** libconscrypt_jni.so  _(Grocy)_
- **1** libdatastore_shared_counter.so  _(Droidify)_
- **1** libdlfunc.so  _(Gramophone)_
- **1** libhificore.so  _(Gramophone)_
- **1** libimage_processing_util_jni.so  _(Droidify)_
- **1** libsurface_util_jni.so  _(Droidify)_

## Every app

| App | Source | Built with | Result | Smoothness | Taps past the first screen | Bench time |
|---|---|---|---|---|---|---|
| AuroraStore | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 6 views) | 8 taps, 2 opened | 201 s |
| Droidify | fdroid | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 0.6 ms, 49 views; one change 0.18 ms, 26 views) | 7 taps, 0 opened | 158 s |
| Gramophone | izzy | Jetpack Compose | screen shown (184 views), clean | smooth (full relayout 1.7 ms, 114 views; one change 0.31 ms, 16 views) | 7 taps, 1 opened | 171 s |
| Grocy | fdroid | Jetpack Compose | screen shown (47 views), clean | smooth (full relayout 0.4 ms, 38 views; one change 0.22 ms, 17 views) | 6 taps, 0 opened | 154 s |
| NeoStore | fdroid | Jetpack Compose | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) | 8 taps, 6 opened | 157 s |
| OpenTasks | fdroid | Java/Kotlin views | screen shown (38 views), clean | main thread stalls while idle (43) | 1 taps, 0 opened | 89 s |
| PFRuler | fdroid | Java/Kotlin views | screen shown (73 views), clean | smooth (full relayout 0.5 ms, 70 views; one change 0.06 ms, 17 views) | 5 taps, 1 opened | 92 s |
| SecondScreen | fdroid | Java/Kotlin views | screen shown (47 views), clean | smooth (full relayout 0.1 ms, 35 views; one change 0.04 ms, 14 views) | 3 taps, 3 opened | 57 s |
| Taskbar | fdroid | Java/Kotlin views | screen shown (75 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.07 ms, 16 views) | 8 taps, 6 opened | 94 s |

---

# The apps on this runtime's route, in detail


| App | F-Droid build | Coverage | Headless result | Smoothness |
|---|---|---|---|---|
| AuroraStore | src=fdroid:com.aurora.store | 99.5% | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 6 views) |
| Droidify | src=fdroid:com.looker.droidify | 99.4% | screen shown (55 views), clean | smooth (full relayout 0.6 ms, 49 views; one change 0.18 ms, 26 views) |
| Gramophone | src=izzy:org.akanework.gramophone | 99.4% | screen shown (184 views), clean | smooth (full relayout 1.7 ms, 114 views; one change 0.31 ms, 16 views) |
| Grocy | src=fdroid:xyz.zedler.patrick.grocy | 99.8% | screen shown (47 views), clean | smooth (full relayout 0.4 ms, 38 views; one change 0.22 ms, 17 views) |
| NeoStore | src=fdroid:com.machiav3lli.fdroid | 98.8% | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) |
| OpenTasks | src=fdroid:org.dmfs.tasks | 99.4% | screen shown (38 views), clean | main thread stalls while idle (43) |
| PFRuler | src=fdroid:org.secuso.privacyfriendlyruler | 99.4% | screen shown (73 views), clean | smooth (full relayout 0.5 ms, 70 views; one change 0.06 ms, 17 views) |
| SecondScreen | src=fdroid:com.farmerbb.secondscreen.free | 99.7% | screen shown (47 views), clean | smooth (full relayout 0.1 ms, 35 views; one change 0.04 ms, 14 views) |
| Taskbar | src=fdroid:com.farmerbb.taskbar | 99.7% | screen shown (75 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.07 ms, 16 views) |

Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,
the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure
cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.


## What stops apps at launch (crashes, by apps hit)


## Missing Android features hit while running (by apps hit)

- **1** android.media.VolumeProvider.<init>  _(Gramophone)_
- **1** android.media.session.MediaSession.setPlaybackToRemote()  _(Gramophone)_
- **1** android.view.Window.setDecorCaptionShade()  _(SecondScreen)_
- **1** android.widget.CursorTreeAdapter.<init>  _(OpenTasks)_
- **1** android.widget.CursorTreeAdapter.getGroupCount()  _(OpenTasks)_
- **1** android.widget.CursorTreeAdapter.setGroupCursor()  _(OpenTasks)_
- **1** broadcast to org.andstatus.todoagenda android.intent.action.PROVIDER_CHANGED  _(OpenTasks)_
- **1** org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions()  _(Gramophone)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **9** apps, 19 uses: android.accessibilityservice.AccessibilityServiceInfo
- **9** apps, 18 uses: android.view.textclassifier.TextClassifier
- **9** apps, 12 uses: android.view.textclassifier.TextClassificationManager
- **7** apps, 17 uses: android.view.RoundedCorner
- **7** apps, 14 uses: android.graphics.drawable.AnimatedStateListDrawable
- **7** apps, 13 uses: android.view.SoundEffectConstants
- **6** apps, 6 uses: android.graphics.drawable.ColorStateListDrawable
- **5** apps, 35 uses: android.app.RemoteAction
- **5** apps, 24 uses: android.media.MediaDrm
- **5** apps, 22 uses: android.app.AppComponentFactory
- **5** apps, 12 uses: android.text.style.TtsSpan$Builder
- **5** apps, 11 uses: android.graphics.drawable.DrawableContainer$DrawableContainerState
- **5** apps, 10 uses: android.graphics.text.PositionedGlyphs
- **5** apps, 8 uses: android.content.Intent$ShortcutIconResource
- **5** apps, 5 uses: android.graphics.text.TextRunShaper
- **5** apps, 5 uses: android.os.NetworkOnMainThreadException
- **4** apps, 17 uses: android.drm.DrmManagerClient
- **4** apps, 12 uses: android.view.translation.ViewTranslationRequest$Builder
- **4** apps, 10 uses: android.view.ScrollCaptureSession
- **4** apps, 8 uses: android.app.ApplicationExitInfo
- **4** apps, 8 uses: android.view.ScrollCaptureTarget
- **4** apps, 4 uses: android.text.style.TtsSpan$VerbatimBuilder
- **4** apps, 4 uses: android.view.ActionMode$Callback2
- **4** apps, 4 uses: android.view.translation.TranslationRequestValue
- **4** apps, 4 uses: android.view.translation.TranslationResponseValue
- **4** apps, 4 uses: android.view.translation.ViewTranslationResponse
- **3** apps, 43 uses: android.view.textclassifier.TextClassification
- **3** apps, 30 uses: android.widget.Magnifier
- **3** apps, 26 uses: android.media.browse.MediaBrowser
- **3** apps, 25 uses: android.service.media.MediaBrowserService
- **3** apps, 23 uses: android.view.inputmethod.DeleteRangeGesture
- **3** apps, 21 uses: android.view.inputmethod.SelectRangeGesture
- **3** apps, 21 uses: android.widget.Magnifier$Builder
- **3** apps, 16 uses: android.view.inputmethod.DeleteGesture
- **3** apps, 14 uses: android.service.media.MediaBrowserService$Result
- **3** apps, 14 uses: android.view.inputmethod.SelectGesture
- **3** apps, 12 uses: android.view.textclassifier.TextSelection$Request$Builder
- **3** apps, 11 uses: android.media.browse.MediaBrowser$MediaItem
- **3** apps, 11 uses: android.view.textclassifier.TextSelection
- **3** apps, 9 uses: android.text.Annotation
- **3** apps, 9 uses: android.view.textclassifier.TextClassification$Request$Builder
- **3** apps, 8 uses: android.app.SharedElementCallback
- **3** apps, 8 uses: android.view.inputmethod.InsertGesture
- **3** apps, 8 uses: android.view.inputmethod.RemoveSpaceGesture
- **3** apps, 7 uses: android.media.VolumeProvider
- **3** apps, 6 uses: android.app.PictureInPictureUiState
- **3** apps, 6 uses: android.content.res.loader.ResourcesLoader
- **3** apps, 6 uses: android.view.textclassifier.TextClassificationContext$Builder
- **3** apps, 4 uses: android.view.inputmethod.HandwritingGesture
- **3** apps, 4 uses: android.view.inputmethod.JoinOrSplitGesture
- **3** apps, 3 uses: android.content.res.loader.ResourcesProvider
- **3** apps, 3 uses: android.media.browse.MediaBrowser$ConnectionCallback
- **3** apps, 3 uses: android.service.media.MediaBrowserService$BrowserRoot
- **3** apps, 3 uses: android.text.GraphemeClusterSegmentFinder
- **2** apps, 26 uses: android.print.PrintAttributes$Builder
- **2** apps, 18 uses: android.hardware.biometrics.BiometricPrompt$CryptoObject
- **2** apps, 18 uses: android.print.PrintAttributes
- **2** apps, 18 uses: android.print.PrintDocumentInfo$Builder
- **2** apps, 18 uses: android.view.FrameMetrics
- **2** apps, 17 uses: android.print.pdf.PrintedPdfDocument

## Missing methods in classes the runtime has (static, by apps, then uses)

- **9** apps, 20 uses: android.content.pm.ResolveInfo.specificIndex:I
- **9** apps, 18 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **9** apps, 18 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **9** apps, 17 uses: android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- **9** apps, 14 uses: android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
- **9** apps, 13 uses: android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- **9** apps, 10 uses: android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **9** apps, 10 uses: android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **9** apps, 9 uses: android.graphics.drawable.Icon.getResPackage()Ljava/lang/String;
- **9** apps, 9 uses: android.graphics.drawable.Icon.getUri()Landroid/net/Uri;
- **9** apps, 9 uses: android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon;
- **9** apps, 9 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **9** apps, 9 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **9** apps, 9 uses: android.view.Window$Callback.onPointerCaptureChanged(Z)V
- **9** apps, 9 uses: android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
- **9** apps, 9 uses: android.widget.PopupWindow.setEnterTransition(Landroid/transition/Transition;)V
- **9** apps, 9 uses: android.widget.PopupWindow.setExitTransition(Landroid/transition/Transition;)V
- **8** apps, 16 uses: android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **8** apps, 8 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **8** apps, 8 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **8** apps, 8 uses: android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;
- **8** apps, 8 uses: android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon;
- **8** apps, 8 uses: android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(Landroid/text/Spannable;)V
- **8** apps, 8 uses: android.widget.EditText.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **8** apps, 8 uses: android.widget.EditText.onTextContextMenuItem(I)Z
- **8** apps, 8 uses: android.widget.EditText.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **8** apps, 8 uses: android.widget.FrameLayout.startActionModeForChild(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
- **7** apps, 20 uses: android.graphics.Paint.isElegantTextHeight()Z
- **7** apps, 7 uses: android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z
- **7** apps, 7 uses: android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **7** apps, 7 uses: android.widget.AbsListView.layoutChildren()V
- **7** apps, 7 uses: android.widget.EditText.onDragEvent(Landroid/view/DragEvent;)Z
- **7** apps, 7 uses: android.widget.LinearLayout.onProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **7** apps, 7 uses: android.widget.LinearLayout.onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V
- **6** apps, 20 uses: android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **6** apps, 12 uses: android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner;
- **6** apps, 7 uses: android.view.View.setAnimationMatrix(Landroid/graphics/Matrix;)V
- **6** apps, 6 uses: android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode;
- **5** apps, 12 uses: android.view.ViewGroup.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **5** apps, 6 uses: android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
- **5** apps, 6 uses: android.view.View.addTouchables(Ljava/util/ArrayList;)V
- **5** apps, 6 uses: android.widget.EditText.setImeHintLocales(Landroid/os/LocaleList;)V
- **4** apps, 16 uses: android.view.View.getClipToOutline()Z
- **4** apps, 5 uses: android.view.ViewParent.onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V
- **4** apps, 5 uses: android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V
- **4** apps, 4 uses: android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I
- **4** apps, 4 uses: android.content.ContentResolver.openTypedAssetFile(Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/content/res/AssetFileDescriptor;
- **4** apps, 4 uses: android.content.res.Resources.getMovie(I)Landroid/graphics/Movie;
- **4** apps, 4 uses: android.content.res.Resources.getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V
- **4** apps, 4 uses: android.content.res.Resources.getValueForDensity(IILandroid/util/TypedValue;Z)V
- **4** apps, 4 uses: android.content.res.Resources.parseBundleExtras(Landroid/content/res/XmlResourceParser;Landroid/os/Bundle;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawBitmap([IIIIIIIZLandroid/graphics/Paint;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawColor(JLandroid/graphics/BlendMode;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawDoubleRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawGlyphs([II[FIILandroid/graphics/fonts/Font;Landroid/graphics/Paint;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/RectF;Landroid/graphics/Paint;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawPosText([CII[FLandroid/graphics/Paint;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawTextOnPath([CIILandroid/graphics/Path;FFLandroid/graphics/Paint;)V
- **4** apps, 4 uses: android.graphics.Canvas.drawTextRun(Landroid/graphics/text/MeasuredText;IIIIFFZLandroid/graphics/Paint;)V
