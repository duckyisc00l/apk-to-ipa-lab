# Wide survey: 224 apps

Of the 189 apps built with Android's own Java/Kotlin (this runtime's route), **188** show a screen on the Linux bench (99%) and **142** run with no error logged (75%).

Of the **46** with errors logged, **39** stop first at native code the Linux bench can't load (it has none of Android's .so libraries); the other **7** are FossifyMessages, ImageToolbox, NetGuard, SGTPuzzles, Shizuku, TorBrowser, TrailSense.

Past the first screen, the bench tapped **746** buttons, rows and tabs in **146** apps (never ones that pay, send, delete or sign in): **147** opened a screen, dialog or menu, and **9** caused an error (9 apps had an error after a tap).

**8** of those taps brought up the keyboard for a text box the app draws itself (Compose and the like); typed letters showed on screen after **6** of them.

## Speed on the bench

Across **146** apps the bench tapped: median tap response **13 ms** (slowest app 262 ms); frame rate after taps **60.0 fps** median, lowest 55.0 fps. These are the Linux bench's own numbers (its JVM, not an iPhone), kept to compare rounds.

Slower than last round:

- **BinaryEye**: tap response 44 ms -> 73 ms

## Where apps stop

| Stage | Apps |
|---|---|
| screen shown, clean | 142 |
| screen shown, errors logged | 46 |
| other engine (not this runtime) | 28 |
| download failed | 7 |
| ? | 1 |

## What the apps are built with

- **103** Jetpack Compose
- **86** Java/Kotlin views
- **7** native-cpp  _(AnyDesk, Kodi, Lemuroid, Luanti, RetroArch, SuperTuxKart, Tuxpaint)_
- **7** flutter  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, RustDesk)_
- **5** rn  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** gomobile  _(Feeder, ProtonVPN, RethinkDNS, Tailscale, v2rayNG)_
- **3** libgdx  _(Antimine, ShatteredPD, Unciv)_
- **1** qt  _(OsmAnd)_

## Native code libraries the apps ship (by apps; the native-code work covers these)

