# Wide survey: 15 apps

Of the 15 apps built with Android's own Java/Kotlin (this runtime's route), **14** show a screen on the Linux bench (93%) and **14** run with no error logged (93%).

Past the first screen, the bench tapped **80** buttons, rows and tabs in **13** apps (never ones that pay, send, delete or sign in): **27** opened a screen, dialog or menu, and **1** caused an error (1 apps had an error after a tap).

## Speed on the bench

Across **13** apps the bench tapped: median tap response **1 ms** (slowest app 17 ms); frame rate after taps **60.0 fps** median, lowest 59.8 fps. These are the Linux bench's own numbers (its JVM, not an iPhone), kept to compare rounds.

## Where apps stop

| Stage | Apps |
|---|---|
| screen shown, clean | 14 |
| stopped in its own native code | 1 |

## What the apps are built with

- **12** Java/Kotlin views
- **3** Jetpack Compose

## Native code libraries the apps ship (by apps; the native-code work covers these)

- **3** libandroidx.graphics.path.so  _(Goodtime, Iceraven, WaveUp)_
- **3** libdatastore_shared_counter.so  _(ExodusPrivacy, Goodtime, Iceraven)_
- **1** libEGL_angle.so  _(Iceraven)_
- **1** libGLESv2_angle.so  _(Iceraven)_
- **1** libclearkey.so  _(Iceraven)_
- **1** libcrashhelper.so  _(Iceraven)_
- **1** libcrashtools.so  _(Iceraven)_
- **1** libfreebl3.so  _(Iceraven)_
- **1** libgkcodecs.so  _(Iceraven)_
- **1** libjnidispatch.so  _(Iceraven)_
- **1** liblgpllibs.so  _(Iceraven)_
- **1** libmaplibre.so  _(QuickWeather)_
- **1** libmegazord.so  _(Iceraven)_
- **1** libmozavcodec.so  _(Iceraven)_
- **1** libmozavutil.so  _(Iceraven)_
- **1** libmozglue.so  _(Iceraven)_
- **1** libnss3.so  _(Iceraven)_
- **1** libplugin-container.so  _(Iceraven)_
- **1** libpmxd.so  _(PermissionManagerX)_
- **1** libpmxe.so  _(PermissionManagerX)_
- **1** libsoftokn3.so  _(Iceraven)_
- **1** libspake2.so  _(PermissionManagerX)_
- **1** libxul.so  _(Iceraven)_

## Errors after taps (by apps hit)

- **1** droid-crash: Service.onDestroy: java.lang.IllegalStateException: Method handleLifecycleEvent must be called on the main thread  _(ExodusPrivacy)_

## Every app

| App | Source | Built with | Result | Smoothness | Taps past the first screen | Bench time |
|---|---|---|---|---|---|---|
| Coffee | fdroid | Java/Kotlin views | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.07 ms, 9 views) | 4 taps, 3 opened | 46 s |
| Crossword | fdroid | Java/Kotlin views | screen shown (59 views), clean | smooth (full relayout 0.1 ms, 37 views; one change 0.03 ms, 9 views) | 0 taps, 0 opened | 28 s |
| ExodusPrivacy | fdroid | Java/Kotlin views | screen shown (126 views), clean | smooth (full relayout 2.1 ms, 139 views; one change 0.18 ms, 18 views) | 8 taps, 8 opened, 1 error | 125 s |
| GPSCockpit | fdroid | Java/Kotlin views | screen shown (136 views), clean | smooth (full relayout 0.3 ms, 74 views; one change 0.08 ms, 14 views) | 8 taps, 2 opened | 63 s |
| Goodtime | fdroid | Jetpack Compose | screen shown (12 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 4 taps, 0 opened | 136 s |
| Iceraven | gh | Jetpack Compose | stopped in its own native code (a call through JNA) | ? |  | 516 s |
| PF2048 | fdroid | Java/Kotlin views | screen shown (43 views), clean | smooth (full relayout 0.1 ms, 26 views; one change 0.06 ms, 11 views) | 5 taps, 0 opened | 112 s |
| PFMinesweeper | fdroid | Java/Kotlin views | screen shown (46 views), clean | smooth (full relayout 0.1 ms, 26 views; one change 0.07 ms, 11 views) | 8 taps, 0 opened | 95 s |
| PFPasswordGen | fdroid | Java/Kotlin views | screen shown (46 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.06 ms, 11 views) | 5 taps, 0 opened | 124 s |
| PermissionManagerX | fdroid | Java/Kotlin views | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 117 views; one change 0.16 ms, 21 views) | 4 taps, 2 opened | 107 s |
| QuickWeather | fdroid | Java/Kotlin views | screen shown (95 views), clean | smooth (full relayout 0.8 ms, 65 views; one change 0.3 ms, 26 views) | 8 taps, 0 opened | 109 s |
| SimpleAlarm | fdroid | Java/Kotlin views | screen shown (118 views), clean | smooth (full relayout 0.3 ms, 81 views; one change 0.12 ms, 17 views) | 8 taps, 2 opened | 128 s |
| TermuxAPI | fdroid | Java/Kotlin views | screen shown (82 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.05 ms, 11 views) | 8 taps, 2 opened | 62 s |
| Tuner | fdroid | Java/Kotlin views | screen shown (204 views), clean | smooth (full relayout 0 ms, 17 views; one change 0.02 ms, 6 views) | 2 taps, 0 opened | 29 s |
| WaveUp | fdroid | Jetpack Compose | screen shown (116 views), clean | smooth (full relayout 0.7 ms, 117 views; one change 0.22 ms, 15 views) | 8 taps, 8 opened | 122 s |

