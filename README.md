# Wide survey: 206 apps

Of the 172 apps built with Android's own Java/Kotlin (this runtime's route), **169** show a screen on the Linux bench (98%) and **124** run with no error logged (72%).

Past the first screen, the bench tapped **661** buttons, rows and tabs in **126** apps (never ones that pay, send, delete or sign in): **135** opened a screen, dialog or menu, and **4** caused an error (4 apps had an error after a tap).

**7** of those taps brought up the keyboard for a text box the app draws itself (Compose and the like); typed letters showed on screen after **6** of them.

## Where apps stop

| Stage | Apps |
|---|---|
| screen shown, clean | 124 |
| screen shown, errors logged | 45 |
| headless didn't run | 2 |
| other engine (not this runtime) | 28 |
| download failed | 6 |
| ? | 1 |

## What the apps are built with

- **95** Jetpack Compose
- **77** Java/Kotlin views
- **8** native-cpp  _(AnyDesk, Kodi, Lemuroid, Luanti, PPSSPP, RetroArch, SuperTuxKart, Tuxpaint)_
- **7** flutter  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, RustDesk)_
- **5** gomobile  _(Feeder, ProtonVPN, RethinkDNS, Tailscale, v2rayNG)_
- **4** rn  _(Element, JitsiMeet, Joplin, Zoom)_
- **3** libgdx  _(Antimine, ShatteredPD, Unciv)_
- **1** qt  _(OsmAnd)_

## Native code libraries the apps ship (by apps; the native-code work covers these)

- **86** libandroidx.graphics.path.so  _(Amethyst, AnkiDroid, AudioRecorder, AuroraStore, Bitwarden, BitwardenAuth, BreezyWeather, CPUInfo, Catima, ConnectBot, DAVx5, Droidify, …)_
- **42** libdatastore_shared_counter.so  _(Amethyst, Bitwarden, BitwardenAuth, CPUInfo, Droidify, DuckDuckGo, ElementX, EnteAuth, Fennec, Firefox, FluffyChat, Immich, …)_
- **26** libimage_processing_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, J2MELoader, Jami, …)_
- **25** libsurface_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, J2MELoader, Jami, …)_
- **20** libc++_shared.so  _(AdAway, Element, J2MELoader, Jami, JitsiMeet, Joplin, Kodi, LibreOfficeViewer, Linphone, Luanti, OpenSudoku, OsmAnd, …)_
- **15** libconscrypt_jni.so  _(AntennaPod, ConnectBot, Conversations, DAVx5, Fedilab, KeyMapper, Nextcloud, NextcloudTalk, Pachli, Session, Signal, Tusky, …)_
- **11** libjnidispatch.so  _(Bitwarden, BitwardenAuth, Element, ElementX, Fennec, Firefox, FirefoxFocus, ProtonVPN, TorBrowser, Tuta, Wire)_
- **11** libsqlcipher.so  _(DuckDuckGo, ElementX, FluffyChat, KeyguardBW, MoneyManagerEx, MyExpenses, NextcloudTalk, Session, Signal, Tuta, Wire)_
- **8** libjingle_peerconnection_so.so  _(Amethyst, Conversations, DeltaChat, Element, FluffyChat, JitsiMeet, NextcloudTalk, Session)_
- **7** libapp.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, RustDesk)_
- **7** libflutter.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, RustDesk)_
- **6** libdartjni.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium)_
- **5** libfreebl3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libgojni.so  _(Feeder, ProtonVPN, RethinkDNS, Tailscale, v2rayNG)_
- **5** libmaplibre.so  _(EVMap, Element, Immich, Trackbook, Wikipedia)_
- **5** libnss3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libsentry-android.so  _(AdAway, Element, ElementX, EnteAuth, ProtonVPN)_
- **5** libsentry.so  _(AdAway, Element, ElementX, EnteAuth, ProtonVPN)_
- **5** libsoftokn3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libsqlite3.so  _(EnteAuth, Immich, LibreOfficeViewer, Lichess, Zoom)_
- **5** libsqliteJni.so  _(Amethyst, NewPipe, Pachli, StreetComplete, Tasks)_
- **4** libavif_android.so  _(Fedilab, FossifyGallery, Pachli, Tusky)_
- **4** libcronet.143.0.7445.0.so  _(HomeAssistant, Immich, Lichess, Obtainium)_
- **4** libfbjni.so  _(Element, JitsiMeet, Joplin, Zoom)_
- **4** libgkcodecs.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libhermestooling.so  _(Element, JitsiMeet, Joplin, Zoom)_
- **4** libimagepipeline.so  _(Element, JitsiMeet, Joplin, Zoom)_
- **4** libjsi.so  _(Element, JitsiMeet, Joplin, Zoom)_
- **4** liblgpllibs.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libmegazord.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libmozavcodec.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libmozavutil.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libmozglue.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libnative-filters.so  _(Element, JitsiMeet, Joplin, Zoom)_
- **4** libnative-imagetranscoder.so  _(Element, JitsiMeet, Joplin, Zoom)_
- **4** libpl_droidsonroids_gif.so  _(FossifyGallery, GitNex, Nextcloud, ntfy)_
- **4** libplugin-container.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libreactnative.so  _(Element, JitsiMeet, Joplin, Zoom)_
- **4** libxul.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libzxingcpp_android.so  _(Amethyst, BinaryEye, ElementX, EnteAuth)_

## Google checks flagged, not faked (by apps)

- **10** Credential Manager  _(Bitwarden, BitwardenAuth, Brave, Cromite, KeePassDX, MyExpenses, Signal, Telegram, Vivaldi, WhatsApp)_
- **4** Play Integrity  _(Brave, Fennec, Telegram, WhatsApp)_
- **3** Google Cast  _(Brave, Telegram, Vivaldi)_
- **3** Google Mobile Ads  _(Fennec, Firefox, Shadowsocks)_
- **3** Google Pay  _(Fennec, Signal, Telegram)_
- **3** Wear OS  _(KeyguardBW, Telegram, WhatsApp)_
- **1** SafetyNet  _(Brave)_
- **1** In-app updates  _(Brave)_
- **1** One Tap / Identity sign-in  _(Signal)_
- **1** Nearby  _(WhatsApp)_

## Errors after taps (by apps hit)

- **1** droid-crash: Handler (again, x2): java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null  _(LibreOfficeViewer)_
- **1** droid-crash: Handler: java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null  _(LibreOfficeViewer)_
- **1** droid-crash: layout: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null  _(LibreOfficeViewer)_
- **1** droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils  _(OpenVPN)_
- **1** droid-crash: start org.libreoffice.LibreOfficeMainActivity: java.lang.UnsatisfiedLinkError: no nspr4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(LibreOfficeViewer)_
- **1** droid-crash: uncaught on main @coroutine#17: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'  _(VLC)_
- **1** droid-crash: uncaught on pool-3-thread-10: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-11: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-12: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-2: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-3: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-4: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-5: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-6: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-7: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-8: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_
- **1** droid-crash: uncaught on pool-3-thread-9: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp  _(BinaryEye)_

## Every app

