# Wide survey: 37 apps

Of the 28 apps built with Android's own Java/Kotlin (this runtime's route), **27** show a screen on the Linux bench (96%) and **22** run with no error logged (79%).

Of the **5** with errors logged, **0** stop first at native code that didn't load or link (the Arm bench runs the apps' own arm64 libraries); the other **5** are Grocy, OpenTasks, PFRuler, SecondScreen, Taskbar.

Past the first screen, the bench tapped **122** buttons, rows and tabs in **25** apps (never ones that pay, send, delete or sign in): **30** opened a screen, dialog or menu, and **3** caused an error (3 apps had an error after a tap).

## Speed on the bench

Across **25** apps the bench tapped: median tap response **1 ms** (slowest app 88 ms); frame rate after taps **60.0 fps** median, lowest 0.0 fps. These are the Linux bench's own numbers (its JVM, not an iPhone), kept to compare rounds.

## Where apps stop

| Stage | Apps |
|---|---|
| screen shown, clean | 22 |
| screen shown, errors logged | 5 |
| other engine (not this runtime) | 9 |
| stopped in its own native code | 1 |

## What the apps are built with

- **23** Java/Kotlin views
- **5** Jetpack Compose
- **3** flutter  _(Aves, Cashew, KitchenOwl)_
- **2** libgdx  _(AppleFlinger, PixelWheels)_
- **2** rn  _(Drip, Notesnook)_
- **1** xamarin  _(Keepass2Android)_
- **1** python  _(YTDLnis)_

## Native code libraries the apps ship (by apps; the native-code work covers these)

- **5** libandroidx.graphics.path.so  _(FreeOTPPlus, Notepad, ScrambledExif, SquircleCE, YTDLnis)_
- **4** libc++_shared.so  _(Aves, Drip, MPV, Notesnook)_
- **3** libapp.so  _(Aves, Cashew, KitchenOwl)_
- **3** libflutter.so  _(Aves, Cashew, KitchenOwl)_
- **2** libconscrypt_jni.so  _(EteSync, Grocy)_
- **2** libdartjni.so  _(Aves, KitchenOwl)_
- **2** libdatastore_shared_counter.so  _(Aves, KitchenOwl)_
- **2** libfbjni.so  _(Drip, Notesnook)_
- **2** libgdx-box2d.so  _(AppleFlinger, PixelWheels)_
- **2** libgdx-freetype.so  _(AppleFlinger, PixelWheels)_
- **2** libgdx.so  _(AppleFlinger, PixelWheels)_
- **2** libimage_processing_util_jni.so  _(FreeOTPPlus, Keepass2Android)_
- **2** libimagepipeline.so  _(Drip, Notesnook)_
- **2** libjsi.so  _(Drip, Notesnook)_
- **2** libmpv.so  _(Aves, MPV)_
- **2** libnative-filters.so  _(Drip, Notesnook)_
- **2** libnative-imagetranscoder.so  _(Drip, Notesnook)_
- **2** libsurface_util_jni.so  _(FreeOTPPlus, Keepass2Android)_
- **1** libRNQuickSQLite.so  _(Notesnook)_
- **1** libSystem.Globalization.Native.so  _(Keepass2Android)_
- **1** libSystem.IO.Compression.Native.so  _(Keepass2Android)_
- **1** libSystem.Native.so  _(Keepass2Android)_
- **1** libSystem.Security.Cryptography.Native.Android.so  _(Keepass2Android)_
- **1** libandroid-glob_ffmpeg.so  _(YTDLnis)_
- **1** libandroid-posix-semaphore_ffmpeg.so  _(YTDLnis)_
- **1** libandroid-posix-semaphore_python.so  _(YTDLnis)_
- **1** libandroid-support_bash.so  _(YTDLnis)_
- **1** libandroid-support_ffmpeg.so  _(YTDLnis)_
- **1** libandroid-support_python.so  _(YTDLnis)_
- **1** libaom_ffmpeg.so  _(YTDLnis)_
- **1** libaot-AndroidFileChooserBinding.dll.so  _(Keepass2Android)_
- **1** libaot-Azure.Core.dll.so  _(Keepass2Android)_
- **1** libaot-BouncyCastle.Cryptography.dll.so  _(Keepass2Android)_
- **1** libaot-CBOR.dll.so  _(Keepass2Android)_
- **1** libaot-DropboxBinding.dll.so  _(Keepass2Android)_
- **1** libaot-FluentFTP.dll.so  _(Keepass2Android)_
- **1** libaot-Java.Interop.dll.so  _(Keepass2Android)_
- **1** libaot-JavaFileStorageBindings.dll.so  _(Keepass2Android)_
- **1** libaot-KP2AKdbLibraryBinding.dll.so  _(Keepass2Android)_
- **1** libaot-KeePassLib2Android.dll.so  _(Keepass2Android)_