- **94** libandroidx.graphics.path.so  _(Amethyst, AnkiDroid, AudioRecorder, AuroraStore, Bitwarden, BitwardenAuth, BooksStory, BreezyWeather, CPUInfo, Catima, ClockYou, ConnectBot, …)_
- **47** libdatastore_shared_counter.so  _(Amethyst, Bitwarden, BitwardenAuth, BooksStory, CPUInfo, Droidify, DuckDuckGo, ElementX, EnteAuth, Fennec, Firefox, FitoTrack, …)_
- **27** libimage_processing_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, ImageToolbox, J2MELoader, …)_
- **26** libsurface_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, ImageToolbox, J2MELoader, …)_
- **23** libc++_shared.so  _(AdAway, Element, ImageToolbox, J2MELoader, Jami, JitsiMeet, Joplin, Kodi, LibreOfficeViewer, Linphone, Luanti, OpenSudoku, …)_
- **14** libconscrypt_jni.so  _(AntennaPod, ConnectBot, DAVx5, Fedilab, KeyMapper, Nextcloud, NextcloudTalk, Pachli, Session, Signal, Tusky, Tuta, …)_
- **13** libjnidispatch.so  _(Bitwarden, BitwardenAuth, Element, ElementX, Fennec, Firefox, FirefoxFocus, ImageToolbox, NextcloudTalk, ProtonVPN, TorBrowser, Tuta, …)_
- **11** libsqlcipher.so  _(DuckDuckGo, ElementX, FluffyChat, KeyguardBW, MoneyManagerEx, MyExpenses, NextcloudTalk, Session, Signal, Tuta, Wire)_
- **7** libapp.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, RustDesk)_
- **7** libflutter.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, RustDesk)_
- **6** libdartjni.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium)_
- **6** libjingle_peerconnection_so.so  _(Amethyst, Element, FluffyChat, JitsiMeet, NextcloudTalk, Session)_
- **6** libsentry-android.so  _(AdAway, Element, ElementX, EnteAuth, ProtonVPN, Twire)_
- **6** libsentry.so  _(AdAway, Element, ElementX, EnteAuth, ProtonVPN, Twire)_
- **5** libfbjni.so  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** libfreebl3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libgojni.so  _(Feeder, ProtonVPN, RethinkDNS, Tailscale, v2rayNG)_
- **5** libhermestooling.so  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** libimagepipeline.so  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** libjsi.so  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** libmaplibre.so  _(EVMap, Element, Immich, Trackbook, Wikipedia)_
- **5** libnative-filters.so  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** libnative-imagetranscoder.so  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** libnss3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libpl_droidsonroids_gif.so  _(Eternity, FossifyGallery, GitNex, Nextcloud, ntfy)_
- **5** libreactnative.so  _(Element, JitsiMeet, Joplin, StandardNotes, Zoom)_
- **5** libsoftokn3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libsqlite3.so  _(EnteAuth, Immich, LibreOfficeViewer, Lichess, Zoom)_
- **5** libsqliteJni.so  _(Amethyst, NewPipe, Pachli, StreetComplete, Tasks)_
- **4** libanimation-decoder-gif.so  _(Fedilab, ImageToolbox, Pachli, Tusky)_
- **4** libavcodec.so  _(J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **4** libavformat.so  _(J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **4** libavif_android.so  _(Fedilab, FossifyGallery, Pachli, Tusky)_
- **4** libavutil.so  _(J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **4** libcronet.143.0.7445.0.so  _(HomeAssistant, Immich, Lichess, Obtainium)_
- **4** libgkcodecs.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libjpeg.so  _(ImageToolbox, Linphone, Seafile, TranslateYou)_
- **4** liblgpllibs.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libmegazord.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libmozavcodec.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_

## Google checks flagged, not faked (by apps)

- **11** Credential Manager  _(Bitwarden, BitwardenAuth, Brave, Cromite, DAVx5, KeePassDX, MyExpenses, Signal, Telegram, Vivaldi, WhatsApp)_
- **3** Play Integrity  _(Brave, Telegram, WhatsApp)_
- **3** Google Cast  _(Brave, Telegram, Vivaldi)_
- **3** Google Pay  _(Fennec, Signal, Telegram)_
- **3** Wear OS  _(KeyguardBW, Telegram, WhatsApp)_
- **1** SafetyNet  _(Brave)_
- **1** In-app updates  _(Brave)_
- **1** One Tap / Identity sign-in  _(Signal)_
- **1** Nearby  _(WhatsApp)_

## Errors after taps (by apps hit)

- **2** droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity (again, x2): java.lang.IllegalStateException: ClassLoader mismatch detected.  _(Brave, Cromite)_
- **1** droid-crash: Handler (again, x2): java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null  _(LibreOfficeViewer)_
- **1** droid-crash: Handler: java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null  _(LibreOfficeViewer)_
- **1** droid-crash: frame: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null  _(LibreOfficeViewer)_
- **1** droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{452c8a40} is not attached to a window  _(FitoTrack)_
- **1** droid-crash: layout: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null  _(LibreOfficeViewer)_
- **1** droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.canRedoMove()" because "this.game" is null  _(DroidFish)_
- **1** droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.getLastMove()" because "this.game" is null  _(DroidFish)_
- **1** droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils  _(OpenVPN)_
- **1** droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x2): java.lang.NoSuchFieldException: mClassLoader  _(Vivaldi)_
- **1** droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x3): java.lang.NoSuchFieldException: mClassLoader  _(Vivaldi)_
- **1** droid-crash: start org.libreoffice.LibreOfficeMainActivity: java.lang.UnsatisfiedLinkError: no nspr4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(LibreOfficeViewer)_
- **1** droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again  _(Vivaldi)_
- **1** droid-crash: uncaught on main @coroutine#23: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'  _(VLC)_
- **1** droid-crash: uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-2: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-3: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-4: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-5: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-6: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-7: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-8: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_

## Every app

| App | Source | Built with | Result | Smoothness | Taps past the first screen | Bench time |
|---|---|---|---|---|---|---|
| AdAway | fdroid | Java/Kotlin views | screen shown (61 views), clean | smooth (full relayout 2.9 ms, 66 views; one change 2.54 ms, 55 views) | 4 taps, 0 opened | 117 s |
| Aegis | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.7 ms, 20 views; one change 0.6 ms, 14 views) | 3 taps, 0 opened | 111 s |
| AmazeFiles | fdroid | Java/Kotlin views | screen shown (81 views), clean | smooth (full relayout 1.5 ms, 238 views; one change 0.56 ms, 56 views) | 8 taps, 1 opened | 120 s |
| Amethyst | fdroid | Jetpack Compose | screen shown (24 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) | 4 taps, 1 opened | 421 s |
| AndBible | fdroid | Java/Kotlin views | screen shown (103 views), errors logged | smooth (full relayout 0.3 ms, 19 views; one change 0.23 ms, 9 views) | 0 taps, 0 opened | 268 s |
| AndorsTrail | fdroid | Java/Kotlin views | screen shown (50 views), clean | smooth (full relayout 0.2 ms, 39 views; one change 0.04 ms, 9 views) | 1 taps, 1 opened | 206 s |
| AnkiDroid | fdroid | Jetpack Compose | screen shown (40 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.18 ms, 11 views) | 2 taps, 0 opened | 149 s |
| AntennaPod | fdroid | Java/Kotlin views | screen shown (80 views), clean | smooth (full relayout 0.5 ms, 119 views; one change 0.04 ms, 11 views) |  | 117 s |
| Antimine | fdroid | libgdx | other engine (not this runtime) |  |  | 20 s |
| AnyDesk | url | native-cpp | other engine (not this runtime) |  |  | 5 s |
| AnyMemo | fdroid | Java/Kotlin views | screen shown (80 views), clean | smooth (full relayout 1.1 ms, 101 views; one change 0.35 ms, 17 views) | 8 taps, 4 opened | 271 s |
| AnySoftKeyboard | fdroid | Java/Kotlin views | screen shown (69 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.09 ms, 15 views) | 8 taps, 0 opened | 99 s |
| AppManager | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.3 ms, 52 views; one change 0.22 ms, 40 views) | 8 taps, 8 opened | 435 s |
| AudioRecorder | fdroid | Jetpack Compose | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 2 taps, 0 opened | 117 s |
| AuroraStore | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 2 opened | 178 s |
| Auxio | fdroid | Java/Kotlin views | screen shown (125 views), clean | smooth (full relayout 2.7 ms, 167 views; one change 0.35 ms, 21 views) | 8 taps, 0 opened | 95 s |
| BinaryEye | fdroid | Java/Kotlin views | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.12 ms, 25 views) | 1 taps, 0 opened, 1 error | 74 s |
| Bitwarden | gh | Jetpack Compose | screen shown (91 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 6 views) | 0 taps, 0 opened | 261 s |
| BitwardenAuth | gh | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.12 ms, 8 views) | 5 taps, 0 opened | 217 s |
| Blokish | fdroid | Java/Kotlin views | screen shown (134 views), clean | smooth (full relayout 0.3 ms, 133 views; one change 0.08 ms, 13 views) | 4 taps, 0 opened | 97 s |
| BooksStory | fdroid | Jetpack Compose | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 8 views; one change 0.14 ms, 8 views) | 8 taps, 0 opened | 208 s |
| Brave | gh | Jetpack Compose | screen shown (45 views), errors logged | smooth (full relayout 0.1 ms, 25 views; one change 0.06 ms, 14 views) | 1 taps, 0 opened, 1 error | 391 s |
| BreezyWeather | fdroid | Jetpack Compose | screen shown (93 views), errors logged | smooth (full relayout 0.1 ms, 16 views; one change 0.09 ms, 9 views) | 1 taps, 0 opened | 235 s |
| CPUInfo | fdroid | Jetpack Compose | screen shown (70 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 6 views) | 8 taps, 0 opened | 78 s |
| Catima | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 18 views; one change 0.15 ms, 11 views) | 3 taps, 0 opened | 96 s |
| ClockYou | fdroid | Jetpack Compose | screen shown (15 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) | 3 taps, 0 opened | 82 s |
| ConnectBot | fdroid | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 8 taps, 1 opened | 147 s |
| Cromite | gh | Jetpack Compose | screen shown (46 views), errors logged | smooth (full relayout 0.1 ms, 25 views; one change 0.05 ms, 14 views) | 1 taps, 0 opened, 1 error | 266 s |
| Currency | fdroid | Java/Kotlin views | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.07 ms, 15 views) | 8 taps, 0 opened | 53 s |
| DAVx5 | fdroid | Jetpack Compose | screen shown (12 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 2 taps, 0 opened | 172 s |
| Diary | fdroid | Java/Kotlin views | screen shown (335 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.04 ms, 8 views) | 0 taps, 0 opened | 52 s |
| DroidFish | fdroid | Java/Kotlin views | screen shown (47 views), errors logged | smooth (full relayout 0.1 ms, 42 views; one change 0.06 ms, 15 views) | 8 taps, 2 opened, 2 errors | 101 s |
| Droidify | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 1.6 ms, 49 views; one change 0.19 ms, 26 views) | 7 taps, 0 opened | 149 s |
| DuckDuckGo | fdroid | Jetpack Compose | screen shown (73 views), errors logged | smooth (full relayout 0.9 ms, 47 views; one change 0.62 ms, 38 views) | 6 taps, 0 opened | 429 s |
| EVMap | fdroid | Jetpack Compose | screen shown (105 views), errors logged | smooth (full relayout 0.2 ms, 33 views; one change 0.06 ms, 9 views) | 1 taps, 1 opened | 447 s |
| Editor | fdroid | Java/Kotlin views | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.04 ms, 11 views) | 0 taps, 0 opened | 46 s |
| Element | fdroid | rn | other engine (not this runtime) |  |  | 16 s |
| ElementX | fdroid | Jetpack Compose | screen shown (62 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 479 s |
| EnteAuth | fdroid | flutter | other engine (not this runtime) |  |  | 5 s |
| EscapePod | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.9 ms, 27 views; one change 0.42 ms, 15 views) | 6 taps, 3 opened | 89 s |
| Etar | fdroid | Java/Kotlin views | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 51 views; one change 0.09 ms, 14 views) | 8 taps, 2 opened | 108 s |
| Eternity | fdroid | Java/Kotlin views | screen shown (46 views), clean | smooth (full relayout 1.2 ms, 84 views; one change 0.31 ms, 14 views) | 8 taps, 2 opened | 123 s |
| FDroid | fdroid | Jetpack Compose | screen shown (95 views), clean | smooth (full relayout 0.2 ms, 8 views; one change 0.28 ms, 8 views) | 4 taps, 0 opened | 237 s |
| FairEmail | fdroid | Jetpack Compose | screen shown (57 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 540 s |
| Fedilab | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.8 ms, 21 views; one change 0.67 ms, 14 views) | 8 taps, 2 opened | 344 s |
| Feeder | fdroid | gomobile | other engine (not this runtime) |  |  | 5 s |
| Fennec | fdroid | Jetpack Compose | screen shown (79 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 491 s |
| Firefox | special | Jetpack Compose | screen shown (79 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.01 ms, 2 views) | 0 taps, 0 opened | 510 s |
| FirefoxFocus | special | Jetpack Compose | screen shown (50 views), errors logged | smooth (full relayout 0.1 ms, 12 views; one change 0.09 ms, 10 views) | 3 taps, 1 opened | 305 s |
| FitoTrack | fdroid | Jetpack Compose | screen shown (20 views), clean | smooth (full relayout 0.6 ms, 17 views; one change 0.06 ms, 8 views) | 1 taps, 1 opened | 110 s |
| FlorisBoard | fdroid | Jetpack Compose | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 0 taps, 0 opened | 124 s |
| FluffyChat | fdroid | flutter | other engine (not this runtime) |  |  | 7 s |
| FossifyCalc | fdroid | Jetpack Compose | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 177 views; one change 0.14 ms, 11 views) | 2 taps, 2 opened | 96 s |
| FossifyCalendar | fdroid | Jetpack Compose | screen shown (278 views), clean | smooth (full relayout 0.9 ms, 295 views; one change 0.55 ms, 99 views) | 8 taps, 3 opened | 133 s |
| FossifyCamera | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 55 views; one change 0.46 ms, 38 views) | 8 taps, 1 opened | 104 s |
| FossifyClock | fdroid | Jetpack Compose | screen shown (80 views), clean | smooth (full relayout 2.4 ms, 101 views; one change 0.69 ms, 17 views) | 8 taps, 3 opened | 112 s |
| FossifyContacts | fdroid | Jetpack Compose | screen shown (88 views), clean | smooth (full relayout 1.4 ms, 98 views; one change 0.62 ms, 20 views) | 8 taps, 5 opened | 137 s |
| FossifyFiles | fdroid | Jetpack Compose | screen shown (123 views), clean | smooth (full relayout 1.8 ms, 142 views; one change 0.86 ms, 18 views) | 8 taps, 2 opened | 143 s |
| FossifyGallery | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 27 views; one change 0.18 ms, 13 views) | 2 taps, 0 opened | 161 s |
| FossifyKeyboard | fdroid | Jetpack Compose | screen shown (43 views), clean | smooth (full relayout 0.3 ms, 59 views; one change 0.06 ms, 16 views) | 2 taps, 2 opened | 129 s |
| FossifyMessages | fdroid | Jetpack Compose | screen shown (25 views), errors logged | smooth (full relayout 0.2 ms, 24 views; one change 0.1 ms, 13 views) | 1 taps, 0 opened | 95 s |
| FossifyMusic | fdroid | Jetpack Compose | screen shown (66 views), clean | smooth (full relayout 0.8 ms, 143 views; one change 0.55 ms, 61 views) | 8 taps, 2 opened | 111 s |
| FossifyNotes | fdroid | Jetpack Compose | screen shown (25 views), clean | smooth (full relayout 0.4 ms, 22 views; one change 0.24 ms, 16 views) | 5 taps, 1 opened | 124 s |
| FossifyPaint | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.13 ms, 11 views) | 4 taps, 2 opened | 226 s |
| FossifyPhone | fdroid | Jetpack Compose | screen shown (68 views), clean | smooth (full relayout 0.6 ms, 84 views; one change 0.3 ms, 20 views) | 3 taps, 1 opened | 78 s |
| FossifyRecorder | fdroid | Jetpack Compose | screen shown (84 views), clean | smooth (full relayout 0.8 ms, 102 views; one change 0.11 ms, 13 views) | 8 taps, 8 opened | 97 s |
| GPSLogger | fdroid | Java/Kotlin views | screen shown (71 views), clean | smooth (full relayout 0.9 ms, 266 views; one change 0.31 ms, 141 views) | 8 taps, 6 opened | 109 s |
| Gadgetbridge | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.4 ms, 33 views; one change 0.38 ms, 22 views) | 7 taps, 1 opened | 273 s |
| GitNex | fdroid | Jetpack Compose | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 61 views; one change 0.13 ms, 21 views) | 7 taps, 3 opened | 106 s |
| Gotify | fdroid | Java/Kotlin views | screen shown (19 views), clean | smooth (full relayout 0.9 ms, 21 views; one change 0.95 ms, 19 views) | 2 taps, 1 opened | 123 s |
| Gramophone | izzy | Jetpack Compose | screen shown (184 views), clean | smooth (full relayout 1.7 ms, 114 views; one change 0.27 ms, 16 views) | 7 taps, 1 opened | 142 s |
| HeliBoard | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.04 ms, 6 views) | 8 taps, 0 opened | 154 s |
| HomeAssistant | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.12 ms, 8 views) | 8 taps, 0 opened | 599 s |
| ImageToolbox | fdroid | Jetpack Compose | screen shown (66 views), errors logged | smooth (full relayout 0.1 ms, 13 views; one change 0.09 ms, 8 views) | 1 taps, 0 opened | 276 s |
| Immich | gh | flutter | other engine (not this runtime) |  |  | 2 s |
| InnerTune | izzy | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.04 ms, 6 views) | 5 taps, 0 opened | 126 s |
| J2MELoader | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.5 ms, 46 views; one change 0.18 ms, 14 views) | 6 taps, 4 opened | 135 s |
| Jami | fdroid | Java/Kotlin views | screen shown (46 views), clean | smooth (full relayout 0.6 ms, 70 views; one change 0.48 ms, 64 views) | 4 taps, 0 opened | 136 s |
| Jellyfin | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 29 views; one change 0.06 ms, 14 views) | 2 taps, 2 opened | 153 s |
| Jerboa | fdroid | Jetpack Compose | screen shown (92 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.11 ms, 11 views) | 8 taps, 1 opened | 198 s |
| JitsiMeet | fdroid | rn | other engine (not this runtime) |  |  | 7 s |
| Joplin | gh | rn | other engine (not this runtime) |  |  | 5 s |
| K9Mail | fdroid | Jetpack Compose | screen shown (52 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) | 4 taps, 0 opened | 211 s |
| KDEConnect | fdroid | Jetpack Compose | screen shown (20 views), clean | smooth (full relayout 0.5 ms, 41 views; one change 0.22 ms, 14 views) | 8 taps, 3 opened | 134 s |
| KISS | fdroid | Java/Kotlin views | screen shown (44 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.1 ms, 12 views) | 8 taps, 0 opened | 82 s |
| KOReader | fdroid | Java/Kotlin views | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 97 s |
| KeePassDX | fdroid | Java/Kotlin views | screen shown (44 views), clean | smooth (full relayout 0.7 ms, 25 views; one change 0.31 ms, 14 views) | 1 taps, 0 opened | 189 s |
| KeyMapper | fdroid | Jetpack Compose | screen shown (67 views), clean | smooth (full relayout 2.5 ms, 20 views; one change 0.13 ms, 11 views) | 8 taps, 2 opened | 132 s |
| KeyguardBW | gh | Jetpack Compose | screen shown (23 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 3 views) | 0 taps, 0 opened | 195 s |
| Kodi | page | native-cpp | other engine (not this runtime) |  |  | 2 s |
| Kore | fdroid | Java/Kotlin views | screen shown (35 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.08 ms, 13 views) | 1 taps, 0 opened | 103 s |
| Kvaesitso | fdroid | Jetpack Compose | screen shown (46 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) | 8 taps, 0 opened | 204 s |
| Lawnchair | gh | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 0.4 ms, 39 views; one change 0.1 ms, 12 views) | 4 taps, 0 opened | 98 s |
| Lemuroid | fdroid | native-cpp | other engine (not this runtime) |  |  | 2 s |
| LibreOfficeViewer | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.4 ms, 32 views; one change 0.22 ms, 11 views) | 4 taps, 1 opened, 1 error | 150 s |
| LibreTorrent | fdroid | Jetpack Compose | screen shown (52 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 87 s |
| LibreTube | fdroid | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 0.6 ms, 50 views; one change 0.47 ms, 13 views) | 8 taps, 0 opened | 108 s |
| Librera | fdroid | Jetpack Compose | screen shown (44 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 86 s |
| Lichess | fdroid | flutter | other engine (not this runtime) |  |  | 5 s |
| Lightning | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.6 ms, 79 views; one change 0.25 ms, 21 views) | 1 taps, 0 opened | 65 s |
| Linphone | fdroid | Jetpack Compose | screen shown (33 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.01 ms, 2 views) | 0 taps, 0 opened | 135 s |
| LocalSend | fdroid | flutter | other engine (not this runtime) |  |  | 2 s |
| LoopHabits | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 1 ms, 26 views; one change 0.66 ms, 10 views) | 7 taps, 0 opened | 108 s |
| Luanti | fdroid | native-cpp | other engine (not this runtime) |  |  | 46 s |
| MALP | fdroid | Java/Kotlin views | screen shown (101 views), clean | smooth (full relayout 0.8 ms, 157 views; one change 0.16 ms, 40 views) | 8 taps, 1 opened | 94 s |
| MEGA | url | ? | download failed |  |  | 0 s |
| Markor | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 1.1 ms, 29 views; one change 0.61 ms, 10 views) | 6 taps, 0 opened | 204 s |
| Mastodon | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 41 views; one change 0.09 ms, 24 views) | 1 taps, 1 opened | 82 s |
| MaterialFiles | fdroid | Jetpack Compose | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 164 s |
| Mindustry | fdroid | Java/Kotlin views | screen shown (26 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 0 taps, 0 opened | 122 s |
| MoneyManagerEx | fdroid | Java/Kotlin views | screen shown (64 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.22 ms, 14 views) | 2 taps, 0 opened | 207 s |
| Moonlight | fdroid | Java/Kotlin views | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 5 views) | 0 taps, 0 opened | 83 s |
| Moshidon | fdroid | Java/Kotlin views | screen shown (45 views), clean | smooth (full relayout 0.5 ms, 45 views; one change 0.32 ms, 18 views) | 1 taps, 1 opened | 94 s |
| MuPDF | fdroid | Java/Kotlin views | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 3 views) | 0 taps, 0 opened | 75 s |
| Mullvad | fdroid | Jetpack Compose | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.09 ms, 6 views) | 0 taps, 0 opened | 149 s |
| MyExpenses | fdroid | Jetpack Compose | screen shown (26 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) | 5 taps, 0 opened | 514 s |
| NeoBackup | fdroid | Jetpack Compose | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) | 4 taps, 0 opened | 151 s |
| NeoStore | fdroid | Jetpack Compose | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) | 8 taps, 6 opened | 127 s |
| NetGuard | fdroid | Java/Kotlin views | screen shown (18 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 55 s |
| NewPipe | fdroid | Jetpack Compose | screen shown (79 views), clean | smooth (full relayout 3.9 ms, 193 views; one change 0.58 ms, 15 views) | 8 taps, 8 opened | 298 s |
| NextPlayer | fdroid | Jetpack Compose | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) | 2 taps, 0 opened | 266 s |
| Nextcloud | fdroid | Jetpack Compose | screen shown (31 views), clean | smooth (full relayout 0.5 ms, 38 views; one change 0.43 ms, 33 views) | 4 taps, 0 opened | 622 s |
| NextcloudDeck | fdroid | Jetpack Compose | screen shown (15 views), clean | smooth (full relayout 0.7 ms, 16 views; one change 0.75 ms, 16 views) | 0 taps, 0 opened | 312 s |
| NextcloudNotes | fdroid | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.1 ms, 19 views) | 0 taps, 0 opened | 280 s |
| NextcloudTalk | fdroid | Jetpack Compose | screen shown (56 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 214 s |
| Noice | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.7 ms, 30 views; one change 0.5 ms, 10 views) | 5 taps, 0 opened | 101 s |
| NordVPN | url | ? | download failed |  |  | 0 s |
| Notally | fdroid | Java/Kotlin views | screen shown (26 views), clean | smooth (full relayout 0.8 ms, 49 views; one change 0.11 ms, 11 views) | 2 taps, 0 opened | 88 s |
| Notes | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.04 ms, 8 views) | 0 taps, 0 opened | 49 s |
| Obtainium | fdroid | flutter | other engine (not this runtime) |  |  | 4 s |
| Odyssey | fdroid | Java/Kotlin views | screen shown (77 views), clean | smooth (full relayout 0.7 ms, 120 views; one change 0.09 ms, 14 views) | 8 taps, 0 opened | 107 s |
| Oeffi | fdroid | Java/Kotlin views | screen shown (71 views), clean | smooth (full relayout 0.6 ms, 45 views; one change 0.33 ms, 18 views) | 2 taps, 0 opened | 82 s |
| Olauncher | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.2 ms, 19 views; one change 0.1 ms, 11 views) | 5 taps, 1 opened | 89 s |
| OpenCamera | fdroid | Java/Kotlin views | screen shown (43 views), clean | smooth (full relayout 0.2 ms, 30 views; one change 0.07 ms, 7 views) | 8 taps, 3 opened | 89 s |
| OpenKeychain | fdroid | Java/Kotlin views | screen shown (35 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.08 ms, 12 views) | 3 taps, 0 opened | 183 s |
| OpenSudoku | fdroid | Jetpack Compose | screen shown (115 views), clean | smooth (full relayout 0.4 ms, 15 views; one change 0.4 ms, 10 views) | 8 taps, 1 opened | 150 s |
| OpenTracks | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.09 ms, 12 views) | 4 taps, 0 opened | 124 s |
| OpenVPN | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.3 ms, 53 views; one change 0.13 ms, 15 views) | 8 taps, 0 opened, 1 error | 131 s |
| OrganicMaps | fdroid | Java/Kotlin views | screen shown (38 views), errors logged | smooth (full relayout 0.2 ms, 13 views; one change 0.18 ms, 9 views) | 0 taps, 0 opened | 103 s |
| OsmAnd | fdroid | qt | other engine (not this runtime) |  |  | 14 s |
| OuterTune | izzy | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 0 opened | 151 s |
| PCAPdroid | fdroid | Java/Kotlin views | screen shown (60 views), errors logged | smooth (full relayout 1.5 ms, 34 views; one change 0.79 ms, 10 views) | 7 taps, 0 opened | 123 s |
| PFDicer | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 16 views; one change 0.06 ms, 11 views) | 2 taps, 0 opened | 144 s |
| PFNotes | fdroid | Java/Kotlin views | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.09 ms, 11 views) | 5 taps, 0 opened | 89 s |
| PFSudoku | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.16 ms, 12 views) | 5 taps, 0 opened | 140 s |
| PFTodo | fdroid | Java/Kotlin views | screen shown (41 views), clean | smooth (full relayout 0.4 ms, 25 views; one change 0.27 ms, 10 views) | 6 taps, 0 opened | 117 s |
| PPSSPP | fdroid | Java/Kotlin views | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.06 ms, 14 views) | 1 taps, 0 opened | 93 s |
| Pachli | fdroid | Jetpack Compose | screen shown (24 views), clean | smooth (full relayout 0.4 ms, 23 views; one change 0.3 ms, 13 views) | 1 taps, 1 opened | 306 s |
| PassAndroid | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.7 ms, 54 views; one change 0.27 ms, 13 views) | 8 taps, 1 opened | 141 s |
| PipePipe | fdroid | Jetpack Compose | screen shown (252 views), clean | smooth (full relayout 5.5 ms, 220 views; one change 0.4 ms, 17 views) | 8 taps, 4 opened | 207 s |
| PixelDroid | fdroid | Jetpack Compose | screen shown (18 views), clean | smooth (full relayout 0.4 ms, 28 views; one change 0.44 ms, 28 views) | 1 taps, 1 opened | 148 s |
| PrivacyBrowser | fdroid | ? | download failed |  |  | 0 s |
| ProtonCalendar | url | ? | download failed |  |  | 0 s |
| ProtonDrive | url | ? | download failed |  |  | 0 s |
| ProtonMail | url | ? | download failed |  |  | 0 s |
| ProtonPass | url | ? | download failed |  |  | 0 s |
| ProtonVPN | fdroid | gomobile | other engine (not this runtime) |  |  | 4 s |
| QuickDic | fdroid | Java/Kotlin views | screen shown (1937 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.04 ms, 16 views) | 8 taps, 0 opened | 70 s |
| Quillpad | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 0 opened | 105 s |
| RadioDroid | fdroid | Java/Kotlin views | screen shown (99 views), clean | smooth (full relayout 1.3 ms, 202 views; one change 0.2 ms, 20 views) | 8 taps, 1 opened | 280 s |
| ReadYou | fdroid | Jetpack Compose | screen shown (15 views), clean | main thread stalls while idle (3) | 1 taps, 0 opened | 153 s |
| RedReader | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.4 ms, 29 views; one change 0.21 ms, 14 views) | 2 taps, 1 opened | 144 s |
| RethinkDNS | fdroid | gomobile | other engine (not this runtime) |  |  | 3 s |
| RetroArch | fdroid | native-cpp | other engine (not this runtime) |  |  | 4 s |
| RevolutionIRC | fdroid | Java/Kotlin views | screen shown (19 views), clean | smooth (full relayout 0.7 ms, 44 views; one change 0.12 ms, 14 views) | 3 taps, 1 opened | 88 s |
| RustDesk | gh | flutter | other engine (not this runtime) |  |  | 1 s |
| SDMaidSE | izzy | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.09 ms, 6 views) | 8 taps, 0 opened | 256 s |
| SGTPuzzles | fdroid | Jetpack Compose | screen shown (10 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.05 ms, 5 views) | 0 taps, 0 opened | 108 s |
| Seafile | fdroid | Java/Kotlin views | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.08 ms, 10 views) | 0 taps, 0 opened | 118 s |
| Seal | fdroid | Jetpack Compose | screen shown (391 views), errors logged | smooth (full relayout 0.4 ms, 7 views; one change 0.43 ms, 7 views) | 0 taps, 0 opened | 90 s |
| Session | gh | Jetpack Compose | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 218 s |
| ShaderEditor | fdroid | Java/Kotlin views | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 38 views; one change 0.14 ms, 17 views) | 8 taps, 1 opened | 99 s |
| Shadowsocks | gh | Java/Kotlin views | screen shown (54 views), clean | smooth (full relayout 0.7 ms, 77 views; one change 0.2 ms, 18 views) | 7 taps, 1 opened | 81 s |
| ShatteredPD | fdroid | libgdx | other engine (not this runtime) |  |  | 3 s |
| Shizuku | gh | Java/Kotlin views | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 88 s |
| Signal | special | Jetpack Compose | screen shown (63 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) | 0 taps, 0 opened | 489 s |
| SimpleKeyboard | fdroid | Java/Kotlin views | screen shown (66 views), clean | smooth (full relayout 0.1 ms, 16 views; one change 0.06 ms, 14 views) |  | 41 s |
| Solitaire | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.9 ms, 63 views; one change 0.14 ms, 13 views) | 1 taps, 0 opened | 95 s |
| StandardNotes | fdroid | rn | other engine (not this runtime) |  |  | 5 s |
| StocksWidget | fdroid | Jetpack Compose | screen shown (122 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.06 ms, 7 views) | 8 taps, 2 opened | 117 s |
| StreetComplete | fdroid | Jetpack Compose | screen shown (112 views), errors logged | smooth (full relayout 0.2 ms, 7 views; one change 0.12 ms, 6 views) | 4 taps, 0 opened | 255 s |
| Suntimes | fdroid | Java/Kotlin views | screen shown (247 views), clean | smooth (full relayout 1.6 ms, 181 views; one change 0.32 ms, 28 views) | 7 taps, 1 opened | 73 s |
| SuperTuxKart | fdroid | native-cpp | other engine (not this runtime) |  |  | 8 s |
| SwiFTP | fdroid | Java/Kotlin views | screen shown (74 views), clean | smooth (full relayout 1 ms, 77 views; one change 0.48 ms, 21 views) | 8 taps, 1 opened | 148 s |
| Tailscale | fdroid | gomobile | other engine (not this runtime) |  |  | 5 s |
| Tasks | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 0 taps, 0 opened | 147 s |
| Telegram | url | Java/Kotlin views | screen shown (32 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 389 s |
| TelegramX | fdroid | Jetpack Compose | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 247 s |
| Termux | fdroid | Java/Kotlin views | screen shown (60 views), clean | smooth (full relayout 0.3 ms, 62 views; one change 0.08 ms, 10 views) | 7 taps, 1 opened | 65 s |
| Thunderbird | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.11 ms, 8 views) | 4 taps, 0 opened | 209 s |
| TimeTracker | fdroid | Java/Kotlin views | screen shown (292 views), clean | smooth (full relayout 5.4 ms, 362 views; one change 0.65 ms, 26 views) | 4 taps, 0 opened | 136 s |
| Tomato | fdroid | Jetpack Compose | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 0 opened | 139 s |
| TorBrowser | special | Jetpack Compose | screen shown (55 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 387 s |
| Trackbook | fdroid | Java/Kotlin views | screen shown (24 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 121 s |
| TrailSense | fdroid | Java/Kotlin views | screen shown (77 views), errors logged | smooth (full relayout 0.3 ms, 19 views; one change 0.27 ms, 13 views) | 1 taps, 0 opened | 122 s |
| Transistor | fdroid | Jetpack Compose | screen shown (39 views), clean | smooth (full relayout 2 ms, 30 views; one change 0.57 ms, 14 views) | 6 taps, 3 opened | 100 s |
| TranslateYou | fdroid | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 2 opened | 108 s |
| Transportr | fdroid | Java/Kotlin views | screen shown (39 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.12 ms, 4 views) | 0 taps, 0 opened | 101 s |
| Tusky | fdroid | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 0.2 ms, 33 views; one change 0.19 ms, 28 views) | 1 taps, 1 opened | 226 s |
| Tuta | fdroid | Java/Kotlin views | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 107 s |
| Tuxpaint | fdroid | native-cpp | other engine (not this runtime) |  |  | 144 s |
| Twire | fdroid | Jetpack Compose | screen shown (11 views), clean | smooth (full relayout 0.2 ms, 23 views; one change 0.07 ms, 9 views) | 0 taps, 0 opened | 173 s |
| Ultrasonic | fdroid | Java/Kotlin views | screen shown (70 views), clean | smooth (full relayout 1.4 ms, 114 views; one change 0.25 ms, 13 views) | 2 taps, 2 opened | 115 s |
| Unciv | fdroid | libgdx | other engine (not this runtime) |  |  | 2 s |
| UnexpectedKeyboard | fdroid | Java/Kotlin views | screen shown (49 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.05 ms, 8 views) | 2 taps, 0 opened | 51 s |
| UnitConverter | fdroid | Java/Kotlin views | screen shown (111 views), clean | smooth (full relayout 1.2 ms, 130 views; one change 0.21 ms, 16 views) | 8 taps, 1 opened | 152 s |
| VLC | fdroid | Java/Kotlin views | screen shown (19 views), errors logged | smooth (full relayout 0.3 ms, 14 views; one change 0.28 ms, 10 views) | 3 taps, 1 opened, 1 error | 212 s |
| VectorPinball | fdroid | Java/Kotlin views | screen shown (31 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.07 ms, 9 views) | 1 taps, 0 opened | 92 s |
| Vespucci | fdroid | Java/Kotlin views | screen shown (40 views), clean | smooth (full relayout 0.7 ms, 136 views; one change 0.24 ms, 32 views) | 7 taps, 5 opened | 164 s |
| Vinyl | fdroid | Java/Kotlin views | screen shown (29 views), clean | smooth (full relayout 0.2 ms, 21 views; one change 0.15 ms, 10 views) | 4 taps, 0 opened | 104 s |
| Vivaldi | page | Java/Kotlin views | ? | ? | 1 taps, 0 opened, 1 error | 244 s |
| Voice | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) | 8 taps, 0 opened | 153 s |
| Wallabag | fdroid | Java/Kotlin views | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 26 views; one change 0.14 ms, 12 views) | 4 taps, 0 opened | 188 s |
| Wallflow | fdroid | Jetpack Compose | screen shown (41 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) | 8 taps, 1 opened | 122 s |
| WhatsApp | url | Jetpack Compose | screen shown (144 views), errors logged | smooth (full relayout 0.6 ms, 17 views; one change 0.61 ms, 11 views) | 1 taps, 0 opened | 1198 s |
| WiFiAnalyzer | fdroid | Java/Kotlin views | screen shown (85 views), clean | smooth (full relayout 1.1 ms, 115 views; one change 0.1 ms, 15 views) | 8 taps, 2 opened | 81 s |
| Wikipedia | fdroid | Jetpack Compose | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.1 ms, 8 views) | 6 taps, 1 opened | 292 s |
| Wire | gh | Jetpack Compose | screen shown (62 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 3 views) | 0 taps, 0 opened | 411 s |
| Zoom | url | rn | other engine (not this runtime) |  |  | 9 s |
| ntfy | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 20 views; one change 0.12 ms, 11 views) | 6 taps, 0 opened | 125 s |
| openHAB | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.8 ms, 29 views; one change 0.45 ms, 10 views) | 8 taps, 0 opened | 90 s |
| openScale | fdroid | Jetpack Compose | screen shown (60 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.07 ms, 6 views) | 8 taps, 0 opened | 246 s |
| ownCloud | fdroid | Java/Kotlin views | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.1 ms, 9 views) | 0 taps, 0 opened | 164 s |
| v2rayNG | gh | gomobile | other engine (not this runtime) |  |  | 2 s |