| App | Source | Built with | Result | Smoothness | Taps past the first screen | Bench time |
|---|---|---|---|---|---|---|
| AdAway | fdroid | Java/Kotlin views | screen shown (61 views), clean | smooth (full relayout 3.1 ms, 66 views; one change 2.78 ms, 55 views) | 4 taps, 0 opened | 78 s |
| Aegis | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.6 ms, 20 views; one change 0.48 ms, 14 views) | 3 taps, 0 opened | 45 s |
| AmazeFiles | fdroid | Java/Kotlin views | screen shown (81 views), clean | smooth (full relayout 1.5 ms, 238 views; one change 0.53 ms, 56 views) | 8 taps, 1 opened | 51 s |
| Amethyst | fdroid | Jetpack Compose | screen shown (24 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) | 4 taps, 1 opened | 186 s |
| AndBible | fdroid | Java/Kotlin views | screen shown (61 views), errors logged | smooth (full relayout 0.4 ms, 18 views; one change 0.41 ms, 9 views) | 0 taps, 0 opened | 96 s |
| AnkiDroid | fdroid | Jetpack Compose | screen shown (49 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 87 s |
| AntennaPod | fdroid | Java/Kotlin views | screen shown (80 views), clean | smooth (full relayout 1.1 ms, 119 views; one change 0.11 ms, 11 views) |  | 80 s |
| Antimine | fdroid | libgdx | other engine (not this runtime) |  |  | 2 s |
| AnyDesk | url | native-cpp | other engine (not this runtime) |  |  | 3 s |
| AnyMemo | fdroid | Java/Kotlin views | screen shown (80 views), clean | smooth (full relayout 1.1 ms, 101 views; one change 0.39 ms, 17 views) | 8 taps, 4 opened | 86 s |
| AppManager | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.2 ms, 52 views; one change 0.14 ms, 40 views) | 8 taps, 8 opened | 121 s |
| AudioRecorder | fdroid | Jetpack Compose | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 6 views) | 2 taps, 0 opened | 53 s |
| AuroraStore | fdroid | Jetpack Compose | screen shown (40 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.05 ms, 6 views) | 8 taps, 2 opened | 172 s |
| Auxio | fdroid | Java/Kotlin views | screen shown (125 views), clean | smooth (full relayout 4.3 ms, 167 views; one change 0.52 ms, 21 views) | 8 taps, 0 opened | 71 s |
| BinaryEye | fdroid | Java/Kotlin views | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.13 ms, 25 views) | 1 taps, 0 opened, 1 error | 54 s |
| Bitwarden | gh | Jetpack Compose | screen shown (90 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 6 views) | 0 taps, 0 opened | 120 s |
| BitwardenAuth | gh | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.12 ms, 8 views) | 5 taps, 0 opened | 115 s |
| Brave | gh | Jetpack Compose | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 110 s |
| BreezyWeather | fdroid | Jetpack Compose | screen shown (42 views), errors logged | smooth (full relayout 0.2 ms, 15 views; one change 0.13 ms, 9 views) | 1 taps, 0 opened | 60 s |
| Briar | fdroid | Java/Kotlin views | screen shown (26 views), clean | smooth (full relayout 1 ms, 30 views; one change 1.08 ms, 29 views) | 2 taps, 1 opened | 82 s |
| CPUInfo | fdroid | Jetpack Compose | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 6 views) | 8 taps, 0 opened | 67 s |
| Catima | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0.4 ms, 18 views; one change 0.27 ms, 11 views) | 3 taps, 0 opened | 65 s |
| ConnectBot | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 8 taps, 1 opened | 83 s |
| Conversations | fdroid | Java/Kotlin views | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 40 views; one change 0.08 ms, 11 views) | 0 taps, 0 opened | 70 s |
| Cromite | gh | Jetpack Compose | screen shown (40 views), errors logged | smooth (full relayout 0.1 ms, 23 views; one change 0.05 ms, 14 views) | 1 taps, 0 opened | 69 s |
| Currency | fdroid | Java/Kotlin views | screen shown (95 views), clean | smooth (full relayout 0.2 ms, 24 views; one change 0.15 ms, 15 views) | 8 taps, 0 opened | 43 s |
| DAVx5 | fdroid | Jetpack Compose | screen shown (12 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.14 ms, 8 views) | 2 taps, 0 opened | 79 s |
| DeltaChat | fdroid | Java/Kotlin views | headless didn't run | ? |  | 262 s |
| Diary | fdroid | Java/Kotlin views | screen shown (335 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.06 ms, 8 views) | 0 taps, 0 opened | 41 s |
| Droidify | fdroid | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 1.2 ms, 49 views; one change 0.21 ms, 26 views) | 7 taps, 0 opened | 56 s |
| DuckDuckGo | fdroid | Jetpack Compose | screen shown (53 views), errors logged | smooth (full relayout 0.5 ms, 48 views; one change 0.38 ms, 38 views) | 1 taps, 0 opened | 243 s |
| EVMap | fdroid | Jetpack Compose | screen shown (105 views), errors logged | smooth (full relayout 0.3 ms, 33 views; one change 0.09 ms, 9 views) | 1 taps, 1 opened | 128 s |
| Editor | fdroid | Java/Kotlin views | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.07 ms, 11 views) | 0 taps, 0 opened | 38 s |
| Element | fdroid | rn | other engine (not this runtime) |  |  | 7 s |
| ElementX | fdroid | Jetpack Compose | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 130 s |
| EnteAuth | fdroid | flutter | other engine (not this runtime) |  |  | 6 s |
| EscapePod | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.8 ms, 27 views; one change 0.44 ms, 15 views) | 6 taps, 3 opened | 58 s |
| Etar | fdroid | Java/Kotlin views | screen shown (52 views), clean | smooth (full relayout 0.6 ms, 51 views; one change 0.13 ms, 14 views) | 8 taps, 2 opened | 59 s |
| FDroid | fdroid | Jetpack Compose | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 8 taps, 0 opened | 77 s |
| FairEmail | fdroid | Jetpack Compose | screen shown (55 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 285 s |
| Fedilab | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.4 ms, 21 views; one change 0.35 ms, 14 views) | 8 taps, 2 opened | 109 s |
| Feeder | fdroid | gomobile | other engine (not this runtime) |  |  | 6 s |
| Fennec | fdroid | Jetpack Compose | screen shown (84 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 138 s |
| Firefox | special | Jetpack Compose | screen shown (78 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.03 ms, 2 views) | 0 taps, 0 opened | 165 s |
| FirefoxFocus | special | Jetpack Compose | screen shown (54 views), errors logged | smooth (full relayout 0.2 ms, 10 views; one change 0.21 ms, 8 views) | 0 taps, 0 opened | 92 s |
| FlorisBoard | fdroid | Jetpack Compose | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 76 s |
| FluffyChat | fdroid | flutter | other engine (not this runtime) |  |  | 7 s |
| FossifyCalc | fdroid | Jetpack Compose | screen shown (68 views), clean | smooth (full relayout 0.4 ms, 177 views; one change 0.16 ms, 11 views) | 2 taps, 2 opened | 68 s |
| FossifyCalendar | fdroid | Jetpack Compose | screen shown (278 views), clean | smooth (full relayout 0.5 ms, 295 views; one change 0.28 ms, 99 views) | 8 taps, 3 opened | 47 s |
| FossifyCamera | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.8 ms, 55 views; one change 0.72 ms, 38 views) | 8 taps, 1 opened | 70 s |
| FossifyClock | fdroid | Jetpack Compose | screen shown (80 views), clean | smooth (full relayout 2.1 ms, 101 views; one change 0.57 ms, 17 views) | 8 taps, 3 opened | 51 s |
| FossifyContacts | fdroid | Jetpack Compose | screen shown (88 views), clean | smooth (full relayout 1.1 ms, 98 views; one change 0.43 ms, 20 views) | 8 taps, 5 opened | 53 s |
| FossifyFiles | fdroid | Jetpack Compose | screen shown (123 views), clean | smooth (full relayout 1.2 ms, 142 views; one change 0.57 ms, 18 views) | 8 taps, 2 opened | 72 s |
| FossifyGallery | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.14 ms, 13 views) | 2 taps, 0 opened | 51 s |
| FossifyKeyboard | fdroid | Jetpack Compose | screen shown (43 views), clean | smooth (full relayout 0.5 ms, 59 views; one change 0.09 ms, 16 views) | 2 taps, 2 opened | 64 s |
| FossifyMessages | fdroid | Jetpack Compose | screen shown (25 views), errors logged | smooth (full relayout 0.2 ms, 24 views; one change 0.12 ms, 13 views) | 1 taps, 0 opened | 55 s |
| FossifyMusic | fdroid | Jetpack Compose | screen shown (66 views), clean | smooth (full relayout 1 ms, 143 views; one change 0.62 ms, 61 views) | 8 taps, 2 opened | 67 s |
| FossifyNotes | fdroid | Jetpack Compose | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.14 ms, 16 views) | 5 taps, 1 opened | 48 s |
| FossifyPaint | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.4 ms, 28 views; one change 0.21 ms, 11 views) | 4 taps, 2 opened | 75 s |
| FossifyPhone | fdroid | Jetpack Compose | screen shown (68 views), clean | smooth (full relayout 1 ms, 84 views; one change 0.47 ms, 20 views) | 3 taps, 1 opened | 55 s |
| FossifyRecorder | fdroid | Jetpack Compose | screen shown (84 views), clean | smooth (full relayout 1.1 ms, 102 views; one change 0.16 ms, 13 views) | 8 taps, 8 opened | 66 s |
| GPSLogger | fdroid | Java/Kotlin views | screen shown (71 views), clean | smooth (full relayout 1.2 ms, 266 views; one change 0.35 ms, 141 views) | 8 taps, 6 opened | 52 s |
| Gadgetbridge | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.4 ms, 33 views; one change 0.34 ms, 22 views) | 7 taps, 1 opened | 132 s |
| GitNex | fdroid | Jetpack Compose | screen shown (67 views), clean | smooth (full relayout 0.9 ms, 61 views; one change 0.21 ms, 21 views) | 7 taps, 3 opened | 58 s |
| Gotify | fdroid | Java/Kotlin views | screen shown (19 views), clean | smooth (full relayout 0.8 ms, 21 views; one change 0.76 ms, 19 views) | 2 taps, 1 opened | 51 s |
| Gramophone | izzy | Jetpack Compose | screen shown (46 views), errors logged | smooth (full relayout 0.7 ms, 23 views; one change 0.49 ms, 14 views) | 8 taps, 0 opened | 69 s |
| HeliBoard | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) | 8 taps, 0 opened | 69 s |
| HomeAssistant | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) | 8 taps, 0 opened | 217 s |
| Immich | gh | flutter | other engine (not this runtime) |  |  | 3 s |
| InnerTune | izzy | Jetpack Compose | screen shown (51 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) | 8 taps, 0 opened | 54 s |
| J2MELoader | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.3 ms, 46 views; one change 0.11 ms, 14 views) | 6 taps, 4 opened | 60 s |
| Jami | fdroid | Java/Kotlin views | screen shown (46 views), clean | smooth (full relayout 0.7 ms, 70 views; one change 0.65 ms, 64 views) | 4 taps, 0 opened | 69 s |
| Jellyfin | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.2 ms, 29 views; one change 0.12 ms, 14 views) | 2 taps, 2 opened | 100 s |
| Jerboa | fdroid | Jetpack Compose | screen shown (128 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.08 ms, 11 views) | 8 taps, 1 opened | 64 s |
| JitsiMeet | fdroid | rn | other engine (not this runtime) |  |  | 4 s |
| Joplin | gh | rn | other engine (not this runtime) |  |  | 3 s |
| K9Mail | fdroid | Jetpack Compose | screen shown (52 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) | 4 taps, 0 opened | 98 s |
| KDEConnect | fdroid | Jetpack Compose | screen shown (20 views), clean | smooth (full relayout 0.4 ms, 41 views; one change 0.19 ms, 14 views) | 8 taps, 3 opened | 60 s |
| KISS | fdroid | Java/Kotlin views | screen shown (44 views), clean | smooth (full relayout 0.3 ms, 34 views; one change 0.13 ms, 12 views) | 8 taps, 0 opened | 53 s |
| KOReader | fdroid | Java/Kotlin views | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 52 s |
| KeePassDX | fdroid | Java/Kotlin views | screen shown (44 views), clean | smooth (full relayout 0.9 ms, 25 views; one change 0.48 ms, 14 views) | 1 taps, 0 opened | 72 s |
| KeyMapper | fdroid | Jetpack Compose | screen shown (67 views), clean | smooth (full relayout 5.1 ms, 20 views; one change 0.19 ms, 11 views) | 8 taps, 2 opened | 91 s |
| KeyguardBW | gh | Jetpack Compose | screen shown (23 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.04 ms, 3 views) | 0 taps, 0 opened | 154 s |
| Kodi | page | native-cpp | other engine (not this runtime) |  |  | 5 s |
| Lawnchair | gh | Java/Kotlin views | screen shown (52 views), clean | smooth (full relayout 0.4 ms, 45 views; one change 0.09 ms, 12 views) | 3 taps, 1 opened | 57 s |
| Lemuroid | fdroid | native-cpp | other engine (not this runtime) |  |  | 3 s |
| LibreOfficeViewer | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.5 ms, 32 views; one change 0.29 ms, 11 views) | 4 taps, 1 opened, 1 error | 71 s |
| LibreTorrent | fdroid | Jetpack Compose | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.04 ms, 4 views) | 0 taps, 0 opened | 65 s |
| LibreTube | fdroid | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 0.9 ms, 50 views; one change 0.64 ms, 13 views) | 8 taps, 0 opened | 55 s |
| Librera | fdroid | Jetpack Compose | screen shown (42 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 56 s |
| Lichess | fdroid | flutter | other engine (not this runtime) |  |  | 5 s |
| Lightning | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 1.3 ms, 79 views; one change 0.54 ms, 21 views) | 1 taps, 0 opened | 61 s |
| Linphone | fdroid | Jetpack Compose | screen shown (32 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 72 s |
| LocalSend | fdroid | flutter | other engine (not this runtime) |  |  | 4 s |
| LoopHabits | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 1.6 ms, 26 views; one change 0.86 ms, 10 views) | 7 taps, 0 opened | 65 s |
| Luanti | fdroid | native-cpp | other engine (not this runtime) |  |  | 4 s |
| MALP | fdroid | Java/Kotlin views | screen shown (101 views), clean | smooth (full relayout 0.7 ms, 157 views; one change 0.16 ms, 40 views) | 8 taps, 1 opened | 70 s |
| MEGA | url | ? | download failed |  |  | 0 s |
| Markor | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 1.6 ms, 29 views; one change 0.92 ms, 10 views) | 6 taps, 0 opened | 90 s |
| Mastodon | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.3 ms, 41 views; one change 0.22 ms, 24 views) | 1 taps, 1 opened | 54 s |
| MaterialFiles | fdroid | Jetpack Compose | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 0 taps, 0 opened | 71 s |
| Mindustry | fdroid | Java/Kotlin views | screen shown (26 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 0 taps, 0 opened | 83 s |
| MoneyManagerEx | fdroid | Java/Kotlin views | screen shown (64 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.13 ms, 14 views) | 2 taps, 0 opened | 71 s |
| Moonlight | fdroid | Java/Kotlin views | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 5 views) | 0 taps, 0 opened | 40 s |
| MuPDF | fdroid | Java/Kotlin views | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 3 views) | 0 taps, 0 opened | 38 s |
| Mullvad | fdroid | Jetpack Compose | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.11 ms, 6 views) | 0 taps, 0 opened | 74 s |
| MyExpenses | fdroid | Jetpack Compose | screen shown (114 views), clean | smooth (full relayout 4.6 ms, 153 views; one change 1.81 ms, 59 views) | 8 taps, 1 opened | 167 s |
| NeoBackup | fdroid | Jetpack Compose | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 4 taps, 0 opened | 59 s |
| NeoStore | fdroid | Jetpack Compose | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 8 taps, 6 opened | 57 s |
| NetGuard | fdroid | Java/Kotlin views | screen shown (18 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 31 s |
| NewPipe | fdroid | Jetpack Compose | screen shown (169 views), clean | smooth (full relayout 6.4 ms, 193 views; one change 0.92 ms, 15 views) | 8 taps, 8 opened | 100 s |
| NextPlayer | fdroid | Jetpack Compose | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.1 ms, 6 views) | 2 taps, 0 opened | 101 s |
| Nextcloud | fdroid | Jetpack Compose | screen shown (31 views), clean | smooth (full relayout 0.4 ms, 38 views; one change 0.3 ms, 33 views) | 4 taps, 0 opened | 191 s |
| NextcloudNotes | fdroid | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.1 ms, 19 views) | 0 taps, 0 opened | 122 s |
| NextcloudTalk | fdroid | Jetpack Compose | screen shown (101 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 261 s |
| Noice | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.9 ms, 30 views; one change 0.51 ms, 10 views) | 5 taps, 0 opened | 145 s |
| NordVPN | url | ? | download failed |  |  | 0 s |
| Notally | fdroid | Java/Kotlin views | screen shown (26 views), clean | smooth (full relayout 0.5 ms, 49 views; one change 0.07 ms, 11 views) | 2 taps, 0 opened | 42 s |
| Notes | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.07 ms, 8 views) | 0 taps, 0 opened | 42 s |
| Obtainium | fdroid | flutter | other engine (not this runtime) |  |  | 2 s |
| Odyssey | fdroid | Java/Kotlin views | screen shown (77 views), clean | smooth (full relayout 0.7 ms, 120 views; one change 0.08 ms, 14 views) | 8 taps, 0 opened | 52 s |
| Oeffi | fdroid | Java/Kotlin views | screen shown (71 views), clean | smooth (full relayout 0.4 ms, 45 views; one change 0.24 ms, 18 views) | 2 taps, 0 opened | 52 s |
| Olauncher | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.06 ms, 11 views) | 5 taps, 1 opened | 54 s |
| OpenCamera | fdroid | Java/Kotlin views | screen shown (43 views), clean | smooth (full relayout 0.1 ms, 30 views; one change 0.07 ms, 7 views) | 8 taps, 3 opened | 53 s |
| OpenKeychain | fdroid | Java/Kotlin views | screen shown (35 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.11 ms, 12 views) | 3 taps, 0 opened | 77 s |
| OpenSudoku | fdroid | Jetpack Compose | screen shown (110 views), clean | smooth (full relayout 0.2 ms, 15 views; one change 0.15 ms, 10 views) | 8 taps, 1 opened | 47 s |
| OpenTracks | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.12 ms, 12 views) | 4 taps, 0 opened | 64 s |
| OpenVPN | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 53 views; one change 0.19 ms, 15 views) | 8 taps, 0 opened, 1 error | 60 s |
| OrganicMaps | fdroid | Java/Kotlin views | screen shown (37 views), errors logged | smooth (full relayout 0.3 ms, 13 views; one change 0.23 ms, 9 views) | 0 taps, 0 opened | 62 s |
| OsmAnd | fdroid | qt | other engine (not this runtime) |  |  | 15 s |
| OuterTune | izzy | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.04 ms, 6 views) | 8 taps, 0 opened | 60 s |
| PCAPdroid | fdroid | Java/Kotlin views | screen shown (59 views), errors logged | smooth (full relayout 1.6 ms, 34 views; one change 0.95 ms, 10 views) | 7 taps, 0 opened | 71 s |
| PFDicer | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 16 views; one change 0.13 ms, 11 views) | 2 taps, 0 opened | 58 s |
| PFNotes | fdroid | Java/Kotlin views | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.1 ms, 11 views) | 5 taps, 0 opened | 76 s |
| PFSudoku | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.09 ms, 12 views) | 5 taps, 0 opened | 49 s |
| PFTodo | fdroid | Java/Kotlin views | screen shown (41 views), clean | smooth (full relayout 0.4 ms, 25 views; one change 0.29 ms, 10 views) | 6 taps, 0 opened | 76 s |
| PPSSPP | fdroid | native-cpp | other engine (not this runtime) |  |  | 4 s |
| Pachli | fdroid | Jetpack Compose | screen shown (24 views), clean | smooth (full relayout 0.3 ms, 23 views; one change 0.24 ms, 13 views) | 1 taps, 1 opened | 116 s |
| PassAndroid | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.9 ms, 54 views; one change 0.34 ms, 13 views) | 8 taps, 1 opened | 61 s |
| PixelDroid | fdroid | Jetpack Compose | screen shown (18 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.3 ms, 28 views) | 1 taps, 1 opened | 62 s |
| PrivacyBrowser | fdroid | Jetpack Compose | screen shown (45 views), clean | smooth (full relayout 0.6 ms, 92 views; one change 0.11 ms, 18 views) | 5 taps, 1 opened | 38 s |
| ProtonCalendar | url | ? | download failed |  |  | 0 s |
| ProtonDrive | url | ? | download failed |  |  | 0 s |
| ProtonMail | url | ? | download failed |  |  | 0 s |
| ProtonPass | url | ? | download failed |  |  | 0 s |
| ProtonVPN | fdroid | gomobile | other engine (not this runtime) |  |  | 5 s |
| QuickDic | fdroid | Java/Kotlin views | screen shown (1937 views), clean | smooth (full relayout 0.2 ms, 20 views; one change 0.07 ms, 16 views) | 8 taps, 0 opened | 61 s |
| Quillpad | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) | 8 taps, 0 opened | 50 s |
| RadioDroid | fdroid | Java/Kotlin views | screen shown (99 views), clean | main thread stalls while idle (1) | 8 taps, 1 opened | 73 s |
| ReadYou | fdroid | Jetpack Compose | screen shown (52 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) | 1 taps, 0 opened | 76 s |
| RedReader | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 29 views; one change 0.23 ms, 14 views) | 2 taps, 1 opened | 70 s |
| RethinkDNS | fdroid | gomobile | other engine (not this runtime) |  |  | 2 s |
| RetroArch | fdroid | native-cpp | other engine (not this runtime) |  |  | 4 s |
| RustDesk | gh | flutter | other engine (not this runtime) |  |  | 1 s |
| SDMaidSE | izzy | Jetpack Compose | screen shown (53 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) | 8 taps, 0 opened | 77 s |
| SGTPuzzles | fdroid | Jetpack Compose | screen shown (10 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.04 ms, 5 views) | 0 taps, 0 opened | 49 s |
| Seafile | fdroid | Java/Kotlin views | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.05 ms, 10 views) | 0 taps, 0 opened | 47 s |
| Seal | fdroid | Jetpack Compose | screen shown (391 views), errors logged | smooth (full relayout 0.4 ms, 7 views; one change 0.46 ms, 7 views) | 0 taps, 0 opened | 51 s |
| Session | gh | Jetpack Compose | screen shown (36 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 99 s |
| ShaderEditor | fdroid | Java/Kotlin views | screen shown (53 views), clean | smooth (full relayout 0.2 ms, 29 views; one change 0.12 ms, 17 views) | 8 taps, 1 opened | 48 s |
| Shadowsocks | gh | Java/Kotlin views | screen shown (54 views), clean | smooth (full relayout 0.7 ms, 77 views; one change 0.18 ms, 18 views) | 7 taps, 1 opened | 56 s |
| ShatteredPD | fdroid | libgdx | other engine (not this runtime) |  |  | 2 s |
| Shizuku | gh | Java/Kotlin views | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 35 s |
| Signal | special | Jetpack Compose | screen shown (62 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 177 s |
| SimpleKeyboard | fdroid | Java/Kotlin views | screen shown (66 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.11 ms, 13 views) | 1 taps, 1 opened | 37 s |
| SimpleX | gh | Jetpack Compose | headless didn't run | ? |  | 440 s |
| Solitaire | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.5 ms, 63 views; one change 0.08 ms, 13 views) | 1 taps, 0 opened | 29 s |
| StocksWidget | fdroid | Jetpack Compose | screen shown (212 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.09 ms, 7 views) | 8 taps, 2 opened | 84 s |
| StreetComplete | fdroid | Jetpack Compose | screen shown (97 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.1 ms, 6 views) | 8 taps, 0 opened | 120 s |
| Suntimes | fdroid | Java/Kotlin views | screen shown (247 views), clean | smooth (full relayout 1.6 ms, 181 views; one change 0.33 ms, 28 views) | 7 taps, 1 opened | 45 s |
| SuperTuxKart | fdroid | native-cpp | other engine (not this runtime) |  |  | 11 s |
| SwiFTP | fdroid | Java/Kotlin views | screen shown (74 views), clean | smooth (full relayout 0.5 ms, 77 views; one change 0.24 ms, 21 views) | 8 taps, 1 opened | 60 s |
| Tailscale | fdroid | gomobile | other engine (not this runtime) |  |  | 6 s |
| Tasks | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 0 taps, 0 opened | 78 s |
| Telegram | url | Java/Kotlin views | screen shown (31 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.07 ms, 4 views) | 0 taps, 0 opened | 184 s |
| TelegramX | fdroid | Jetpack Compose | screen shown (38 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 4 views) | 0 taps, 0 opened | 95 s |
| Termux | fdroid | Java/Kotlin views | screen shown (60 views), clean | smooth (full relayout 0.2 ms, 62 views; one change 0.06 ms, 10 views) | 7 taps, 1 opened | 40 s |
| Thunderbird | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.1 ms, 8 views) | 4 taps, 0 opened | 96 s |
| TorBrowser | special | Jetpack Compose | screen shown (52 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 115 s |
| Trackbook | fdroid | Java/Kotlin views | screen shown (24 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.05 ms, 4 views) | 0 taps, 0 opened | 57 s |
| TrailSense | fdroid | Java/Kotlin views | screen shown (29 views), clean | smooth (full relayout 0.3 ms, 17 views; one change 0.3 ms, 13 views) | 1 taps, 0 opened | 50 s |
| Transistor | fdroid | Jetpack Compose | screen shown (39 views), clean | smooth (full relayout 1.5 ms, 30 views; one change 0.39 ms, 14 views) | 6 taps, 3 opened | 53 s |
| Transportr | fdroid | Java/Kotlin views | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 50 s |
| Tusky | fdroid | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 0.3 ms, 33 views; one change 0.25 ms, 28 views) | 1 taps, 1 opened | 52 s |
| Tuta | fdroid | Java/Kotlin views | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 0 taps, 0 opened | 69 s |
| Tuxpaint | fdroid | native-cpp | other engine (not this runtime) |  |  | 7 s |
| Ultrasonic | fdroid | Java/Kotlin views | screen shown (70 views), clean | smooth (full relayout 1.5 ms, 114 views; one change 0.26 ms, 13 views) | 2 taps, 2 opened | 52 s |
| Unciv | fdroid | libgdx | other engine (not this runtime) |  |  | 3 s |
| UnexpectedKeyboard | fdroid | Java/Kotlin views | screen shown (49 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.05 ms, 8 views) | 2 taps, 0 opened | 130 s |
| VLC | fdroid | Java/Kotlin views | screen shown (19 views), errors logged | smooth (full relayout 0.2 ms, 14 views; one change 0.19 ms, 10 views) | 3 taps, 1 opened, 1 error | 106 s |
| VectorPinball | fdroid | Java/Kotlin views | screen shown (31 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.03 ms, 9 views) | 1 taps, 0 opened | 33 s |
| Vespucci | fdroid | Java/Kotlin views | screen shown (23 views), clean | main thread stalls while idle (1) | 7 taps, 5 opened | 84 s |
| Vivaldi | page | Java/Kotlin views | ? | ? | 1 taps, 0 opened | 77 s |
| Voice | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.11 ms, 8 views) | 8 taps, 0 opened | 83 s |
| Wallabag | fdroid | Java/Kotlin views | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 26 views; one change 0.12 ms, 12 views) | 4 taps, 0 opened | 81 s |
| Wallflow | fdroid | Jetpack Compose | screen shown (59 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 1 opened | 72 s |
| WhatsApp | url | Jetpack Compose | screen shown (141 views), errors logged | smooth (full relayout 1 ms, 17 views; one change 0.87 ms, 11 views) | 1 taps, 0 opened | 517 s |
| WiFiAnalyzer | fdroid | Java/Kotlin views | screen shown (85 views), clean | smooth (full relayout 0.7 ms, 115 views; one change 0.06 ms, 15 views) | 8 taps, 2 opened | 35 s |
| Wikipedia | fdroid | Jetpack Compose | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.1 ms, 8 views) | 6 taps, 1 opened | 110 s |
| Wire | gh | Jetpack Compose | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 3 views) | 0 taps, 0 opened | 180 s |
| Zoom | url | rn | other engine (not this runtime) |  |  | 13 s |
| ntfy | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 20 views; one change 0.12 ms, 11 views) | 6 taps, 0 opened | 61 s |
| openHAB | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 1.6 ms, 29 views; one change 0.91 ms, 10 views) | 8 taps, 0 opened | 91 s |
| openScale | fdroid | Jetpack Compose | screen shown (60 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 0 opened | 95 s |
| ownCloud | fdroid | Java/Kotlin views | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.06 ms, 9 views) | 0 taps, 0 opened | 68 s |
| v2rayNG | gh | gomobile | other engine (not this runtime) |  |  | 1 s |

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
- LoyaltyCards (fdroid:protect.card_locker): https://f-droid.org/api/v1/packages/protect.card_locker: HTTP Error 404: Not Found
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

