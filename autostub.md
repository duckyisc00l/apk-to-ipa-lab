AUTOSTUB: 19 classes generated from android.jar (176 members, 17 overrides left to the runtime superclass), 21 members added to runtime classes

## Generated classes
- android.app.AppComponentFactory
- android.app.Presentation
- android.hardware.HardwareBuffer
- android.hardware.SyncFence
- android.media.ImageReader$Builder
- android.text.DynamicLayout
- android.text.style.TtsSpan$Builder
- android.view.AttachedSurfaceControl
- android.view.RoundedCorner
- android.view.SurfaceControl
- android.view.SurfaceControl$Builder
- android.view.SurfaceControl$Transaction
- android.view.textservice.SentenceSuggestionsInfo
- android.view.textservice.SpellCheckerInfo
- android.view.textservice.SpellCheckerSession
- android.view.textservice.SpellCheckerSession$SpellCheckerSessionListener
- android.view.textservice.SuggestionsInfo
- android.view.textservice.TextInfo
- android.view.textservice.TextServicesManager

## Added members
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap;
- android.media.Image.getFence()Landroid/hardware/SyncFence;
- android.media.Image.getHardwareBuffer()Landroid/hardware/HardwareBuffer;
- android.view.MotionEvent$PointerCoords.<init>(Landroid/view/MotionEvent$PointerCoords;)V
- android.view.Surface.<init>(Landroid/view/SurfaceControl;)V
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z
- android.view.View.onGenericMotionEvent(Landroid/view/MotionEvent;)Z
- android.view.View.onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V
- android.view.View.requestUnbufferedDispatch(Landroid/view/MotionEvent;)V
- android.view.View.getRootSurfaceControl()Landroid/view/AttachedSurfaceControl;
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner;
- android.view.WindowManager.addCrossWindowBlurEnabledListener(Ljava/util/concurrent/Executor;Llab/j8/function/Consumer;)V
- android.view.WindowManager.removeCrossWindowBlurEnabledListener(Llab/j8/function/Consumer;)V
- android.view.WindowManager.isCrossWindowBlurEnabled()Z
- android.view.WindowManager.addCrossWindowBlurEnabledListener(Llab/j8/function/Consumer;)V
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- android.view.inputmethod.InputMethodManager.startStylusHandwriting(Landroid/view/View;)V
- android.view.inputmethod.InputMethodManager.isStylusHandwritingAvailable()Z
