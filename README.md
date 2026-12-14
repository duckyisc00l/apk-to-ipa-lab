# Android-lite survey: 32 apps

| App | F-Droid build | Coverage | Headless result |
|---|---|---|---|
| Aegis | com.beemdevelopment.aegis 82 | 97.5% | screen shown (27 views), clean |
| AntennaPod |  | 96.9% | screen shown (63 views), clean |
| Antimine | dev.lucanlm.antimine 1706031 | 97.3% | screen shown (47 views), clean |
| BinaryEye | de.markusfisch.android.binaryeye 184 | 96.0% | screen shown (25 views), clean |
| Catima | me.hackerchick.catima 1010 | 98.4% | screen shown (22 views), clean |
| ConnectBot | org.connectbot 11103000 | 97.1% | screen shown (13 views), clean |
| Currency | org.billthefarmer.currency 158 | 99.3% | screen shown (95 views), clean |
| Diary | org.billthefarmer.diary 1105 | 96.1% | screen shown (335 views), clean |
| Editor | org.billthefarmer.editor 198 | 98.6% | screen shown (16 views), clean |
| Etar | ws.xsoh.etar 58 | 97.8% | screen shown (20 views), errors logged |
| FDroid | org.fdroid.fdroid 2000053 | 97.5% | screen shown (93 views), clean |
| Feeder | com.nononsenseapps.feeder 4191 | 96.8% | screen shown (17 views), clean |
| FossifyCalc | org.fossify.math 10 | 98.4% | screen shown (68 views), clean |
| FossifyCalendar | org.fossify.calendar 25 | 95.9% | screen shown (168 views), clean |
| FossifyFiles | org.fossify.filemanager 17 | 95.6% | screen shown (90 views), clean |
| FossifyGallery | org.fossify.gallery 50 | 95.9% | screen shown (23 views), clean |
| FossifyNotes | org.fossify.notes 13 | 95.8% | screen shown (17 views), clean |
| KeePassDX | com.kunzisoft.keepass.libre 45900 | 97.9% | screen shown (43 views), clean |
| LoopHabits | org.isoron.uhabits 20302 | 98.7% | screen shown (34 views), clean |
| Markor | net.gsantner.markor 164 | 97.7% | screen shown (34 views), clean |
| Mastodon | org.joinmastodon.android 199 | 99.0% | screen shown (36 views), clean |
| MaterialFiles | me.zhanghai.android.files 40 | 98.0% | screen shown (19 views), errors logged |
| NewPipe | org.schabi.newpipe 1017 | 97.8% | screen shown (126 views), clean |
| Notally | com.omgodse.notally 57 | 98.3% | screen shown (26 views), clean |
| Notes | org.billthefarmer.notes 142 | 96.1% | screen shown (23 views), clean |
| OpenTracks | de.dennisguse.opentracks 6766 | 96.7% | screen shown (21 views), clean |
| PFDicer | org.secuso.privacyfriendlydicer 101 | 98.6% | screen shown (17 views), clean |
| PFNotes | org.secuso.privacyfriendlynotes 105 | 97.9% | screen shown (37 views), clean |
| PdfViewer | prep=skipped | ? | prep failed |
| SwiFTP | be.ppareit.swiftp_free 30902 | 98.1% | screen shown (66 views), clean |
| Transistor | org.y20k.transistor 118 | 97.4% | screen shown (39 views), clean |
| Tusky | com.keylesspalace.tusky 145 | 98.1% | screen shown (23 views), clean |

## What stops apps at launch (crashes, by apps hit)

- **1** Error: Must initialize with FileSystemProvider.installDefaultProvider() (in android.app.Activity.attach)  _(MaterialFiles)_
- **1** NullPointerException: Cannot invoke "android.net.Uri.getScheme()" because "<parameter1>" is null (in android.content.ContentResolver.query)  _(Etar)_
- **1** NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "we3.b" is null (in android.content.ContentProvider.attachInfo)  _(MaterialFiles)_
- **1** UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.content.ContentProvider.attachInfo)  _(MaterialFiles)_

## Missing Android features hit while running (by apps hit)

