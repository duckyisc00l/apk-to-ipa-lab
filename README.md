# Wide survey: 246 apps

Of the 210 apps built with Android's own Java/Kotlin (this runtime's route), **196** show a screen on the Linux bench (93%) and **186** run with no error logged (89%).

Of the **10** with errors logged, **3** stop first at native code that didn't load or link (the Arm bench runs the apps' own arm64 libraries); the other **7** are FossifyMessages, MaterialFiles, MonoclesChat, PocketCasts, SGTPuzzles, Shizuku, TrailSense.

Past the first screen, the bench tapped **916** buttons, rows and tabs in **172** apps (never ones that pay, send, delete or sign in): **177** opened a screen, dialog or menu, and **2** caused an error (4 apps had an error after a tap).

**14** of those taps brought up the keyboard for a text box the app draws itself (Compose and the like); typed letters showed on screen after **12** of them.

## Speed on the bench

Across **172** apps the bench tapped: median tap response **2 ms** (slowest app 338 ms); frame rate after taps **60.0 fps** median, lowest 52.0 fps. These are the Linux bench's own numbers (its JVM, not an iPhone), kept to compare rounds.

Slower than last round:

- **EscapePod**: tap response 28 ms -> 50 ms
- **PFDicer**: tap response 191 ms -> 338 ms

## Where apps stop

| Stage | Apps |
|---|---|
| screen shown, clean | 186 |
| screen shown, errors logged | 10 |
| headless didn't run | 3 |
| other engine (not this runtime) | 30 |
| download failed | 6 |
| stopped in its own native code | 11 |

## What the apps are built with

- **113** Jetpack Compose
- **97** Java/Kotlin views
- **8** flutter  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, OpenFoodFacts, RustDesk)_
- **7** native-cpp  _(AnyDesk, Kodi, Lemuroid, Luanti, RetroArch, SuperTuxKart, Tuxpaint)_
- **6** rn  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, Zoom)_
- **5** gomobile  _(Feeder, ProtonVPN, RethinkDNS, Tailscale, v2rayNG)_
- **3** libgdx  _(Antimine, ShatteredPD, Unciv)_
- **1** qt  _(OsmAnd)_

## Native code libraries the apps ship (by apps; the native-code work covers these)