## Could not find a download

- AxetAudioRecorder (fdroid:com.github.axet.audiorecorder): https://f-droid.org/api/v1/packages/com.github.axet.audiorecorder: HTTP Error 404: Not Found
- AxetBookReader (fdroid:com.github.axet.bookreader): https://f-droid.org/api/v1/packages/com.github.axet.bookreader: HTTP Error 404: Not Found
- WoWeather (fdroid:org.woheller69.weather): https://f-droid.org/api/v1/packages/org.woheller69.weather: HTTP Error 404: Not Found
- JustNotes (fdroid:com.alaskalinuxuser.justnotes): https://f-droid.org/api/v1/packages/com.alaskalinuxuser.justnotes: HTTP Error 404: Not Found
- PFBreakReminder (fdroid:org.secuso.privacyfriendlybreakreminder): https://f-droid.org/api/v1/packages/org.secuso.privacyfriendlybreakreminder: HTTP Error 404: Not Found
- PFNetMonitor (fdroid:org.secuso.privacyfriendlynetmonitor): https://f-droid.org/api/v1/packages/org.secuso.privacyfriendlynetmonitor: HTTP Error 404: Not Found
- AFotoFinder (fdroid:de.k3b.android.androFotoFinder): https://f-droid.org/api/v1/packages/de.k3b.android.androFotoFinder: HTTP Error 404: Not Found

---

# The apps on this runtime's route, in detail