---

# The apps on this runtime's route, in detail


| App | F-Droid build | Coverage | Headless result | Smoothness |
|---|---|---|---|---|
| AdAway | src=fdroid:org.adaway | 99.5% | screen shown (61 views), clean | smooth (full relayout 3.1 ms, 66 views; one change 2.78 ms, 55 views) |
| Aegis | src=fdroid:com.beemdevelopment.aegis | 99.7% | screen shown (27 views), clean | smooth (full relayout 0.6 ms, 20 views; one change 0.48 ms, 14 views) |
| AmazeFiles | src=fdroid:com.amaze.filemanager | 99.7% | screen shown (81 views), clean | smooth (full relayout 1.5 ms, 238 views; one change 0.53 ms, 56 views) |
| Amethyst | src=fdroid:com.vitorpamplona.amethyst | 97.0% | screen shown (24 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) |
| AndBible | src=fdroid:net.bible.android.activity | 99.8% | screen shown (61 views), errors logged | smooth (full relayout 0.4 ms, 18 views; one change 0.41 ms, 9 views) |
| AnkiDroid | src=fdroid:com.ichi2.anki | 99.3% | screen shown (49 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| AntennaPod | src=fdroid:de.danoeh.antennapod | 99.5% | screen shown (80 views), clean | smooth (full relayout 1.1 ms, 119 views; one change 0.11 ms, 11 views) |
| AnyMemo | src=fdroid:org.liberty.android.fantastischmemo | 99.2% | screen shown (80 views), clean | smooth (full relayout 1.1 ms, 101 views; one change 0.39 ms, 17 views) |
| AppManager | src=fdroid:io.github.muntashirakon.AppManager | 99.0% | screen shown (39 views), clean | smooth (full relayout 0.2 ms, 52 views; one change 0.14 ms, 40 views) |
| AudioRecorder | src=fdroid:com.dimowner.audiorecorder | 98.4% | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 6 views) |
| AuroraStore | src=fdroid:com.aurora.store | 99.2% | screen shown (40 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.05 ms, 6 views) |
| Auxio | src=fdroid:org.oxycblt.auxio | 99.4% | screen shown (125 views), clean | smooth (full relayout 4.3 ms, 167 views; one change 0.52 ms, 21 views) |
| BinaryEye | src=fdroid:de.markusfisch.android.binaryeye | 99.2% | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.13 ms, 25 views) |
| Bitwarden | src=gh:bitwarden/android:com.x8bit.bitwarden.apk | 97.3% | screen shown (90 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 6 views) |
| BitwardenAuth | src=gh:bitwarden/android:com.bitwarden.authenticator.apk | 98.4% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.12 ms, 8 views) |
| Brave | src=gh:brave/brave-browser:*arm64*.apk | 98.6% | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| BreezyWeather | src=fdroid:org.breezyweather | 99.0% | screen shown (42 views), errors logged | smooth (full relayout 0.2 ms, 15 views; one change 0.13 ms, 9 views) |
| Briar | src=fdroid:org.briarproject.briar.android | 99.5% | screen shown (26 views), clean | smooth (full relayout 1 ms, 30 views; one change 1.08 ms, 29 views) |
| CPUInfo | src=fdroid:com.kgurgul.cpuinfo | 98.2% | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 6 views) |
| Catima | src=fdroid:me.hackerchick.catima | 99.5% | screen shown (22 views), clean | smooth (full relayout 0.4 ms, 18 views; one change 0.27 ms, 11 views) |
| ConnectBot | src=fdroid:org.connectbot | 98.7% | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| Conversations | src=fdroid:eu.siacs.conversations | 99.5% | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 40 views; one change 0.08 ms, 11 views) |
| Cromite | src=gh:uazo/cromite:arm64_ChromePublic.apk | 98.6% | screen shown (40 views), errors logged | smooth (full relayout 0.1 ms, 23 views; one change 0.05 ms, 14 views) |
| Currency | src=fdroid:org.billthefarmer.currency | 100.0% | screen shown (95 views), clean | smooth (full relayout 0.2 ms, 24 views; one change 0.15 ms, 15 views) |
| DAVx5 | src=fdroid:at.bitfire.davdroid | 96.5% | screen shown (12 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.14 ms, 8 views) |
| DeltaChat | src=fdroid:com.b44t.messenger | 99.2% | headless didn't run | ? |
| Diary | src=fdroid:org.billthefarmer.diary | 99.6% | screen shown (335 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.06 ms, 8 views) |
| Droidify | src=fdroid:com.looker.droidify | 99.3% | screen shown (55 views), clean | smooth (full relayout 1.2 ms, 49 views; one change 0.21 ms, 26 views) |
| DuckDuckGo | src=fdroid:com.duckduckgo.mobile.android | 99.1% | screen shown (53 views), errors logged | smooth (full relayout 0.5 ms, 48 views; one change 0.38 ms, 38 views) |
| EVMap | src=fdroid:net.vonforst.evmap | 99.3% | screen shown (105 views), errors logged | smooth (full relayout 0.3 ms, 33 views; one change 0.09 ms, 9 views) |
| Editor | src=fdroid:org.billthefarmer.editor | 99.5% | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.07 ms, 11 views) |
| ElementX | src=fdroid:io.element.android.x | 97.4% | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) |
| EscapePod | src=fdroid:org.y20k.escapepod | 99.2% | screen shown (40 views), clean | smooth (full relayout 0.8 ms, 27 views; one change 0.44 ms, 15 views) |
| Etar | src=fdroid:ws.xsoh.etar | 99.2% | screen shown (52 views), clean | smooth (full relayout 0.6 ms, 51 views; one change 0.13 ms, 14 views) |
| FDroid | src=fdroid:org.fdroid.fdroid | 99.0% | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| FairEmail | src=fdroid:eu.faircode.email | 99.2% | screen shown (55 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Fedilab | src=fdroid:fr.gouv.etalab.mastodon | 99.3% | screen shown (23 views), clean | smooth (full relayout 0.4 ms, 21 views; one change 0.35 ms, 14 views) |
| Fennec | src=fdroid:org.mozilla.fennec_fdroid | 99.1% | screen shown (84 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Firefox | src=special:firefox | 99.0% | screen shown (78 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.03 ms, 2 views) |
| FirefoxFocus | src=special:focus | 99.1% | screen shown (54 views), errors logged | smooth (full relayout 0.2 ms, 10 views; one change 0.21 ms, 8 views) |
| FlorisBoard | src=fdroid:dev.patrickgold.florisboard | 96.8% | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) |
| FossifyCalc | src=fdroid:org.fossify.math | 99.4% | screen shown (68 views), clean | smooth (full relayout 0.4 ms, 177 views; one change 0.16 ms, 11 views) |
| FossifyCalendar | src=fdroid:org.fossify.calendar | 99.3% | screen shown (278 views), clean | smooth (full relayout 0.5 ms, 295 views; one change 0.28 ms, 99 views) |
| FossifyCamera | src=fdroid:org.fossify.camera | 99.3% | screen shown (40 views), clean | smooth (full relayout 0.8 ms, 55 views; one change 0.72 ms, 38 views) |
| FossifyClock | src=fdroid:org.fossify.clock | 99.4% | screen shown (80 views), clean | smooth (full relayout 2.1 ms, 101 views; one change 0.57 ms, 17 views) |
| FossifyContacts | src=fdroid:org.fossify.contacts | 99.4% | screen shown (88 views), clean | smooth (full relayout 1.1 ms, 98 views; one change 0.43 ms, 20 views) |
| FossifyFiles | src=fdroid:org.fossify.filemanager | 99.4% | screen shown (123 views), clean | smooth (full relayout 1.2 ms, 142 views; one change 0.57 ms, 18 views) |
| FossifyGallery | src=fdroid:org.fossify.gallery | 99.2% | screen shown (32 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.14 ms, 13 views) |
| FossifyKeyboard | src=fdroid:org.fossify.keyboard | 99.3% | screen shown (43 views), clean | smooth (full relayout 0.5 ms, 59 views; one change 0.09 ms, 16 views) |
| FossifyMessages | src=fdroid:org.fossify.messages | 99.0% | screen shown (25 views), errors logged | smooth (full relayout 0.2 ms, 24 views; one change 0.12 ms, 13 views) |
| FossifyMusic | src=fdroid:org.fossify.musicplayer | 99.2% | screen shown (66 views), clean | smooth (full relayout 1 ms, 143 views; one change 0.62 ms, 61 views) |
| FossifyNotes | src=fdroid:org.fossify.notes | 99.4% | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.14 ms, 16 views) |
| FossifyPaint | src=fdroid:org.fossify.paint | 99.4% | screen shown (33 views), clean | smooth (full relayout 0.4 ms, 28 views; one change 0.21 ms, 11 views) |
| FossifyPhone | src=fdroid:org.fossify.phone | 99.2% | screen shown (68 views), clean | smooth (full relayout 1 ms, 84 views; one change 0.47 ms, 20 views) |
| FossifyRecorder | src=fdroid:org.fossify.voicerecorder | 99.4% | screen shown (84 views), clean | smooth (full relayout 1.1 ms, 102 views; one change 0.16 ms, 13 views) |
| GPSLogger | src=fdroid:com.mendhak.gpslogger | 99.6% | screen shown (71 views), clean | smooth (full relayout 1.2 ms, 266 views; one change 0.35 ms, 141 views) |
| Gadgetbridge | src=fdroid:nodomain.freeyourgadget.gadgetbridge | 98.4% | screen shown (33 views), clean | smooth (full relayout 0.4 ms, 33 views; one change 0.34 ms, 22 views) |
| GitNex | src=fdroid:org.mian.gitnex | 99.6% | screen shown (67 views), clean | smooth (full relayout 0.9 ms, 61 views; one change 0.21 ms, 21 views) |
| Gotify | src=fdroid:com.github.gotify | 98.9% | screen shown (19 views), clean | smooth (full relayout 0.8 ms, 21 views; one change 0.76 ms, 19 views) |
| Gramophone | src=izzy:org.akanework.gramophone | 99.2% | screen shown (46 views), errors logged | smooth (full relayout 0.7 ms, 23 views; one change 0.49 ms, 14 views) |
| HeliBoard | src=fdroid:helium314.keyboard | 98.1% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) |
| HomeAssistant | src=fdroid:io.homeassistant.companion.android.minimal | 97.9% | screen shown (40 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) |
| InnerTune | src=izzy:com.zionhuang.music | 98.7% | screen shown (51 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) |
| J2MELoader | src=fdroid:ru.playsoftware.j2meloader | 99.1% | screen shown (54 views), clean | smooth (full relayout 0.3 ms, 46 views; one change 0.11 ms, 14 views) |
| Jami | src=fdroid:cx.ring | 99.1% | screen shown (46 views), clean | smooth (full relayout 0.7 ms, 70 views; one change 0.65 ms, 64 views) |
| Jellyfin | src=fdroid:org.jellyfin.mobile | 98.9% | screen shown (33 views), clean | smooth (full relayout 0.2 ms, 29 views; one change 0.12 ms, 14 views) |
| Jerboa | src=fdroid:com.jerboa | 98.8% | screen shown (128 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.08 ms, 11 views) |
| K9Mail | src=fdroid:com.fsck.k9 | 99.2% | screen shown (52 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.08 ms, 8 views) |
| KDEConnect | src=fdroid:org.kde.kdeconnect_tp | 98.7% | screen shown (20 views), clean | smooth (full relayout 0.4 ms, 41 views; one change 0.19 ms, 14 views) |
| KISS | src=fdroid:fr.neamar.kiss | 99.4% | screen shown (44 views), clean | smooth (full relayout 0.3 ms, 34 views; one change 0.13 ms, 12 views) |
| KOReader | src=fdroid:org.koreader.launcher.fdroid | 99.5% | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) |
| KeePassDX | src=fdroid:com.kunzisoft.keepass.libre | 98.8% | screen shown (44 views), clean | smooth (full relayout 0.9 ms, 25 views; one change 0.48 ms, 14 views) |
| KeyMapper | src=fdroid:io.github.sds100.keymapper | 98.9% | screen shown (67 views), clean | smooth (full relayout 5.1 ms, 20 views; one change 0.19 ms, 11 views) |
| KeyguardBW | src=gh:AChep/keyguard-app:*.apk | 97.3% | screen shown (23 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.04 ms, 3 views) |
| Lawnchair | src=gh:LawnchairLauncher/lawnchair:*.apk | 99.7% | screen shown (52 views), clean | smooth (full relayout 0.4 ms, 45 views; one change 0.09 ms, 12 views) |
| LibreOfficeViewer | src=fdroid:org.documentfoundation.libreoffice | 99.3% | screen shown (23 views), clean | smooth (full relayout 0.5 ms, 32 views; one change 0.29 ms, 11 views) |
| LibreTorrent | src=fdroid:org.proninyaroslav.libretorrent | 99.6% | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.04 ms, 4 views) |
| LibreTube | src=fdroid:com.github.libretube | 99.5% | screen shown (55 views), clean | smooth (full relayout 0.9 ms, 50 views; one change 0.64 ms, 13 views) |
| Librera | src=fdroid:com.foobnix.pro.pdf.reader | 99.6% | screen shown (42 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Lightning | src=fdroid:acr.browser.lightning | 99.5% | screen shown (27 views), clean | smooth (full relayout 1.3 ms, 79 views; one change 0.54 ms, 21 views) |
| Linphone | src=fdroid:org.linphone | 99.7% | screen shown (32 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| LoopHabits | src=fdroid:org.isoron.uhabits | 99.6% | screen shown (34 views), clean | smooth (full relayout 1.6 ms, 26 views; one change 0.86 ms, 10 views) |
| MALP | src=fdroid:org.gateshipone.malp | 99.3% | screen shown (101 views), clean | smooth (full relayout 0.7 ms, 157 views; one change 0.16 ms, 40 views) |
| Markor | src=fdroid:net.gsantner.markor | 98.9% | screen shown (34 views), clean | smooth (full relayout 1.6 ms, 29 views; one change 0.92 ms, 10 views) |
| Mastodon | src=fdroid:org.joinmastodon.android | 99.6% | screen shown (36 views), clean | smooth (full relayout 0.3 ms, 41 views; one change 0.22 ms, 24 views) |
| MaterialFiles | src=fdroid:me.zhanghai.android.files | 99.5% | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| Mindustry | src=fdroid:io.anuke.mindustry | 98.8% | screen shown (26 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| MoneyManagerEx | src=fdroid:com.money.manager.ex | 99.8% | screen shown (64 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.13 ms, 14 views) |
| Moonlight | src=fdroid:com.limelight | 96.7% | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 5 views) |
| MuPDF | src=fdroid:com.artifex.mupdf.viewer.app | 99.1% | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 3 views) |
| Mullvad | src=fdroid:net.mullvad.mullvadvpn | 97.6% | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.11 ms, 6 views) |
| MyExpenses | src=fdroid:org.totschnig.myexpenses | 99.2% | screen shown (114 views), clean | smooth (full relayout 4.6 ms, 153 views; one change 1.81 ms, 59 views) |
| NeoBackup | src=fdroid:com.machiav3lli.backup | 99.1% | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| NeoStore | src=fdroid:com.machiav3lli.fdroid | 98.4% | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| NetGuard | src=fdroid:eu.faircode.netguard | 99.3% | screen shown (18 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| NewPipe | src=fdroid:org.schabi.newpipe | 99.1% | screen shown (169 views), clean | smooth (full relayout 6.4 ms, 193 views; one change 0.92 ms, 15 views) |
| NextPlayer | src=fdroid:dev.anilbeesetti.nextplayer | 98.6% | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.1 ms, 6 views) |
| Nextcloud | src=fdroid:com.nextcloud.client | 98.6% | screen shown (31 views), clean | smooth (full relayout 0.4 ms, 38 views; one change 0.3 ms, 33 views) |
| NextcloudNotes | src=fdroid:it.niedermann.owncloud.notes | 99.0% | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.1 ms, 19 views) |
| NextcloudTalk | src=fdroid:com.nextcloud.talk2 | 98.3% | screen shown (101 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| Noice | src=fdroid:com.github.ashutoshgngwr.noice | 99.5% | screen shown (42 views), clean | smooth (full relayout 0.9 ms, 30 views; one change 0.51 ms, 10 views) |
| Notally | src=fdroid:com.omgodse.notally | 99.5% | screen shown (26 views), clean | smooth (full relayout 0.5 ms, 49 views; one change 0.07 ms, 11 views) |
| Notes | src=fdroid:org.billthefarmer.notes | 99.6% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.07 ms, 8 views) |
| Odyssey | src=fdroid:org.gateshipone.odyssey | 99.2% | screen shown (77 views), clean | smooth (full relayout 0.7 ms, 120 views; one change 0.08 ms, 14 views) |
| Oeffi | src=fdroid:de.schildbach.oeffi | 99.6% | screen shown (71 views), clean | smooth (full relayout 0.4 ms, 45 views; one change 0.24 ms, 18 views) |
| Olauncher | src=fdroid:app.olauncher | 99.7% | screen shown (27 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.06 ms, 11 views) |
| OpenCamera | src=fdroid:net.sourceforge.opencamera | 98.5% | screen shown (43 views), clean | smooth (full relayout 0.1 ms, 30 views; one change 0.07 ms, 7 views) |
| OpenKeychain | src=fdroid:org.sufficientlysecure.keychain | 99.6% | screen shown (35 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.11 ms, 12 views) |
| OpenSudoku | src=fdroid:org.moire.opensudoku | 98.0% | screen shown (110 views), clean | smooth (full relayout 0.2 ms, 15 views; one change 0.15 ms, 10 views) |
| OpenTracks | src=fdroid:de.dennisguse.opentracks | 98.2% | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.12 ms, 12 views) |
| OpenVPN | src=fdroid:de.blinkt.openvpn | 99.1% | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 53 views; one change 0.19 ms, 15 views) |
| OrganicMaps | src=fdroid:app.organicmaps | 99.6% | screen shown (37 views), errors logged | smooth (full relayout 0.3 ms, 13 views; one change 0.23 ms, 9 views) |
| OuterTune | src=izzy:com.dd3boh.outertune | 98.5% | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.04 ms, 6 views) |
| PCAPdroid | src=fdroid:com.emanuelef.remote_capture | 99.6% | screen shown (59 views), errors logged | smooth (full relayout 1.6 ms, 34 views; one change 0.95 ms, 10 views) |
| PFDicer | src=fdroid:org.secuso.privacyfriendlydicer | 99.7% | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 16 views; one change 0.13 ms, 11 views) |
| PFNotes | src=fdroid:org.secuso.privacyfriendlynotes | 99.2% | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.1 ms, 11 views) |
| PFSudoku | src=fdroid:org.secuso.privacyfriendlysudoku | 99.2% | screen shown (42 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.09 ms, 12 views) |
| PFTodo | src=fdroid:org.secuso.privacyfriendlytodolist | 99.3% | screen shown (41 views), clean | smooth (full relayout 0.4 ms, 25 views; one change 0.29 ms, 10 views) |
| Pachli | src=fdroid:app.pachli | 99.4% | screen shown (24 views), clean | smooth (full relayout 0.3 ms, 23 views; one change 0.24 ms, 13 views) |
| PassAndroid | src=fdroid:org.ligi.passandroid | 99.6% | screen shown (39 views), clean | smooth (full relayout 0.9 ms, 54 views; one change 0.34 ms, 13 views) |
| PixelDroid | src=fdroid:org.pixeldroid.app | 99.7% | screen shown (18 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.3 ms, 28 views) |
| PrivacyBrowser | src=fdroid:com.stoutner.privacybrowser.standard | 99.3% | screen shown (45 views), clean | smooth (full relayout 0.6 ms, 92 views; one change 0.11 ms, 18 views) |
| QuickDic | src=fdroid:de.reimardoeffinger.quickdic | 99.6% | screen shown (1937 views), clean | smooth (full relayout 0.2 ms, 20 views; one change 0.07 ms, 16 views) |
| Quillpad | src=fdroid:io.github.quillpad | 99.3% | screen shown (13 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) |
| RadioDroid | src=fdroid:net.programmierecke.radiodroid2 | 98.9% | screen shown (99 views), clean | main thread stalls while idle (1) |
| ReadYou | src=fdroid:me.ash.reader | 99.0% | screen shown (52 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) |
| RedReader | src=fdroid:org.quantumbadger.redreader | 99.3% | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 29 views; one change 0.23 ms, 14 views) |
| SDMaidSE | src=izzy:eu.darken.sdmse | 97.6% | screen shown (53 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) |
| SGTPuzzles | src=fdroid:name.boyle.chris.sgtpuzzles | 99.6% | screen shown (10 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.04 ms, 5 views) |
| Seafile | src=fdroid:com.seafile.seadroid2 | 99.5% | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.05 ms, 10 views) |
| Seal | src=fdroid:com.junkfood.seal | 99.5% | screen shown (391 views), errors logged | smooth (full relayout 0.4 ms, 7 views; one change 0.46 ms, 7 views) |
| Session | src=gh:session-foundation/session-android:*arm64*.apk | 99.1% | screen shown (36 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| ShaderEditor | src=fdroid:de.markusfisch.android.shadereditor | 99.4% | screen shown (53 views), clean | smooth (full relayout 0.2 ms, 29 views; one change 0.12 ms, 17 views) |
| Shadowsocks | src=gh:shadowsocks/shadowsocks-android:*arm64-v8a*.apk | 99.5% | screen shown (54 views), clean | smooth (full relayout 0.7 ms, 77 views; one change 0.18 ms, 18 views) |
| Shizuku | src=gh:RikkaApps/Shizuku:*.apk | 99.7% | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| Signal | src=special:signal | 98.9% | screen shown (62 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) |
| SimpleKeyboard | src=fdroid:rkr.simplekeyboard.inputmethod | 96.8% | screen shown (66 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.11 ms, 13 views) |
| SimpleX | src=gh:simplex-chat/simplex-chat:simplex-aarch64.apk | 98.4% | headless didn't run | ? |
| Solitaire | src=fdroid:de.tobiasbielefeld.solitaire | 99.8% | screen shown (22 views), clean | smooth (full relayout 0.5 ms, 63 views; one change 0.08 ms, 13 views) |
| StocksWidget | src=fdroid:com.github.premnirmal.tickerwidget | 98.5% | screen shown (212 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.09 ms, 7 views) |
| StreetComplete | src=fdroid:de.westnordost.streetcomplete | 98.5% | screen shown (97 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.1 ms, 6 views) |
| Suntimes | src=fdroid:com.forrestguice.suntimeswidget | 99.6% | screen shown (247 views), clean | smooth (full relayout 1.6 ms, 181 views; one change 0.33 ms, 28 views) |
| SwiFTP | src=fdroid:be.ppareit.swiftp_free | 99.3% | screen shown (74 views), clean | smooth (full relayout 0.5 ms, 77 views; one change 0.24 ms, 21 views) |
| Tasks | src=fdroid:org.tasks | 99.1% | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| Telegram | src=url:https://telegram.org/dl/android/apk | 99.8% | screen shown (31 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.07 ms, 4 views) |
| TelegramX | src=fdroid:org.thunderdog.challegram | 99.4% | screen shown (38 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 4 views) |
| Termux | src=fdroid:com.termux | 99.6% | screen shown (60 views), clean | smooth (full relayout 0.2 ms, 62 views; one change 0.06 ms, 10 views) |
| Thunderbird | src=fdroid:net.thunderbird.android | 99.2% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.1 ms, 8 views) |
| TorBrowser | src=special:torbrowser | 99.3% | screen shown (52 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Trackbook | src=fdroid:org.y20k.trackbook | 99.6% | screen shown (24 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.05 ms, 4 views) |
| TrailSense | src=fdroid:com.kylecorry.trail_sense | 99.2% | screen shown (29 views), clean | smooth (full relayout 0.3 ms, 17 views; one change 0.3 ms, 13 views) |
| Transistor | src=fdroid:org.y20k.transistor | 99.1% | screen shown (39 views), clean | smooth (full relayout 1.5 ms, 30 views; one change 0.39 ms, 14 views) |
| Transportr | src=fdroid:de.grobox.liberario | 99.7% | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| Tusky | src=fdroid:com.keylesspalace.tusky | 99.3% | screen shown (23 views), clean | smooth (full relayout 0.3 ms, 33 views; one change 0.25 ms, 28 views) |
| Tuta | src=fdroid:de.tutao.tutanota | 98.8% | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |
| Ultrasonic | src=fdroid:org.moire.ultrasonic | 99.4% | screen shown (70 views), clean | smooth (full relayout 1.5 ms, 114 views; one change 0.26 ms, 13 views) |
| UnexpectedKeyboard | src=fdroid:juloo.keyboard2 | 97.0% | screen shown (49 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.05 ms, 8 views) |
| VLC | src=fdroid:org.videolan.vlc | 99.3% | screen shown (19 views), errors logged | smooth (full relayout 0.2 ms, 14 views; one change 0.19 ms, 10 views) |
| VectorPinball | src=fdroid:com.dozingcatsoftware.bouncy | 99.9% | screen shown (31 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.03 ms, 9 views) |
| Vespucci | src=fdroid:de.blau.android | 99.7% | screen shown (23 views), clean | main thread stalls while idle (1) |
| Vivaldi | src=page:https://vivaldi.com/download/|https://downloads\.vivaldi\.com/stable/Vivaldi\.[0-9.]+_arm64-v8a\.apk | 98.7% | screen shown (39 views), errors logged | smooth (full relayout 0.1 ms, 23 views; one change 0.05 ms, 14 views) |
| Voice | src=fdroid:de.ph1b.audiobook | 98.0% | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.11 ms, 8 views) |
| Wallabag | src=fdroid:fr.gaulupeau.apps.InThePoche | 99.3% | screen shown (33 views), clean | smooth (full relayout 0.3 ms, 26 views; one change 0.12 ms, 12 views) |
| Wallflow | src=fdroid:com.ammar.wallflow | 99.0% | screen shown (59 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.06 ms, 6 views) |
| WhatsApp | src=url:https://www.whatsapp.com/android/current/WhatsApp.apk | 99.5% | screen shown (141 views), errors logged | smooth (full relayout 1 ms, 17 views; one change 0.87 ms, 11 views) |
| WiFiAnalyzer | src=fdroid:com.vrem.wifianalyzer | 99.6% | screen shown (85 views), clean | smooth (full relayout 0.7 ms, 115 views; one change 0.06 ms, 15 views) |
| Wikipedia | src=fdroid:org.wikipedia | 99.2% | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.1 ms, 8 views) |
| Wire | src=gh:wireapp/wire-android:*.apk | 98.5% | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 3 views) |
| ntfy | src=fdroid:io.heckel.ntfy | 98.8% | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 20 views; one change 0.12 ms, 11 views) |
| openHAB | src=fdroid:org.openhab.habdroid | 99.3% | screen shown (36 views), clean | smooth (full relayout 1.6 ms, 29 views; one change 0.91 ms, 10 views) |
| openScale | src=fdroid:com.health.openscale | 95.7% | screen shown (60 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| ownCloud | src=fdroid:com.owncloud.android | 99.5% | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.06 ms, 9 views) |

Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,
the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure
cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.