- **102** libandroidx.graphics.path.so  _(Amethyst, AndBible, AnkiDroid, AudioRecorder, AuroraStore, Bitwarden, BitwardenAuth, BooksStory, BreezyWeather, CPUInfo, Catima, ClockYou, …)_
- **53** libdatastore_shared_counter.so  _(Amethyst, Bitwarden, BitwardenAuth, BooksStory, CPUInfo, Droidify, DuckDuckGo, EasyNotes, ElementX, EnteAuth, Fennec, Firefox, …)_
- **32** libimage_processing_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, GrapheneCamera, ImageToolbox, …)_
- **31** libsurface_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, GrapheneCamera, ImageToolbox, …)_
- **25** libc++_shared.so  _(AdAway, Element, EnteAuth, Findroid, ImageToolbox, J2MELoader, Jami, JitsiMeet, Joplin, Kodi, LibreOfficeViewer, Linphone, …)_
- **16** libconscrypt_jni.so  _(AntennaPod, ConnectBot, Conversations, Fedilab, ICSx5, KeyMapper, MonoclesChat, Nextcloud, NextcloudTalk, Pachli, Session, Signal, …)_
- **16** libjnidispatch.so  _(Bitwarden, BitwardenAuth, Element, ElementX, Fennec, Firefox, FirefoxFocus, ImageToolbox, NextcloudTalk, PocketCasts, ProtonVPN, SchildiChat, …)_
- **14** libsqlcipher.so  _(DuckDuckGo, ElementX, FluffyChat, KeyguardBW, MoneyManagerEx, MonoclesChat, MyExpenses, NextcloudTalk, Session, Signal, ThreemaLibre, Tuta, …)_
- **11** libjingle_peerconnection_so.so  _(Amethyst, Conversations, DeltaChat, Element, FluffyChat, JitsiMeet, MonoclesChat, NextcloudTalk, SchildiChat, Session, ThreemaLibre)_
- **8** libapp.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, OpenFoodFacts, RustDesk)_
- **8** libflutter.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, OpenFoodFacts, RustDesk)_
- **8** libmaplibre.so  _(EVMap, Element, Immich, SchildiChat, ThreemaLibre, Trackbook, WikiCommons, Wikipedia)_
- **8** libsentry-android.so  _(AdAway, Element, ElementX, EnteAuth, OpenFoodFacts, ProtonVPN, SchildiChat, Twire)_
- **8** libsentry.so  _(AdAway, Element, ElementX, EnteAuth, OpenFoodFacts, ProtonVPN, SchildiChat, Twire)_
- **7** libdartjni.so  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, OpenFoodFacts)_
- **7** libimagepipeline.so  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, WikiCommons, Zoom)_
- **7** libnative-filters.so  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, WikiCommons, Zoom)_
- **7** libnative-imagetranscoder.so  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, WikiCommons, Zoom)_
- **6** libfbjni.so  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, Zoom)_
- **6** libhermestooling.so  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, Zoom)_
- **6** libjsi.so  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, Zoom)_
- **6** libreactnative.so  _(Element, JitsiMeet, Joplin, SchildiChat, StandardNotes, Zoom)_
- **6** libsqliteJni.so  _(Amethyst, AndBible, NewPipe, Pachli, StreetComplete, Tasks)_
- **5** libavcodec.so  _(Findroid, J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **5** libavformat.so  _(Findroid, J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **5** libavutil.so  _(Findroid, J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **5** libfreebl3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libgojni.so  _(Feeder, ProtonVPN, RethinkDNS, Tailscale, v2rayNG)_
- **5** libnss3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libpl_droidsonroids_gif.so  _(Eternity, FossifyGallery, GitNex, Nextcloud, ntfy)_
- **5** libsoftokn3.so  _(Fennec, Firefox, FirefoxFocus, LibreOfficeViewer, TorBrowser)_
- **5** libsqlite3.so  _(EnteAuth, Immich, LibreOfficeViewer, Lichess, Zoom)_
- **5** libswresample.so  _(Findroid, J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **5** libswscale.so  _(Findroid, J2MELoader, NextPlayer, PipePipe, PixelDroid)_
- **4** libanimation-decoder-gif.so  _(Fedilab, ImageToolbox, Pachli, Tusky)_
- **4** libavdevice.so  _(Findroid, J2MELoader, PipePipe, PixelDroid)_
- **4** libavfilter.so  _(Findroid, J2MELoader, PipePipe, PixelDroid)_
- **4** libavif_android.so  _(Fedilab, FossifyGallery, Pachli, Tusky)_
- **4** libgkcodecs.so  _(Fennec, Firefox, FirefoxFocus, TorBrowser)_
- **4** libhermes.so  _(Element, Joplin, SchildiChat, StandardNotes)_

## Google checks flagged, not faked (by apps)

- **11** Credential Manager  _(Bitwarden, BitwardenAuth, Brave, Cromite, KeePassDX, MyExpenses, PocketCasts, Signal, Telegram, Vivaldi, WhatsApp)_
- **4** Google Cast  _(Brave, PocketCasts, Telegram, Vivaldi)_
- **4** Wear OS  _(KeyguardBW, PocketCasts, Telegram, WhatsApp)_
- **3** Play Integrity  _(Brave, Telegram, WhatsApp)_
- **3** Google Pay  _(Fennec, Signal, Telegram)_
- **2** In-app updates  _(Brave, TwoFAS)_
- **1** SafetyNet  _(Brave)_
- **1** One Tap / Identity sign-in  _(Signal)_
- **1** Nearby  _(WhatsApp)_

## Errors after taps (by apps hit)

- **1** droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{46d63dbb id 7f0a0242} is not attached to a window  _(BreezyWeather)_
- **1** droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{68ace111} is not attached to a window  _(FitoTrack)_
- **1** droid-crash: uncaught on Thread-5: java.lang.NullPointerException: newInstance(...) must not be null  _(FossifyCamera)_
- **1** droid-crash: uncaught on main: java.lang.NoSuchFieldException: privateFlags  _(Hail)_

## Every app

| App | Source | Built with | Result | Smoothness | Taps past the first screen | Bench time |
|---|---|---|---|---|---|---|
| AdAway | fdroid | Java/Kotlin views | screen shown (61 views), clean | smooth (full relayout 1.3 ms, 66 views; one change 1.08 ms, 55 views) | 4 taps, 0 opened | 90 s |
| Aegis | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.5 ms, 20 views; one change 0.41 ms, 14 views) | 3 taps, 0 opened | 109 s |
| AmazeFiles | fdroid | Java/Kotlin views | screen shown (81 views), clean | smooth (full relayout 1.2 ms, 238 views; one change 0.47 ms, 56 views) | 8 taps, 1 opened | 161 s |
| Amethyst | fdroid | Jetpack Compose | screen shown (24 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) | 4 taps, 1 opened | 472 s |
| AndBible | fdroid | Jetpack Compose | screen shown (30 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) | 8 taps, 0 opened | 280 s |
| AndorsTrail | fdroid | Java/Kotlin views | screen shown (50 views), clean | smooth (full relayout 0.1 ms, 39 views; one change 0.02 ms, 9 views) | 1 taps, 1 opened | 68 s |
| AnkiDroid | fdroid | Jetpack Compose | screen shown (26 views), clean | smooth (full relayout 0.3 ms, 18 views; one change 0.2 ms, 11 views) | 2 taps, 0 opened | 187 s |
| AntennaPod | fdroid | Java/Kotlin views | screen shown (80 views), clean | smooth (full relayout 0.6 ms, 119 views; one change 0.06 ms, 11 views) |  | 157 s |
| Antimine | fdroid | libgdx | other engine (not this runtime) |  |  | 18 s |
| AnutoTD | fdroid | Java/Kotlin views | screen shown (9 views), clean | smooth (full relayout 0 ms, 11 views; one change 0.04 ms, 6 views) | 0 taps, 0 opened | 43 s |
| AnyDesk | url | native-cpp | other engine (not this runtime) |  |  | 4 s |
| AnyMemo | fdroid | Java/Kotlin views | screen shown (80 views), clean | smooth (full relayout 0.8 ms, 101 views; one change 0.27 ms, 17 views) | 8 taps, 4 opened | 170 s |
| AnySoftKeyboard | fdroid | Java/Kotlin views | screen shown (125 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.1 ms, 15 views) | 8 taps, 0 opened | 121 s |
| AppManager | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.1 ms, 52 views; one change 0.08 ms, 40 views) | 8 taps, 8 opened | 308 s |
| AudioRecorder | fdroid | Jetpack Compose | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) | 2 taps, 0 opened | 150 s |
| AuroraStore | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) | 8 taps, 2 opened | 145 s |
| Auxio | fdroid | Java/Kotlin views | screen shown (125 views), clean | smooth (full relayout 2.2 ms, 167 views; one change 0.3 ms, 21 views) | 8 taps, 0 opened | 130 s |
| BinaryEye | fdroid | Java/Kotlin views | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.09 ms, 25 views) | 1 taps, 0 opened | 102 s |
| Bitwarden | gh | Jetpack Compose | stopped in its own native code (a call through JNA) | ? |  | 278 s |
| BitwardenAuth | gh | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) | 5 taps, 0 opened | 210 s |
| Blokish | fdroid | Java/Kotlin views | screen shown (134 views), clean | smooth (full relayout 0.2 ms, 133 views; one change 0.04 ms, 13 views) | 4 taps, 0 opened | 65 s |
| BooksStory | fdroid | Jetpack Compose | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) | 8 taps, 0 opened | 166 s |
| Brave | gh | Jetpack Compose | stopped in its own native code (loading its libraries) | ? |  | 404 s |
| BreezyWeather | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.4 ms, 27 views; one change 0.05 ms, 8 views) | 1 taps, 1 opened | 126 s |
| Briar | fdroid | Java/Kotlin views | screen shown (26 views), clean | smooth (full relayout 0.4 ms, 30 views; one change 0.36 ms, 29 views) | 2 taps, 1 opened | 108 s |
| CPUInfo | fdroid | Jetpack Compose | screen shown (44 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) | 8 taps, 0 opened | 130 s |
| Catima | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 18 views; one change 0.12 ms, 11 views) | 3 taps, 0 opened | 120 s |
| ClockYou | fdroid | Jetpack Compose | screen shown (15 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.05 ms, 8 views) | 3 taps, 0 opened | 112 s |
| ConnectBot | fdroid | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) | 8 taps, 1 opened | 205 s |
| Conversations | fdroid | Java/Kotlin views | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 40 views; one change 0.03 ms, 11 views) | 0 taps, 0 opened | 109 s |
| Cromite | gh | Jetpack Compose | stopped in its own native code (loading its libraries) | ? |  | 342 s |
| Currency | fdroid | Java/Kotlin views | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.04 ms, 15 views) | 8 taps, 0 opened | 46 s |
| DeltaChat | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.06 ms, 16 views) | 3 taps, 2 opened | 127 s |
| Diary | fdroid | Java/Kotlin views | screen shown (336 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.03 ms, 8 views) | 8 taps, 0 opened | 45 s |
| DiscreetLauncher | fdroid | Java/Kotlin views | screen shown (11 views), clean | smooth (full relayout 0 ms, 13 views; one change 0.03 ms, 11 views) | 0 taps, 0 opened | 42 s |
| DroidFish | fdroid | Java/Kotlin views | screen shown (97 views), clean | smooth (full relayout 0.1 ms, 39 views; one change 0.04 ms, 15 views) | 8 taps, 0 opened | 79 s |
| Droidify | fdroid | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 0.3 ms, 49 views; one change 0.08 ms, 26 views) | 7 taps, 0 opened | 116 s |
| DuckDuckGo | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 46 views; one change 0.42 ms, 38 views) | 6 taps, 0 opened | 537 s |
| EVMap | fdroid | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 1 ms, 50 views; one change 0.44 ms, 15 views) | 3 taps, 0 opened | 253 s |
| EasyNotes | fdroid | Jetpack Compose | screen shown (16 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) | 4 taps, 0 opened | 115 s |
| Editor | fdroid | Java/Kotlin views | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.03 ms, 11 views) | 0 taps, 0 opened | 41 s |
| Element | fdroid | rn | other engine (not this runtime) |  |  | 6 s |
| ElementX | fdroid | Jetpack Compose | stopped in its own native code (a call through JNA) | ? |  | 268 s |
| EnteAuth | fdroid | flutter | other engine (not this runtime) |  |  | 6 s |
| EscapePod | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 27 views; one change 0.31 ms, 15 views) | 6 taps, 3 opened | 85 s |
| Etar | fdroid | Java/Kotlin views | screen shown (57 views), clean | smooth (full relayout 0.6 ms, 51 views; one change 0.12 ms, 14 views) | 8 taps, 2 opened | 133 s |
| Eternity | fdroid | Java/Kotlin views | screen shown (46 views), clean | smooth (full relayout 0.9 ms, 84 views; one change 0.26 ms, 14 views) | 8 taps, 2 opened | 150 s |
| FDroid | fdroid | Jetpack Compose | screen shown (94 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) | 4 taps, 0 opened | 245 s |
| FairEmail | fdroid | Jetpack Compose | screen shown (57 views), clean | smooth (full relayout 0.4 ms, 26 views; one change 0.28 ms, 12 views) | 8 taps, 0 opened | 430 s |
| Fedilab | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.5 ms, 21 views; one change 0.46 ms, 14 views) | 8 taps, 2 opened | 380 s |
| Feeder | fdroid | gomobile | other engine (not this runtime) |  |  | 4 s |
| Fennec | fdroid | Jetpack Compose | stopped in its own native code (a call through JNA) | ? |  | 465 s |
| Findroid | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.03 ms, 8 views) | 6 taps, 0 opened | 256 s |
| Firefox | special | Jetpack Compose | stopped in its own native code (a call through JNA) | ? |  | 509 s |
| FirefoxFocus | special | Jetpack Compose | stopped in its own native code (a call through JNA) | ? |  | 377 s |
| FitoTrack | fdroid | Jetpack Compose | screen shown (20 views), clean | smooth (full relayout 0.7 ms, 17 views; one change 0.07 ms, 8 views) | 1 taps, 1 opened | 151 s |
| FlorisBoard | fdroid | Jetpack Compose | screen shown (27 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) | 8 taps, 0 opened | 151 s |
| FluffyChat | fdroid | flutter | other engine (not this runtime) |  |  | 10 s |
| Forkgram | fdroid | Java/Kotlin views | screen shown (37 views), clean | smooth (full relayout 0.1 ms, 47 views; one change 0.09 ms, 35 views) | 6 taps, 0 opened | 478 s |
| FossifyCalc | fdroid | Jetpack Compose | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 177 views; one change 0.1 ms, 11 views) | 2 taps, 2 opened | 109 s |
| FossifyCalendar | fdroid | Jetpack Compose | screen shown (278 views), clean | smooth (full relayout 0.5 ms, 295 views; one change 0.3 ms, 99 views) | 8 taps, 3 opened | 135 s |
| FossifyCamera | fdroid | Jetpack Compose | screen shown (40 views), clean | smooth (full relayout 0.2 ms, 55 views; one change 0.19 ms, 38 views) | 8 taps, 1 opened, 1 error | 100 s |
| FossifyClock | fdroid | Jetpack Compose | screen shown (80 views), clean | smooth (full relayout 1.8 ms, 101 views; one change 0.47 ms, 17 views) | 8 taps, 0 opened | 141 s |
| FossifyContacts | fdroid | Jetpack Compose | screen shown (88 views), clean | smooth (full relayout 1 ms, 98 views; one change 0.48 ms, 20 views) | 8 taps, 5 opened | 144 s |
| FossifyFiles | fdroid | Jetpack Compose | screen shown (123 views), clean | smooth (full relayout 1.1 ms, 142 views; one change 0.52 ms, 18 views) | 8 taps, 2 opened | 147 s |
| FossifyGallery | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 27 views; one change 0.16 ms, 13 views) | 2 taps, 0 opened | 163 s |
| FossifyKeyboard | fdroid | Jetpack Compose | screen shown (43 views), clean | smooth (full relayout 0.2 ms, 59 views; one change 0.03 ms, 16 views) | 2 taps, 2 opened | 86 s |
| FossifyLauncher | fdroid | Jetpack Compose | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 32 views; one change 0.07 ms, 11 views) | 3 taps, 0 opened | 110 s |
| FossifyMessages | fdroid | Jetpack Compose | screen shown (25 views), errors logged | smooth (full relayout 0.2 ms, 24 views; one change 0.13 ms, 13 views) | 1 taps, 0 opened | 118 s |
| FossifyMusic | fdroid | Jetpack Compose | screen shown (66 views), clean | smooth (full relayout 0.4 ms, 143 views; one change 0.32 ms, 61 views) | 8 taps, 2 opened | 128 s |
| FossifyNotes | fdroid | Jetpack Compose | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.15 ms, 16 views) | 5 taps, 1 opened | 121 s |
| FossifyPaint | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 28 views; one change 0.07 ms, 11 views) | 4 taps, 2 opened | 92 s |
| FossifyPhone | fdroid | Jetpack Compose | screen shown (68 views), clean | smooth (full relayout 0.8 ms, 84 views; one change 0.43 ms, 20 views) | 3 taps, 1 opened | 116 s |
| FossifyRecorder | fdroid | Jetpack Compose | screen shown (84 views), clean | smooth (full relayout 1 ms, 102 views; one change 0.13 ms, 13 views) | 8 taps, 8 opened | 131 s |
| GPSLogger | fdroid | Java/Kotlin views | screen shown (71 views), clean | smooth (full relayout 0.5 ms, 266 views; one change 0.18 ms, 141 views) | 8 taps, 6 opened | 108 s |
| Gadgetbridge | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.2 ms, 33 views; one change 0.22 ms, 22 views) | 7 taps, 1 opened | 255 s |
| GitNex | fdroid | Jetpack Compose | screen shown (67 views), clean | smooth (full relayout 0.8 ms, 61 views; one change 0.17 ms, 21 views) | 7 taps, 3 opened | 124 s |
| Gotify | fdroid | Java/Kotlin views | screen shown (19 views), clean | smooth (full relayout 0.8 ms, 21 views; one change 0.78 ms, 19 views) | 2 taps, 1 opened | 115 s |
| Gramophone | izzy | Jetpack Compose | screen shown (184 views), clean | smooth (full relayout 1.5 ms, 114 views; one change 0.29 ms, 16 views) | 7 taps, 1 opened | 156 s |
| GrapheneCamera | gh | Java/Kotlin views | screen shown (44 views), clean | smooth (full relayout 0.4 ms, 54 views; one change 0.21 ms, 12 views) | 3 taps, 1 opened | 69 s |
| Hail | fdroid | Jetpack Compose | screen shown (76 views), clean | smooth (full relayout 0.6 ms, 73 views; one change 0.44 ms, 25 views) | 8 taps, 1 opened, 1 error | 93 s |
| HeliBoard | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) | 8 taps, 0 opened | 124 s |
| HomeAssistant | fdroid | Jetpack Compose | screen shown (19 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 8 views) | 8 taps, 0 opened | 645 s |
| ICSx5 | fdroid | Jetpack Compose | screen shown (84 views), clean | smooth (full relayout 0.8 ms, 17 views; one change 0.06 ms, 8 views) | 7 taps, 6 opened | 176 s |
| ImageToolbox | fdroid | Jetpack Compose | screen shown (101 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.05 ms, 8 views) | 2 taps, 1 opened | 396 s |
| Immich | gh | flutter | other engine (not this runtime) |  |  | 2 s |
| InnerTune | izzy | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) | 4 taps, 0 opened | 145 s |
| J2MELoader | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.2 ms, 46 views; one change 0.14 ms, 14 views) | 6 taps, 4 opened | 134 s |
| Jami | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.04 ms, 12 views) | 0 taps, 0 opened | 112 s |
| Jellyfin | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 29 views; one change 0.04 ms, 14 views) | 2 taps, 2 opened | 211 s |
| Jerboa | fdroid | Jetpack Compose | screen shown (132 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.09 ms, 11 views) | 8 taps, 1 opened | 231 s |
| JitsiMeet | fdroid | rn | other engine (not this runtime) |  |  | 3 s |
| Joplin | gh | rn | other engine (not this runtime) |  |  | 2 s |
| K9Mail | fdroid | Jetpack Compose | screen shown (52 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) | 4 taps, 0 opened | 159 s |
| KISS | fdroid | Java/Kotlin views | headless didn't run | ? |  | 208 s |
| KOReader | fdroid | Java/Kotlin views | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) | 0 taps, 0 opened | 58 s |
| KeePassDX | fdroid | Java/Kotlin views | screen shown (44 views), clean | smooth (full relayout 1 ms, 25 views; one change 0.5 ms, 14 views) | 1 taps, 0 opened | 248 s |
| KeyMapper | fdroid | Jetpack Compose | screen shown (67 views), clean | smooth (full relayout 1.8 ms, 20 views; one change 0.06 ms, 11 views) | 8 taps, 2 opened | 141 s |
| KeyguardBW | gh | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) | 7 taps, 0 opened | 203 s |
| Kodi | page | native-cpp | other engine (not this runtime) |  |  | 5 s |
| Kore | fdroid | Java/Kotlin views | screen shown (35 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.08 ms, 13 views) | 1 taps, 0 opened | 80 s |
| Kvaesitso | fdroid | Jetpack Compose | screen shown (46 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) | 8 taps, 0 opened | 268 s |
| Lawnchair | gh | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 0.3 ms, 39 views; one change 0.06 ms, 12 views) | 4 taps, 0 opened | 85 s |
| Lemuroid | fdroid | native-cpp | other engine (not this runtime) |  |  | 2 s |
| LibreOfficeViewer | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.5 ms, 32 views; one change 0.27 ms, 11 views) | 4 taps, 1 opened | 414 s |
| LibreTorrent | fdroid | Jetpack Compose | screen shown (111 views), clean | smooth (full relayout 0.7 ms, 164 views; one change 0.22 ms, 31 views) | 8 taps, 2 opened | 126 s |
| LibreTube | fdroid | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 0.4 ms, 50 views; one change 0.38 ms, 13 views) | 8 taps, 0 opened | 104 s |
| Librera | fdroid | Jetpack Compose | screen shown (151 views), clean | smooth (full relayout 0.9 ms, 889 views; one change 0.41 ms, 97 views) | 8 taps, 6 opened | 142 s |
| Lichess | fdroid | flutter | other engine (not this runtime) |  |  | 8 s |
| Linphone | fdroid | Jetpack Compose | stopped in its own native code (libc.so) | ? |  | 159 s |
| LocalSend | fdroid | flutter | other engine (not this runtime) |  |  | 2 s |
| LoopHabits | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 0.8 ms, 26 views; one change 0.5 ms, 10 views) | 7 taps, 0 opened | 110 s |
| Luanti | fdroid | native-cpp | other engine (not this runtime) |  |  | 4 s |
| MALP | fdroid | Java/Kotlin views | screen shown (101 views), clean | smooth (full relayout 0.8 ms, 157 views; one change 0.21 ms, 40 views) | 8 taps, 1 opened | 123 s |
| MEGA | url | ? | download failed |  |  | 0 s |
| Markor | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 0.8 ms, 29 views; one change 0.49 ms, 10 views) | 6 taps, 0 opened | 129 s |
| Mastodon | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 41 views; one change 0.11 ms, 24 views) | 1 taps, 1 opened | 66 s |
| MaterialFiles | fdroid | Jetpack Compose | screen shown (31 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 0 taps, 0 opened | 144 s |
| Mindustry | fdroid | Java/Kotlin views | screen shown (31 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 0 taps, 0 opened | 157 s |
| MoneyManagerEx | fdroid | Java/Kotlin views | screen shown (64 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.09 ms, 14 views) | 2 taps, 0 opened | 103 s |
| MonoclesChat | fdroid | Jetpack Compose | screen shown (129 views), errors logged | smooth (full relayout 0.2 ms, 62 views; one change 0.05 ms, 15 views) | 5 taps, 3 opened | 196 s |
| Moonlight | fdroid | Java/Kotlin views | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 5 views) | 0 taps, 0 opened | 100 s |
| Moshidon | fdroid | Java/Kotlin views | screen shown (45 views), clean | smooth (full relayout 0.4 ms, 45 views; one change 0.23 ms, 18 views) | 1 taps, 1 opened | 74 s |
| MuPDF | fdroid | Java/Kotlin views | screen shown (14 views), clean | smooth (full relayout 0 ms, 12 views; one change 0.03 ms, 8 views) | 1 taps, 1 opened | 89 s |
| Mullvad | fdroid | Jetpack Compose | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 6 views) | 0 taps, 0 opened | 166 s |
| MyExpenses | fdroid | Jetpack Compose | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 7 taps, 0 opened | 438 s |
| NeoBackup | fdroid | Jetpack Compose | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 4 taps, 0 opened | 170 s |
| NeoStore | fdroid | Jetpack Compose | screen shown (42 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.03 ms, 8 views) | 8 taps, 6 opened | 122 s |
| NetGuard | fdroid | Java/Kotlin views | screen shown (106 views), clean | smooth (full relayout 0.4 ms, 63 views; one change 0.04 ms, 16 views) | 7 taps, 6 opened | 93 s |
| NewPipe | fdroid | Jetpack Compose | screen shown (171 views), clean | smooth (full relayout 3.1 ms, 193 views; one change 0.49 ms, 15 views) | 8 taps, 8 opened | 205 s |
| NextPlayer | fdroid | Jetpack Compose | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 2 taps, 0 opened | 199 s |
| Nextcloud | fdroid | Jetpack Compose | screen shown (31 views), clean | smooth (full relayout 0.2 ms, 38 views; one change 0.16 ms, 33 views) | 4 taps, 0 opened | 570 s |
| NextcloudDeck | fdroid | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.5 ms, 16 views; one change 0.45 ms, 16 views) | 0 taps, 0 opened | 172 s |
| NextcloudNews | fdroid | Java/Kotlin views | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.01 ms, 1 views) | 0 taps, 0 opened | 93 s |
| NextcloudTalk | fdroid | Jetpack Compose | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 77 views; one change 0.13 ms, 75 views) | 1 taps, 0 opened | 186 s |
| Noice | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.7 ms, 30 views; one change 0.37 ms, 10 views) | 5 taps, 0 opened | 117 s |
| NordVPN | url | ? | download failed |  |  | 0 s |
| Notally | fdroid | Java/Kotlin views | screen shown (26 views), clean | smooth (full relayout 0.5 ms, 49 views; one change 0.06 ms, 11 views) | 2 taps, 0 opened | 67 s |
| Notes | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.03 ms, 8 views) | 0 taps, 0 opened | 57 s |
| OSMTracker | fdroid | Java/Kotlin views | screen shown (37 views), clean | smooth (full relayout 0.5 ms, 26 views; one change 0.32 ms, 10 views) | 5 taps, 0 opened | 82 s |
| Obtainium | fdroid | flutter | other engine (not this runtime) |  |  | 4 s |
| Odyssey | fdroid | Java/Kotlin views | screen shown (77 views), clean | smooth (full relayout 0.7 ms, 120 views; one change 0.09 ms, 14 views) | 8 taps, 0 opened | 113 s |
| Oeffi | fdroid | Java/Kotlin views | screen shown (71 views), clean | smooth (full relayout 0.1 ms, 45 views; one change 0.09 ms, 18 views) | 2 taps, 0 opened | 54 s |
| Olauncher | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.03 ms, 11 views) | 5 taps, 1 opened | 68 s |
| OpenCalc | fdroid | Jetpack Compose | screen shown (49 views), clean | smooth (full relayout 0.6 ms, 104 views; one change 0.41 ms, 91 views) | 8 taps, 0 opened | 65 s |
| OpenCamera | fdroid | Java/Kotlin views | screen shown (43 views), clean | smooth (full relayout 0.1 ms, 30 views; one change 0.08 ms, 7 views) | 8 taps, 3 opened | 93 s |
| OpenFoodFacts | fdroid | flutter | other engine (not this runtime) |  |  | 9 s |
| OpenKeychain | fdroid | Java/Kotlin views | screen shown (35 views), clean | smooth (full relayout 0.1 ms, 22 views; one change 0.04 ms, 12 views) | 3 taps, 0 opened | 131 s |
| OpenSudoku | fdroid | Java/Kotlin views | screen shown (85 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.05 ms, 9 views) | 7 taps, 6 opened | 134 s |
| OpenTracks | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 14 views; one change 0.14 ms, 12 views) | 4 taps, 0 opened | 155 s |
| OpenVPN | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 53 views; one change 0.26 ms, 15 views) | 8 taps, 0 opened | 174 s |
| OrganicMaps | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 16 views; one change 0.15 ms, 10 views) | 0 taps, 0 opened | 135 s |
| OsmAnd | fdroid | qt | other engine (not this runtime) |  |  | 29 s |
| OuterTune | izzy | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.06 ms, 6 views) | 8 taps, 0 opened | 185 s |
| PCAPdroid | fdroid | Java/Kotlin views | screen shown (46 views), clean | smooth (full relayout 0.5 ms, 33 views; one change 0.28 ms, 10 views) | 7 taps, 0 opened | 89 s |
| PFDicer | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 16 views; one change 0.08 ms, 11 views) | 2 taps, 0 opened | 83 s |
| PFNotes | fdroid | Java/Kotlin views | screen shown (37 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.09 ms, 11 views) | 5 taps, 0 opened | 126 s |
| PFSudoku | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 28 views; one change 0.06 ms, 12 views) | 5 taps, 0 opened | 101 s |
| PFTodo | fdroid | Java/Kotlin views | screen shown (41 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.2 ms, 10 views) | 6 taps, 0 opened | 128 s |
| PPSSPP | fdroid | Java/Kotlin views | screen shown (7 views), clean | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 7 views) | 0 taps, 0 opened | 90 s |
| Pachli | fdroid | Jetpack Compose | screen shown (24 views), clean | smooth (full relayout 0.3 ms, 23 views; one change 0.23 ms, 13 views) | 1 taps, 1 opened | 272 s |
| PassAndroid | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.7 ms, 54 views; one change 0.25 ms, 13 views) | 8 taps, 1 opened | 79 s |
| Periodical | fdroid | Java/Kotlin views | screen shown (113 views), clean | smooth (full relayout 0.7 ms, 217 views; one change 0.37 ms, 172 views) | 8 taps, 0 opened | 68 s |
| PipePipe | fdroid | Jetpack Compose | screen shown (293 views), clean | smooth (full relayout 3.6 ms, 233 views; one change 0.24 ms, 17 views) | 8 taps, 4 opened | 210 s |
| PixelDroid | fdroid | Jetpack Compose | screen shown (18 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.34 ms, 28 views) | 1 taps, 1 opened | 110 s |
| PocketCasts | gh | Jetpack Compose | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.05 ms, 8 views) | 1 taps, 0 opened | 353 s |
| PocketPaint | fdroid | Java/Kotlin views | screen shown (79 views), clean | smooth (full relayout 0.1 ms, 57 views; one change 0.04 ms, 16 views) | 8 taps, 0 opened | 49 s |
| ProtonCalendar | url | ? | download failed |  |  | 0 s |
| ProtonDrive | url | ? | download failed |  |  | 0 s |
| ProtonMail | url | ? | download failed |  |  | 0 s |
| ProtonPass | url | ? | download failed |  |  | 0 s |
| ProtonVPN | fdroid | gomobile | other engine (not this runtime) |  |  | 4 s |
| QuickDic | fdroid | Java/Kotlin views | screen shown (1937 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.03 ms, 16 views) | 8 taps, 0 opened | 70 s |
| Quillpad | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 6 views) | 8 taps, 0 opened | 168 s |
| RadioDroid | fdroid | Java/Kotlin views | screen shown (99 views), clean | smooth (full relayout 1 ms, 98 views; one change 0.27 ms, 20 views) | 8 taps, 1 opened | 333 s |
| ReadYou | fdroid | Jetpack Compose | screen shown (15 views), clean | main thread stalls while idle (4) | 1 taps, 0 opened | 181 s |
| Readrops | fdroid | Jetpack Compose | screen shown (28 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) | 8 taps, 0 opened | 110 s |
| RedReader | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 29 views; one change 0.2 ms, 14 views) | 2 taps, 1 opened | 170 s |
| RethinkDNS | fdroid | gomobile | other engine (not this runtime) |  |  | 3 s |
| RetroArch | fdroid | native-cpp | other engine (not this runtime) |  |  | 2 s |
| RevolutionIRC | fdroid | Java/Kotlin views | screen shown (19 views), clean | smooth (full relayout 0.6 ms, 44 views; one change 0.1 ms, 14 views) | 3 taps, 1 opened | 86 s |
| RustDesk | gh | flutter | other engine (not this runtime) |  |  | 1 s |
| SDMaidSE | izzy | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) | 8 taps, 0 opened | 184 s |
| SGTPuzzles | fdroid | Jetpack Compose | screen shown (10 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 5 views) | 0 taps, 0 opened | 74 s |
| SchildiChat | fdroid | rn | other engine (not this runtime) |  |  | 11 s |
| Seafile | fdroid | Java/Kotlin views | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.06 ms, 10 views) | 0 taps, 0 opened | 147 s |
| Seal | fdroid | Jetpack Compose | screen shown (37 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) | 8 taps, 0 opened | 199 s |
| Session | gh | Jetpack Compose | screen shown (19 views), clean | smooth (full relayout 0.1 ms, 13 views; one change 0.08 ms, 8 views) | 5 taps, 1 opened | 193 s |
| ShaderEditor | fdroid | Java/Kotlin views | screen shown (50 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.09 ms, 17 views) | 8 taps, 1 opened | 98 s |
| Shadowsocks | gh | Java/Kotlin views | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 77 views; one change 0.12 ms, 18 views) | 7 taps, 1 opened | 96 s |
| ShatteredPD | fdroid | libgdx | other engine (not this runtime) |  |  | 2 s |
| Shelter | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 30 views; one change 0.13 ms, 27 views) | 1 taps, 0 opened | 62 s |
| Shizuku | gh | Java/Kotlin views | screen shown (25 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.01 ms, 4 views) | 0 taps, 0 opened | 55 s |
| Signal | special | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) | 3 taps, 0 opened | 561 s |
| SimpleKeyboard | fdroid | Java/Kotlin views | screen shown (66 views), clean | smooth (full relayout 0 ms, 16 views; one change 0.04 ms, 14 views) |  | 55 s |
| Solitaire | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.4 ms, 63 views; one change 0.09 ms, 13 views) | 1 taps, 0 opened | 54 s |
| StandardNotes | fdroid | rn | other engine (not this runtime) |  |  | 5 s |
| StocksWidget | fdroid | Jetpack Compose | screen shown (122 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.07 ms, 7 views) | 8 taps, 2 opened | 188 s |
| StreetComplete | fdroid | Jetpack Compose | screen shown (114 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.06 ms, 6 views) | 4 taps, 0 opened | 213 s |
| Suntimes | fdroid | Java/Kotlin views | screen shown (247 views), clean | smooth (full relayout 0.8 ms, 181 views; one change 0.15 ms, 28 views) | 7 taps, 1 opened | 69 s |
| SuperTuxKart | fdroid | native-cpp | other engine (not this runtime) |  |  | 9 s |
| SwiFTP | fdroid | Java/Kotlin views | screen shown (74 views), clean | smooth (full relayout 0.5 ms, 77 views; one change 0.27 ms, 21 views) | 8 taps, 1 opened | 132 s |
| Symphony | fdroid | Jetpack Compose | screen shown (52 views), clean | smooth (full relayout 0.3 ms, 15 views; one change 0.2 ms, 10 views) | 4 taps, 1 opened | 139 s |
| Tailscale | fdroid | gomobile | other engine (not this runtime) |  |  | 6 s |
| Tasks | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.03 ms, 8 views) | 0 taps, 0 opened | 162 s |
| Telegram | url | Java/Kotlin views | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 47 views; one change 0.14 ms, 35 views) | 6 taps, 0 opened | 633 s |
| TelegramX | fdroid | Jetpack Compose | screen shown (47 views), clean | smooth (full relayout 0.2 ms, 48 views; one change 0.05 ms, 10 views) | 3 taps, 0 opened | 351 s |
| Termux | fdroid | Java/Kotlin views | screen shown (60 views), clean | smooth (full relayout 0.2 ms, 62 views; one change 0.03 ms, 10 views) | 7 taps, 1 opened | 86 s |
| ThreemaLibre | fdroid | Jetpack Compose | stopped in its own native code (a call through JNA) | ? |  | 373 s |
| TimeTracker | fdroid | Java/Kotlin views | screen shown (292 views), clean | smooth (full relayout 4.8 ms, 362 views; one change 0.55 ms, 26 views) | 4 taps, 0 opened | 141 s |
| Tomato | fdroid | Jetpack Compose | screen shown (20 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) | 8 taps, 0 opened | 112 s |
| TorBrowser | special | Jetpack Compose | stopped in its own native code (libmozglue.so) | ? |  | 365 s |
| Trackbook | fdroid | Java/Kotlin views | screen shown (49 views), clean | smooth (full relayout 0.4 ms, 44 views; one change 0.11 ms, 14 views) | 8 taps, 2 opened | 106 s |
| TrailSense | fdroid | Java/Kotlin views | screen shown (77 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.19 ms, 13 views) | 1 taps, 0 opened | 106 s |
| Transistor | fdroid | Jetpack Compose | screen shown (39 views), clean | smooth (full relayout 1.1 ms, 30 views; one change 0.37 ms, 14 views) | 6 taps, 3 opened | 82 s |
| TranslateYou | fdroid | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) | 4 taps, 3 opened | 117 s |
| Transportr | fdroid | Java/Kotlin views | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 33 views; one change 0.09 ms, 12 views) | 7 taps, 0 opened | 86 s |
| Tusky | fdroid | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 0.3 ms, 33 views; one change 0.29 ms, 28 views) | 1 taps, 1 opened | 173 s |
| Tuta | fdroid | Java/Kotlin views | screen shown (14 views), clean | smooth (full relayout 0 ms, 9 views; one change 0.02 ms, 9 views) | 0 taps, 0 opened | 73 s |
| Tuxpaint | fdroid | native-cpp | other engine (not this runtime) |  |  | 12 s |
| Twire | fdroid | Jetpack Compose | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.05 ms, 9 views) | 0 taps, 0 opened | 145 s |
| TwoFAS | gh | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 4 taps, 0 opened | 232 s |
| Ultrasonic | fdroid | Jetpack Compose | screen shown (114 views), clean | smooth (full relayout 1.3 ms, 126 views; one change 0.23 ms, 13 views) | 2 taps, 2 opened | 98 s |
| Unciv | fdroid | libgdx | other engine (not this runtime) |  |  | 3 s |
| UnexpectedKeyboard | fdroid | Java/Kotlin views | screen shown (49 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.03 ms, 8 views) | 2 taps, 0 opened | 62 s |
| UnitConverter | fdroid | Java/Kotlin views | screen shown (111 views), clean | smooth (full relayout 0.9 ms, 130 views; one change 0.19 ms, 16 views) | 8 taps, 1 opened | 80 s |
| VLC | fdroid | Java/Kotlin views | headless didn't run | ? |  | 481 s |
| VectorPinball | fdroid | Java/Kotlin views | screen shown (31 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.03 ms, 9 views) | 1 taps, 0 opened | 65 s |
| Vespucci | fdroid | Java/Kotlin views | screen shown (136 views), clean | smooth (full relayout 0.4 ms, 136 views; one change 0.12 ms, 32 views) | 7 taps, 5 opened | 146 s |
| Vinyl | fdroid | Java/Kotlin views | screen shown (29 views), clean | smooth (full relayout 0.2 ms, 21 views; one change 0.19 ms, 10 views) | 4 taps, 0 opened | 149 s |
| Vivaldi | page | Java/Kotlin views | stopped in its own native code (loading its libraries) | ? |  | 326 s |
| Voice | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) | 8 taps, 0 opened | 210 s |
| Wallabag | fdroid | Java/Kotlin views | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 26 views; one change 0.07 ms, 12 views) | 4 taps, 0 opened | 156 s |
| Wallflow | fdroid | Jetpack Compose | screen shown (42 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) | 8 taps, 1 opened | 141 s |
| WhatsApp | url | Jetpack Compose | headless didn't run | ? |  | 1334 s |
| WiFiAnalyzer | fdroid | Java/Kotlin views | screen shown (85 views), clean | smooth (full relayout 0.5 ms, 115 views; one change 0.05 ms, 15 views) | 8 taps, 2 opened | 71 s |
| WikiCommons | fdroid | Jetpack Compose | screen shown (36 views), clean | smooth (full relayout 0.4 ms, 54 views; one change 0.36 ms, 51 views) | 2 taps, 0 opened | 176 s |
| Wikipedia | fdroid | Jetpack Compose | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 6 taps, 1 opened | 264 s |
| Wire | gh | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) | 1 taps, 0 opened | 254 s |
| Zoom | url | rn | other engine (not this runtime) |  |  | 17 s |
| ntfy | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.4 ms, 20 views; one change 0.13 ms, 11 views) | 6 taps, 0 opened | 161 s |
| openHAB | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.5 ms, 29 views; one change 0.32 ms, 10 views) | 8 taps, 0 opened | 84 s |
| openScale | fdroid | Jetpack Compose | screen shown (60 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) | 8 taps, 0 opened | 223 s |
| ownCloud | fdroid | Java/Kotlin views | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.04 ms, 9 views) | 0 taps, 0 opened | 116 s |
| uLauncher | fdroid | Java/Kotlin views | screen shown (24 views), clean | smooth (full relayout 0.4 ms, 23 views; one change 0.3 ms, 12 views) | 8 taps, 0 opened | 71 s |
| v2rayNG | gh | gomobile | other engine (not this runtime) |  |  | 1 s |