| App | F-Droid build | Coverage | Headless result | Smoothness |
|---|---|---|---|---|
| Coffee | src=fdroid:com.github.muellerma.coffee | 99.7% | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.07 ms, 9 views) |
| Crossword | src=fdroid:org.billthefarmer.crossword | 100.0% | screen shown (59 views), clean | smooth (full relayout 0.1 ms, 37 views; one change 0.03 ms, 9 views) |
| ExodusPrivacy | src=fdroid:org.eu.exodus_privacy.exodusprivacy | 99.8% | screen shown (126 views), clean | smooth (full relayout 2.1 ms, 139 views; one change 0.18 ms, 18 views) |
| GPSCockpit | src=fdroid:org.woheller69.gpscockpit | 99.6% | screen shown (136 views), clean | smooth (full relayout 0.3 ms, 74 views; one change 0.08 ms, 14 views) |
| Goodtime | src=fdroid:com.apps.adrcotfas.goodtime | 98.1% | screen shown (12 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| Iceraven | src=gh:fork-maintainers/iceraven-browser:*arm64*.apk | 99.2% | headless didn't run | ? |
| PF2048 | src=fdroid:org.secuso.privacyfriendly2048 | 99.3% | screen shown (43 views), clean | smooth (full relayout 0.1 ms, 26 views; one change 0.06 ms, 11 views) |
| PFMinesweeper | src=fdroid:org.secuso.privacyfriendlyminesweeper | 99.2% | screen shown (46 views), clean | smooth (full relayout 0.1 ms, 26 views; one change 0.07 ms, 11 views) |
| PFPasswordGen | src=fdroid:org.secuso.privacyfriendlypasswordgenerator | 99.4% | screen shown (46 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.06 ms, 11 views) |
| PermissionManagerX | src=fdroid:com.mirfatif.permissionmanagerx | 99.7% | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 117 views; one change 0.16 ms, 21 views) |
| QuickWeather | src=fdroid:com.ominous.quickweather | 99.8% | screen shown (95 views), clean | smooth (full relayout 0.8 ms, 65 views; one change 0.3 ms, 26 views) |
| SimpleAlarm | src=fdroid:com.better.alarm | 99.4% | screen shown (118 views), clean | smooth (full relayout 0.3 ms, 81 views; one change 0.12 ms, 17 views) |
| TermuxAPI | src=fdroid:com.termux.api | 99.0% | screen shown (82 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.05 ms, 11 views) |
| Tuner | src=fdroid:org.billthefarmer.tuner | 100.0% | screen shown (204 views), clean | smooth (full relayout 0 ms, 17 views; one change 0.02 ms, 6 views) |
| WaveUp | src=fdroid:com.jarsilio.android.waveup | 99.7% | screen shown (116 views), clean | smooth (full relayout 0.7 ms, 117 views; one change 0.22 ms, 15 views) |

Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,
the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure
cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.


## What stops apps at launch (crashes, by apps hit)


## Missing Android features hit while running (by apps hit)