## What stops apps at launch (crashes, by apps hit)

- **4** UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(ElementX, NextcloudTalk, Tuta, Wire)_
- **4** UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(NextcloudTalk, Session, Signal, Wire)_
- **2** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.attach) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resou  _(Fennec, Firefox)_
- **2** UnsatisfiedLinkError: 'long J.N.J(int)' (in android.app.Activity.performCreate)  _(Brave, Vivaldi)_
- **2** UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(Cromite, Vivaldi)_
- **2** droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running  _(NetGuard, VLC)_
- **2** droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running  _(EVMap, Gramophone)_
- **2** droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again  _(FossifyMessages, SGTPuzzles)_
- **1** ClassCastException: class android.app.Application cannot be cast to class p5d (android.app.Application and p5d are in unnamed module of loader 'app') (in android.app.Activity.performCreate)  _(KeyguardBW)_
- **1** Error: Must initialize with FileSystemProvider.installDefaultProvider() (in android.app.Activity.attach)  _(MaterialFiles)_
- **1** ExceptionInInitializerError:  <- StartupException: lateinit property _application has not been initialized  _(Signal)_
- **1** IllegalArgumentException: Crash handler service must run in a separate process (in android.app.Activity.performCreate)  _(FirefoxFocus)_
- **1** IllegalArgumentException: Crash handler service must run in a separate process (in lab.droid.Droid$5.run)  _(TorBrowser)_
- **1** IllegalStateException: Dependencies are not set. Call setDependencies() first. (in android.app.Activity.performCreate)  _(WhatsApp)_
- **1** IllegalStateException: Only one GeckoRuntime instance is allowed  _(FirefoxFocus)_
- **1** IllegalStateException: Only one GeckoRuntime instance is allowed (in android.app.Activity.attach)  _(TorBrowser)_
- **1** IllegalStateException: Only one GeckoRuntime instance is allowed (in android.view.ViewTreeObserver$2.run)  _(FirefoxFocus)_
- **1** IllegalStateException: You need to call PushProcessor.install() on your Push instance from Application.onCreate().  _(Firefox)_
- **1** InflateException: Error inflating class <app>: java.lang.IllegalArgumentException: Trying to set fast scroller without both required drawables. <app>{51684e4a id 7f0a0218}, adapt (in android.view.LayoutInflater.createView) <- IllegalArgumentException: Trying to set fast scroller without both required drawables. <app>{51684e4a id 7f0a0218}, adapter:null, layout:null, con  _(AnkiDroid)_
- **1** InvocationTargetException:   _(Seal)_
- **1** InvocationTargetException:  (in android.view.View.lab$attach) <- HttpException: lateinit property applicationScope has not been initialized  _(Seal)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.performCreate) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resou  _(Bitwarden)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.performCreate) <- ExceptionInInitializerError: Exception lab.droid.AppQuit: the app asked to quit (System.exit(1)) [in thread "main"]  _(NetGuard)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in lab.droid.Droid$5.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/l  _(FairEmail)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in lab.droid.Droid$5.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/li  _(AndBible)_
- **1** NoClassDefFoundError: Could not initialize class q6 (in android.app.Activity.attach) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/  _(Librera)_
- **1** NoClassDefFoundError: dalvik/system/VMRuntime (in lab.droid.Droid$1.run) <- ClassNotFoundException: <app>  _(Shizuku)_
- **1** NoClassDefFoundError: dalvik/system/VMRuntime (in lab.droid.Droid$5.run) <- ClassNotFoundException: <app>  _(AuroraStore)_
- **1** NullPointerException: Cannot invoke "<app>()" because the return value of "<app>()" is null (in android.app.Activity.performCreate)  _(OrganicMaps)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null  _(Signal)_
- **1** NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null (in android.app.Activity.performCreate)  _(Shizuku)_
- **1** NullPointerException: Cannot read field "r" because "<local1>" is null (in android.app.Activity.performCreate)  _(Cromite)_
- **1** RuntimeException: Cannot create an instance of class <app> (in android.app.Activity.performCreate) <- UnsatisfiedLinkError: no torrent4j in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(LibreTorrent)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$10.run) <- ArcRuntimeException: Unable to read file for extraction: libarc64.so  _(Mindustry)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$10.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/l  _(FairEmail)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$10.run) <- NullPointerException:   _(FlorisBoard)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$10.run) <- UnsatisfiedLinkError: no luajit-launcher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(KOReader)_
- **1** RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a (in lab.droid.Droid$5.run)  _(Telegram)_
- **1** RuntimeException: java.lang.reflect.InvocationTargetException (in lab.droid.Droid.rethrow) <- HttpException: lateinit property applicationScope has not been initialized  _(Seal)_
- **1** StartupException: java.lang.UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run) <- UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(ElementX)_
- **1** StartupException: lateinit property _application has not been initialized  _(Signal)_
- **1** StartupException: lateinit property _application has not been initialized (in android.app.Activity.performCreate)  _(Signal)_
- **1** StartupException: lateinit property provider has not been initialized  _(Signal)_
- **1** UninitializedPropertyAccessException: lateinit property component has not been initialized (in android.app.Activity.performCreate)  _(Transportr)_
- **1** UnsatisfiedLinkError: 'boolean <app>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)' (in lab.droid.Droid$5.run) <- 02C:   _(WhatsApp)_
- **1** UnsatisfiedLinkError: 'int <app>(int)' (in android.app.Activity.performCreate) <- oe4:   _(Telegram)_
- **1** UnsatisfiedLinkError: 'int <app>(java.lang.String, int)' (in lab.droid.Droid$5.run)  _(PCAPdroid)_
- **1** UnsatisfiedLinkError: 'java.lang.String <app>()'  _(CPUInfo)_
- **1** UnsatisfiedLinkError: 'void <app>()' (in lab.droid.Droid$5.run)  _(Transportr)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitwarden/out/work/ap (in lab.droid.Droid$5.run)  _(Bitwarden)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/wide/Fennec/out/work/app.jar) (in lab.droid.Droid$5.run)  _(Fennec)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/out/work/app.ja (in lab.droid.Droid$5.run)  _(Firefox)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/w (in lab.droid.Droid$5.run)  _(FirefoxFocus)_
- **1** UnsatisfiedLinkError: cannot load mupdf library: (in android.app.Activity.performCreate)  _(MuPDF)_
- **1** UnsatisfiedLinkError: no app-lib in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(SimpleX)_
- **1** UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(Linphone)_
- **1** UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(Brave)_
- **1** UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(TelegramX)_
- **1** UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(TelegramX)_
- **1** UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(FairEmail)_
- **1** UnsatisfiedLinkError: no fl_native in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$1.run)  _(FlorisBoard)_
- **1** UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.content.ContentProvider.attachInfo)  _(MaterialFiles)_
- **1** UnsatisfiedLinkError: no jniMaplibreNativeC in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run) <- UnsatisfiedLinkError: Could not find jniMaplibreNativeC in class, module, and library paths.  _(StreetComplete)_
- **1** UnsatisfiedLinkError: no maplibre in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(Trackbook)_
- **1** UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.lab$start) <- IOException: Cannot run program "logcat": an iPhone app can't start other programs  _(EVMap)_
- **1** UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(Seal)_
- **1** UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(Librera)_
- **1** UnsatisfiedLinkError: no native-utils in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(DeltaChat)_
- **1** UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(OrganicMaps)_
- **1** UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.content.ContentProvider.attachInfo)  _(AnkiDroid)_
- **1** UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(AnkiDroid)_
- **1** UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(BreezyWeather)_
- **1** UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(DuckDuckGo)_
- **1** droid-crash: Application com.artemchep.keyguard.Main: r0f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE  _(KeyguardBW)_
- **1** droid-crash: Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: [].  _(CPUInfo)_
- **1** droid-crash: start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized  _(Linphone)_
- **1** droid-crash: start org.thoughtcrime.securesms.home.HomeActivity: ec2: lateinit property textSecurePreferences has not been initialized  _(Session)_