## Could not find a download

- PrivacyBrowser (fdroid:com.stoutner.privacybrowser.standard): https://f-droid.org/api/v1/packages/com.stoutner.privacybrowser.standard: The read operation timed out
- Lightning (fdroid:acr.browser.lightning): https://f-droid.org/api/v1/packages/acr.browser.lightning: The read operation timed out
- Orbot (fdroid:org.torproject.android): https://f-droid.org/api/v1/packages/org.torproject.android: HTTP Error 404: Not Found
- TelegramFOSS (fdroid:org.telegram.messenger): https://f-droid.org/api/v1/packages/org.telegram.messenger: HTTP Error 404: Not Found
- Molly (page:https://github.com/mollyim/mollyim-android/releases/latest): no link matching /mollyim/mollyim-android/releases/download/[^"]+/Molly-[0-9.]+-?[0-9]*\.apk on https://github.com/mollyim/mollyim-android/releases/latest
- Thunderbird (fdroid:net.thunderbird.android): https://f-droid.org/api/v1/packages/net.thunderbird.android: HTTP Error 502: Bad Gateway
- DAVx5 (fdroid:at.bitfire.davdroid): https://f-droid.org/api/v1/packages/at.bitfire.davdroid: The read operation timed out
- Orgzly (fdroid:com.orgzly): https://f-droid.org/api/v1/packages/com.orgzly: HTTP Error 404: Not Found
- OmniNotes (fdroid:it.feio.android.omninotes): https://f-droid.org/api/v1/packages/it.feio.android.omninotes: HTTP Error 502: Bad Gateway
- NextcloudNotes (fdroid:it.niedermann.owncloud.notes): https://f-droid.org/api/v1/packages/it.niedermann.owncloud.notes: HTTP Error 502: Bad Gateway
- Legado (gh:gedoor/legado:*.apk): no release of gedoor/legado has an APK matching *.apk
- AppFlowy (gh:AppFlowy-IO/AppFlowy:*arm64*.apk): no release of AppFlowy-IO/AppFlowy has an APK matching *arm64*.apk
- Saber (gh:saber-notes/saber:*arm64*.apk): no release of saber-notes/saber has an APK matching *arm64*.apk
- Kiwix (fdroid:org.kiwix.kiwixmobile): https://f-droid.org/api/v1/packages/org.kiwix.kiwixmobile: HTTP Error 404: Not Found
- Syncthing (fdroid:com.github.catfriend1.syncthingandroid): https://f-droid.org/api/v1/packages/com.github.catfriend1.syncthingandroid: HTTP Error 404: Not Found
- KDEConnect (fdroid:org.kde.kdeconnect_tp): https://f-droid.org/api/v1/packages/org.kde.kdeconnect_tp: HTTP Error 502: Bad Gateway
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
- Harmonic (fdroid:com.simon.harmonic): https://f-droid.org/api/v1/packages/com.simon.harmonic: HTTP Error 404: Not Found
- DocumentViewer (fdroid:org.sufficientlysecure.viewer): https://f-droid.org/api/v1/packages/org.sufficientlysecure.viewer: HTTP Error 404: Not Found
- CapyReader (fdroid:com.jocmp.capyreader): https://f-droid.org/api/v1/packages/com.jocmp.capyreader: HTTP Error 404: Not Found
- PixelDungeon (fdroid:com.watabou.pixeldungeon): https://f-droid.org/api/v1/packages/com.watabou.pixeldungeon: HTTP Error 404: Not Found
- Thunder (fdroid:com.hjiangsu.thunder): https://f-droid.org/api/v1/packages/com.hjiangsu.thunder: HTTP Error 404: Not Found
- SeriesGuide (fdroid:com.battlelancer.seriesguide): https://f-droid.org/api/v1/packages/com.battlelancer.seriesguide: HTTP Error 404: Not Found
- Habitica (fdroid:com.habitrpg.android.habitica): https://f-droid.org/api/v1/packages/com.habitrpg.android.habitica: HTTP Error 404: Not Found
- RunnerUp (fdroid:org.runnerup): https://f-droid.org/api/v1/packages/org.runnerup: HTTP Error 404: Not Found
- NeoLauncher (fdroid:com.neoapps.neolauncher): https://f-droid.org/api/v1/packages/com.neoapps.neolauncher: HTTP Error 404: Not Found
- HackersKeyboard (fdroid:org.pocketworkstation.pckeyboard): https://f-droid.org/api/v1/packages/org.pocketworkstation.pckeyboard: HTTP Error 404: Not Found
- Simplenote (fdroid:com.automattic.simplenote): https://f-droid.org/api/v1/packages/com.automattic.simplenote: HTTP Error 404: Not Found
- Megalodon (fdroid:org.joinmastodon.android.sk): https://f-droid.org/api/v1/packages/org.joinmastodon.android.sk: HTTP Error 404: Not Found
- Tubular (fdroid:org.polymorphicshade.tubular): https://f-droid.org/api/v1/packages/org.polymorphicshade.tubular: HTTP Error 404: Not Found
- ViMusic (fdroid:it.vfsfitvnm.vimusic): https://f-droid.org/api/v1/packages/it.vfsfitvnm.vimusic: HTTP Error 404: Not Found
- Slide (fdroid:me.ccrama.redditslide): https://f-droid.org/api/v1/packages/me.ccrama.redditslide: HTTP Error 404: Not Found
- Xabber (fdroid:com.xabber.android): https://f-droid.org/api/v1/packages/com.xabber.android: HTTP Error 404: Not Found
- WordPress (fdroid:org.wordpress.android): https://f-droid.org/api/v1/packages/org.wordpress.android: HTTP Error 404: Not Found

---

# The apps on this runtime's route, in detail


| App | F-Droid build | Coverage | Headless result | Smoothness |
|---|---|---|---|---|
| AdAway | src=fdroid:org.adaway | 99.7% | screen shown (61 views), clean | smooth (full relayout 1.3 ms, 66 views; one change 1.08 ms, 55 views) |
| Aegis | src=fdroid:com.beemdevelopment.aegis | 99.8% | screen shown (27 views), clean | smooth (full relayout 0.5 ms, 20 views; one change 0.41 ms, 14 views) |
| AmazeFiles | src=fdroid:com.amaze.filemanager | 99.8% | screen shown (81 views), clean | smooth (full relayout 1.2 ms, 238 views; one change 0.47 ms, 56 views) |
| Amethyst | src=fdroid:com.vitorpamplona.amethyst | 97.4% | screen shown (24 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) |
| AndBible | src=fdroid:net.bible.android.activity | 99.6% | screen shown (30 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) |
| AndorsTrail | src=fdroid:com.gpl.rpg.AndorsTrail | 98.5% | screen shown (50 views), clean | smooth (full relayout 0.1 ms, 39 views; one change 0.02 ms, 9 views) |
| AnkiDroid | src=fdroid:com.ichi2.anki | 99.5% | screen shown (26 views), clean | smooth (full relayout 0.3 ms, 18 views; one change 0.2 ms, 11 views) |
| AntennaPod | src=fdroid:de.danoeh.antennapod | 99.6% | screen shown (80 views), clean | smooth (full relayout 0.6 ms, 119 views; one change 0.06 ms, 11 views) |
| AnutoTD | src=fdroid:ch.logixisland.anuto | 99.9% | screen shown (9 views), clean | smooth (full relayout 0 ms, 11 views; one change 0.04 ms, 6 views) |
| AnyMemo | src=fdroid:org.liberty.android.fantastischmemo | 99.5% | screen shown (80 views), clean | smooth (full relayout 0.8 ms, 101 views; one change 0.27 ms, 17 views) |
| AnySoftKeyboard | src=fdroid:com.menny.android.anysoftkeyboard | 99.7% | screen shown (125 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.1 ms, 15 views) |
| AppManager | src=fdroid:io.github.muntashirakon.AppManager | 99.3% | screen shown (39 views), clean | smooth (full relayout 0.1 ms, 52 views; one change 0.08 ms, 40 views) |
| AudioRecorder | src=fdroid:com.dimowner.audiorecorder | 98.6% | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) |
| AuroraStore | src=fdroid:com.aurora.store | 99.5% | screen shown (22 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) |
| Auxio | src=fdroid:org.oxycblt.auxio | 99.6% | screen shown (125 views), clean | smooth (full relayout 2.2 ms, 167 views; one change 0.3 ms, 21 views) |
| BinaryEye | src=fdroid:de.markusfisch.android.binaryeye | 99.4% | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.09 ms, 25 views) |
| Bitwarden | src=gh:bitwarden/android:com.x8bit.bitwarden.apk | 97.6% | headless didn't run | ? |
| BitwardenAuth | src=gh:bitwarden/android:com.bitwarden.authenticator.apk | 98.6% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) |
| Blokish | src=fdroid:org.scoutant.blokish | 99.0% | screen shown (134 views), clean | smooth (full relayout 0.2 ms, 133 views; one change 0.04 ms, 13 views) |
| BooksStory | src=fdroid:ua.acclorite.book_story | 99.2% | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) |
| Brave | src=gh:brave/brave-browser:*arm64*.apk | 99.0% | headless didn't run | ? |
| BreezyWeather | src=fdroid:org.breezyweather | 99.5% | screen shown (40 views), clean | smooth (full relayout 0.4 ms, 27 views; one change 0.05 ms, 8 views) |
| Briar | src=fdroid:org.briarproject.briar.android | 99.6% | screen shown (26 views), clean | smooth (full relayout 0.4 ms, 30 views; one change 0.36 ms, 29 views) |
| CPUInfo | src=fdroid:com.kgurgul.cpuinfo | 98.5% | screen shown (44 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) |
| Catima | src=fdroid:me.hackerchick.catima | 99.6% | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 18 views; one change 0.12 ms, 11 views) |
| ClockYou | src=fdroid:com.bnyro.clock | 99.1% | screen shown (15 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.05 ms, 8 views) |
| ConnectBot | src=fdroid:org.connectbot | 98.6% | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) |
| Conversations | src=fdroid:eu.siacs.conversations | 99.5% | screen shown (32 views), clean | smooth (full relayout 0.1 ms, 40 views; one change 0.03 ms, 11 views) |
| Cromite | src=gh:uazo/cromite:arm64_ChromePublic.apk | 99.0% | headless didn't run | ? |
| Currency | src=fdroid:org.billthefarmer.currency | 100.0% | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.04 ms, 15 views) |
| DeltaChat | src=fdroid:com.b44t.messenger | 99.2% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.06 ms, 16 views) |
| Diary | src=fdroid:org.billthefarmer.diary | 99.7% | screen shown (336 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.03 ms, 8 views) |
| DiscreetLauncher | src=fdroid:com.vincent_falzon.discreetlauncher | 99.7% | screen shown (11 views), clean | smooth (full relayout 0 ms, 13 views; one change 0.03 ms, 11 views) |
| DroidFish | src=fdroid:org.petero.droidfish | 99.6% | screen shown (97 views), clean | smooth (full relayout 0.1 ms, 39 views; one change 0.04 ms, 15 views) |
| Droidify | src=fdroid:com.looker.droidify | 99.4% | screen shown (55 views), clean | smooth (full relayout 0.3 ms, 49 views; one change 0.08 ms, 26 views) |
| DuckDuckGo | src=fdroid:com.duckduckgo.mobile.android | 99.5% | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 46 views; one change 0.42 ms, 38 views) |
| EVMap | src=fdroid:net.vonforst.evmap | 99.5% | screen shown (23 views), clean | smooth (full relayout 1 ms, 50 views; one change 0.44 ms, 15 views) |
| EasyNotes | src=fdroid:com.kin.easynotes | 99.1% | screen shown (16 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) |
| Editor | src=fdroid:org.billthefarmer.editor | 99.5% | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.03 ms, 11 views) |
| ElementX | src=fdroid:io.element.android.x | 97.9% | headless didn't run | ? |
| EscapePod | src=fdroid:org.y20k.escapepod | 99.4% | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 27 views; one change 0.31 ms, 15 views) |
| Etar | src=fdroid:ws.xsoh.etar | 99.5% | screen shown (57 views), clean | smooth (full relayout 0.6 ms, 51 views; one change 0.12 ms, 14 views) |
| Eternity | src=fdroid:eu.toldi.infinityforlemmy | 99.7% | screen shown (46 views), clean | smooth (full relayout 0.9 ms, 84 views; one change 0.26 ms, 14 views) |
| FDroid | src=fdroid:org.fdroid.fdroid | 99.2% | screen shown (94 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) |
| FairEmail | src=fdroid:eu.faircode.email | 99.4% | screen shown (57 views), clean | smooth (full relayout 0.4 ms, 26 views; one change 0.28 ms, 12 views) |
| Fedilab | src=fdroid:fr.gouv.etalab.mastodon | 99.4% | screen shown (23 views), clean | smooth (full relayout 0.5 ms, 21 views; one change 0.46 ms, 14 views) |
| Fennec | src=fdroid:org.mozilla.fennec_fdroid | 99.2% | headless didn't run | ? |
| Findroid | src=fdroid:dev.jdtech.jellyfin | 99.0% | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.03 ms, 8 views) |
| Firefox | src=special:firefox | 99.2% | headless didn't run | ? |
| FirefoxFocus | src=special:focus | 99.3% | headless didn't run | ? |
| FitoTrack | src=fdroid:de.tadris.fitness | 98.7% | screen shown (20 views), clean | smooth (full relayout 0.7 ms, 17 views; one change 0.07 ms, 8 views) |
| FlorisBoard | src=fdroid:dev.patrickgold.florisboard | 97.6% | screen shown (27 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) |
| Forkgram | src=fdroid:org.forkgram.messenger | 99.8% | screen shown (37 views), clean | smooth (full relayout 0.1 ms, 47 views; one change 0.09 ms, 35 views) |
| FossifyCalc | src=fdroid:org.fossify.math | 99.5% | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 177 views; one change 0.1 ms, 11 views) |
| FossifyCalendar | src=fdroid:org.fossify.calendar | 99.5% | screen shown (278 views), clean | smooth (full relayout 0.5 ms, 295 views; one change 0.3 ms, 99 views) |
| FossifyCamera | src=fdroid:org.fossify.camera | 99.4% | screen shown (40 views), clean | smooth (full relayout 0.2 ms, 55 views; one change 0.19 ms, 38 views) |
| FossifyClock | src=fdroid:org.fossify.clock | 99.6% | screen shown (80 views), clean | smooth (full relayout 1.8 ms, 101 views; one change 0.47 ms, 17 views) |
| FossifyContacts | src=fdroid:org.fossify.contacts | 99.6% | screen shown (88 views), clean | smooth (full relayout 1 ms, 98 views; one change 0.48 ms, 20 views) |
| FossifyFiles | src=fdroid:org.fossify.filemanager | 99.5% | screen shown (123 views), clean | smooth (full relayout 1.1 ms, 142 views; one change 0.52 ms, 18 views) |
| FossifyGallery | src=fdroid:org.fossify.gallery | 99.4% | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 27 views; one change 0.16 ms, 13 views) |
| FossifyKeyboard | src=fdroid:org.fossify.keyboard | 99.5% | screen shown (43 views), clean | smooth (full relayout 0.2 ms, 59 views; one change 0.03 ms, 16 views) |
| FossifyLauncher | src=fdroid:org.fossify.home | 99.5% | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 32 views; one change 0.07 ms, 11 views) |
| FossifyMessages | src=fdroid:org.fossify.messages | 99.2% | screen shown (25 views), errors logged | smooth (full relayout 0.2 ms, 24 views; one change 0.13 ms, 13 views) |
| FossifyMusic | src=fdroid:org.fossify.musicplayer | 99.3% | screen shown (66 views), clean | smooth (full relayout 0.4 ms, 143 views; one change 0.32 ms, 61 views) |
| FossifyNotes | src=fdroid:org.fossify.notes | 99.5% | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 22 views; one change 0.15 ms, 16 views) |
| FossifyPaint | src=fdroid:org.fossify.paint | 99.6% | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 28 views; one change 0.07 ms, 11 views) |
| FossifyPhone | src=fdroid:org.fossify.phone | 99.3% | screen shown (68 views), clean | smooth (full relayout 0.8 ms, 84 views; one change 0.43 ms, 20 views) |
| FossifyRecorder | src=fdroid:org.fossify.voicerecorder | 99.5% | screen shown (84 views), clean | smooth (full relayout 1 ms, 102 views; one change 0.13 ms, 13 views) |
| GPSLogger | src=fdroid:com.mendhak.gpslogger | 99.7% | screen shown (71 views), clean | smooth (full relayout 0.5 ms, 266 views; one change 0.18 ms, 141 views) |
| Gadgetbridge | src=fdroid:nodomain.freeyourgadget.gadgetbridge | 98.5% | screen shown (33 views), clean | smooth (full relayout 0.2 ms, 33 views; one change 0.22 ms, 22 views) |
| GitNex | src=fdroid:org.mian.gitnex | 99.7% | screen shown (67 views), clean | smooth (full relayout 0.8 ms, 61 views; one change 0.17 ms, 21 views) |
| Gotify | src=fdroid:com.github.gotify | 99.1% | screen shown (19 views), clean | smooth (full relayout 0.8 ms, 21 views; one change 0.78 ms, 19 views) |
| Gramophone | src=izzy:org.akanework.gramophone | 99.4% | screen shown (184 views), clean | smooth (full relayout 1.5 ms, 114 views; one change 0.29 ms, 16 views) |
| GrapheneCamera | src=gh:GrapheneOS/Camera:*.apk | 99.5% | screen shown (44 views), clean | smooth (full relayout 0.4 ms, 54 views; one change 0.21 ms, 12 views) |
| Hail | src=fdroid:com.aistra.hail | 99.5% | screen shown (76 views), clean | smooth (full relayout 0.6 ms, 73 views; one change 0.44 ms, 25 views) |
| HeliBoard | src=fdroid:helium314.keyboard | 98.8% | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) |
| HomeAssistant | src=fdroid:io.homeassistant.companion.android.minimal | 98.2% | screen shown (19 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 8 views) |
| ICSx5 | src=fdroid:at.bitfire.icsdroid | 98.8% | screen shown (84 views), clean | smooth (full relayout 0.8 ms, 17 views; one change 0.06 ms, 8 views) |
| ImageToolbox | src=fdroid:ru.tech.imageresizershrinker | 99.2% | screen shown (101 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.05 ms, 8 views) |
| InnerTune | src=izzy:com.zionhuang.music | 98.8% | screen shown (55 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) |
| J2MELoader | src=fdroid:ru.playsoftware.j2meloader | 99.3% | screen shown (54 views), clean | smooth (full relayout 0.2 ms, 46 views; one change 0.14 ms, 14 views) |
| Jami | src=fdroid:cx.ring | 99.3% | screen shown (27 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.04 ms, 12 views) |
| Jellyfin | src=fdroid:org.jellyfin.mobile | 99.1% | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 29 views; one change 0.04 ms, 14 views) |
| Jerboa | src=fdroid:com.jerboa | 98.9% | screen shown (132 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.09 ms, 11 views) |
| K9Mail | src=fdroid:com.fsck.k9 | 99.4% | screen shown (52 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) |
| KISS | src=fdroid:fr.neamar.kiss | 99.6% | headless didn't run | ? |
| KOReader | src=fdroid:org.koreader.launcher.fdroid | 99.6% | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) |
| KeePassDX | src=fdroid:com.kunzisoft.keepass.libre | 99.0% | screen shown (44 views), clean | smooth (full relayout 1 ms, 25 views; one change 0.5 ms, 14 views) |
| KeyMapper | src=fdroid:io.github.sds100.keymapper | 99.2% | screen shown (67 views), clean | smooth (full relayout 1.8 ms, 20 views; one change 0.06 ms, 11 views) |
| KeyguardBW | src=gh:AChep/keyguard-app:*.apk | 97.7% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) |
| Kore | src=fdroid:org.xbmc.kore | 99.8% | screen shown (35 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.08 ms, 13 views) |
| Kvaesitso | src=fdroid:de.mm20.launcher2.release | 98.8% | screen shown (46 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 8 views) |
| Lawnchair | src=gh:LawnchairLauncher/lawnchair:*.apk | 99.8% | screen shown (34 views), clean | smooth (full relayout 0.3 ms, 39 views; one change 0.06 ms, 12 views) |
| LibreOfficeViewer | src=fdroid:org.documentfoundation.libreoffice | 99.5% | screen shown (23 views), clean | smooth (full relayout 0.5 ms, 32 views; one change 0.27 ms, 11 views) |
| LibreTorrent | src=fdroid:org.proninyaroslav.libretorrent | 99.8% | screen shown (111 views), clean | smooth (full relayout 0.7 ms, 164 views; one change 0.22 ms, 31 views) |
| LibreTube | src=fdroid:com.github.libretube | 99.6% | screen shown (55 views), clean | smooth (full relayout 0.4 ms, 50 views; one change 0.38 ms, 13 views) |
| Librera | src=fdroid:com.foobnix.pro.pdf.reader | 99.7% | screen shown (151 views), clean | smooth (full relayout 0.9 ms, 889 views; one change 0.41 ms, 97 views) |
| Linphone | src=fdroid:org.linphone | 99.7% | headless didn't run | ? |
| LoopHabits | src=fdroid:org.isoron.uhabits | 99.8% | screen shown (34 views), clean | smooth (full relayout 0.8 ms, 26 views; one change 0.5 ms, 10 views) |
| MALP | src=fdroid:org.gateshipone.malp | 99.5% | screen shown (101 views), clean | smooth (full relayout 0.8 ms, 157 views; one change 0.21 ms, 40 views) |
| Markor | src=fdroid:net.gsantner.markor | 99.2% | screen shown (34 views), clean | smooth (full relayout 0.8 ms, 29 views; one change 0.49 ms, 10 views) |
| Mastodon | src=fdroid:org.joinmastodon.android | 99.7% | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 41 views; one change 0.11 ms, 24 views) |
| MaterialFiles | src=fdroid:me.zhanghai.android.files | 99.6% | screen shown (31 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| Mindustry | src=fdroid:io.anuke.mindustry | 99.6% | screen shown (31 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| MoneyManagerEx | src=fdroid:com.money.manager.ex | 99.8% | screen shown (64 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.09 ms, 14 views) |
| MonoclesChat | src=fdroid:de.monocles.chat | 99.4% | screen shown (129 views), errors logged | smooth (full relayout 0.2 ms, 62 views; one change 0.05 ms, 15 views) |
| Moonlight | src=fdroid:com.limelight | 98.4% | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 5 views) |
| Moshidon | src=fdroid:org.joinmastodon.android.moshinda | 99.8% | screen shown (45 views), clean | smooth (full relayout 0.4 ms, 45 views; one change 0.23 ms, 18 views) |
| MuPDF | src=fdroid:com.artifex.mupdf.viewer.app | 99.4% | screen shown (14 views), clean | smooth (full relayout 0 ms, 12 views; one change 0.03 ms, 8 views) |
| Mullvad | src=fdroid:net.mullvad.mullvadvpn | 98.1% | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 6 views) |
| MyExpenses | src=fdroid:org.totschnig.myexpenses | 99.3% | screen shown (25 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| NeoBackup | src=fdroid:com.machiav3lli.backup | 99.3% | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| NeoStore | src=fdroid:com.machiav3lli.fdroid | 98.8% | screen shown (42 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.03 ms, 8 views) |
| NetGuard | src=fdroid:eu.faircode.netguard | 99.4% | screen shown (106 views), clean | smooth (full relayout 0.4 ms, 63 views; one change 0.04 ms, 16 views) |
| NewPipe | src=fdroid:org.schabi.newpipe | 99.3% | screen shown (171 views), clean | smooth (full relayout 3.1 ms, 193 views; one change 0.49 ms, 15 views) |
| NextPlayer | src=fdroid:dev.anilbeesetti.nextplayer | 98.8% | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| Nextcloud | src=fdroid:com.nextcloud.client | 98.8% | screen shown (31 views), clean | smooth (full relayout 0.2 ms, 38 views; one change 0.16 ms, 33 views) |
| NextcloudDeck | src=fdroid:it.niedermann.nextcloud.deck | 99.4% | screen shown (14 views), clean | smooth (full relayout 0.5 ms, 16 views; one change 0.45 ms, 16 views) |
| NextcloudNews | src=fdroid:de.luhmer.owncloudnewsreader | 99.7% | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.01 ms, 1 views) |
| NextcloudTalk | src=fdroid:com.nextcloud.talk2 | 99.1% | screen shown (28 views), clean | smooth (full relayout 0.1 ms, 77 views; one change 0.13 ms, 75 views) |
| Noice | src=fdroid:com.github.ashutoshgngwr.noice | 99.6% | screen shown (42 views), clean | smooth (full relayout 0.7 ms, 30 views; one change 0.37 ms, 10 views) |
| Notally | src=fdroid:com.omgodse.notally | 99.6% | screen shown (26 views), clean | smooth (full relayout 0.5 ms, 49 views; one change 0.06 ms, 11 views) |
| Notes | src=fdroid:org.billthefarmer.notes | 99.6% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.03 ms, 8 views) |
| OSMTracker | src=fdroid:net.osmtracker | 99.3% | screen shown (37 views), clean | smooth (full relayout 0.5 ms, 26 views; one change 0.32 ms, 10 views) |
| Odyssey | src=fdroid:org.gateshipone.odyssey | 99.4% | screen shown (77 views), clean | smooth (full relayout 0.7 ms, 120 views; one change 0.09 ms, 14 views) |
| Oeffi | src=fdroid:de.schildbach.oeffi | 99.7% | screen shown (71 views), clean | smooth (full relayout 0.1 ms, 45 views; one change 0.09 ms, 18 views) |
| Olauncher | src=fdroid:app.olauncher | 99.8% | screen shown (27 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.03 ms, 11 views) |
| OpenCalc | src=fdroid:com.darkempire78.opencalculator | 99.7% | screen shown (49 views), clean | smooth (full relayout 0.6 ms, 104 views; one change 0.41 ms, 91 views) |
| OpenCamera | src=fdroid:net.sourceforge.opencamera | 98.8% | screen shown (43 views), clean | smooth (full relayout 0.1 ms, 30 views; one change 0.08 ms, 7 views) |
| OpenKeychain | src=fdroid:org.sufficientlysecure.keychain | 99.7% | screen shown (35 views), clean | smooth (full relayout 0.1 ms, 22 views; one change 0.04 ms, 12 views) |
| OpenSudoku | src=fdroid:org.moire.opensudoku | 99.7% | screen shown (85 views), clean | smooth (full relayout 0.2 ms, 34 views; one change 0.05 ms, 9 views) |
| OpenTracks | src=fdroid:de.dennisguse.opentracks | 98.7% | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 14 views; one change 0.14 ms, 12 views) |
| OpenVPN | src=fdroid:de.blinkt.openvpn | 99.4% | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 53 views; one change 0.26 ms, 15 views) |
| OrganicMaps | src=fdroid:app.organicmaps | 99.8% | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 16 views; one change 0.15 ms, 10 views) |
| OuterTune | src=izzy:com.dd3boh.outertune | 98.6% | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.06 ms, 6 views) |
| PCAPdroid | src=fdroid:com.emanuelef.remote_capture | 99.8% | screen shown (46 views), clean | smooth (full relayout 0.5 ms, 33 views; one change 0.28 ms, 10 views) |
| PFDicer | src=fdroid:org.secuso.privacyfriendlydicer | 99.7% | screen shown (22 views), clean | smooth (full relayout 0.1 ms, 16 views; one change 0.08 ms, 11 views) |
| PFNotes | src=fdroid:org.secuso.privacyfriendlynotes | 99.4% | screen shown (37 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.09 ms, 11 views) |
| PFSudoku | src=fdroid:org.secuso.privacyfriendlysudoku | 99.4% | screen shown (42 views), clean | smooth (full relayout 0.1 ms, 28 views; one change 0.06 ms, 12 views) |
| PFTodo | src=fdroid:org.secuso.privacyfriendlytodolist | 99.5% | screen shown (41 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.2 ms, 10 views) |
| PPSSPP | src=fdroid:org.ppsspp.ppsspp | 98.8% | screen shown (7 views), clean | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 7 views) |
| Pachli | src=fdroid:app.pachli | 99.6% | screen shown (24 views), clean | smooth (full relayout 0.3 ms, 23 views; one change 0.23 ms, 13 views) |
| PassAndroid | src=fdroid:org.ligi.passandroid | 99.7% | screen shown (39 views), clean | smooth (full relayout 0.7 ms, 54 views; one change 0.25 ms, 13 views) |
| Periodical | src=fdroid:de.arnowelzel.android.periodical | 99.8% | screen shown (113 views), clean | smooth (full relayout 0.7 ms, 217 views; one change 0.37 ms, 172 views) |
| PipePipe | src=fdroid:InfinityLoop1309.NewPipeEnhanced | 99.4% | screen shown (293 views), clean | smooth (full relayout 3.6 ms, 233 views; one change 0.24 ms, 17 views) |
| PixelDroid | src=fdroid:org.pixeldroid.app | 99.8% | screen shown (18 views), clean | smooth (full relayout 0.3 ms, 28 views; one change 0.34 ms, 28 views) |
| PocketCasts | src=gh:Automattic/pocket-casts-android:*.apk | 99.4% | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.05 ms, 8 views) |
| PocketPaint | src=fdroid:org.catrobat.paintroid | 99.9% | screen shown (79 views), clean | smooth (full relayout 0.1 ms, 57 views; one change 0.04 ms, 16 views) |
| QuickDic | src=fdroid:de.reimardoeffinger.quickdic | 99.7% | screen shown (1937 views), clean | smooth (full relayout 0.1 ms, 20 views; one change 0.03 ms, 16 views) |
| Quillpad | src=fdroid:io.github.quillpad | 99.5% | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 6 views) |
| RadioDroid | src=fdroid:net.programmierecke.radiodroid2 | 99.1% | screen shown (99 views), clean | smooth (full relayout 1 ms, 98 views; one change 0.27 ms, 20 views) |
| ReadYou | src=fdroid:me.ash.reader | 99.3% | screen shown (15 views), clean | main thread stalls while idle (4) |
| Readrops | src=fdroid:com.readrops.app | 99.5% | screen shown (28 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) |
| RedReader | src=fdroid:org.quantumbadger.redreader | 99.4% | screen shown (32 views), clean | smooth (full relayout 0.3 ms, 29 views; one change 0.2 ms, 14 views) |
| RevolutionIRC | src=fdroid:io.mrarm.irc | 99.8% | screen shown (19 views), clean | smooth (full relayout 0.6 ms, 44 views; one change 0.1 ms, 14 views) |
| SDMaidSE | src=izzy:eu.darken.sdmse | 98.3% | screen shown (54 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) |
| SGTPuzzles | src=fdroid:name.boyle.chris.sgtpuzzles | 99.7% | screen shown (10 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 5 views) |
| Seafile | src=fdroid:com.seafile.seadroid2 | 99.6% | screen shown (20 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.06 ms, 10 views) |
| Seal | src=fdroid:com.junkfood.seal | 99.6% | screen shown (37 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 6 views) |
| Session | src=gh:session-foundation/session-android:*arm64*.apk | 99.2% | screen shown (19 views), clean | smooth (full relayout 0.1 ms, 13 views; one change 0.08 ms, 8 views) |
| ShaderEditor | src=fdroid:de.markusfisch.android.shadereditor | 99.5% | screen shown (50 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.09 ms, 17 views) |
| Shadowsocks | src=gh:shadowsocks/shadowsocks-android:*arm64-v8a*.apk | 99.6% | screen shown (54 views), clean | smooth (full relayout 0.4 ms, 77 views; one change 0.12 ms, 18 views) |
| Shelter | src=fdroid:net.typeblog.shelter | 99.6% | screen shown (36 views), clean | smooth (full relayout 0.1 ms, 30 views; one change 0.13 ms, 27 views) |
| Shizuku | src=gh:RikkaApps/Shizuku:*.apk | 99.8% | screen shown (25 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.01 ms, 4 views) |
| Signal | src=special:signal | 99.1% | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.06 ms, 6 views) |
| SimpleKeyboard | src=fdroid:rkr.simplekeyboard.inputmethod | 100.0% | screen shown (66 views), clean | smooth (full relayout 0 ms, 16 views; one change 0.04 ms, 14 views) |
| Solitaire | src=fdroid:de.tobiasbielefeld.solitaire | 99.9% | screen shown (22 views), clean | smooth (full relayout 0.4 ms, 63 views; one change 0.09 ms, 13 views) |
| StocksWidget | src=fdroid:com.github.premnirmal.tickerwidget | 99.0% | screen shown (122 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.07 ms, 7 views) |
| StreetComplete | src=fdroid:de.westnordost.streetcomplete | 98.1% | screen shown (114 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.06 ms, 6 views) |
| Suntimes | src=fdroid:com.forrestguice.suntimeswidget | 99.7% | screen shown (247 views), clean | smooth (full relayout 0.8 ms, 181 views; one change 0.15 ms, 28 views) |
| SwiFTP | src=fdroid:be.ppareit.swiftp_free | 99.5% | screen shown (74 views), clean | smooth (full relayout 0.5 ms, 77 views; one change 0.27 ms, 21 views) |
| Symphony | src=fdroid:io.github.zyrouge.symphony | 98.9% | screen shown (52 views), clean | smooth (full relayout 0.3 ms, 15 views; one change 0.2 ms, 10 views) |
| Tasks | src=fdroid:org.tasks | 99.3% | screen shown (13 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.03 ms, 8 views) |
| Telegram | src=url:https://telegram.org/dl/android/apk | 99.8% | screen shown (37 views), clean | smooth (full relayout 0.2 ms, 47 views; one change 0.14 ms, 35 views) |
| TelegramX | src=fdroid:org.thunderdog.challegram | 99.5% | screen shown (47 views), clean | smooth (full relayout 0.2 ms, 48 views; one change 0.05 ms, 10 views) |
| Termux | src=fdroid:com.termux | 99.8% | screen shown (60 views), clean | smooth (full relayout 0.2 ms, 62 views; one change 0.03 ms, 10 views) |
| ThreemaLibre | src=fdroid:ch.threema.app.libre | 99.3% | headless didn't run | ? |
| TimeTracker | src=fdroid:com.razeeman.util.simpletimetracker | 99.8% | screen shown (292 views), clean | smooth (full relayout 4.8 ms, 362 views; one change 0.55 ms, 26 views) |
| Tomato | src=fdroid:org.nsh07.pomodoro | 98.0% | screen shown (20 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) |
| TorBrowser | src=special:torbrowser | 99.4% | headless didn't run | ? |
| Trackbook | src=fdroid:org.y20k.trackbook | 99.7% | screen shown (49 views), clean | smooth (full relayout 0.4 ms, 44 views; one change 0.11 ms, 14 views) |
| TrailSense | src=fdroid:com.kylecorry.trail_sense | 99.4% | screen shown (77 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.19 ms, 13 views) |
| Transistor | src=fdroid:org.y20k.transistor | 99.4% | screen shown (39 views), clean | smooth (full relayout 1.1 ms, 30 views; one change 0.37 ms, 14 views) |
| TranslateYou | src=fdroid:com.bnyro.translate | 98.9% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) |
| Transportr | src=fdroid:de.grobox.liberario | 99.8% | screen shown (40 views), clean | smooth (full relayout 0.6 ms, 33 views; one change 0.09 ms, 12 views) |
| Tusky | src=fdroid:com.keylesspalace.tusky | 99.4% | screen shown (23 views), clean | smooth (full relayout 0.3 ms, 33 views; one change 0.29 ms, 28 views) |
| Tuta | src=fdroid:de.tutao.tutanota | 99.4% | screen shown (14 views), clean | smooth (full relayout 0 ms, 9 views; one change 0.02 ms, 9 views) |
| Twire | src=fdroid:com.perflyst.twire | 99.6% | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 23 views; one change 0.05 ms, 9 views) |
| TwoFAS | src=gh:twofas/2fas-android:*.apk | 99.2% | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| Ultrasonic | src=fdroid:org.moire.ultrasonic | 99.5% | screen shown (114 views), clean | smooth (full relayout 1.3 ms, 126 views; one change 0.23 ms, 13 views) |
| UnexpectedKeyboard | src=fdroid:juloo.keyboard2 | 99.9% | screen shown (49 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.03 ms, 8 views) |
| UnitConverter | src=fdroid:com.physphil.android.unitconverterultimate | 99.4% | screen shown (111 views), clean | smooth (full relayout 0.9 ms, 130 views; one change 0.19 ms, 16 views) |
| VLC | src=fdroid:org.videolan.vlc | 99.5% | headless didn't run | ? |
| VectorPinball | src=fdroid:com.dozingcatsoftware.bouncy | 99.9% | screen shown (31 views), clean | smooth (full relayout 0.1 ms, 27 views; one change 0.03 ms, 9 views) |
| Vespucci | src=fdroid:de.blau.android | 99.8% | screen shown (136 views), clean | smooth (full relayout 0.4 ms, 136 views; one change 0.12 ms, 32 views) |
| Vinyl | src=fdroid:com.poupa.vinylmusicplayer | 99.4% | screen shown (29 views), clean | smooth (full relayout 0.2 ms, 21 views; one change 0.19 ms, 10 views) |
| Vivaldi | src=page:https://vivaldi.com/download/|https://downloads\.vivaldi\.com/stable/Vivaldi\.[0-9.]+_arm64-v8a\.apk | 99.1% | headless didn't run | ? |
| Voice | src=fdroid:de.ph1b.audiobook | 98.6% | screen shown (54 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) |
| Wallabag | src=fdroid:fr.gaulupeau.apps.InThePoche | 99.5% | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 26 views; one change 0.07 ms, 12 views) |
| Wallflow | src=fdroid:com.ammar.wallflow | 99.0% | screen shown (42 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) |
| WhatsApp | src=url:https://www.whatsapp.com/android/current/WhatsApp.apk | 99.6% | headless didn't run | ? |
| WiFiAnalyzer | src=fdroid:com.vrem.wifianalyzer | 99.8% | screen shown (85 views), clean | smooth (full relayout 0.5 ms, 115 views; one change 0.05 ms, 15 views) |
| WikiCommons | src=fdroid:fr.free.nrw.commons | 99.7% | screen shown (36 views), clean | smooth (full relayout 0.4 ms, 54 views; one change 0.36 ms, 51 views) |
| Wikipedia | src=fdroid:org.wikipedia | 99.4% | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| Wire | src=gh:wireapp/wire-android:*.apk | 98.8% | screen shown (13 views), clean | smooth (full relayout 0 ms, 8 views; one change 0.04 ms, 8 views) |
| ntfy | src=fdroid:io.heckel.ntfy | 99.1% | screen shown (32 views), clean | smooth (full relayout 0.4 ms, 20 views; one change 0.13 ms, 11 views) |
| openHAB | src=fdroid:org.openhab.habdroid | 99.5% | screen shown (36 views), clean | smooth (full relayout 0.5 ms, 29 views; one change 0.32 ms, 10 views) |
| openScale | src=fdroid:com.health.openscale | 96.8% | screen shown (60 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) |
| ownCloud | src=fdroid:com.owncloud.android | 99.6% | screen shown (33 views), clean | smooth (full relayout 0.1 ms, 25 views; one change 0.04 ms, 9 views) |
| uLauncher | src=fdroid:de.jrpie.android.launcher | 99.7% | screen shown (24 views), clean | smooth (full relayout 0.4 ms, 23 views; one change 0.3 ms, 12 views) |

Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,
the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure
cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.