## Could not find a download

- Orbot (fdroid:org.torproject.android): https://f-droid.org/api/v1/packages/org.torproject.android: HTTP Error 404: Not Found
- TelegramFOSS (fdroid:org.telegram.messenger): https://f-droid.org/api/v1/packages/org.telegram.messenger: HTTP Error 404: Not Found
- Molly (page:https://github.com/mollyim/mollyim-android/releases/latest): no link matching /mollyim/mollyim-android/releases/download/[^"]+/Molly-[0-9.]+-?[0-9]*\.apk on https://github.com/mollyim/mollyim-android/releases/latest
- Orgzly (fdroid:com.orgzly): https://f-droid.org/api/v1/packages/com.orgzly: HTTP Error 404: Not Found
- OmniNotes (fdroid:it.feio.android.omninotes): https://f-droid.org/api/v1/packages/it.feio.android.omninotes: HTTP Error 404: Not Found
- Legado (gh:gedoor/legado:*.apk): no release of gedoor/legado has an APK matching *.apk
- AppFlowy (gh:AppFlowy-IO/AppFlowy:*arm64*.apk): no release of AppFlowy-IO/AppFlowy has an APK matching *arm64*.apk
- Saber (gh:saber-notes/saber:*arm64*.apk): no release of saber-notes/saber has an APK matching *arm64*.apk
- Kiwix (fdroid:org.kiwix.kiwixmobile): https://f-droid.org/api/v1/packages/org.kiwix.kiwixmobile: HTTP Error 404: Not Found
- Syncthing (fdroid:com.github.catfriend1.syncthingandroid): https://f-droid.org/api/v1/packages/com.github.catfriend1.syncthingandroid: HTTP Error 404: Not Found
- WireGuard (fdroid:com.wireguard.android): https://f-droid.org/api/v1/packages/com.wireguard.android: HTTP Error 404: Not Found
- TrackerControl (fdroid:net.kollnig.missioncontrol): https://f-droid.org/api/v1/packages/net.kollnig.missioncontrol: HTTP Error 404: Not Found
- PasswordStore (fdroid:dev.msfjarvis.aps): https://f-droid.org/api/v1/packages/dev.msfjarvis.aps: HTTP Error 404: Not Found
- andOTP (fdroid:org.shadowice.flocke.andotp): https://f-droid.org/api/v1/packages/org.shadowice.flocke.andotp: HTTP Error 404: Not Found
- Phonograph (fdroid:com.kabouzeid.gramophone): https://f-droid.org/api/v1/packages/com.kabouzeid.gramophone: HTTP Error 404: Not Found
- Spotube (gh:KRTirtho/spotube:*arm64*.apk): no release of KRTirtho/spotube has an APK matching *arm64*.apk
- Xtra (izzy:com.github.andreyasadchy.xtra): com.github.andreyasadchy.xtra not in the IzzyOnDroid repo
- Mihon (gh:mihonapp/mihon:*arm64-v8a.apk): no release of mihonapp/mihon has an APK matching *arm64-v8a.apk
- Aniyomi (gh:aniyomiorg/aniyomi:*arm64-v8a.apk): no release of aniyomiorg/aniyomi has an APK matching *arm64-v8a.apk
- Kotatsu (fdroid:org.koitharu.kotatsu): https://f-droid.org/api/v1/packages/org.koitharu.kotatsu: HTTP Error 404: Not Found
- Infinity (fdroid:ml.docilealligator.infinityforreddit): https://f-droid.org/api/v1/packages/ml.docilealligator.infinityforreddit: HTTP Error 404: Not Found
- Flym (fdroid:net.frju.flym): https://f-droid.org/api/v1/packages/net.frju.flym: HTTP Error 404: Not Found
- GPSTest (fdroid:com.android.gpstest): https://f-droid.org/api/v1/packages/com.android.gpstest: HTTP Error 404: Not Found
- LoyaltyCards (fdroid:protect.card_locker): https://f-droid.org/api/v1/packages/protect.card_locker: HTTP Error 502: Bad Gateway
- FossifyFlashlight (fdroid:org.fossify.flashlight): https://f-droid.org/api/v1/packages/org.fossify.flashlight: HTTP Error 404: Not Found
- PFWeather (fdroid:org.secuso.privacyfriendlyweather): https://f-droid.org/api/v1/packages/org.secuso.privacyfriendlyweather: HTTP Error 404: Not Found
- ScummVM (fdroid:org.scummvm.scummvm): https://f-droid.org/api/v1/packages/org.scummvm.scummvm: HTTP Error 404: Not Found
- FrozenBubble (fdroid:org.jfedor.frozenbubble): https://f-droid.org/api/v1/packages/org.jfedor.frozenbubble: HTTP Error 404: Not Found
- 2048 (fdroid:com.uberspot.a2048): https://f-droid.org/api/v1/packages/com.uberspot.a2048: HTTP Error 404: Not Found
- Dolphin (page:https://dolphin-emu.org/download/): https://dolphin-emu.org/download/: HTTP Error 403: Forbidden
- CoolReader (fdroid:org.coolreader): https://f-droid.org/api/v1/packages/org.coolreader: HTTP Error 404: Not Found
- Cythara (fdroid:com.github.cythara): https://f-droid.org/api/v1/packages/com.github.cythara: HTTP Error 404: Not Found
- OpenBoard (fdroid:org.dslul.openboard.inputmethod.latin): https://f-droid.org/api/v1/packages/org.dslul.openboard.inputmethod.latin: HTTP Error 404: Not Found
- LastLauncher (fdroid:io.github.subhamtyagi.lastlauncher): https://f-droid.org/api/v1/packages/io.github.subhamtyagi.lastlauncher: HTTP Error 404: Not Found
- Harmonic (fdroid:com.simon.harmonic): https://f-droid.org/api/v1/packages/com.simon.harmonic: HTTP Error 404: Not Found
- DocumentViewer (fdroid:org.sufficientlysecure.viewer): https://f-droid.org/api/v1/packages/org.sufficientlysecure.viewer: HTTP Error 404: Not Found
- CapyReader (fdroid:com.jocmp.capyreader): https://f-droid.org/api/v1/packages/com.jocmp.capyreader: HTTP Error 404: Not Found
- PixelDungeon (fdroid:com.watabou.pixeldungeon): https://f-droid.org/api/v1/packages/com.watabou.pixeldungeon: HTTP Error 404: Not Found
- Thunder (fdroid:com.hjiangsu.thunder): https://f-droid.org/api/v1/packages/com.hjiangsu.thunder: HTTP Error 404: Not Found
- SeriesGuide (fdroid:com.battlelancer.seriesguide): https://f-droid.org/api/v1/packages/com.battlelancer.seriesguide: HTTP Error 404: Not Found

---

# The apps on this runtime's route, in detail


| App | F-Droid build | Coverage | Headless result | Smoothness |
|---|---|---|---|---|
| AdAway | src=fdroid:org.adaway | 99.6% | screen shown (61 views), clean | smooth (full relayout 2.9 ms, 66 views; one change 2.54 ms, 55 views) |
| Aegis | src=fdroid:com.beemdevelopment.aegis | 99.7% | screen shown (27 views), clean | smooth (full relayout 0.7 ms, 20 views; one change 0.6 ms, 14 views) |
| AmazeFiles | src=fdroid:com.amaze.filemanager | 99.7% | screen shown (81 views), clean | smooth (full relayout 1.5 ms, 238 views; one change 0.56 ms, 56 views) |
| Amethyst | src=fdroid:com.vitorpamplona.amethyst | 97.0% | screen shown (24 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) |
| AndBible | src=fdroid:net.bible.android.activity | 99.8% | screen shown (103 views), errors logged | smooth (full relayout 0.3 ms, 19 views; one change 0.23 ms, 9 views) |
| AndorsTrail | src=fdroid:com.gpl.rpg.AndorsTrail | 98.4% | screen shown (50 views), clean | smooth (full relayout 0.2 ms, 39 views; one change 0.04 ms, 9 views) |
| AnkiDroid | src=fdroid:com.ichi2.anki | 99.4% | screen shown (40 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.18 ms, 11 views) |
| AntennaPod | src=fdroid:de.danoeh.antennapod | 99.6% | screen shown (80 views), clean | smooth (full relayout 0.5 ms, 119 views; one change 0.04 ms, 11 views) |
| AnyMemo | src=fdroid:org.liberty.android.fantastischmemo | 99.4% | screen shown (80 views), clean | smooth (full relayout 1.1 ms, 101 views; one change 0.35 ms, 17 views) |
| AnySoftKeyboard | src=fdroid:com.menny.android.anysoftkeyboard | 99.7% | screen shown (69 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.09 ms, 15 views) |
| AppManager | src=fdroid:io.github.muntashirakon.AppManager | 99.2% | screen shown (39 views), clean | smooth (full relayout 0.3 ms, 52 views; one change 0.22 ms, 40 views) |
| AudioRecorder | src=fdroid:com.dimowner.audiorecorder | 98.4% | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| AuroraStore | src=fdroid:com.aurora.store | 99.4% | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| Auxio | src=fdroid:org.oxycblt.auxio | 99.6% | screen shown (125 views), clean | smooth (full relayout 2.7 ms, 167 views; one change 0.35 ms, 21 views) |
| BinaryEye | src=fdroid:de.markusfisch.android.binaryeye | 99.3% | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.12 ms, 25 views) |
| Bitwarden | src=gh:bitwarden/android:com.x8bit.bitwarden.apk | 97.4% | screen shown (91 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 6 views) |
| BitwardenAuth | src=gh:bitwarden/android:com.bitwarden.authenticator.apk | 98.4% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.12 ms, 8 views) |
| Blokish | src=fdroid:org.scoutant.blokish | 99.0% | screen shown (134 views), clean | smooth (full relayout 0.3 ms, 133 views; one change 0.08 ms, 13 views) |
| BooksStory | src=fdroid:ua.acclorite.book_story | 99.1% | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 8 views; one change 0.14 ms, 8 views) |
| Brave | src=gh:brave/brave-browser:*arm64*.apk | 98.8% | screen shown (45 views), errors logged | smooth (full relayout 0.1 ms, 25 views; one change 0.06 ms, 14 views) |
| BreezyWeather | src=fdroid:org.breezyweather | 99.2% | screen shown (93 views), errors logged | smooth (full relayout 0.1 ms, 16 views; one change 0.09 ms, 9 views) |
| CPUInfo | src=fdroid:com.kgurgul.cpuinfo | 98.3% | screen shown (70 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 6 views) |
| Catima | src=fdroid:me.hackerchick.catima | 99.6% | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 18 views; one change 0.15 ms, 11 views) |
| ClockYou | src=fdroid:com.bnyro.clock | 98.9% | screen shown (15 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) |
| ConnectBot | src=fdroid:org.connectbot | 98.4% | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| Cromite | src=gh:uazo/cromite:arm64_ChromePublic.apk | 98.8% | screen shown (46 views), errors logged | smooth (full relayout 0.1 ms, 25 views; one change 0.05 ms, 14 views) |
| Currency | src=fdroid:org.billthefarmer.currency | 100.0% | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.07 ms, 15 views) |
| DAVx5 | src=fdroid:at.bitfire.davdroid | 96.7% | screen shown (12 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| Diary | src=fdroid:org.billthefarmer.diary | 99.6% | screen shown (335 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.04 ms, 8 views) |
| DroidFish | src=fdroid:org.petero.droidfish | 99.6% | screen shown (47 views), errors logged | smooth (full relayout 0.1 ms, 42 views; one change 0.06 ms, 15 views) |
| Droidify | src=fdroid:com.looker.droidify | 99.3% | screen shown (54 views), clean | smooth (full relayout 1.6 ms, 49 views; one change 0.19 ms, 26 views) |
| DuckDuckGo | src=fdroid:com.duckduckgo.mobile.android | 99.3% | screen shown (73 views), errors logged | smooth (full relayout 0.9 ms, 47 views; one change 0.62 ms, 38 views) |
| EVMap | src=fdroid:net.vonforst.evmap | 99.4% | screen shown (105 views), errors logged | smooth (full relayout 0.2 ms, 33 views; one change 0.06 ms, 9 views) |
| Editor | src=fdroid:org.billthefarmer.editor | 99.5% | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.04 ms, 11 views) |
| ElementX | src=fdroid:io.element.android.x | 97.5% | screen shown (62 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| EscapePod | src=fdroid:org.y20k.escapepod | 99.3% | screen shown (40 views), clean | smooth (full relayout 0.9 ms, 27 views; one change 0.42 ms, 15 views) |
| Etar | src=fdroid:ws.xsoh.etar | 99.3% | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 51 views; one change 0.09 ms, 14 views) |
| Eternity | src=fdroid:eu.toldi.infinityforlemmy | 99.7% | screen shown (46 views), clean | smooth (full relayout 1.2 ms, 84 views; one change 0.31 ms, 14 views) |
| FDroid | src=fdroid:org.fdroid.fdroid | 99.1% | screen shown (95 views), clean | smooth (full relayout 0.2 ms, 8 views; one change 0.28 ms, 8 views) |
| FairEmail | src=fdroid:eu.faircode.email | 99.4% | screen shown (57 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Fedilab | src=fdroid:fr.gouv.etalab.mastodon | 99.4% | screen shown (23 views), clean | smooth (full relayout 0.8 ms, 21 views; one change 0.67 ms, 14 views) |
| Fennec | src=fdroid:org.mozilla.fennec_fdroid | 99.1% | screen shown (79 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Firefox | src=special:firefox | 99.1% | screen shown (79 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.01 ms, 2 views) |
| FirefoxFocus | src=special:focus | 99.2% | screen shown (50 views), errors logged | smooth (full relayout 0.1 ms, 12 views; one change 0.09 ms, 10 views) |
| FitoTrack | src=fdroid:de.tadris.fitness | 98.6% | screen shown (20 views), clean | smooth (full relayout 0.6 ms, 17 views; one change 0.06 ms, 8 views) |
| FlorisBoard | src=fdroid:dev.patrickgold.florisboard | 97.5% | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| FossifyCalc | src=fdroid:org.fossify.math | 99.5% | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 177 views; one change 0.14 ms, 11 views) |
| FossifyCalendar | src=fdroid:org.fossify.calendar | 99.4% | screen shown (278 views), clean | smooth (full relayout 0.9 ms, 295 views; one change 0.55 ms, 99 views) |
| FossifyCamera | src=fdroid:org.fossify.camera | 99.3% | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 55 views; one change 0.46 ms, 38 views) |
| FossifyClock | src=fdroid:org.fossify.clock | 99.5% | screen shown (80 views), clean | smooth (full relayout 2.4 ms, 101 views; one change 0.69 ms, 17 views) |
| FossifyContacts | src=fdroid:org.fossify.contacts | 99.5% | screen shown (88 views), clean | smooth (full relayout 1.4 ms, 98 views; one change 0.62 ms, 20 views) |
| FossifyFiles | src=fdroid:org.fossify.filemanager | 99.5% | screen shown (123 views), clean | smooth (full relayout 1.8 ms, 142 views; one change 0.86 ms, 18 views) |
| FossifyGallery | src=fdroid:org.fossify.gallery | 99.3% | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 27 views; one change 0.18 ms, 13 views) |
| FossifyKeyboard | src=fdroid:org.fossify.keyboard | 99.5% | screen shown (43 views), clean | smooth (full relayout 0.3 ms, 59 views; one change 0.06 ms, 16 views) |
| FossifyMessages | src=fdroid:org.fossify.messages | 99.1% | screen shown (25 views), errors logged | smooth (full relayout 0.2 ms, 24 views; one change 0.1 ms, 13 views) |
| FossifyMusic | src=fdroid:org.fossify.musicplayer | 99.3% | screen shown (66 views), clean | smooth (full relayout 0.8 ms, 143 views; one change 0.55 ms, 61 views) |
| FossifyNotes | src=fdroid:org.fossify.notes | 99.5% | screen shown (25 views), clean | smooth (full relayout 0.4 ms, 22 views; one change 0.24 ms, 16 views) |
| FossifyPaint | src=fdroid:org.fossify.paint | 99.5% | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.13 ms, 11 views) |
| FossifyPhone | src=fdroid:org.fossify.phone | 99.3% | screen shown (68 views), clean | smooth (full relayout 0.6 ms, 84 views; one change 0.3 ms, 20 views) |
| FossifyRecorder | src=fdroid:org.fossify.voicerecorder | 99.4% | screen shown (84 views), clean | smooth (full relayout 0.8 ms, 102 views; one change 0.11 ms, 13 views) |
| GPSLogger | src=fdroid:com.mendhak.gpslogger | 99.7% | screen shown (71 views), clean | smooth (full relayout 0.9 ms, 266 views; one change 0.31 ms, 141 views) |
| Gadgetbridge | src=fdroid:nodomain.freeyourgadget.gadgetbridge | 98.4% | screen shown (33 views), clean | smooth (full relayout 0.4 ms, 33 views; one change 0.38 ms, 22 views) |
| GitNex | src=fdroid:org.mian.gitnex | 99.7% | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 61 views; one change 0.13 ms, 21 views) |
| Gotify | src=fdroid:com.github.gotify | 99.1% | screen shown (19 views), clean | smooth (full relayout 0.9 ms, 21 views; one change 0.95 ms, 19 views) |
| Gramophone | src=izzy:org.akanework.gramophone | 99.3% | screen shown (184 views), clean | smooth (full relayout 1.7 ms, 114 views; one change 0.27 ms, 16 views) |
| HeliBoard | src=fdroid:helium314.keyboard | 98.8% | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.04 ms, 6 views) |
| HomeAssistant | src=fdroid:io.homeassistant.companion.android.minimal | 98.1% | screen shown (40 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.12 ms, 8 views) |
| ImageToolbox | src=fdroid:ru.tech.imageresizershrinker | 98.8% | screen shown (66 views), errors logged | smooth (full relayout 0.1 ms, 13 views; one change 0.09 ms, 8 views) |
| InnerTune | src=izzy:com.zionhuang.music | 98.8% | screen shown (40 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.04 ms, 6 views) |
| J2MELoader | src=fdroid:ru.playsoftware.j2meloader | 99.2% | screen shown (54 views), clean | smooth (full relayout 0.5 ms, 46 views; one change 0.18 ms, 14 views) |
| Jami | src=fdroid:cx.ring | 99.3% | screen shown (46 views), clean | smooth (full relayout 0.6 ms, 70 views; one change 0.48 ms, 64 views) |
| Jellyfin | src=fdroid:org.jellyfin.mobile | 99.0% | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 29 views; one change 0.06 ms, 14 views) |
| Jerboa | src=fdroid:com.jerboa | 98.8% | screen shown (92 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.11 ms, 11 views) |
| K9Mail | src=fdroid:com.fsck.k9 | 99.3% | screen shown (52 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) |
| KDEConnect | src=fdroid:org.kde.kdeconnect_tp | 98.9% | screen shown (20 views), clean | smooth (full relayout 0.5 ms, 41 views; one change 0.22 ms, 14 views) |
| KISS | src=fdroid:fr.neamar.kiss | 99.5% | screen shown (44 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.1 ms, 12 views) |
| KOReader | src=fdroid:org.koreader.launcher.fdroid | 99.6% | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) |
| KeePassDX | src=fdroid:com.kunzisoft.keepass.libre | 99.0% | screen shown (44 views), clean | smooth (full relayout 0.7 ms, 25 views; one change 0.31 ms, 14 views) |
| KeyMapper | src=fdroid:io.github.sds100.keymapper | 99.1% | screen shown (67 views), clean | smooth (full relayout 2.5 ms, 20 views; one change 0.13 ms, 11 views) |
| KeyguardBW | src=gh:AChep/keyguard-app:*.apk | 97.4% | screen shown (23 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 3 views) |
| Kore | src=fdroid:org.xbmc.kore | 99.8% | screen shown (35 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.08 ms, 13 views) |
| Kvaesitso | src=fdroid:de.mm20.launcher2.release | 98.5% | screen shown (46 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) |
| Lawnchair | src=gh:LawnchairLauncher/lawnchair:*.apk | 99.8% | screen shown (34 views), clean | smooth (full relayout 0.4 ms, 39 views; one change 0.1 ms, 12 views) |
| LibreOfficeViewer | src=fdroid:org.documentfoundation.libreoffice | 99.5% | screen shown (23 views), clean | smooth (full relayout 0.4 ms, 32 views; one change 0.22 ms, 11 views) |
| LibreTorrent | src=fdroid:org.proninyaroslav.libretorrent | 99.8% | screen shown (52 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| LibreTube | src=fdroid:com.github.libretube | 99.6% | screen shown (55 views), clean | smooth (full relayout 0.6 ms, 50 views; one change 0.47 ms, 13 views) |
| Librera | src=fdroid:com.foobnix.pro.pdf.reader | 99.6% | screen shown (44 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Lightning | src=fdroid:acr.browser.lightning | 99.7% | screen shown (27 views), clean | smooth (full relayout 0.6 ms, 79 views; one change 0.25 ms, 21 views) |
| Linphone | src=fdroid:org.linphone | 99.7% | screen shown (33 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.01 ms, 2 views) |
| LoopHabits | src=fdroid:org.isoron.uhabits | 99.8% | screen shown (34 views), clean | smooth (full relayout 1 ms, 26 views; one change 0.66 ms, 10 views) |
| MALP | src=fdroid:org.gateshipone.malp | 99.5% | screen shown (101 views), clean | smooth (full relayout 0.8 ms, 157 views; one change 0.16 ms, 40 views) |
| Markor | src=fdroid:net.gsantner.markor | 99.1% | screen shown (34 views), clean | smooth (full relayout 1.1 ms, 29 views; one change 0.61 ms, 10 views) |
| Mastodon | src=fdroid:org.joinmastodon.android | 99.7% | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 41 views; one change 0.09 ms, 24 views) |
| MaterialFiles | src=fdroid:me.zhanghai.android.files | 99.6% | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) |
| Mindustry | src=fdroid:io.anuke.mindustry | 99.6% | screen shown (26 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| MoneyManagerEx | src=fdroid:com.money.manager.ex | 99.8% | screen shown (64 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.22 ms, 14 views) |
| Moonlight | src=fdroid:com.limelight | 96.7% | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 5 views) |
| Moshidon | src=fdroid:org.joinmastodon.android.moshinda | 99.8% | screen shown (45 views), clean | smooth (full relayout 0.5 ms, 45 views; one change 0.32 ms, 18 views) |
| MuPDF | src=fdroid:com.artifex.mupdf.viewer.app | 99.4% | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 3 views) |
| Mullvad | src=fdroid:net.mullvad.mullvadvpn | 97.8% | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.09 ms, 6 views) |
| MyExpenses | src=fdroid:org.totschnig.myexpenses | 99.3% | screen shown (26 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) |
| NeoBackup | src=fdroid:com.machiav3lli.backup | 99.2% | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) |
| NeoStore | src=fdroid:com.machiav3lli.fdroid | 98.6% | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) |
| NetGuard | src=fdroid:eu.faircode.netguard | 99.4% | screen shown (18 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| NewPipe | src=fdroid:org.schabi.newpipe | 99.2% | screen shown (79 views), clean | smooth (full relayout 3.9 ms, 193 views; one change 0.58 ms, 15 views) |
| NextPlayer | src=fdroid:dev.anilbeesetti.nextplayer | 98.7% | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) |
| Nextcloud | src=fdroid:com.nextcloud.client | 98.7% | screen shown (31 views), clean | smooth (full relayout 0.5 ms, 38 views; one change 0.43 ms, 33 views) |
| NextcloudDeck | src=fdroid:it.niedermann.nextcloud.deck | 99.1% | screen shown (15 views), clean | smooth (full relayout 0.7 ms, 16 views; one change 0.75 ms, 16 views) |
| NextcloudNotes | src=fdroid:it.niedermann.owncloud.notes | 99.1% | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.1 ms, 19 views) |
| NextcloudTalk | src=fdroid:com.nextcloud.talk2 | 98.9% | screen shown (56 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| Noice | src=fdroid:com.github.ashutoshgngwr.noice | 99.6% | screen shown (42 views), clean | smooth (full relayout 0.7 ms, 30 views; one change 0.5 ms, 10 views) |
| Notally | src=fdroid:com.omgodse.notally | 99.6% | screen shown (26 views), clean | smooth (full relayout 0.8 ms, 49 views; one change 0.11 ms, 11 views) |
| Notes | src=fdroid:org.billthefarmer.notes | 99.6% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.04 ms, 8 views) |
| Odyssey | src=fdroid:org.gateshipone.odyssey | 99.4% | screen shown (77 views), clean | smooth (full relayout 0.7 ms, 120 views; one change 0.09 ms, 14 views) |
| Oeffi | src=fdroid:de.schildbach.oeffi | 99.6% | screen shown (71 views), clean | smooth (full relayout 0.6 ms, 45 views; one change 0.33 ms, 18 views) |
| Olauncher | src=fdroid:app.olauncher | 99.7% | screen shown (27 views), clean | smooth (full relayout 0.2 ms, 19 views; one change 0.1 ms, 11 views) |
| OpenCamera | src=fdroid:net.sourceforge.opencamera | 98.8% | screen shown (43 views), clean | smooth (full relayout 0.2 ms, 30 views; one change 0.07 ms, 7 views) |
| OpenKeychain | src=fdroid:org.sufficientlysecure.keychain | 99.7% | screen shown (35 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.08 ms, 12 views) |
| OpenSudoku | src=fdroid:org.moire.opensudoku | 98.0% | screen shown (115 views), clean | smooth (full relayout 0.4 ms, 15 views; one change 0.4 ms, 10 views) |
| OpenTracks | src=fdroid:de.dennisguse.opentracks | 98.4% | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.09 ms, 12 views) |
| OpenVPN | src=fdroid:de.blinkt.openvpn | 99.3% | screen shown (54 views), clean | smooth (full relayout 0.3 ms, 53 views; one change 0.13 ms, 15 views) |
| OrganicMaps | src=fdroid:app.organicmaps | 99.7% | screen shown (38 views), errors logged | smooth (full relayout 0.2 ms, 13 views; one change 0.18 ms, 9 views) |
| OuterTune | src=izzy:com.dd3boh.outertune | 98.5% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| PCAPdroid | src=fdroid:com.emanuelef.remote_capture | 99.7% | screen shown (60 views), errors logged | smooth (full relayout 1.5 ms, 34 views; one change 0.79 ms, 10 views) |
| PFDicer | src=fdroid:org.secuso.privacyfriendlydicer | 99.7% | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 16 views; one change 0.06 ms, 11 views) |
| PFNotes | src=fdroid:org.secuso.privacyfriendlynotes | 99.4% | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.09 ms, 11 views) |
| PFSudoku | src=fdroid:org.secuso.privacyfriendlysudoku | 99.3% | screen shown (42 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.16 ms, 12 views) |
| PFTodo | src=fdroid:org.secuso.privacyfriendlytodolist | 99.5% | screen shown (41 views), clean | smooth (full relayout 0.4 ms, 25 views; one change 0.27 ms, 10 views) |
| PPSSPP | src=fdroid:org.ppsspp.ppsspp | 98.7% | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.06 ms, 14 views) |
| Pachli | src=fdroid:app.pachli | 99.5% | screen shown (24 views), clean | smooth (full relayout 0.4 ms, 23 views; one change 0.3 ms, 13 views) |
| PassAndroid | src=fdroid:org.ligi.passandroid | 99.7% | screen shown (39 views), clean | smooth (full relayout 0.7 ms, 54 views; one change 0.27 ms, 13 views) |
| PipePipe | src=fdroid:InfinityLoop1309.NewPipeEnhanced | 99.4% | screen shown (252 views), clean | smooth (full relayout 5.5 ms, 220 views; one change 0.4 ms, 17 views) |
| PixelDroid | src=fdroid:org.pixeldroid.app | 99.7% | screen shown (18 views), clean | smooth (full relayout 0.4 ms, 28 views; one change 0.44 ms, 28 views) |
| QuickDic | src=fdroid:de.reimardoeffinger.quickdic | 99.7% | screen shown (1937 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.04 ms, 16 views) |
| Quillpad | src=fdroid:io.github.quillpad | 99.5% | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| RadioDroid | src=fdroid:net.programmierecke.radiodroid2 | 99.1% | screen shown (99 views), clean | smooth (full relayout 1.3 ms, 202 views; one change 0.2 ms, 20 views) |
| ReadYou | src=fdroid:me.ash.reader | 99.3% | screen shown (15 views), clean | main thread stalls while idle (3) |
| RedReader | src=fdroid:org.quantumbadger.redreader | 99.3% | screen shown (32 views), clean | smooth (full relayout 0.4 ms, 29 views; one change 0.21 ms, 14 views) |
| RevolutionIRC | src=fdroid:io.mrarm.irc | 99.8% | screen shown (19 views), clean | smooth (full relayout 0.7 ms, 44 views; one change 0.12 ms, 14 views) |
| SDMaidSE | src=izzy:eu.darken.sdmse | 97.8% | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.09 ms, 6 views) |
| SGTPuzzles | src=fdroid:name.boyle.chris.sgtpuzzles | 99.7% | screen shown (10 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.05 ms, 5 views) |
| Seafile | src=fdroid:com.seafile.seadroid2 | 99.6% | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.08 ms, 10 views) |
| Seal | src=fdroid:com.junkfood.seal | 99.6% | screen shown (391 views), errors logged | smooth (full relayout 0.4 ms, 7 views; one change 0.43 ms, 7 views) |
| Session | src=gh:session-foundation/session-android:*arm64*.apk | 99.1% | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| ShaderEditor | src=fdroid:de.markusfisch.android.shadereditor | 99.4% | screen shown (67 views), clean | smooth (full relayout 0.6 ms, 38 views; one change 0.14 ms, 17 views) |
| Shadowsocks | src=gh:shadowsocks/shadowsocks-android:*arm64-v8a*.apk | 99.6% | screen shown (54 views), clean | smooth (full relayout 0.7 ms, 77 views; one change 0.2 ms, 18 views) |
| Shizuku | src=gh:RikkaApps/Shizuku:*.apk | 99.8% | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |
| Signal | src=special:signal | 99.1% | screen shown (63 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) |
| SimpleKeyboard | src=fdroid:rkr.simplekeyboard.inputmethod | 100.0% | screen shown (66 views), clean | smooth (full relayout 0.1 ms, 16 views; one change 0.06 ms, 14 views) |
| Solitaire | src=fdroid:de.tobiasbielefeld.solitaire | 99.9% | screen shown (22 views), clean | smooth (full relayout 0.9 ms, 63 views; one change 0.14 ms, 13 views) |
| StocksWidget | src=fdroid:com.github.premnirmal.tickerwidget | 98.9% | screen shown (122 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.06 ms, 7 views) |
| StreetComplete | src=fdroid:de.westnordost.streetcomplete | 97.8% | screen shown (112 views), errors logged | smooth (full relayout 0.2 ms, 7 views; one change 0.12 ms, 6 views) |
| Suntimes | src=fdroid:com.forrestguice.suntimeswidget | 99.7% | screen shown (247 views), clean | smooth (full relayout 1.6 ms, 181 views; one change 0.32 ms, 28 views) |
| SwiFTP | src=fdroid:be.ppareit.swiftp_free | 99.5% | screen shown (74 views), clean | smooth (full relayout 1 ms, 77 views; one change 0.48 ms, 21 views) |
| Tasks | src=fdroid:org.tasks | 99.2% | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| Telegram | src=url:https://telegram.org/dl/android/apk | 99.8% | screen shown (32 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) |
| TelegramX | src=fdroid:org.thunderdog.challegram | 99.4% | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) |
| Termux | src=fdroid:com.termux | 99.8% | screen shown (60 views), clean | smooth (full relayout 0.3 ms, 62 views; one change 0.08 ms, 10 views) |
| Thunderbird | src=fdroid:net.thunderbird.android | 99.3% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.11 ms, 8 views) |
| TimeTracker | src=fdroid:com.razeeman.util.simpletimetracker | 99.8% | screen shown (292 views), clean | smooth (full relayout 5.4 ms, 362 views; one change 0.65 ms, 26 views) |
| Tomato | src=fdroid:org.nsh07.pomodoro | 97.6% | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| TorBrowser | src=special:torbrowser | 99.4% | screen shown (55 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) |
| Trackbook | src=fdroid:org.y20k.trackbook | 99.7% | screen shown (24 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| TrailSense | src=fdroid:com.kylecorry.trail_sense | 99.3% | screen shown (77 views), errors logged | smooth (full relayout 0.3 ms, 19 views; one change 0.27 ms, 13 views) |
| Transistor | src=fdroid:org.y20k.transistor | 99.3% | screen shown (39 views), clean | smooth (full relayout 2 ms, 30 views; one change 0.57 ms, 14 views) |
| TranslateYou | src=fdroid:com.bnyro.translate | 98.7% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| Transportr | src=fdroid:de.grobox.liberario | 99.8% | screen shown (39 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.12 ms, 4 views) |
| Tusky | src=fdroid:com.keylesspalace.tusky | 99.4% | screen shown (23 views), clean | smooth (full relayout 0.2 ms, 33 views; one change 0.19 ms, 28 views) |
| Tuta | src=fdroid:de.tutao.tutanota | 99.3% | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |
| Twire | src=fdroid:com.perflyst.twire | 99.6% | screen shown (11 views), clean | smooth (full relayout 0.2 ms, 23 views; one change 0.07 ms, 9 views) |
| Ultrasonic | src=fdroid:org.moire.ultrasonic | 99.5% | screen shown (70 views), clean | smooth (full relayout 1.4 ms, 114 views; one change 0.25 ms, 13 views) |
| UnexpectedKeyboard | src=fdroid:juloo.keyboard2 | 99.9% | screen shown (49 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.05 ms, 8 views) |
| UnitConverter | src=fdroid:com.physphil.android.unitconverterultimate | 99.4% | screen shown (111 views), clean | smooth (full relayout 1.2 ms, 130 views; one change 0.21 ms, 16 views) |
| VLC | src=fdroid:org.videolan.vlc | 99.4% | screen shown (19 views), errors logged | smooth (full relayout 0.3 ms, 14 views; one change 0.28 ms, 10 views) |
| VectorPinball | src=fdroid:com.dozingcatsoftware.bouncy | 99.9% | screen shown (31 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.07 ms, 9 views) |
| Vespucci | src=fdroid:de.blau.android | 99.8% | screen shown (40 views), clean | smooth (full relayout 0.7 ms, 136 views; one change 0.24 ms, 32 views) |
| Vinyl | src=fdroid:com.poupa.vinylmusicplayer | 99.4% | screen shown (29 views), clean | smooth (full relayout 0.2 ms, 21 views; one change 0.15 ms, 10 views) |
| Vivaldi | src=page:https://vivaldi.com/download/|https://downloads\.vivaldi\.com/stable/Vivaldi\.[0-9.]+_arm64-v8a\.apk | 98.9% | screen shown (57 views), errors logged | smooth (full relayout 0.2 ms, 43 views; one change 0.08 ms, 14 views) |
| Voice | src=fdroid:de.ph1b.audiobook | 98.2% | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) |
| Wallabag | src=fdroid:fr.gaulupeau.apps.InThePoche | 99.5% | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 26 views; one change 0.14 ms, 12 views) |
| Wallflow | src=fdroid:com.ammar.wallflow | 99.0% | screen shown (41 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) |
| WhatsApp | src=url:https://www.whatsapp.com/android/current/WhatsApp.apk | 99.5% | screen shown (144 views), errors logged | smooth (full relayout 0.6 ms, 17 views; one change 0.61 ms, 11 views) |
| WiFiAnalyzer | src=fdroid:com.vrem.wifianalyzer | 99.7% | screen shown (85 views), clean | smooth (full relayout 1.1 ms, 115 views; one change 0.1 ms, 15 views) |
| Wikipedia | src=fdroid:org.wikipedia | 99.3% | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.1 ms, 8 views) |
| Wire | src=gh:wireapp/wire-android:*.apk | 98.6% | screen shown (62 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 3 views) |
| ntfy | src=fdroid:io.heckel.ntfy | 99.0% | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 20 views; one change 0.12 ms, 11 views) |
| openHAB | src=fdroid:org.openhab.habdroid | 99.4% | screen shown (36 views), clean | smooth (full relayout 0.8 ms, 29 views; one change 0.45 ms, 10 views) |
| openScale | src=fdroid:com.health.openscale | 96.3% | screen shown (60 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.07 ms, 6 views) |
| ownCloud | src=fdroid:com.owncloud.android | 99.6% | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.1 ms, 9 views) |

Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,
the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure
cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.