- **1** BitmapShader  _(Tuner)_
- **1** ContentResolver.openAssetFileDescriptor android.resource  _(PF2048)_
- **1** ContentResolver.openInputStream android.resource://org.secuso.privacyfriendly2048  _(PF2048)_
- **1** android.app.PictureInPictureParams$Builder.setActions()  _(Goodtime)_
- **1** android.app.PictureInPictureParams$Builder.setAutoEnterEnabled()  _(Goodtime)_
- **1** android.app.PictureInPictureParams$Builder.setSourceRectHint()  _(Goodtime)_
- **1** android.graphics.drawable.GradientDrawable.setPadding()  _(PermissionManagerX)_
- **1** android.graphics.drawable.LayerDrawable.setPadding()  _(PermissionManagerX)_
- **1** android.location.GnssStatus$Callback.<init>  _(GPSCockpit)_
- **1** android.location.LocationManager.addNmeaListener()  _(GPSCockpit)_
- **1** android.location.LocationManager.registerGnssStatusCallback()  _(GPSCockpit)_
- **1** android.location.LocationManager.removeNmeaListener()  _(GPSCockpit)_
- **1** android.location.LocationManager.unregisterGnssStatusCallback()  _(GPSCockpit)_
- **1** android.net.LocalServerSocket.<init>  _(TermuxAPI)_
- **1** android.net.LocalServerSocket.accept()  _(TermuxAPI)_
- **1** android.net.LocalServerSocket.close()  _(TermuxAPI)_
- **1** android.service.quicksettings.TileService.requestListeningState()  _(Coffee)_
- **1** intent android.intent.action.RINGTONE_PICKER null  _(SimpleAlarm)_
- **1** system service android.app.StatusBarManager  _(Coffee)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **13** apps, 19 uses: android.view.textclassifier.TextClassifier
- **13** apps, 15 uses: android.view.textclassifier.TextClassificationManager
- **12** apps, 33 uses: android.accessibilityservice.AccessibilityServiceInfo
- **11** apps, 22 uses: android.graphics.drawable.AnimatedStateListDrawable
- **10** apps, 24 uses: android.view.RoundedCorner
- **9** apps, 13 uses: android.view.SoundEffectConstants
- **9** apps, 9 uses: android.graphics.drawable.ColorStateListDrawable
- **8** apps, 8 uses: android.app.SharedElementCallback$OnSharedElementsReadyListener
- **7** apps, 69 uses: android.media.MediaDrm
- **6** apps, 49 uses: android.app.RemoteAction
- **6** apps, 20 uses: android.app.ApplicationExitInfo
- **6** apps, 12 uses: android.graphics.drawable.DrawableContainer$DrawableContainerState
- **5** apps, 67 uses: android.location.GnssStatus
- **5** apps, 51 uses: android.print.PrintDocumentInfo$Builder
- **5** apps, 45 uses: android.view.FrameMetrics
- **5** apps, 29 uses: android.app.AppComponentFactory
- **5** apps, 26 uses: android.print.PrintDocumentAdapter$LayoutResultCallback
- **5** apps, 15 uses: android.print.PrintDocumentAdapter
- **5** apps, 14 uses: android.app.SharedElementCallback
- **5** apps, 14 uses: android.print.PrintDocumentAdapter$WriteResultCallback
- **5** apps, 11 uses: android.location.GnssStatus$Callback
- **5** apps, 10 uses: android.content.res.loader.ResourcesLoader
- **5** apps, 10 uses: android.graphics.text.PositionedGlyphs
- **5** apps, 9 uses: android.print.PrintManager
- **5** apps, 9 uses: android.text.method.SingleLineTransformationMethod
- **5** apps, 5 uses: android.content.Intent$ShortcutIconResource
- **5** apps, 5 uses: android.content.res.loader.ResourcesProvider
- **5** apps, 5 uses: android.graphics.text.TextRunShaper
- **5** apps, 5 uses: android.print.PageRange
- **5** apps, 5 uses: android.telephony.SubscriptionManager
- **4** apps, 68 uses: android.print.PrintAttributes$Builder
- **4** apps, 45 uses: android.print.PrintAttributes
- **4** apps, 44 uses: android.print.pdf.PrintedPdfDocument
- **4** apps, 41 uses: android.view.WindowInsetsAnimationController
- **4** apps, 36 uses: android.location.GpsSatellite
- **4** apps, 20 uses: android.graphics.RegionIterator
- **4** apps, 20 uses: android.print.PrintAttributes$MediaSize
- **4** apps, 19 uses: android.service.quicksettings.TileService
- **4** apps, 16 uses: android.graphics.pdf.PdfDocument$Page
- **4** apps, 16 uses: android.location.GpsStatus
- **4** apps, 12 uses: android.telephony.mbms.ServiceInfo
- **4** apps, 8 uses: android.graphics.pdf.PdfDocument$PageInfo
- **4** apps, 7 uses: android.app.PictureInPictureUiState
- **4** apps, 4 uses: android.hardware.HardwareBuffer
- **4** apps, 4 uses: android.os.NetworkOnMainThreadException
- **4** apps, 4 uses: android.print.PrintAttributes$Margins
- **4** apps, 4 uses: android.view.DragAndDropPermissions
- **3** apps, 32 uses: android.media.browse.MediaBrowser
- **3** apps, 23 uses: android.service.media.MediaBrowserService
- **3** apps, 21 uses: android.icu.text.DateFormat$HourCycle
- **3** apps, 18 uses: android.service.media.MediaBrowserService$Result
- **3** apps, 16 uses: android.media.browse.MediaBrowser$MediaItem
- **3** apps, 11 uses: android.service.quicksettings.Tile
- **3** apps, 9 uses: android.database.AbstractWindowedCursor
- **3** apps, 9 uses: android.location.GnssMeasurementsEvent$Callback
- **3** apps, 9 uses: android.view.translation.ViewTranslationRequest$Builder
- **3** apps, 7 uses: android.drm.DrmManagerClient
- **3** apps, 7 uses: android.media.VolumeProvider
- **3** apps, 7 uses: android.view.ScrollCaptureSession
- **3** apps, 6 uses: android.app.GrammaticalInflectionManager

## Missing methods in classes the runtime has (static, by apps, then uses)