## Missing Android features hit while running (by apps hit)

- **7** android.content.Context.registerDeviceIdChangeListener()  _(AudioRecorder, Auxio, EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **2** BitmapFactory.decodeResource on a non-image drawable  _(GPSLogger, Pachli)_
- **2** ContentResolver.openInputStream content://com.android.calendar  _(Lawnchair, Olauncher)_
- **2** ContentResolver.query content://androidx.car.app.connection  _(Ultrasonic, Vivaldi)_
- **2** ContentResolver.query content://com.google.android.gsf.gservices  _(CPUInfo, Shadowsocks)_
- **2** ContentResolver.query file://  _(LibreOfficeViewer, MuPDF)_
- **2** NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing  _(KDEConnect, SwiFTP)_
- **2** WebView web page (shown as its address)  _(PrivacyBrowser, Wikipedia)_
- **2** android.net.VpnService.<init>  _(OpenVPN, Shadowsocks)_
- **2** android.service.media.MediaBrowserService.<init>  _(Auxio, NewPipe)_
- **2** android.service.media.MediaBrowserService.notifyChildrenChanged()  _(Auxio, NewPipe)_
- **2** android.service.media.MediaBrowserService.setSessionToken()  _(Auxio, NewPipe)_
- **2** android.view.Window.getNavigationBarDividerColor()  _(AntennaPod, Cromite)_
- **2** android.view.Window.setExitTransition()  _(Briar, Markor)_
- **2** audio effects (Equalizer): settings kept, the sound is not changed  _(FossifyMusic, Ultrasonic)_
- **2** dalvik.system.BaseDexClassLoader.<init>  _(AuroraStore, Shizuku)_
- **2** dalvik.system.PathClassLoader.<init>  _(AuroraStore, Shizuku)_
- **2** drawing onto a bitmap decoded from an image  _(Fedilab, Solitaire)_
- **1** BitmapShader  _(Fedilab)_
- **1** ContentResolver.openInputStream null://null  _(MoneyManagerEx)_
- **1** ContentResolver.query content://android.media.tv  _(VLC)_
- **1** ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging  _(Shadowsocks)_
- **1** ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode  _(Bitwarden)_
- **1** ContentResolver.query content://org.fossify.commons.contactsprovider  _(FossifyPhone)_
- **1** ContentResolver.query null  _(KISS)_
- **1** ContentResolver.query null://null  _(LibreOfficeViewer)_
- **1** SQLiteStatement.simpleQueryForBlobFileDescriptor  _(Vespucci)_
- **1** WebView JavaScript  _(Wikipedia)_
- **1** android.app.BroadcastOptions.makeBasic()  _(Jami)_
- **1** android.content.ContentResolver.addStatusChangeListener()  _(Tasks)_
- **1** android.content.ContentResolver.requestSync()  _(Etar)_
- **1** android.content.res.Resources.parseBundleExtra()  _(KISS)_
- **1** android.gesture.GestureOverlayView.<init>  _(AnyMemo)_
- **1** android.gesture.GestureOverlayView.addOnGesturePerformedListener()  _(AnyMemo)_
- **1** android.graphics.PathDashPathEffect.<init>  _(Vespucci)_
- **1** android.graphics.RenderNode.setRenderEffect()  _(StocksWidget)_
- **1** android.graphics.RuntimeShader.<init>  _(StocksWidget)_
- **1** android.graphics.RuntimeShader.setFloatUniform()  _(StocksWidget)_
- **1** android.icu.util.ULocale.addLikelySubtags()  _(FDroid)_
- **1** android.location.LocationManager.removeNmeaListener()  _(Vespucci)_
- **1** android.media.AudioManager$AudioPlaybackCallback.<init>  _(KeyMapper)_
- **1** android.media.AudioManager.getActivePlaybackConfigurations()  _(KeyMapper)_
- **1** android.media.AudioManager.getAudioDevicesForAttributes()  _(InnerTune)_
- **1** android.media.AudioManager.getAvailableCommunicationDevices()  _(AudioRecorder)_
- **1** android.media.AudioManager.getCommunicationDevice()  _(AudioRecorder)_
- **1** android.media.AudioManager.unregisterAudioPlaybackCallback()  _(KeyMapper)_
- **1** android.media.CamcorderProfile.getAll()  _(FossifyCamera)_
- **1** android.media.ToneGenerator.<init>  _(OpenSudoku)_
- **1** android.media.VolumeProvider.<init>  _(Gramophone)_
- **1** android.media.session.MediaSession.setPlaybackToRemote()  _(Gramophone)_
- **1** android.net.Network.bindSocket()  _(KDEConnect)_
- **1** android.net.VpnService.isAlwaysOn()  _(OpenVPN)_
- **1** android.net.wifi.WifiManager.is24GHzBandSupported()  _(CPUInfo)_
- **1** android.net.wifi.WifiManager.is60GHzBandSupported()  _(CPUInfo)_
- **1** android.net.wifi.WifiManager.is6GHzBandSupported()  _(CPUInfo)_
- **1** android.net.wifi.WifiManager.isP2pSupported()  _(CPUInfo)_
- **1** android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()  _(DuckDuckGo)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **151** apps, 347 uses: android.view.textclassifier.TextClassifier
- **151** apps, 215 uses: android.view.textclassifier.TextClassificationManager
- **145** apps, 637 uses: android.text.PrecomputedText$Params
- **143** apps, 160 uses: android.text.method.MetaKeyKeyListener
- **138** apps, 516 uses: android.view.ContentInfo
- **137** apps, 951 uses: android.view.ContentInfo$Builder
- **136** apps, 680 uses: android.text.PrecomputedText$Params$Builder
- **130** apps, 428 uses: android.view.RoundedCorner
- **129** apps, 418 uses: android.accessibilityservice.AccessibilityServiceInfo
- **128** apps, 1280 uses: android.media.MediaDrm
- **122** apps, 249 uses: android.graphics.drawable.AnimatedStateListDrawable
- **120** apps, 374 uses: android.view.ScrollFeedbackProvider
- **112** apps, 170 uses: android.view.SoundEffectConstants
- **106** apps, 106 uses: android.graphics.drawable.ColorStateListDrawable
- **101** apps, 215 uses: android.graphics.text.PositionedGlyphs
- **100** apps, 101 uses: android.graphics.text.TextRunShaper
- **92** apps, 486 uses: android.app.ApplicationExitInfo
- **87** apps, 130 uses: android.text.style.TtsSpan$Builder
- **85** apps, 648 uses: android.app.RemoteAction
- **84** apps, 228 uses: android.transition.TransitionManager
- **82** apps, 2582 uses: android.transition.Transition
- **80** apps, 1777 uses: android.transition.TransitionSet
- **77** apps, 231 uses: android.view.translation.ViewTranslationRequest$Builder
- **77** apps, 168 uses: android.view.ScrollCaptureSession
- **77** apps, 132 uses: android.view.ActionMode$Callback2
- **77** apps, 77 uses: android.view.translation.TranslationRequestValue
- **77** apps, 77 uses: android.view.translation.TranslationResponseValue
- **77** apps, 77 uses: android.view.translation.ViewTranslationResponse
- **76** apps, 85 uses: android.text.style.TtsSpan$VerbatimBuilder
- **74** apps, 755 uses: android.widget.Magnifier
- **74** apps, 317 uses: android.text.Annotation
- **73** apps, 146 uses: android.view.ScrollCaptureTarget
- **71** apps, 413 uses: android.view.inputmethod.DeleteRangeGesture
- **71** apps, 363 uses: android.view.inputmethod.SelectRangeGesture
- **71** apps, 293 uses: android.view.inputmethod.DeleteGesture
- **71** apps, 243 uses: android.view.inputmethod.SelectGesture
- **71** apps, 169 uses: android.view.inputmethod.InsertGesture
- **71** apps, 169 uses: android.view.inputmethod.RemoveSpaceGesture
- **71** apps, 122 uses: android.transition.Transition$EpicenterCallback
- **71** apps, 86 uses: android.view.inputmethod.JoinOrSplitGesture
- **68** apps, 80 uses: android.view.inputmethod.HandwritingGesture
- **68** apps, 68 uses: android.text.GraphemeClusterSegmentFinder
- **66** apps, 191 uses: android.app.PictureInPictureUiState
- **66** apps, 103 uses: android.content.Intent$ShortcutIconResource
- **62** apps, 286 uses: android.app.AppComponentFactory
- **60** apps, 212 uses: android.graphics.drawable.AnimatedImageDrawable
- **60** apps, 70 uses: android.os.NetworkOnMainThreadException
- **56** apps, 476 uses: android.hardware.biometrics.BiometricPrompt$Builder
- **56** apps, 112 uses: android.hardware.biometrics.BiometricPrompt
- **55** apps, 557 uses: android.hardware.biometrics.BiometricPrompt$CryptoObject
- **55** apps, 385 uses: android.widget.Magnifier$Builder
- **55** apps, 151 uses: android.view.InputDevice$MotionRange
- **54** apps, 724 uses: android.view.textclassifier.TextClassification
- **54** apps, 216 uses: android.view.textclassifier.TextSelection$Request$Builder
- **54** apps, 188 uses: android.view.textclassifier.TextSelection
- **54** apps, 110 uses: android.hardware.biometrics.BiometricPrompt$AuthenticationResult
- **54** apps, 108 uses: android.view.textclassifier.TextClassificationContext$Builder
- **51** apps, 155 uses: android.view.textclassifier.TextClassification$Request$Builder
- **50** apps, 176 uses: android.drm.DrmManagerClient
- **50** apps, 86 uses: android.media.MediaDrm$MediaDrmStateException

## Missing methods in classes the runtime has (static, by apps, then uses)

- **151** apps, 151 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **151** apps, 151 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **150** apps, 362 uses: android.content.pm.ResolveInfo.specificIndex:I
- **150** apps, 300 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **148** apps, 254 uses: android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- **148** apps, 148 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **148** apps, 148 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **146** apps, 195 uses: android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **146** apps, 195 uses: android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **146** apps, 150 uses: android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
- **145** apps, 305 uses: android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- **145** apps, 293 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **145** apps, 149 uses: android.view.Window$Callback.onPointerCaptureChanged(Z)V
- **144** apps, 150 uses: android.widget.PopupWindow.setExitTransition(Landroid/transition/Transition;)V
- **144** apps, 149 uses: android.widget.PopupWindow.setEnterTransition(Landroid/transition/Transition;)V
- **143** apps, 164 uses: android.widget.TextView.getTextMetricsParams()Landroid/text/PrecomputedText$Params;
- **142** apps, 146 uses: android.text.method.KeyListener.onKeyDown(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **142** apps, 146 uses: android.text.method.KeyListener.onKeyOther(Landroid/view/View;Landroid/text/Editable;Landroid/view/KeyEvent;)Z
- **142** apps, 146 uses: android.text.method.KeyListener.onKeyUp(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **142** apps, 142 uses: android.text.method.KeyListener.clearMetaKeyState(Landroid/view/View;Landroid/text/Editable;I)V
- **139** apps, 266 uses: android.view.InputDevice.getMotionRange(II)Landroid/view/InputDevice$MotionRange;
- **137** apps, 145 uses: android.widget.EditText.onTextContextMenuItem(I)Z
- **136** apps, 136 uses: android.view.View.getReceiveContentMimeTypes()[Ljava/lang/String;
- **135** apps, 566 uses: android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **135** apps, 135 uses: android.view.View.performReceiveContent(Landroid/view/ContentInfo;)Landroid/view/ContentInfo;
- **132** apps, 136 uses: android.graphics.drawable.Icon.getResPackage()Ljava/lang/String;
- **131** apps, 137 uses: android.graphics.drawable.Icon.getUri()Landroid/net/Uri;
- **129** apps, 129 uses: android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon;
- **128** apps, 128 uses: android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon;
- **125** apps, 131 uses: android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;
- **116** apps, 116 uses: android.widget.AbsListView.layoutChildren()V
- **112** apps, 265 uses: android.graphics.Paint.isElegantTextHeight()Z
- **111** apps, 190 uses: android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **110** apps, 169 uses: android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
- **109** apps, 256 uses: android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner;
- **103** apps, 110 uses: android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z
- **100** apps, 137 uses: android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
- **98** apps, 98 uses: android.view.accessibility.AccessibilityNodeInfo.getExpandedState()I
- **98** apps, 98 uses: android.view.accessibility.AccessibilityNodeInfo.getSupplementalDescription()Ljava/lang/CharSequence;
- **93** apps, 93 uses: android.widget.EditText.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **93** apps, 93 uses: android.widget.EditText.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **88** apps, 88 uses: android.view.accessibility.AccessibilityManager.isRequestFromAccessibilityTool()Z
- **86** apps, 94 uses: android.view.View.setAnimationMatrix(Landroid/graphics/Matrix;)V
- **85** apps, 151 uses: android.graphics.BitmapFactory$Options.inPreferredColorSpace:Landroid/graphics/ColorSpace;
- **85** apps, 110 uses: android.window.BackEvent.getFrameTimeMillis()J
- **84** apps, 85 uses: android.view.View.addTouchables(Ljava/util/ArrayList;)V
- **82** apps, 82 uses: android.app.Notification$Builder.setShortCriticalText(Ljava/lang/String;)Landroid/app/Notification$Builder;
- **79** apps, 157 uses: android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **79** apps, 79 uses: android.graphics.Canvas.drawBitmap([IIIIIIIZLandroid/graphics/Paint;)V
- **78** apps, 83 uses: android.os.Build$VERSION.SDK_INT_FULL:I
- **78** apps, 80 uses: android.graphics.Canvas.drawDoubleRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V
- **78** apps, 80 uses: android.graphics.Canvas.getDrawFilter()Landroid/graphics/DrawFilter;
- **78** apps, 79 uses: android.graphics.Canvas.drawColor(JLandroid/graphics/BlendMode;)V
- **78** apps, 79 uses: android.graphics.Canvas.drawGlyphs([II[FIILandroid/graphics/fonts/Font;Landroid/graphics/Paint;)V
- **78** apps, 79 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
- **78** apps, 79 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/RectF;Landroid/graphics/Paint;)V
- **78** apps, 79 uses: android.graphics.Canvas.quickReject(Landroid/graphics/Path;)Z
- **78** apps, 78 uses: android.graphics.Canvas.drawPosText([CII[FLandroid/graphics/Paint;)V
- **78** apps, 78 uses: android.graphics.Canvas.drawTextOnPath([CIILandroid/graphics/Path;FFLandroid/graphics/Paint;)V
- **78** apps, 78 uses: android.graphics.Canvas.drawTextRun(Landroid/graphics/text/MeasuredText;IIIIFFZLandroid/graphics/Paint;)V