## Google checks flagged, not faked (by apps)

- **1** Google Cast  _(KiwiBrowser)_

## Errors after taps (by apps hit)

- **1** droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read the array length because "<local4>" is null  _(OpenTasks)_
- **1** droid-crash: onDraw (again, x2): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null  _(EteSync)_
- **1** droid-crash: onDraw (again, x3): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null  _(EteSync)_
- **1** droid-crash: onDraw: java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null  _(EteSync)_
- **1** droid-crash: onItemClick (again, x2): java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null  _(VanillaMusic)_
- **1** droid-crash: onItemClick: java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null  _(VanillaMusic)_

## Every app

| App | Source | Built with | Result | Smoothness | Taps past the first screen | Bench time |
|---|---|---|---|---|---|---|
| AppleFlinger | fdroid | libgdx | other engine (not this runtime) |  |  | 64 s |
| Aves | fdroid | flutter | other engine (not this runtime) |  |  | 43 s |
| CalculatorPP | fdroid | Java/Kotlin views | screen shown (47 views), clean | smooth (full relayout 0.2 ms, 40 views; one change 0.08 ms, 25 views) | 8 taps, 2 opened | 74 s |
| Cashew | gh | flutter | other engine (not this runtime) |  |  | 2 s |
| Drip | fdroid | rn | other engine (not this runtime) |  |  | 4 s |
| Equate | fdroid | Java/Kotlin views | screen shown (192 views), clean | smooth (full relayout 0.5 ms, 147 views; one change 0.04 ms, 12 views) | 8 taps, 2 opened | 68 s |
| EteSync | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.7 ms, 71 views; one change 0.28 ms, 12 views) | 7 taps, 1 opened | 141 s |
| Forecastie | fdroid | Java/Kotlin views | screen shown (56 views), clean | smooth (full relayout 0.7 ms, 209 views; one change 0.27 ms, 29 views) | 8 taps, 1 opened | 82 s |
| FreeOTPPlus | fdroid | Jetpack Compose | screen shown (15 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.05 ms, 8 views) | 1 taps, 0 opened | 97 s |
| GhostCommander | fdroid | Java/Kotlin views | screen shown (204 views), clean | smooth (full relayout 0.2 ms, 56 views; one change 0.06 ms, 11 views) | 8 taps, 2 opened | 125 s |
| Grocy | fdroid | Jetpack Compose | screen shown (69 views), errors logged | smooth (full relayout 0.2 ms, 39 views; one change 0.13 ms, 17 views) | 6 taps, 0 opened | 107 s |
| ImagePipe | fdroid | Java/Kotlin views | screen shown (79 views), clean | smooth (full relayout 0.3 ms, 61 views; one change 0.06 ms, 8 views) | 5 taps, 1 opened | 44 s |
| JustPlayer | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.3 ms, 63 views; one change 0.28 ms, 27 views) | 3 taps, 2 opened | 123 s |
| Keepass2Android | gh | xamarin | other engine (not this runtime) |  |  | 2 s |
| KitchenOwl | fdroid | flutter | other engine (not this runtime) |  |  | 6 s |
| KiwiBrowser | gh | Java/Kotlin views | stopped in its own native code (loading its libraries) | ? |  | 166 s |
| Lexica | fdroid | Java/Kotlin views | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 24 views; one change 0.56 ms, 20 views) | 7 taps, 6 opened | 97 s |
| MPV | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.08 ms, 10 views) | 3 taps, 3 opened | 102 s |
| NextcloudCookbook | fdroid | Java/Kotlin views | screen shown (16 views), clean | smooth (full relayout 0.6 ms, 18 views; one change 0.58 ms, 18 views) | 0 taps, 0 opened | 77 s |
| Notepad | fdroid | Jetpack Compose | screen shown (26 views), clean | smooth (full relayout 0.5 ms, 15 views; one change 0.54 ms, 10 views) | 4 taps, 4 opened | 132 s |
| Notesnook | gh | rn | other engine (not this runtime) |  |  | 1 s |
| OpenTasks | fdroid | Java/Kotlin views | screen shown (42 views), errors logged | main thread stalls while idle (42) | 2 taps, 1 opened, 1 error | 90 s |
| PFCodeScanner | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.08 ms, 11 views) | 6 taps, 0 opened | 128 s |
| PFMemory | fdroid | Java/Kotlin views | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 82 views; one change 0.08 ms, 15 views) | 6 taps, 2 opened | 74 s |
| PFPedometer | fdroid | Java/Kotlin views | screen shown (51 views), clean | smooth (full relayout 0.4 ms, 38 views; one change 0.33 ms, 24 views) | 6 taps, 0 opened | 131 s |
| PFRuler | fdroid | Java/Kotlin views | screen shown (50 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.04 ms, 6 views) | 0 taps, 0 opened | 94 s |
| PFShoppingList | fdroid | Java/Kotlin views | screen shown (82 views), clean | smooth (full relayout 0.2 ms, 88 views; one change 0.14 ms, 69 views) | 8 taps, 0 opened | 86 s |
| PixelWheels | fdroid | libgdx | other engine (not this runtime) |  |  | 81 s |
| ScrambledExif | fdroid | Jetpack Compose | screen shown (43 views), clean | smooth (full relayout 0.3 ms, 38 views; one change 0.22 ms, 21 views) | 1 taps, 0 opened | 96 s |
| SecondScreen | fdroid | Java/Kotlin views | screen shown (37 views), errors logged | smooth (full relayout 0.1 ms, 22 views; one change 0.05 ms, 8 views) | 1 taps, 1 opened | 71 s |
| SimpleLogin | fdroid | Java/Kotlin views | screen shown (111 views), clean | smooth (full relayout 0.9 ms, 78 views; one change 0.15 ms, 20 views) | 8 taps, 1 opened | 111 s |
| SquircleCE | fdroid | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) | 1 taps, 0 opened | 111 s |
| Taskbar | fdroid | Java/Kotlin views | screen shown (36 views), errors logged | smooth (full relayout 0.1 ms, 15 views; one change 0.06 ms, 10 views) | 1 taps, 0 opened | 71 s |
| Transdroid | fdroid | Java/Kotlin views | screen shown (26 views), clean | smooth (full relayout 0.1 ms, 28 views; one change 0.03 ms, 8 views) | 5 taps, 1 opened | 51 s |
| URLCheck | fdroid | Java/Kotlin views | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 22 views; one change 0.03 ms, 6 views) | 1 taps, 0 opened | 56 s |
| VanillaMusic | fdroid | Java/Kotlin views | screen shown (59 views), clean | smooth (full relayout 0.1 ms, 42 views; one change 0.04 ms, 10 views) | 8 taps, 0 opened, 2 errors | 67 s |
| YTDLnis | fdroid | python | other engine (not this runtime) |  |  | 5 s |