## What stops apps at launch (crashes, by apps hit)

- **4** UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(ElementX, NextcloudTalk, Tuta, Wire)_
- **3** UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(Session, Signal, Wire)_
- **2** ClassCastException: class <app> cannot be cast to class <app> (<app> is in module java.base of loader 'bootstrap'; <app> is in unnamed module of loader 'app')  _(FirefoxFocus, TorBrowser)_
- **2** IllegalStateException: ClassLoader mismatch detected. (in android.app.Activity.attach)  _(Brave, Cromite)_
- **2** NoClassDefFoundError: Could not initialize class <app>  _(AndBible, BreezyWeather)_
- **2** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.attach) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resou  _(Fennec, Firefox)_
- **2** UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(Cromite, Vivaldi)_
- **2** droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running  _(NetGuard, VLC)_
- **2** droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again  _(FossifyMessages, SGTPuzzles)_
- **1** ClassCastException: class android.app.Application cannot be cast to class j8d (android.app.Application and j8d are in unnamed module of loader 'app') (in android.app.Activity.performCreate)  _(KeyguardBW)_
- **1** Error: Must initialize with FileSystemProvider.installDefaultProvider() (in android.app.Activity.attach)  _(MaterialFiles)_
- **1** ExceptionInInitializerError:  <- StartupException: lateinit property _application has not been initialized  _(Signal)_
- **1** IllegalStateException: Dependencies are not set. Call setDependencies() first. (in android.app.Activity.performCreate)  _(WhatsApp)_
- **1** IllegalStateException: You need to call PushProcessor.install() on your Push instance from Application.onCreate().  _(Firefox)_
- **1** InflateException: Error inflating class <app>: java.lang.UnsupportedOperationException: FragmentContainerView must be within a FragmentActivity to use android:name="<app>" (in android.view.LayoutInflater.createView) <- UnsupportedOperationException: FragmentContainerView must be within a FragmentActivity to use android:name="<app>"  _(TorBrowser)_
- **1** InvocationTargetException:   _(Seal)_
- **1** InvocationTargetException:  (in android.view.View.lab$attach) <- HttpException: lateinit property applicationScope has not been initialized  _(Seal)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.performCreate) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resou  _(Bitwarden)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.performCreate) <- ExceptionInInitializerError: Exception lab.droid.AppQuit: the app asked to quit (System.exit(1)) [in thread "main"]  _(NetGuard)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in lab.droid.Broadcasts$2.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/li  _(AndBible)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in lab.droid.Droid$6.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/l  _(FairEmail)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in lab.droid.Droid$6.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/li  _(AndBible)_
- **1** NoClassDefFoundError: Could not initialize class <app> <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/li  _(BreezyWeather)_
- **1** NoClassDefFoundError: Could not initialize class u6 (in android.app.Activity.attach) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/  _(Librera)_
- **1** NoClassDefFoundError: Could not initialize class u6 (in lab.droid.Broadcasts$2.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/  _(Librera)_
- **1** NoClassDefFoundError: dalvik/system/VMRuntime (in lab.droid.Droid$2.run) <- ClassNotFoundException: <app>  _(Shizuku)_
- **1** NoSuchElementException: List is empty.  _(TrailSense)_
- **1** NoSuchElementException: List is empty. <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no renderscript-toolkit in java.library.path: /usr/java/packages/lib:/usr/lib6  _(TrailSense)_
- **1** NoSuchFieldException: mClassLoader (in android.app.Activity.attach)  _(Vivaldi)_
- **1** NullPointerException: Cannot invoke "<app>()" because the return value of "<app>()" is null (in android.app.Activity.performCreate)  _(OrganicMaps)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null  _(Signal)_
- **1** NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null (in android.app.Activity.performCreate)  _(Shizuku)_
- **1** RuntimeException: Cannot create an instance of class <app> (in android.app.Activity.performCreate) <- UnsatisfiedLinkError: no torrent4j in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(LibreTorrent)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$11.run) <- ArcRuntimeException: Unable to read file for extraction: libarc64.so  _(Mindustry)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$11.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/l  _(FairEmail)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$11.run) <- NullPointerException:   _(FlorisBoard)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$11.run) <- UnsatisfiedLinkError: no luajit-launcher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(KOReader)_
- **1** RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a (in lab.droid.Droid$6.run)  _(Telegram)_
- **1** RuntimeException: java.lang.reflect.InvocationTargetException (in lab.droid.Droid.rethrow) <- HttpException: lateinit property applicationScope has not been initialized  _(Seal)_
- **1** StartupException: java.lang.UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run) <- UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(ElementX)_
- **1** StartupException: lateinit property _application has not been initialized  _(Signal)_
- **1** StartupException: lateinit property _application has not been initialized (in android.app.Activity.performCreate)  _(Signal)_
- **1** StartupException: lateinit property provider has not been initialized  _(Signal)_
- **1** UninitializedPropertyAccessException: lateinit property component has not been initialized (in android.app.Activity.performCreate)  _(Transportr)_
- **1** UnsatisfiedLinkError: 'boolean <app>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)' (in lab.droid.Droid$6.run) <- 02C:   _(WhatsApp)_
- **1** UnsatisfiedLinkError: 'int <app>(int)' (in android.app.Activity.performCreate) <- oe4:   _(Telegram)_
- **1** UnsatisfiedLinkError: 'int <app>(java.lang.String, int)' (in lab.droid.Droid$6.run)  _(PCAPdroid)_
- **1** UnsatisfiedLinkError: 'java.lang.String <app>()'  _(CPUInfo)_
- **1** UnsatisfiedLinkError: 'void <app>()' (in lab.droid.Droid$6.run)  _(Transportr)_
- **1** UnsatisfiedLinkError: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: cannot open shared object file:  (in lab.droid.Droid$6.run)  _(CPUInfo)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitwarden/out/work/ap (in lab.droid.Droid$6.run)  _(Bitwarden)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/wide/Fennec/out/work/app.jar) (in lab.droid.Droid$6.run)  _(Fennec)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/out/work/app.ja (in lab.droid.Droid$6.run)  _(Firefox)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/w (in lab.droid.Droid$6.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resou  _(FirefoxFocus)_
- **1** UnsatisfiedLinkError: cannot load mupdf library: (in android.app.Activity.performCreate)  _(MuPDF)_
- **1** UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(Linphone)_
- **1** UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(Brave)_
- **1** UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(TelegramX)_
- **1** UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(TelegramX)_
- **1** UnsatisfiedLinkError: no dotlottie_player in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.view.View.measure)  _(ImageToolbox)_
- **1** UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(FairEmail)_
- **1** UnsatisfiedLinkError: no fl_native in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$2.run)  _(FlorisBoard)_
- **1** UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.content.ContentProvider.attachInfo)  _(MaterialFiles)_
- **1** UnsatisfiedLinkError: no maplibre in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(Trackbook)_
- **1** UnsatisfiedLinkError: no maplibre-native-ffi-jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(StreetComplete)_
- **1** UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.lab$start) <- IOException: Cannot run program "logcat": an iPhone app can't start other programs  _(EVMap)_
- **1** UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(Seal)_
- **1** UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(Librera)_
- **1** UnsatisfiedLinkError: no nativeutil in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(DroidFish)_
- **1** UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(OrganicMaps)_
- **1** UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.content.ContentProvider.attachInfo)  _(AnkiDroid)_
- **1** UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$6.run)  _(AnkiDroid)_
- **1** UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(BreezyWeather)_
- **1** UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(DuckDuckGo)_
- **1** droid-crash: Application com.artemchep.keyguard.Main: l3f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE  _(KeyguardBW)_
- **1** droid-crash: start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized  _(Linphone)_
- **1** droid-crash: start org.thoughtcrime.securesms.home.HomeActivity: kb2: lateinit property textSecurePreferences has not been initialized  _(Session)_
- **1** droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running  _(EVMap)_