- **2** android.app.ActivityManager.getHistoricalProcessExitReasons()  _(AntennaPod, FossifyCalendar)_
- **1** android.app.Notification$Action$Builder.<init>  _(AntennaPod)_
- **1** android.app.Notification$Action$Builder.addExtras()  _(AntennaPod)_
- **1** android.app.Notification$Action$Builder.setAllowGeneratedReplies()  _(AntennaPod)_
- **1** android.app.Notification$Action$Builder.setAuthenticationRequired()  _(AntennaPod)_
- **1** android.app.Notification$Action$Builder.setContextual()  _(AntennaPod)_
- **1** android.app.Notification$Action$Builder.setSemanticAction()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setAllowSystemGeneratedContextualActions()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setBadgeIconType()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setBubbleMetadata()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setContentInfo()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setGroupAlertBehavior()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setPublicVersion()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setRemoteInputHistory()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setSettingsText()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setShortcutId()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setSortKey()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setSound()  _(AntennaPod)_
- **1** android.app.Notification$Builder.setTicker()  _(AntennaPod)_
- **1** android.app.NotificationChannelGroup.setDescription()  _(AntennaPod)_
- **1** android.app.NotificationManager.createNotificationChannelGroups()  _(AntennaPod)_
- **1** android.content.ContentResolver.getPersistedUriPermissions()  _(SwiFTP)_
- **1** android.content.Context.registerDeviceIdChangeListener()  _(Transistor)_
- **1** android.content.Intent.parseIntent()  _(LoopHabits)_
- **1** android.content.SearchRecentSuggestionsProvider.<init>  _(Etar)_
- **1** android.content.SearchRecentSuggestionsProvider.onCreate()  _(Etar)_
- **1** android.content.SearchRecentSuggestionsProvider.setupSuggestions()  _(Etar)_
- **1** android.graphics.Paint.setFontVariationSettings()  _(AntennaPod)_
- **1** android.media.AudioAttributes$Builder.setAllowedCapturePolicy()  _(Transistor)_
- **1** android.media.AudioAttributes$Builder.setHapticChannelsMuted()  _(Transistor)_
- **1** android.media.AudioAttributes$Builder.setIsContentSpatialized()  _(Transistor)_
- **1** android.media.AudioAttributes$Builder.setSpatializationBehavior()  _(Transistor)_
- **1** android.os.ext.SdkExtensions.getExtensionVersion()  _(AntennaPod)_
- **1** android.service.media.MediaBrowserService.<init>  _(NewPipe)_
- **1** android.service.media.MediaBrowserService.notifyChildrenChanged()  _(NewPipe)_
- **1** android.service.media.MediaBrowserService.setSessionToken()  _(NewPipe)_
- **1** android.view.View.saveHierarchyState()  _(SwiFTP)_
- **1** android.view.View.setDefaultFocusHighlightEnabled()  _(AntennaPod)_
- **1** android.view.Window.setEnterTransition()  _(Markor)_
- **1** android.view.Window.setExitTransition()  _(Markor)_
- **1** android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.<init>  _(AntennaPod)_
- **1** android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.getId()  _(AntennaPod)_
- **1** android.widget.CompoundButton.getButtonTintList()  _(Notally)_
- **1** android.widget.GridLayout.<init>  _(PFDicer)_
- **1** android.widget.GridLayout.onLayout()  _(PFDicer)_
- **1** android.widget.GridLayout.setColumnCount()  _(PFDicer)_
- **1** android.widget.TextView.getMovementMethod()  _(NewPipe)_
- **1** framework drawable @android:drawable/ic_media_play  _(OpenTracks)_
- **1** system service display  _(BinaryEye)_
- **1** system service media_metrics  _(Transistor)_
- **1** system service search  _(Catima)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **26** apps, 225 uses: android.view.inputmethod.InputConnectionWrapper
- **26** apps, 42 uses: android.view.textclassifier.TextClassifier
- **26** apps, 31 uses: android.view.textclassifier.TextClassificationManager
- **25** apps, 965 uses: android.location.Location
- **25** apps, 260 uses: android.location.LocationManager
- **25** apps, 214 uses: android.system.OsConstants
- **25** apps, 143 uses: android.system.Os
- **25** apps, 128 uses: android.app.AppOpsManager
- **25** apps, 122 uses: android.view.inputmethod.InputContentInfo
- **25** apps, 100 uses: android.text.PrecomputedText$Params
- **25** apps, 71 uses: android.view.RoundedCorner
- **25** apps, 25 uses: android.text.method.MetaKeyKeyListener
- **24** apps, 176 uses: android.view.ContentInfo$Builder
- **24** apps, 92 uses: android.view.ContentInfo
- **24** apps, 47 uses: android.graphics.drawable.AnimatedStateListDrawable
- **23** apps, 115 uses: android.text.PrecomputedText$Params$Builder
- **22** apps, 123 uses: android.media.MediaDrm
- **21** apps, 419 uses: android.provider.DocumentsContract
- **21** apps, 56 uses: android.accessibilityservice.AccessibilityServiceInfo
- **21** apps, 21 uses: android.graphics.drawable.ColorStateListDrawable
- **20** apps, 124 uses: android.view.KeyCharacterMap
- **19** apps, 590 uses: android.app.SearchableInfo
- **19** apps, 338 uses: android.media.MediaMetadataRetriever
- **19** apps, 86 uses: android.view.KeyCharacterMap$KeyData
- **19** apps, 60 uses: android.view.ScrollFeedbackProvider
- **19** apps, 25 uses: android.view.SoundEffectConstants
- **19** apps, 19 uses: android.system.StructStat
- **16** apps, 75 uses: android.hardware.display.DisplayManager
- **16** apps, 45 uses: android.graphics.text.PositionedGlyphs
- **16** apps, 17 uses: android.graphics.text.TextRunShaper
- **15** apps, 436 uses: android.transition.Transition
- **14** apps, 250 uses: android.transition.TransitionSet
- **14** apps, 19 uses: android.text.style.TtsSpan$Builder
- **14** apps, 18 uses: android.transition.TransitionManager
- **13** apps, 81 uses: android.app.RemoteAction
- **13** apps, 47 uses: android.graphics.drawable.AnimatedImageDrawable
- **13** apps, 35 uses: android.app.ApplicationExitInfo
- **13** apps, 15 uses: android.content.Intent$ShortcutIconResource
- **12** apps, 100 uses: android.print.PrintAttributes$Builder
- **12** apps, 77 uses: android.view.inputmethod.BaseInputConnection
- **12** apps, 56 uses: android.provider.ContactsContract$Contacts
- **12** apps, 38 uses: android.text.Annotation
- **12** apps, 19 uses: android.transition.Transition$EpicenterCallback
- **11** apps, 143 uses: android.app.ActivityOptions
- **11** apps, 112 uses: android.widget.PopupMenu
- **11** apps, 33 uses: android.content.UriPermission
- **11** apps, 33 uses: android.view.translation.ViewTranslationRequest$Builder
- **11** apps, 29 uses: android.drm.DrmManagerClient
- **11** apps, 28 uses: android.app.PictureInPictureUiState
- **11** apps, 22 uses: android.view.ScrollCaptureTarget
- **11** apps, 21 uses: android.view.ScrollCaptureSession
- **11** apps, 16 uses: android.print.PrintManager
- **11** apps, 13 uses: android.view.translation.TranslationResponseValue
- **11** apps, 12 uses: android.view.translation.TranslationRequestValue
- **11** apps, 11 uses: android.text.style.TtsSpan$VerbatimBuilder
- **11** apps, 11 uses: android.view.translation.ViewTranslationResponse
- **10** apps, 100 uses: android.widget.Magnifier
- **10** apps, 90 uses: android.media.MediaExtractor
- **10** apps, 59 uses: android.app.DatePickerDialog
- **10** apps, 44 uses: android.view.inputmethod.DeleteRangeGesture