## Could not find a download

- GnuCash (fdroid:org.gnucash.android): https://f-droid.org/api/v1/packages/org.gnucash.android: HTTP Error 404: Not Found
- ZXingScanner (fdroid:com.google.zxing.client.android): https://f-droid.org/api/v1/packages/com.google.zxing.client.android: HTTP Error 404: Not Found
- GeometricWeather (fdroid:wangdaye.com.geometricweather): https://f-droid.org/api/v1/packages/wangdaye.com.geometricweather: HTTP Error 404: Not Found
- FBReader (fdroid:org.geometerplus.zlibrary.ui.android): https://f-droid.org/api/v1/packages/org.geometerplus.zlibrary.ui.android: HTTP Error 404: Not Found
- Materialistic (fdroid:io.github.hidroh.materialistic): https://f-droid.org/api/v1/packages/io.github.hidroh.materialistic: HTTP Error 404: Not Found
- Timber (fdroid:naman14.timber): https://f-droid.org/api/v1/packages/naman14.timber: HTTP Error 404: Not Found
- RetroMusic (izzy:code.name.monkey.retromusic): code.name.monkey.retromusic not in the IzzyOnDroid repo
- Blockinger (fdroid:org.blockinger.game): https://f-droid.org/api/v1/packages/org.blockinger.game: HTTP Error 404: Not Found
- QuranAndroid (fdroid:com.quran.labs.androidquran): https://f-droid.org/api/v1/packages/com.quran.labs.androidquran: HTTP Error 404: Not Found
- Mull (fdroid:us.spotco.fennec_dos): https://f-droid.org/api/v1/packages/us.spotco.fennec_dos: HTTP Error 404: Not Found
- Twidere (fdroid:org.mariotaku.twidere): https://f-droid.org/api/v1/packages/org.mariotaku.twidere: HTTP Error 404: Not Found
- Podcini (fdroid:ac.mdiq.podcini.R): https://f-droid.org/api/v1/packages/ac.mdiq.podcini.R: HTTP Error 404: Not Found
- SimpleGallery (fdroid:com.simplemobiletools.gallery.pro): https://f-droid.org/api/v1/packages/com.simplemobiletools.gallery.pro: HTTP Error 404: Not Found
- SimpleDraw (fdroid:com.simplemobiletools.draw.pro): https://f-droid.org/api/v1/packages/com.simplemobiletools.draw.pro: HTTP Error 404: Not Found
- OpenLauncher (fdroid:com.benny.openlauncher): https://f-droid.org/api/v1/packages/com.benny.openlauncher: HTTP Error 404: Not Found