## Missing Android features hit while running (by apps hit)

- **9** android.os.PowerManager.isDeviceLightIdleMode()  _(DAVx5, HomeAssistant, ReadYou, SDMaidSE, StocksWidget, Tomato, Voice, Wikipedia, openScale)_
- **9** android.os.PowerManager.isLowPowerStandbyEnabled()  _(DAVx5, HomeAssistant, ReadYou, SDMaidSE, StocksWidget, Tomato, Voice, Wikipedia, openScale)_
- **7** android.content.Context.registerDeviceIdChangeListener()  _(AudioRecorder, Auxio, EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **4** android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()  _(ReadYou, Tomato, Voice, Wikipedia)_
- **3** ContentResolver.openInputStream content://com.android.calendar  _(Kvaesitso, Lawnchair, Olauncher)_
- **3** ContentResolver.query content://androidx.car.app.connection  _(PipePipe, Ultrasonic, Vivaldi)_
- **3** android.service.media.MediaBrowserService.<init>  _(Auxio, NewPipe, Vinyl)_
- **3** android.service.media.MediaBrowserService.setSessionToken()  _(Auxio, NewPipe, Vinyl)_
- **3** android.widget.RemoteViews.setViewOutlinePreferredRadius()  _(DAVx5, SDMaidSE, Tomato)_
- **2** BitmapFactory.decodeResource on a non-image drawable  _(GPSLogger, Pachli)_
- **2** BitmapShader  _(Eternity, Fedilab)_
- **2** ContentResolver.query content://com.google.android.gsf.gservices  _(CPUInfo, Shadowsocks)_
- **2** ContentResolver.query file://  _(LibreOfficeViewer, MuPDF)_
- **2** ImageView.setImageIcon  _(FitoTrack, TrailSense)_
- **2** NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing  _(KDEConnect, SwiFTP)_
- **2** android.net.VpnService.<init>  _(OpenVPN, Shadowsocks)_
- **2** android.service.media.MediaBrowserService.notifyChildrenChanged()  _(Auxio, NewPipe)_
- **2** android.speech.SpeechRecognizer.isRecognitionAvailable()  _(TranslateYou, openHAB)_
- **2** android.telecom.PhoneAccountHandle.<init>  _(Jami, NextcloudTalk)_
- **2** android.view.WindowInsets.getRoundedCorner()  _(AnkiDroid, NextPlayer)_
- **2** android.widget.AnalogClock.<init>  _(ClockYou, FossifyClock)_
- **2** audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet  _(FossifyMusic, Ultrasonic)_
- **2** drawing onto a bitmap decoded from an image  _(Fedilab, Solitaire)_
- **2** intent android.intent.action.SHOW_ALARMS null  _(Kvaesitso, Olauncher)_
- **2** vector drawable that wasn't turned into an image at build time  _(PFTodo, WhatsApp)_
- **1** ContentResolver.openAssetFileDescriptor android.resource  _(Eternity)_
- **1** ContentResolver.openInputStream android.resource://eu.toldi.infinityforlemmy  _(Eternity)_
- **1** ContentResolver.openInputStream null://null  _(MoneyManagerEx)_
- **1** ContentResolver.query content://android.media.tv  _(VLC)_
- **1** ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging  _(Shadowsocks)_
- **1** ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://org.fossify.commons.contactsprovider  _(FossifyPhone)_
- **1** ContentResolver.query content://org.tasks  _(Kvaesitso)_
- **1** ContentResolver.query null  _(KISS)_
- **1** ContentResolver.query null://null  _(LibreOfficeViewer)_
- **1** ImageView.setImageURI null  _(Ultrasonic)_
- **1** SQLiteStatement.simpleQueryForBlobFileDescriptor  _(Vespucci)_
- **1** WebView JavaScript  _(Wikipedia)_
- **1** WebView web page (shown as its address)  _(Wikipedia)_
- **1** android.app.BroadcastOptions.makeBasic()  _(Jami)_
- **1** android.content.ContentResolver.addStatusChangeListener()  _(Tasks)_
- **1** android.content.ContentResolver.requestSync()  _(Etar)_
- **1** android.content.res.Resources.parseBundleExtra()  _(KISS)_
- **1** android.gesture.GestureOverlayView.<init>  _(AnyMemo)_
- **1** android.gesture.GestureOverlayView.addOnGesturePerformedListener()  _(AnyMemo)_
- **1** android.graphics.BitmapRegionDecoder.newInstance()  _(TrailSense)_
- **1** android.graphics.PathDashPathEffect.<init>  _(Vespucci)_
- **1** android.graphics.RenderNode.setRenderEffect()  _(StocksWidget)_
- **1** android.graphics.RuntimeShader.<init>  _(StocksWidget)_
- **1** android.graphics.RuntimeShader.setFloatUniform()  _(StocksWidget)_
- **1** android.icu.util.LocaleData.getMeasurementSystem()  _(Kvaesitso)_
- **1** android.location.LocationManager.removeNmeaListener()  _(Vespucci)_
- **1** android.media.AudioManager$AudioPlaybackCallback.<init>  _(KeyMapper)_
- **1** android.media.AudioManager.getActivePlaybackConfigurations()  _(KeyMapper)_
- **1** android.media.AudioManager.getAudioDevicesForAttributes()  _(InnerTune)_
- **1** android.media.AudioManager.getAvailableCommunicationDevices()  _(AudioRecorder)_
- **1** android.media.AudioManager.getCommunicationDevice()  _(AudioRecorder)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **165** apps, 385 uses: android.view.textclassifier.TextClassifier
- **165** apps, 237 uses: android.view.textclassifier.TextClassificationManager
- **153** apps, 172 uses: android.text.method.MetaKeyKeyListener
- **142** apps, 457 uses: android.view.RoundedCorner
- **140** apps, 458 uses: android.accessibilityservice.AccessibilityServiceInfo
- **138** apps, 1334 uses: android.media.MediaDrm
- **128** apps, 260 uses: android.graphics.drawable.AnimatedStateListDrawable
- **126** apps, 392 uses: android.view.ScrollFeedbackProvider
- **124** apps, 187 uses: android.view.SoundEffectConstants
- **111** apps, 111 uses: android.graphics.drawable.ColorStateListDrawable
- **108** apps, 241 uses: android.graphics.text.PositionedGlyphs
- **107** apps, 109 uses: android.graphics.text.TextRunShaper
- **98** apps, 509 uses: android.app.ApplicationExitInfo
- **97** apps, 741 uses: android.app.RemoteAction
- **96** apps, 140 uses: android.text.style.TtsSpan$Builder
- **86** apps, 144 uses: android.view.ActionMode$Callback2
- **85** apps, 255 uses: android.view.translation.ViewTranslationRequest$Builder
- **85** apps, 183 uses: android.view.ScrollCaptureSession
- **85** apps, 85 uses: android.view.translation.TranslationRequestValue
- **85** apps, 85 uses: android.view.translation.TranslationResponseValue
- **85** apps, 85 uses: android.view.translation.ViewTranslationResponse
- **84** apps, 92 uses: android.text.style.TtsSpan$VerbatimBuilder
- **83** apps, 842 uses: android.widget.Magnifier
- **82** apps, 336 uses: android.text.Annotation
- **81** apps, 162 uses: android.view.ScrollCaptureTarget
- **79** apps, 443 uses: android.view.inputmethod.DeleteRangeGesture
- **79** apps, 387 uses: android.view.inputmethod.SelectRangeGesture
- **79** apps, 315 uses: android.view.inputmethod.DeleteGesture
- **79** apps, 259 uses: android.view.inputmethod.SelectGesture
- **79** apps, 183 uses: android.view.inputmethod.InsertGesture
- **79** apps, 183 uses: android.view.inputmethod.RemoveSpaceGesture
- **79** apps, 93 uses: android.view.inputmethod.JoinOrSplitGesture
- **76** apps, 87 uses: android.view.inputmethod.HandwritingGesture
- **76** apps, 76 uses: android.text.GraphemeClusterSegmentFinder
- **75** apps, 120 uses: android.content.Intent$ShortcutIconResource
- **72** apps, 206 uses: android.app.PictureInPictureUiState
- **69** apps, 77 uses: android.os.NetworkOnMainThreadException
- **66** apps, 317 uses: android.app.AppComponentFactory
- **64** apps, 168 uses: android.view.InputDevice$MotionRange
- **62** apps, 826 uses: android.view.textclassifier.TextClassification
- **62** apps, 248 uses: android.view.textclassifier.TextSelection$Request$Builder
- **62** apps, 217 uses: android.view.textclassifier.TextSelection
- **62** apps, 124 uses: android.view.textclassifier.TextClassificationContext$Builder
- **61** apps, 427 uses: android.widget.Magnifier$Builder
- **61** apps, 215 uses: android.graphics.drawable.AnimatedImageDrawable
- **59** apps, 179 uses: android.view.textclassifier.TextClassification$Request$Builder
- **55** apps, 559 uses: android.hardware.biometrics.BiometricPrompt$CryptoObject
- **55** apps, 468 uses: android.hardware.biometrics.BiometricPrompt$Builder
- **55** apps, 111 uses: android.hardware.biometrics.BiometricPrompt
- **54** apps, 110 uses: android.hardware.biometrics.BiometricPrompt$AuthenticationResult
- **51** apps, 177 uses: android.drm.DrmManagerClient
- **51** apps, 88 uses: android.media.MediaDrm$MediaDrmStateException
- **51** apps, 57 uses: android.telephony.TelephonyDisplayInfo
- **50** apps, 50 uses: android.app.SharedElementCallback$OnSharedElementsReadyListener
- **49** apps, 828 uses: android.media.metrics.TrackChangeEvent$Builder
- **49** apps, 686 uses: android.media.metrics.PlaybackMetrics$Builder
- **49** apps, 294 uses: android.media.metrics.PlaybackErrorEvent$Builder
- **49** apps, 294 uses: android.media.metrics.PlaybackSession
- **49** apps, 196 uses: android.media.metrics.NetworkEvent$Builder
- **49** apps, 196 uses: android.media.metrics.PlaybackStateEvent$Builder

## Missing methods in classes the runtime has (static, by apps, then uses)

- **165** apps, 165 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **164** apps, 164 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **163** apps, 332 uses: android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- **163** apps, 281 uses: android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- **162** apps, 392 uses: android.content.pm.ResolveInfo.specificIndex:I
- **162** apps, 324 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **161** apps, 161 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **161** apps, 161 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **160** apps, 317 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **160** apps, 164 uses: android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
- **159** apps, 211 uses: android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **159** apps, 211 uses: android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **159** apps, 163 uses: android.view.Window$Callback.onPointerCaptureChanged(Z)V
- **156** apps, 162 uses: android.widget.PopupWindow.setExitTransition(Landroid/transition/Transition;)V
- **156** apps, 161 uses: android.widget.PopupWindow.setEnterTransition(Landroid/transition/Transition;)V
- **152** apps, 156 uses: android.text.method.KeyListener.onKeyDown(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **152** apps, 156 uses: android.text.method.KeyListener.onKeyOther(Landroid/view/View;Landroid/text/Editable;Landroid/view/KeyEvent;)Z
- **152** apps, 156 uses: android.text.method.KeyListener.onKeyUp(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **152** apps, 152 uses: android.text.method.KeyListener.clearMetaKeyState(Landroid/view/View;Landroid/text/Editable;I)V
- **151** apps, 642 uses: android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **150** apps, 158 uses: android.widget.EditText.onTextContextMenuItem(I)Z
- **149** apps, 280 uses: android.view.InputDevice.getMotionRange(II)Landroid/view/InputDevice$MotionRange;
- **147** apps, 151 uses: android.graphics.drawable.Icon.getResPackage()Ljava/lang/String;
- **146** apps, 153 uses: android.graphics.drawable.Icon.getUri()Landroid/net/Uri;
- **144** apps, 144 uses: android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon;
- **141** apps, 141 uses: android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon;
- **133** apps, 141 uses: android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;
- **126** apps, 126 uses: android.widget.AbsListView.layoutChildren()V
- **121** apps, 182 uses: android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
- **118** apps, 277 uses: android.graphics.Paint.isElegantTextHeight()Z
- **118** apps, 269 uses: android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner;
- **117** apps, 196 uses: android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **111** apps, 119 uses: android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z
- **107** apps, 146 uses: android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
- **107** apps, 107 uses: android.view.accessibility.AccessibilityNodeInfo.getExpandedState()I
- **107** apps, 107 uses: android.view.accessibility.AccessibilityNodeInfo.getSupplementalDescription()Ljava/lang/CharSequence;
- **103** apps, 103 uses: android.widget.EditText.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **103** apps, 103 uses: android.widget.EditText.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **101** apps, 101 uses: android.view.accessibility.AccessibilityManager.isRequestFromAccessibilityTool()Z
- **92** apps, 93 uses: android.view.View.addTouchables(Ljava/util/ArrayList;)V
- **90** apps, 114 uses: android.window.BackEvent.getFrameTimeMillis()J
- **88** apps, 96 uses: android.view.View.setAnimationMatrix(Landroid/graphics/Matrix;)V
- **88** apps, 88 uses: android.app.Notification$Builder.setShortCriticalText(Ljava/lang/String;)Landroid/app/Notification$Builder;
- **87** apps, 173 uses: android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **87** apps, 87 uses: android.graphics.Canvas.drawBitmap([IIIIIIIZLandroid/graphics/Paint;)V
- **86** apps, 88 uses: android.graphics.Canvas.drawDoubleRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V
- **86** apps, 88 uses: android.graphics.Canvas.drawGlyphs([II[FIILandroid/graphics/fonts/Font;Landroid/graphics/Paint;)V
- **86** apps, 88 uses: android.graphics.Canvas.getDrawFilter()Landroid/graphics/DrawFilter;
- **86** apps, 87 uses: android.graphics.Canvas.drawColor(JLandroid/graphics/BlendMode;)V
- **86** apps, 87 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
- **86** apps, 87 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/RectF;Landroid/graphics/Paint;)V
- **86** apps, 87 uses: android.graphics.Canvas.quickReject(Landroid/graphics/Path;)Z
- **86** apps, 86 uses: android.graphics.Canvas.drawPosText([CII[FLandroid/graphics/Paint;)V
- **86** apps, 86 uses: android.graphics.Canvas.drawTextOnPath([CIILandroid/graphics/Path;FFLandroid/graphics/Paint;)V
- **86** apps, 86 uses: android.graphics.Canvas.drawTextRun(Landroid/graphics/text/MeasuredText;IIIIFFZLandroid/graphics/Paint;)V
- **85** apps, 138 uses: android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V
- **85** apps, 90 uses: android.os.Build$VERSION.SDK_INT_FULL:I
- **85** apps, 85 uses: android.view.inputmethod.EditorInfo.setStylusHandwritingEnabled(Z)V
- **84** apps, 279 uses: android.view.View.getClipToOutline()Z
- **84** apps, 155 uses: android.view.View.startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