## Missing methods in classes the runtime has (static, by apps, then uses)

- **27** apps, 81 uses: android.view.View.requestFocus(ILandroid/graphics/Rect;)Z
- **27** apps, 69 uses: android.view.View.getWindowSystemUiVisibility()I
- **26** apps, 163 uses: android.view.View.getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;
- **26** apps, 157 uses: android.text.TextUtils.writeToParcel(Ljava/lang/CharSequence;Landroid/os/Parcel;I)V
- **26** apps, 134 uses: android.text.TextUtils.CHAR_SEQUENCE_CREATOR:Landroid/os/Parcelable$Creator;
- **26** apps, 121 uses: android.view.View.invalidateOutline()V
- **26** apps, 84 uses: android.graphics.Region.op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z
- **26** apps, 77 uses: android.widget.TextView.getIncludeFontPadding()Z
- **26** apps, 68 uses: android.view.KeyEvent$DispatcherState.startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V
- **26** apps, 52 uses: android.widget.TextView.setFirstBaselineToTopHeight(I)V
- **26** apps, 43 uses: android.view.KeyEvent.metaStateHasNoModifiers(I)Z
- **26** apps, 38 uses: android.view.View.getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;
- **26** apps, 37 uses: android.content.Intent.setExtrasClassLoader(Ljava/lang/ClassLoader;)V
- **26** apps, 37 uses: android.view.View.drawableHotspotChanged(FF)V
- **26** apps, 36 uses: android.app.Activity.startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
- **26** apps, 36 uses: android.view.KeyEvent$DispatcherState.isTracking(Landroid/view/KeyEvent;)Z
- **26** apps, 32 uses: android.view.KeyEvent$DispatcherState.handleUpEvent(Landroid/view/KeyEvent;)V
- **26** apps, 27 uses: android.content.Context.startActivities([Landroid/content/Intent;Landroid/os/Bundle;)V
- **25** apps, 200 uses: android.view.KeyEvent.normalizeMetaState(I)I
- **25** apps, 137 uses: android.view.View.setClipBounds(Landroid/graphics/Rect;)V
- **25** apps, 94 uses: android.content.res.Configuration.colorMode:I
- **25** apps, 87 uses: android.view.View.restoreHierarchyState(Landroid/util/SparseArray;)V
- **25** apps, 87 uses: android.view.View.saveHierarchyState(Landroid/util/SparseArray;)V
- **25** apps, 80 uses: android.content.res.Configuration.navigationHidden:I
- **25** apps, 67 uses: android.view.View.getRotationX()F
- **25** apps, 67 uses: android.view.View.getRotationY()F
- **25** apps, 63 uses: android.widget.TextView.getBreakStrategy()I
- **25** apps, 60 uses: android.content.pm.ResolveInfo.specificIndex:I
- **25** apps, 50 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **25** apps, 50 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **25** apps, 48 uses: android.view.View.computeSystemWindowInsets(Landroid/view/WindowInsets;Landroid/graphics/Rect;)Landroid/view/WindowInsets;
- **25** apps, 25 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **25** apps, 25 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **25** apps, 25 uses: android.content.pm.PackageManager.queryIntentActivityOptions(Landroid/content/ComponentName;[Landroid/content/Intent;Landroid/content/Intent;I)Ljava/util/List;
- **25** apps, 25 uses: android.text.method.KeyListener.clearMetaKeyState(Landroid/view/View;Landroid/text/Editable;I)V
- **25** apps, 25 uses: android.text.method.KeyListener.onKeyDown(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **25** apps, 25 uses: android.text.method.KeyListener.onKeyOther(Landroid/view/View;Landroid/text/Editable;Landroid/view/KeyEvent;)Z
- **25** apps, 25 uses: android.text.method.KeyListener.onKeyUp(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **25** apps, 25 uses: android.view.ActionProvider.isVisible()Z
- **25** apps, 25 uses: android.view.ActionProvider.overridesItemVisibility()Z
- **25** apps, 25 uses: android.view.ActionProvider.setVisibilityListener(Landroid/view/ActionProvider$VisibilityListener;)V
- **25** apps, 25 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **25** apps, 25 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **24** apps, 125 uses: android.view.KeyEvent.hasNoModifiers()Z
- **24** apps, 49 uses: android.view.View.getWindowInsetsController()Landroid/view/WindowInsetsController;
- **24** apps, 48 uses: android.view.ViewGroup.getChildDrawingOrder(II)I
- **24** apps, 48 uses: android.widget.TextView.getHyphenationFrequency()I
- **24** apps, 45 uses: android.widget.TextView.getLineSpacingExtra()F
- **24** apps, 45 uses: android.widget.TextView.getLineSpacingMultiplier()F
- **24** apps, 43 uses: android.view.KeyEvent.isModifierKey(I)Z
- **24** apps, 41 uses: android.content.ClipData.<init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V
- **24** apps, 36 uses: android.util.Xml.newSerializer()Lorg/xmlpull/v1/XmlSerializer;
- **24** apps, 36 uses: android.view.View.hasOverlappingRendering()Z
- **24** apps, 26 uses: android.graphics.drawable.LayerDrawable.setLayerHeight(II)V
- **24** apps, 26 uses: android.graphics.drawable.LayerDrawable.setLayerWidth(II)V
- **24** apps, 25 uses: android.content.res.Configuration.fontWeightAdjustment:I
- **24** apps, 24 uses: android.content.ClipData$Item.coerceToStyledText(Landroid/content/Context;)Ljava/lang/CharSequence;
- **24** apps, 24 uses: android.graphics.drawable.LayerDrawable.getLayerGravity(I)I
- **24** apps, 24 uses: android.graphics.drawable.LayerDrawable.getLayerHeight(I)I
- **24** apps, 24 uses: android.graphics.drawable.LayerDrawable.getLayerInsetBottom(I)I