---

# The apps on this runtime's route, in detail


| App | F-Droid build | Coverage | Headless result | Smoothness |
|---|---|---|---|---|
| CalculatorPP | src=fdroid:org.solovyev.android.calculator | 99.8% | screen shown (47 views), clean | smooth (full relayout 0.2 ms, 40 views; one change 0.08 ms, 25 views) |
| Equate | src=fdroid:com.llamacorp.equate | 99.9% | screen shown (192 views), clean | smooth (full relayout 0.5 ms, 147 views; one change 0.04 ms, 12 views) |
| EteSync | src=fdroid:com.etesync.syncadapter | 99.2% | screen shown (36 views), clean | smooth (full relayout 0.7 ms, 71 views; one change 0.28 ms, 12 views) |
| Forecastie | src=fdroid:cz.martykan.forecastie | 99.6% | screen shown (56 views), clean | smooth (full relayout 0.7 ms, 209 views; one change 0.27 ms, 29 views) |
| FreeOTPPlus | src=fdroid:org.liberty.android.freeotpplus | 98.9% | screen shown (15 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.05 ms, 8 views) |
| GhostCommander | src=fdroid:com.ghostsq.commander | 99.4% | screen shown (204 views), clean | smooth (full relayout 0.2 ms, 56 views; one change 0.06 ms, 11 views) |
| Grocy | src=fdroid:xyz.zedler.patrick.grocy | 99.8% | screen shown (69 views), errors logged | smooth (full relayout 0.2 ms, 39 views; one change 0.13 ms, 17 views) |
| ImagePipe | src=fdroid:de.kaffeemitkoffein.imagepipe | 99.7% | screen shown (79 views), clean | smooth (full relayout 0.3 ms, 61 views; one change 0.06 ms, 8 views) |
| JustPlayer | src=fdroid:com.brouken.player | 99.3% | screen shown (42 views), clean | smooth (full relayout 0.3 ms, 63 views; one change 0.28 ms, 27 views) |
| KiwiBrowser | src=gh:kiwibrowser/src.next:*arm64*.apk | 99.2% | headless didn't run | ? |
| Lexica | src=fdroid:com.serwylo.lexica | 99.4% | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 24 views; one change 0.56 ms, 20 views) |
| MPV | src=fdroid:is.xyz.mpv | 99.8% | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.08 ms, 10 views) |
| NextcloudCookbook | src=fdroid:de.micmun.android.nextcloudcookbook | 99.8% | screen shown (16 views), clean | smooth (full relayout 0.6 ms, 18 views; one change 0.58 ms, 18 views) |
| Notepad | src=fdroid:com.farmerbb.notepad | 99.1% | screen shown (26 views), clean | smooth (full relayout 0.5 ms, 15 views; one change 0.54 ms, 10 views) |
| OpenTasks | src=fdroid:org.dmfs.tasks | 99.4% | screen shown (42 views), errors logged | main thread stalls while idle (42) |
| PFCodeScanner | src=fdroid:com.secuso.privacyFriendlyCodeScanner | 99.4% | screen shown (39 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.08 ms, 11 views) |
| PFMemory | src=fdroid:org.secuso.privacyfriendlymemory | 99.0% | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 82 views; one change 0.08 ms, 15 views) |
| PFPedometer | src=fdroid:org.secuso.privacyfriendlyactivitytracker | 99.3% | screen shown (51 views), clean | smooth (full relayout 0.4 ms, 38 views; one change 0.33 ms, 24 views) |
| PFRuler | src=fdroid:org.secuso.privacyfriendlyruler | 99.4% | screen shown (50 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.04 ms, 6 views) |
| PFShoppingList | src=fdroid:privacyfriendlyshoppinglist.secuso.org.privacyfriendlyshoppinglist | 99.4% | screen shown (82 views), clean | smooth (full relayout 0.2 ms, 88 views; one change 0.14 ms, 69 views) |
| ScrambledExif | src=fdroid:com.jarsilio.android.scrambledeggsif | 99.7% | screen shown (43 views), clean | smooth (full relayout 0.3 ms, 38 views; one change 0.22 ms, 21 views) |
| SecondScreen | src=fdroid:com.farmerbb.secondscreen.free | 99.7% | screen shown (37 views), errors logged | smooth (full relayout 0.1 ms, 22 views; one change 0.05 ms, 8 views) |
| SimpleLogin | src=fdroid:io.simplelogin.android.fdroid | 99.4% | screen shown (111 views), clean | smooth (full relayout 0.9 ms, 78 views; one change 0.15 ms, 20 views) |
| SquircleCE | src=fdroid:com.blacksquircle.ui | 98.8% | screen shown (14 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) |
| Taskbar | src=fdroid:com.farmerbb.taskbar | 99.7% | screen shown (36 views), errors logged | smooth (full relayout 0.1 ms, 15 views; one change 0.06 ms, 10 views) |
| Transdroid | src=fdroid:org.transdroid.full | 99.8% | screen shown (26 views), clean | smooth (full relayout 0.1 ms, 28 views; one change 0.03 ms, 8 views) |
| URLCheck | src=fdroid:com.trianguloy.urlchecker | 99.3% | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 22 views; one change 0.03 ms, 6 views) |
| VanillaMusic | src=fdroid:ch.blinkenlights.android.vanilla | 99.8% | screen shown (59 views), clean | smooth (full relayout 0.1 ms, 42 views; one change 0.04 ms, 10 views) |

Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,
the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure
cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.