- **13** apps, 25 uses: android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- **13** apps, 13 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **13** apps, 13 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **12** apps, 32 uses: android.content.pm.ResolveInfo.specificIndex:I
- **12** apps, 26 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **12** apps, 25 uses: android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- **12** apps, 24 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **12** apps, 13 uses: android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(Landroid/text/Spannable;)V
- **12** apps, 13 uses: android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **12** apps, 13 uses: android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **12** apps, 12 uses: android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;
- **12** apps, 12 uses: android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z
- **12** apps, 12 uses: android.graphics.drawable.Icon.getResPackage()Ljava/lang/String;
- **12** apps, 12 uses: android.graphics.drawable.Icon.getUri()Landroid/net/Uri;
- **12** apps, 12 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **12** apps, 12 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **12** apps, 12 uses: android.view.Window$Callback.onPointerCaptureChanged(Z)V
- **12** apps, 12 uses: android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
- **12** apps, 12 uses: android.widget.EditText.onTextContextMenuItem(I)Z
- **12** apps, 12 uses: android.widget.PopupWindow.setEnterTransition(Landroid/transition/Transition;)V
- **12** apps, 12 uses: android.widget.PopupWindow.setExitTransition(Landroid/transition/Transition;)V
- **11** apps, 21 uses: android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **11** apps, 11 uses: android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon;
- **11** apps, 11 uses: android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon;
- **11** apps, 11 uses: android.widget.EditText.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **11** apps, 11 uses: android.widget.EditText.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **10** apps, 13 uses: android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
- **10** apps, 12 uses: android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **10** apps, 11 uses: android.view.View.setAnimationMatrix(Landroid/graphics/Matrix;)V
- **9** apps, 30 uses: android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **9** apps, 15 uses: android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner;
- **9** apps, 11 uses: android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
- **9** apps, 10 uses: android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode;
- **9** apps, 9 uses: android.widget.LinearLayout.onProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **9** apps, 9 uses: android.widget.LinearLayout.onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V
- **8** apps, 19 uses: android.graphics.Paint.isElegantTextHeight()Z
- **8** apps, 8 uses: android.widget.AbsListView.layoutChildren()V
- **7** apps, 7 uses: android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I
- **7** apps, 7 uses: android.app.Notification$Builder.setLocusId(Landroid/content/LocusId;)Landroid/app/Notification$Builder;
- **7** apps, 7 uses: android.content.pm.ComponentInfo.getIconResource()I
- **7** apps, 7 uses: android.view.DisplayCutout.<init>(Landroid/graphics/Rect;Ljava/util/List;)V
- **7** apps, 7 uses: android.view.MenuItem.getAlphabeticModifiers()I
- **7** apps, 7 uses: android.view.MenuItem.getIconTintList()Landroid/content/res/ColorStateList;
- **7** apps, 7 uses: android.view.MenuItem.getIconTintMode()Landroid/graphics/PorterDuff$Mode;
- **7** apps, 7 uses: android.view.MenuItem.getNumericModifiers()I
- **7** apps, 7 uses: android.view.MenuItem.setShortcut(CCII)Landroid/view/MenuItem;
- **7** apps, 7 uses: android.view.View.addKeyboardNavigationClusters(Ljava/util/Collection;I)V
- **7** apps, 7 uses: android.view.View.getNextClusterForwardId()I
- **7** apps, 7 uses: android.view.View.isImportantForAutofill()Z
- **7** apps, 7 uses: android.view.View.keyboardNavigationClusterSearch(Landroid/view/View;I)Landroid/view/View;
- **7** apps, 7 uses: android.view.View.restoreDefaultFocus()Z
- **7** apps, 7 uses: android.view.View.setNextClusterForwardId(I)V
- **7** apps, 7 uses: android.view.View.setNextFocusLeftId(I)V
- **7** apps, 7 uses: android.view.View.setNextFocusRightId(I)V
- **7** apps, 7 uses: android.widget.EditText.onDragEvent(Landroid/view/DragEvent;)Z
- **7** apps, 7 uses: android.widget.FrameLayout.startActionModeForChild(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
- **7** apps, 7 uses: android.widget.TextView.setPrivateImeOptions(Ljava/lang/String;)V
- **6** apps, 8 uses: android.view.ViewGroup.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **6** apps, 6 uses: android.app.Activity.isLaunchedFromBubble()Z
- **6** apps, 6 uses: android.content.res.Resources.getMovie(I)Landroid/graphics/Movie;