## What stops apps at launch (crashes, by apps hit)

- **2** droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again  _(FossifyMessages, SGTPuzzles)_
- **1** InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.getClass()" be (in android.view.LayoutInflater.createView) <- NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null  _(PocketCasts)_
- **1** InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.getClass()" be <- s25: Firebase Installations Service is unavailable. Please try again later.  _(PocketCasts)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in lab.droid.Droid$6.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: 'int <app>()' [in thread "main"]  _(StreetComplete)_
- **1** NoClassDefFoundError: dalvik/system/VMRuntime (in lab.droid.Droid$2.run) <- ClassNotFoundException: <app>  _(Shizuku)_
- **1** NoSuchElementException: List is empty.  _(TrailSense)_
- **1** NullPointerException:   _(MonoclesChat)_
- **1** NullPointerException:  (in android.os.Handler$Task.run)  _(MonoclesChat)_
- **1** NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null (in android.app.Activity.performCreate)  _(Shizuku)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$11.run) <- ArcRuntimeException: Unable to read file for extraction: libarcarm64.so  _(Mindustry)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$11.run) <- UnsatisfiedLinkError: no luajit-launcher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(KOReader)_
- **1** RuntimeException: java.lang.NoSuchMethodException: android.content.Context.getThemeResId() (in lab.droid.Droid.rethrow) <- NoSuchMethodException: android.content.Context.getThemeResId()  _(MaterialFiles)_
- **1** droid-crash: fr.neamar.kiss.MainActivity rebuilt itself (recreate) 8 times in 10 s; not rebuilding it again (asked by fr.neamar.kiss.MainActivity.onConfiguratio  _(KISS)_

## Missing Android features hit while running (by apps hit)

- **12** android.os.PowerManager.isDeviceLightIdleMode()  _(AndBible, EasyNotes, HomeAssistant, PocketCasts, ReadYou, SDMaidSE, StocksWidget, Tomato, TwoFAS, Voice, Wikipedia, openScale)_
- **12** android.os.PowerManager.isLowPowerStandbyEnabled()  _(AndBible, EasyNotes, HomeAssistant, PocketCasts, ReadYou, SDMaidSE, StocksWidget, Tomato, TwoFAS, Voice, Wikipedia, openScale)_
- **7** android.content.Context.registerDeviceIdChangeListener()  _(AudioRecorder, Auxio, EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **6** android.widget.RemoteViews.setViewOutlinePreferredRadius()  _(AndBible, EasyNotes, PocketCasts, SDMaidSE, Tomato, TwoFAS)_
- **4** BitmapShader  _(Eternity, Fedilab, Librera, PocketPaint)_
- **4** android.net.VpnService.<init>  _(Mullvad, NetGuard, OpenVPN, Shadowsocks)_
- **4** android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()  _(ReadYou, Tomato, Voice, Wikipedia)_
- **3** ContentResolver.openInputStream content://com.android.calendar  _(Kvaesitso, Lawnchair, Olauncher)_
- **3** android.service.media.MediaBrowserService.<init>  _(Auxio, NewPipe, Vinyl)_
- **3** android.service.media.MediaBrowserService.setSessionToken()  _(Auxio, NewPipe, Vinyl)_
- **3** android.telecom.PhoneAccountHandle.<init>  _(DeltaChat, Jami, NextcloudTalk)_
- **3** android.view.PixelCopy.request()  _(Forkgram, GrapheneCamera, Telegram)_
- **3** android.view.WindowInsets.getRoundedCorner()  _(AnkiDroid, FossifyLauncher, NextPlayer)_
- **3** android.widget.AnalogClock.<init>  _(BreezyWeather, ClockYou, FossifyClock)_
- **2** BitmapFactory.decodeResource on a non-image drawable  _(GPSLogger, Pachli)_
- **2** ContentResolver.query content://androidx.car.app.connection  _(PipePipe, Ultrasonic)_
- **2** ContentResolver.query content://com.google.android.gsf.gservices  _(CPUInfo, Shadowsocks)_
- **2** ContentResolver.query file://  _(LibreOfficeViewer, MuPDF)_
- **2** EGL window surface on android.graphics.SurfaceTexture  _(Forkgram, Telegram)_
- **2** ImageView.setImageIcon  _(FitoTrack, TrailSense)_
- **2** WebView JavaScript  _(Tuta, Wikipedia)_
- **2** WebView web page (shown as its address)  _(Tuta, Wikipedia)_
- **2** android.app.ActivityManager.isBackgroundRestricted()  _(Forkgram, Telegram)_
- **2** android.content.ContentResolver.setSyncAutomatically()  _(ICSx5, NextcloudNews)_
- **2** android.content.Context.bindIsolatedService()  _(Forkgram, Telegram)_
- **2** android.content.Context.bindService()  _(KeyguardBW, PocketCasts)_
- **2** android.graphics.BitmapRegionDecoder.newInstance()  _(FossifyCamera, TrailSense)_
- **2** android.media.CamcorderProfile.getAll()  _(FossifyCamera, GrapheneCamera)_
- **2** android.media.browse.MediaBrowser$ConnectionCallback.<init>  _(NextcloudNews, PocketCasts)_
- **2** android.media.browse.MediaBrowser.<init>  _(NextcloudNews, PocketCasts)_
- **2** android.media.browse.MediaBrowser.connect()  _(NextcloudNews, PocketCasts)_
- **2** android.service.media.MediaBrowserService.notifyChildrenChanged()  _(Auxio, NewPipe)_
- **2** android.speech.SpeechRecognizer.isRecognitionAvailable()  _(TranslateYou, openHAB)_
- **2** android.telecom.ConnectionService.<init>  _(DeltaChat, NextcloudTalk)_
- **2** android.telecom.PhoneAccount.builder()  _(DeltaChat, NextcloudTalk)_
- **2** android.view.Window.setExitTransition()  _(Briar, Markor)_
- **2** android.view.WindowManager.addCrossWindowBlurEnabledListener()  _(Forkgram, Telegram)_
- **2** android.view.inspector.WindowInspector.getGlobalWindowViews()  _(Forkgram, Telegram)_
- **2** audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet  _(FossifyMusic, Ultrasonic)_
- **2** drawing onto a bitmap decoded from an image  _(Fedilab, Solitaire)_
- **2** intent android.intent.action.SHOW_ALARMS null  _(Kvaesitso, Olauncher)_
- **1** ContentResolver.openAssetFileDescriptor android.resource  _(Eternity)_
- **1** ContentResolver.openInputStream android.resource://eu.toldi.infinityforlemmy  _(Eternity)_
- **1** ContentResolver.openInputStream null://null  _(MoneyManagerEx)_
- **1** ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging  _(Shadowsocks)_
- **1** ContentResolver.query content://org.fossify.commons.contactsprovider  _(FossifyPhone)_
- **1** ContentResolver.query content://org.tasks  _(Kvaesitso)_
- **1** ContentResolver.query null://null  _(LibreOfficeViewer)_
- **1** ImageView.setImageURI null  _(Ultrasonic)_
- **1** NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing  _(SwiFTP)_
- **1** SQLiteStatement.simpleQueryForBlobFileDescriptor  _(Vespucci)_
- **1** android.app.Activity.getLaunchedFromUid()  _(AnkiDroid)_
- **1** android.app.Activity.getMediaController()  _(NextcloudNews)_
- **1** android.app.Activity.registerScreenCaptureCallback()  _(Signal)_
- **1** android.app.Activity.unregisterScreenCaptureCallback()  _(Signal)_
- **1** android.app.BroadcastOptions.makeBasic()  _(Jami)_
- **1** android.content.ContentResolver.addPeriodicSync()  _(NextcloudNews)_
- **1** android.content.ContentResolver.addStatusChangeListener()  _(Tasks)_
- **1** android.content.ContentResolver.getMasterSyncAutomatically()  _(TelegramX)_
- **1** android.content.ContentResolver.requestSync()  _(Etar)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **183** apps, 414 uses: android.view.textclassifier.TextClassifier
- **183** apps, 260 uses: android.view.textclassifier.TextClassificationManager
- **157** apps, 512 uses: android.view.RoundedCorner
- **155** apps, 484 uses: android.accessibilityservice.AccessibilityServiceInfo
- **151** apps, 1477 uses: android.media.MediaDrm
- **144** apps, 292 uses: android.graphics.drawable.AnimatedStateListDrawable
- **130** apps, 190 uses: android.view.SoundEffectConstants
- **126** apps, 126 uses: android.graphics.drawable.ColorStateListDrawable
- **116** apps, 245 uses: android.graphics.text.PositionedGlyphs
- **115** apps, 117 uses: android.graphics.text.TextRunShaper
- **109** apps, 578 uses: android.app.ApplicationExitInfo
- **106** apps, 154 uses: android.text.style.TtsSpan$Builder
- **102** apps, 766 uses: android.app.RemoteAction
- **92** apps, 276 uses: android.view.translation.ViewTranslationRequest$Builder
- **92** apps, 197 uses: android.view.ScrollCaptureSession
- **92** apps, 158 uses: android.view.ActionMode$Callback2
- **92** apps, 92 uses: android.view.translation.TranslationRequestValue
- **92** apps, 92 uses: android.view.translation.TranslationResponseValue
- **92** apps, 92 uses: android.view.translation.ViewTranslationResponse
- **91** apps, 96 uses: android.text.style.TtsSpan$VerbatimBuilder
- **90** apps, 916 uses: android.widget.Magnifier
- **90** apps, 345 uses: android.text.Annotation
- **88** apps, 176 uses: android.view.ScrollCaptureTarget
- **84** apps, 467 uses: android.view.inputmethod.DeleteRangeGesture
- **84** apps, 411 uses: android.view.inputmethod.SelectRangeGesture
- **84** apps, 331 uses: android.view.inputmethod.DeleteGesture
- **84** apps, 275 uses: android.view.inputmethod.SelectGesture
- **84** apps, 193 uses: android.view.inputmethod.InsertGesture
- **84** apps, 193 uses: android.view.inputmethod.RemoveSpaceGesture
- **84** apps, 98 uses: android.view.inputmethod.JoinOrSplitGesture
- **81** apps, 92 uses: android.view.inputmethod.HandwritingGesture
- **81** apps, 81 uses: android.text.GraphemeClusterSegmentFinder
- **78** apps, 126 uses: android.content.Intent$ShortcutIconResource
- **76** apps, 337 uses: android.app.AppComponentFactory
- **73** apps, 79 uses: android.os.NetworkOnMainThreadException
- **68** apps, 131 uses: android.app.PictureInPictureUiState
- **65** apps, 869 uses: android.view.textclassifier.TextClassification
- **65** apps, 260 uses: android.view.textclassifier.TextSelection$Request$Builder
- **65** apps, 234 uses: android.graphics.drawable.AnimatedImageDrawable
- **65** apps, 232 uses: android.view.textclassifier.TextSelection
- **65** apps, 130 uses: android.view.textclassifier.TextClassificationContext$Builder
- **63** apps, 441 uses: android.widget.Magnifier$Builder
- **62** apps, 188 uses: android.view.textclassifier.TextClassification$Request$Builder
- **61** apps, 523 uses: android.hardware.biometrics.BiometricPrompt$Builder
- **61** apps, 125 uses: android.hardware.biometrics.BiometricPrompt
- **60** apps, 554 uses: android.hardware.biometrics.BiometricPrompt$CryptoObject
- **59** apps, 120 uses: android.hardware.biometrics.BiometricPrompt$AuthenticationResult
- **57** apps, 160 uses: android.drm.DrmManagerClient
- **57** apps, 100 uses: android.media.MediaDrm$MediaDrmStateException
- **56** apps, 117 uses: android.graphics.drawable.DrawableContainer$DrawableContainerState
- **56** apps, 93 uses: android.media.MediaScannerConnection
- **56** apps, 62 uses: android.telephony.TelephonyDisplayInfo
- **55** apps, 930 uses: android.media.metrics.TrackChangeEvent$Builder
- **55** apps, 770 uses: android.media.metrics.PlaybackMetrics$Builder
- **55** apps, 330 uses: android.media.metrics.PlaybackErrorEvent$Builder
- **55** apps, 330 uses: android.media.metrics.PlaybackSession
- **55** apps, 220 uses: android.media.metrics.NetworkEvent$Builder
- **55** apps, 220 uses: android.media.metrics.PlaybackStateEvent$Builder
- **55** apps, 60 uses: android.media.metrics.MediaMetricsManager
- **54** apps, 54 uses: android.app.SharedElementCallback$OnSharedElementsReadyListener

## Missing methods in classes the runtime has (static, by apps, then uses)

- **185** apps, 185 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **184** apps, 184 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **183** apps, 314 uses: android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- **182** apps, 430 uses: android.content.pm.ResolveInfo.specificIndex:I
- **182** apps, 364 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **181** apps, 240 uses: android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **181** apps, 240 uses: android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **181** apps, 181 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **181** apps, 181 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **180** apps, 361 uses: android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- **180** apps, 186 uses: android.widget.PopupWindow.setExitTransition(Landroid/transition/Transition;)V
- **180** apps, 185 uses: android.widget.PopupWindow.setEnterTransition(Landroid/transition/Transition;)V
- **180** apps, 184 uses: android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
- **179** apps, 348 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **179** apps, 183 uses: android.view.Window$Callback.onPointerCaptureChanged(Z)V
- **174** apps, 185 uses: android.widget.EditText.onTextContextMenuItem(I)Z
- **171** apps, 176 uses: android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(Landroid/text/Spannable;)V
- **163** apps, 692 uses: android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **161** apps, 165 uses: android.graphics.drawable.Icon.getResPackage()Ljava/lang/String;
- **160** apps, 167 uses: android.graphics.drawable.Icon.getUri()Landroid/net/Uri;
- **155** apps, 155 uses: android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon;
- **152** apps, 152 uses: android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon;
- **151** apps, 158 uses: android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;
- **149** apps, 149 uses: android.widget.AbsListView.layoutChildren()V
- **140** apps, 333 uses: android.graphics.Paint.isElegantTextHeight()Z
- **138** apps, 202 uses: android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
- **132** apps, 323 uses: android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner;
- **131** apps, 218 uses: android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **124** apps, 133 uses: android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z
- **118** apps, 118 uses: android.widget.EditText.getTextClassifier()Landroid/view/textclassifier/TextClassifier;
- **118** apps, 118 uses: android.widget.EditText.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V
- **117** apps, 159 uses: android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
- **106** apps, 106 uses: android.view.accessibility.AccessibilityManager.isRequestFromAccessibilityTool()Z
- **98** apps, 194 uses: android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **98** apps, 99 uses: android.view.View.addTouchables(Ljava/util/ArrayList;)V
- **95** apps, 105 uses: android.view.View.setAnimationMatrix(Landroid/graphics/Matrix;)V
- **95** apps, 95 uses: android.graphics.Canvas.drawBitmap([IIIIIIIZLandroid/graphics/Paint;)V
- **94** apps, 96 uses: android.graphics.Canvas.drawDoubleRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V
- **94** apps, 96 uses: android.graphics.Canvas.drawGlyphs([II[FIILandroid/graphics/fonts/Font;Landroid/graphics/Paint;)V
- **94** apps, 96 uses: android.graphics.Canvas.getDrawFilter()Landroid/graphics/DrawFilter;
- **94** apps, 95 uses: android.graphics.Canvas.drawColor(JLandroid/graphics/BlendMode;)V
- **94** apps, 95 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
- **94** apps, 95 uses: android.graphics.Canvas.drawPatch(Landroid/graphics/NinePatch;Landroid/graphics/RectF;Landroid/graphics/Paint;)V
- **94** apps, 95 uses: android.graphics.Canvas.quickReject(Landroid/graphics/Path;)Z
- **94** apps, 94 uses: android.graphics.Canvas.drawPosText([CII[FLandroid/graphics/Paint;)V
- **94** apps, 94 uses: android.graphics.Canvas.drawTextOnPath([CIILandroid/graphics/Path;FFLandroid/graphics/Paint;)V
- **94** apps, 94 uses: android.graphics.Canvas.drawTextRun(Landroid/graphics/text/MeasuredText;IIIIFFZLandroid/graphics/Paint;)V
- **92** apps, 305 uses: android.view.View.getClipToOutline()Z
- **92** apps, 148 uses: android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V
- **91** apps, 137 uses: android.view.ViewParent.onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V
- **91** apps, 93 uses: android.view.ViewGroup.startActionModeForChild(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
- **91** apps, 91 uses: android.widget.FrameLayout.startActionModeForChild(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
- **90** apps, 165 uses: android.view.View.startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
- **89** apps, 101 uses: android.view.View.setNextFocusRightId(I)V
- **89** apps, 91 uses: android.view.View.onDragEvent(Landroid/view/DragEvent;)Z
- **89** apps, 89 uses: android.widget.LinearLayout.onProvideAutofillStructure(Landroid/view/ViewStructure;I)V
- **89** apps, 89 uses: android.widget.LinearLayout.onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V
- **88** apps, 99 uses: android.view.View.setNextFocusLeftId(I)V
- **87** apps, 87 uses: android.view.Display.getRoundedCorner(I)Landroid/view/RoundedCorner;
- **85** apps, 119 uses: android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode;