## What stops apps at launch (crashes, by apps hit)

- **1** ExceptionInInitializerError:  (in android.app.Activity.performCreate) <- NoSuchMethodException: <app>()  _(Taskbar)_
- **1** InflateException: Error inflating class <app>: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_ruler (in android.view.LayoutInflater.createView) <- Resources$NotFoundException: Drawable @drawable/ic_menu_ruler  _(PFRuler)_
- **1** NoSuchMethodError: '<app> android.window.SplashScreenView.getIconAnimationStart()' (in android.app.Activity$4$1$1.run)  _(Grocy)_
- **1** NullPointerException: Cannot read field "activityInfo" because the return value of "android.content.pm.PackageManager.resolveActivity(android.content.Intent, int)" is null (in android.os.AsyncTask$1.call)  _(SecondScreen)_
- **1** RuntimeException: Broken fragile delegate (in android.app.Activity.performCreate) <- NullPointerException: Cannot invoke "<app>()" because "<local0>" is null  _(OpenTasks)_

## Missing Android features hit while running (by apps hit)

- **1** ContentResolver.openInputStream android.resource://org.secuso.privacyfriendlymemory  _(PFMemory)_
- **1** android.content.ContentResolver.addStatusChangeListener()  _(EteSync)_
- **1** android.content.ContentResolver.getMasterSyncAutomatically()  _(EteSync)_
- **1** android.content.ContentResolver.getSyncAdapterTypes()  _(OpenTasks)_
- **1** android.content.ContentResolver.setMasterSyncAutomatically()  _(EteSync)_
- **1** android.content.Context.registerDeviceIdChangeListener()  _(JustPlayer)_
- **1** android.content.Context.unregisterDeviceIdChangeListener()  _(JustPlayer)_
- **1** android.media.MediaScannerConnection.scanFile()  _(JustPlayer)_
- **1** android.net.UrlQuerySanitizer.<init>  _(GhostCommander)_
- **1** android.net.UrlQuerySanitizer.unescape()  _(GhostCommander)_
- **1** android.util.TimingLogger.<init>  _(CalculatorPP)_
- **1** android.util.TimingLogger.addSplit()  _(CalculatorPP)_
- **1** android.util.TimingLogger.dumpToLog()  _(CalculatorPP)_
- **1** android.util.TimingLogger.reset()  _(CalculatorPP)_
- **1** android.view.SurfaceView.setSurfaceLifecycle()  _(JustPlayer)_
- **1** android.view.Window.setDecorCaptionShade()  _(SecondScreen)_
- **1** broadcast to org.andstatus.todoagenda android.intent.action.PROVIDER_CHANGED  _(OpenTasks)_
- **1** drawable ?activatable_background (a theme attribute the theme doesn't set)  _(Transdroid)_
- **1** drawable @android:mipmap/sym_def_app_icon = @android:mipmap/sym_def_app_icon (not in the build)  _(URLCheck)_
- **1** drawable @drawable/ic_menu_ruler = @drawable/ic_menu_ruler (not in the build)  _(PFRuler)_
- **1** framework drawable @android:drawable/ic_menu_myplaces  _(PFMemory)_
- **1** framework drawable @android:drawable/list_selector_background  _(VanillaMusic)_
- **1** system service print  _(Notepad)_
- **1** view class fragment  _(VanillaMusic)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **23** apps, 33 uses: android.view.textclassifier.TextClassifier
- **23** apps, 26 uses: android.view.textclassifier.TextClassificationManager
- **19** apps, 21 uses: android.view.SoundEffectConstants
- **17** apps, 51 uses: android.accessibilityservice.AccessibilityServiceInfo
- **17** apps, 36 uses: android.graphics.drawable.DrawableContainer$DrawableContainerState
- **16** apps, 30 uses: android.graphics.drawable.AnimatedStateListDrawable
- **15** apps, 84 uses: android.app.AppComponentFactory
- **15** apps, 23 uses: android.content.Intent$ShortcutIconResource
- **13** apps, 108 uses: android.app.RemoteAction
- **13** apps, 13 uses: android.app.SharedElementCallback$OnSharedElementsReadyListener
- **12** apps, 18 uses: android.view.RoundedCorner
- **12** apps, 12 uses: android.os.NetworkOnMainThreadException
- **11** apps, 35 uses: android.app.SharedElementCallback
- **11** apps, 22 uses: android.text.method.SingleLineTransformationMethod
- **11** apps, 11 uses: android.view.DragAndDropPermissions
- **10** apps, 90 uses: android.view.FrameMetrics
- **10** apps, 85 uses: android.print.PrintDocumentInfo$Builder
- **10** apps, 44 uses: android.print.PrintDocumentAdapter$LayoutResultCallback
- **10** apps, 32 uses: android.print.PrintDocumentAdapter$WriteResultCallback
- **10** apps, 29 uses: android.telephony.mbms.ServiceInfo
- **10** apps, 28 uses: android.print.PrintDocumentAdapter
- **10** apps, 16 uses: android.print.PageRange
- **10** apps, 15 uses: android.print.PrintManager
- **10** apps, 10 uses: android.graphics.drawable.ColorStateListDrawable
- **9** apps, 135 uses: android.location.GnssStatus
- **9** apps, 93 uses: android.view.WindowInsetsAnimationController
- **9** apps, 81 uses: android.location.GpsSatellite
- **9** apps, 78 uses: android.print.PrintAttributes
- **9** apps, 77 uses: android.print.pdf.PrintedPdfDocument
- **9** apps, 45 uses: android.graphics.RegionIterator
- **9** apps, 36 uses: android.location.GpsStatus
- **9** apps, 36 uses: android.print.PrintAttributes$MediaSize
- **9** apps, 27 uses: android.graphics.pdf.PdfDocument$Page
- **8** apps, 112 uses: android.print.PrintAttributes$Builder
- **8** apps, 34 uses: android.service.quicksettings.TileService
- **8** apps, 16 uses: android.location.GnssStatus$Callback
- **8** apps, 13 uses: android.graphics.pdf.PdfDocument$PageInfo
- **8** apps, 8 uses: android.print.PrintAttributes$Margins
- **7** apps, 68 uses: android.media.MediaDrm
- **7** apps, 19 uses: android.media.VolumeProvider
- **7** apps, 16 uses: android.app.ApplicationExitInfo
- **7** apps, 14 uses: android.hardware.HardwareBuffer
- **7** apps, 7 uses: android.telephony.SubscriptionManager
- **6** apps, 111 uses: android.view.inspector.PropertyReader
- **6** apps, 103 uses: android.view.inspector.PropertyMapper
- **6** apps, 93 uses: android.media.browse.MediaBrowser
- **6** apps, 63 uses: android.service.media.MediaBrowserService
- **6** apps, 29 uses: android.media.browse.MediaBrowser$MediaItem
- **6** apps, 22 uses: android.service.media.MediaBrowserService$Result
- **6** apps, 21 uses: android.view.inspector.InspectionCompanion$UninitializedPropertyMapException
- **6** apps, 17 uses: android.database.AbstractWindowedCursor
- **6** apps, 12 uses: android.content.res.loader.ResourcesLoader
- **6** apps, 10 uses: android.text.style.TtsSpan$Builder
- **6** apps, 7 uses: android.media.browse.MediaBrowser$ConnectionCallback
- **6** apps, 7 uses: android.media.browse.MediaBrowser$SubscriptionCallback
- **6** apps, 7 uses: android.service.media.MediaBrowserService$BrowserRoot
- **6** apps, 6 uses: android.content.res.loader.ResourcesProvider
- **6** apps, 6 uses: android.transition.PatternPathMotion
- **5** apps, 90 uses: android.media.RemoteControlClient$MetadataEditor
- **5** apps, 58 uses: android.media.RemoteControlClient

## Missing methods in classes the runtime has (static, by apps, then uses)

- **24** apps, 66 uses: android.content.pm.ResolveInfo.specificIndex:I
- **24** apps, 48 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **24** apps, 24 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **24** apps, 24 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **24** apps, 24 uses: android.widget.PopupWindow.setEnterTransition(Landroid/transition/Transition;)V
- **24** apps, 24 uses: android.widget.PopupWindow.setExitTransition(Landroid/transition/Transition;)V
- **23** apps, 37 uses: android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- **23** apps, 26 uses: android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **23** apps, 25 uses: android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
- **23** apps, 25 uses: android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **23** apps, 23 uses: android.view.Window$Callback.onPointerCaptureChanged(Z)V
- **22** apps, 41 uses: android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- **22** apps, 22 uses: android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;
- **22** apps, 22 uses: android.graphics.drawable.Icon.getResPackage()Ljava/lang/String;
- **21** apps, 46 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **21** apps, 21 uses: android.graphics.drawable.Icon.getUri()Landroid/net/Uri;
- **20** apps, 40 uses: android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **20** apps, 31 uses: android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
- **20** apps, 26 uses: android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
- **20** apps, 25 uses: android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode;
- **20** apps, 20 uses: android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(Landroid/text/Spannable;)V
- **20** apps, 20 uses: android.widget.EditText.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **20** apps, 20 uses: android.widget.EditText.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **20** apps, 20 uses: android.widget.FrameLayout.startActionModeForChild(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
- **19** apps, 49 uses: android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **19** apps, 19 uses: android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z
- **19** apps, 19 uses: android.widget.EditText.onTextContextMenuItem(I)Z
- **18** apps, 22 uses: android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **17** apps, 19 uses: android.view.DisplayCutout.<init>(Landroid/graphics/Rect;Ljava/util/List;)V
- **17** apps, 18 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **17** apps, 18 uses: android.view.View.addTouchables(Ljava/util/ArrayList;)V
- **17** apps, 17 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **17** apps, 17 uses: android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I
- **17** apps, 17 uses: android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon;
- **17** apps, 17 uses: android.view.MenuItem.getAlphabeticModifiers()I
- **17** apps, 17 uses: android.view.MenuItem.getIconTintList()Landroid/content/res/ColorStateList;
- **17** apps, 17 uses: android.view.MenuItem.getIconTintMode()Landroid/graphics/PorterDuff$Mode;
- **17** apps, 17 uses: android.view.MenuItem.getNumericModifiers()I
- **17** apps, 17 uses: android.view.MenuItem.setShortcut(CCII)Landroid/view/MenuItem;
- **17** apps, 17 uses: android.view.View.addKeyboardNavigationClusters(Ljava/util/Collection;I)V
- **17** apps, 17 uses: android.view.View.getNextClusterForwardId()I
- **17** apps, 17 uses: android.view.View.isImportantForAutofill()Z
- **17** apps, 17 uses: android.view.View.keyboardNavigationClusterSearch(Landroid/view/View;I)Landroid/view/View;
- **17** apps, 17 uses: android.view.View.restoreDefaultFocus()Z
- **17** apps, 17 uses: android.view.View.setNextClusterForwardId(I)V
- **16** apps, 16 uses: android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon;
- **16** apps, 16 uses: android.widget.LinearLayout.onProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **16** apps, 16 uses: android.widget.LinearLayout.onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V
- **15** apps, 18 uses: android.view.ViewGroup.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **15** apps, 17 uses: android.view.View.setAnimationMatrix(Landroid/graphics/Matrix;)V
- **15** apps, 15 uses: android.view.View.updateDragShadow(Landroid/view/View$DragShadowBuilder;)V
- **15** apps, 15 uses: android.widget.EditText.onDragEvent(Landroid/view/DragEvent;)Z
- **14** apps, 14 uses: android.content.res.Resources.getMovie(I)Landroid/graphics/Movie;
- **14** apps, 14 uses: android.content.res.Resources.getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V
- **14** apps, 14 uses: android.content.res.Resources.getValueForDensity(IILandroid/util/TypedValue;Z)V
- **14** apps, 14 uses: android.content.res.Resources.parseBundleExtras(Landroid/content/res/XmlResourceParser;Landroid/os/Bundle;)V
- **14** apps, 14 uses: android.view.Gravity.applyDisplay(ILandroid/graphics/Rect;Landroid/graphics/Rect;I)V
- **14** apps, 14 uses: android.view.View.cancelDragAndDrop()V
- **14** apps, 14 uses: android.view.View.dispatchFinishTemporaryDetach()V
- **14** apps, 14 uses: android.view.View.dispatchStartTemporaryDetach()V
