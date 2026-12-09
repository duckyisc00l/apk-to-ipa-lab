# Wide survey: 202 apps

Of the 169 apps built with Android's own Java/Kotlin (this runtime's route), **154** show a screen on the Linux bench (91%) and **53** run with no error logged (31%).

## Where apps stop

| Stage | Apps |
|---|---|
| screen shown, clean | 53 |
| screen shown, errors logged | 101 |
| crashed, nothing on screen | 2 |
| headless didn't run | 10 |
| prep failed | 2 |
| other engine (not this runtime) | 27 |
| download failed | 6 |
| ? | 1 |

## What the apps are built with

- **94** Jetpack Compose
- **75** Java/Kotlin views
- **7** native-cpp  _(AnyDesk, Kodi, Luanti, PPSSPP, RetroArch, SuperTuxKart, Tuxpaint)_
- **7** flutter  _(EnteAuth, FluffyChat, Immich, Lichess, LocalSend, Obtainium, RustDesk)_
- **5** gomobile  _(Feeder, ProtonVPN, RethinkDNS, Tailscale, v2rayNG)_
- **4** rn  _(Element, JitsiMeet, Joplin, Zoom)_
- **3** libgdx  _(Antimine, ShatteredPD, Unciv)_
- **1** qt  _(OsmAnd)_

## Native code libraries the apps ship (by apps; the native-code work covers these)

- **84** libandroidx.graphics.path.so  _(Amethyst, AnkiDroid, AudioRecorder, AuroraStore, Bitwarden, BitwardenAuth, BreezyWeather, CPUInfo, Catima, ConnectBot, DAVx5, Droidify, …)_
- **42** libdatastore_shared_counter.so  _(Amethyst, Bitwarden, BitwardenAuth, CPUInfo, Droidify, DuckDuckGo, ElementX, EnteAuth, Fennec, Firefox, FluffyChat, Immich, …)_
- **25** libimage_processing_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, Jami, Joplin, …)_
- **24** libsurface_util_jni.so  _(Aegis, Amethyst, BinaryEye, Bitwarden, BitwardenAuth, Droidify, ElementX, EnteAuth, FossifyCamera, Gadgetbridge, Jami, Joplin, …)_
- **19** libc++_shared.so  _(AdAway, Element, Jami, JitsiMeet, Joplin, Kodi, LibreOfficeViewer, Linphone, Luanti, OpenSudoku, OsmAnd, PixelDroid, …)_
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

## Every app

| App | Source | Built with | Result | Smoothness | Bench time |
|---|---|---|---|---|---|
| AdAway | fdroid | Java/Kotlin views | headless didn't run | ? | 353 s |
| Aegis | fdroid | Java/Kotlin views | screen shown (27 views), clean | smooth (full relayout 0.5 ms, 20 views; one change 0.44 ms, 14 views) | 37 s |
| AmazeFiles | fdroid | Java/Kotlin views | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 58 s |
| Amethyst | fdroid | Jetpack Compose | screen shown (24 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 186 s |
| AnkiDroid | fdroid | Jetpack Compose | screen shown (49 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) | 87 s |
| AntennaPod | fdroid | Java/Kotlin views | screen shown (81 views), clean | smooth (full relayout 0.9 ms, 119 views; one change 0.1 ms, 11 views) | 55 s |
| Antimine | fdroid | libgdx | other engine (not this runtime) |  | 2 s |
| AnyDesk | url | native-cpp | other engine (not this runtime) |  | 3 s |
| AnyMemo | fdroid | Java/Kotlin views | screen shown (80 views), clean | smooth (full relayout 0.7 ms, 101 views; one change 0.24 ms, 17 views) | 68 s |
| AppManager | fdroid | Java/Kotlin views | screen shown (91 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 4 views) | 140 s |
| AudioRecorder | fdroid | Jetpack Compose | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) | 59 s |
| AuroraStore | fdroid | Jetpack Compose | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.05 ms, 6 views) | 56 s |
| Auxio | fdroid | Java/Kotlin views | screen shown (106 views), errors logged | smooth (full relayout 0.7 ms, 49 views; one change 0.2 ms, 12 views) | 49 s |
| BinaryEye | fdroid | Java/Kotlin views | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.17 ms, 25 views) | 43 s |
| Bitwarden | gh | Jetpack Compose | screen shown (91 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 6 views) | 88 s |
| BitwardenAuth | gh | Jetpack Compose | screen shown (65 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.08 ms, 8 views) | 73 s |
| Brave | gh | Jetpack Compose | crashed, nothing on screen | smooth (full relayout 0 ms, 1 views; one change 0.01 ms, 1 views) | 116 s |
| BreezyWeather | fdroid | Jetpack Compose | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 56 s |
| Briar | fdroid | Java/Kotlin views | screen shown (64 views), errors logged | smooth (full relayout 1.3 ms, 70 views; one change 0.85 ms, 31 views) | 67 s |
| CPUInfo | fdroid | Jetpack Compose | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 6 views) | 54 s |
| Catima | fdroid | Jetpack Compose | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 18 views; one change 0.14 ms, 11 views) | 44 s |
| ConnectBot | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) | 64 s |
| Conversations | fdroid | Java/Kotlin views | prep failed | ? | 41 s |
| Cromite | gh | Jetpack Compose | crashed, nothing on screen | smooth (full relayout 0 ms, 1 views; one change 0 ms, 1 views) | 66 s |
| Currency | fdroid | Java/Kotlin views | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.05 ms, 15 views) | 21 s |
| DAVx5 | fdroid | Jetpack Compose | screen shown (396 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 7 views) | 51 s |
| DeltaChat | fdroid | Java/Kotlin views | headless didn't run | ? | 357 s |
| Diary | fdroid | Java/Kotlin views | screen shown (335 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.03 ms, 8 views) | 21 s |
| Droidify | fdroid | Jetpack Compose | screen shown (99 views), errors logged | smooth (full relayout 0.4 ms, 44 views; one change 0.2 ms, 26 views) | 42 s |
| DuckDuckGo | fdroid | Jetpack Compose | screen shown (96 views), errors logged | smooth (full relayout 0.7 ms, 16 views; one change 0.61 ms, 12 views) | 134 s |
| EVMap | fdroid | Jetpack Compose | screen shown (102 views), errors logged | smooth (full relayout 0.8 ms, 43 views; one change 0.49 ms, 13 views) | 119 s |
| Editor | fdroid | Java/Kotlin views | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.05 ms, 11 views) | 21 s |
| Element | fdroid | rn | other engine (not this runtime) |  | 6 s |
| ElementX | fdroid | Jetpack Compose | screen shown (29 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 99 s |
| EnteAuth | fdroid | flutter | other engine (not this runtime) |  | 7 s |
| EscapePod | fdroid | Jetpack Compose | screen shown (62 views), errors logged | smooth (full relayout 0.9 ms, 29 views; one change 0.46 ms, 15 views) | 55 s |
| Etar | fdroid | Java/Kotlin views | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 58 s |
| FDroid | fdroid | Jetpack Compose | screen shown (93 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) | 78 s |
| FairEmail | fdroid | Jetpack Compose | screen shown (54 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.01 ms, 2 views) | 230 s |
| Fedilab | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.6 ms, 21 views; one change 0.51 ms, 14 views) | 89 s |
| Feeder | fdroid | gomobile | other engine (not this runtime) |  | 5 s |
| Fennec | fdroid | Jetpack Compose | screen shown (85 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 140 s |
| Firefox | special | Jetpack Compose | screen shown (78 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 129 s |
| FirefoxFocus | special | Jetpack Compose | screen shown (53 views), errors logged | smooth (full relayout 0.2 ms, 10 views; one change 0.2 ms, 8 views) | 113 s |
| FlorisBoard | fdroid | Jetpack Compose | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) | 62 s |
| FluffyChat | fdroid | flutter | other engine (not this runtime) |  | 15 s |
| FossifyCalc | fdroid | Jetpack Compose | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 177 views; one change 0.15 ms, 11 views) | 45 s |
| FossifyCalendar | fdroid | Jetpack Compose | screen shown (278 views), clean | smooth (full relayout 0.8 ms, 295 views; one change 0.43 ms, 99 views) | 45 s |
| FossifyCamera | fdroid | Jetpack Compose | screen shown (25 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.04 ms, 4 views) | 58 s |
| FossifyClock | fdroid | Jetpack Compose | screen shown (84 views), errors logged | smooth (full relayout 1.2 ms, 88 views; one change 0.31 ms, 60 views) | 54 s |
| FossifyContacts | fdroid | Jetpack Compose | screen shown (90 views), errors logged | smooth (full relayout 0.8 ms, 89 views; one change 0.35 ms, 14 views) | 42 s |
| FossifyFiles | fdroid | Jetpack Compose | screen shown (157 views), errors logged | smooth (full relayout 1.3 ms, 143 views; one change 0.6 ms, 18 views) | 46 s |
| FossifyGallery | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.13 ms, 13 views) | 43 s |
| FossifyKeyboard | fdroid | Jetpack Compose | screen shown (66 views), errors logged | smooth (full relayout 0.6 ms, 60 views; one change 0.13 ms, 16 views) | 56 s |
| FossifyMessages | fdroid | Jetpack Compose | screen shown (36 views), errors logged | smooth (full relayout 0.4 ms, 25 views; one change 0.22 ms, 13 views) | 54 s |
| FossifyMusic | fdroid | Jetpack Compose | screen shown (70 views), clean | smooth (full relayout 1.4 ms, 157 views; one change 0.96 ms, 74 views) | 62 s |
| FossifyNotes | fdroid | Jetpack Compose | screen shown (76 views), errors logged | smooth (full relayout 0.2 ms, 16 views; one change 0.17 ms, 11 views) | 48 s |
| FossifyPaint | fdroid | Jetpack Compose | screen shown (55 views), errors logged | smooth (full relayout 0.4 ms, 29 views; one change 0.21 ms, 11 views) | 62 s |
| FossifyPhone | fdroid | Jetpack Compose | screen shown (48 views), errors logged | smooth (full relayout 0.5 ms, 24 views; one change 0.24 ms, 13 views) | 56 s |
| FossifyRecorder | fdroid | Jetpack Compose | screen shown (47 views), errors logged | smooth (full relayout 0.3 ms, 21 views; one change 0.22 ms, 13 views) | 65 s |
| GPSLogger | fdroid | Java/Kotlin views | screen shown (105 views), errors logged | relayouts every frame while idle (62/s) | 38 s |
| Gadgetbridge | fdroid | Jetpack Compose | screen shown (46 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 6 views) | 110 s |
| GitNex | fdroid | Jetpack Compose | screen shown (67 views), clean | smooth (full relayout 0.7 ms, 112 views; one change 0.66 ms, 110 views) | 37 s |
| Gotify | fdroid | Java/Kotlin views | screen shown (19 views), clean | smooth (full relayout 1.2 ms, 21 views; one change 1.28 ms, 19 views) | 66 s |
| Gramophone | izzy | Jetpack Compose | screen shown (44 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 6 views) | 49 s |
| HeliBoard | fdroid | Jetpack Compose | screen shown (35 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 4 views) | 53 s |
| HomeAssistant | fdroid | Jetpack Compose | screen shown (30 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 6 views) | 138 s |
| Immich | gh | flutter | other engine (not this runtime) |  | 3 s |
| InnerTune | izzy | Jetpack Compose | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 41 s |
| Jami | fdroid | Java/Kotlin views | screen shown (45 views), errors logged | smooth (full relayout 0.1 ms, 13 views; one change 0.09 ms, 12 views) | 74 s |
| Jellyfin | fdroid | Jetpack Compose | screen shown (33 views), clean | smooth (full relayout 0.2 ms, 29 views; one change 0.07 ms, 14 views) | 78 s |
| Jerboa | fdroid | Jetpack Compose | screen shown (79 views), errors logged | smooth (full relayout 0.1 ms, 18 views; one change 0.04 ms, 8 views) | 54 s |
| JitsiMeet | fdroid | rn | other engine (not this runtime) |  | 3 s |
| Joplin | gh | rn | other engine (not this runtime) |  | 2 s |
| K9Mail | fdroid | Jetpack Compose | headless didn't run | ? | 166 s |
| KDEConnect | fdroid | Jetpack Compose | screen shown (33 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 87 s |
| KISS | fdroid | Java/Kotlin views | screen shown (30 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 28 s |
| KOReader | fdroid | Java/Kotlin views | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 32 s |
| KeePassDX | fdroid | Java/Kotlin views | screen shown (43 views), errors logged | smooth (full relayout 0.8 ms, 25 views; one change 0.4 ms, 14 views) | 81 s |
| KeyMapper | fdroid | Jetpack Compose | screen shown (54 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) | 49 s |
| KeyguardBW | gh | Jetpack Compose | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 3 views) | 111 s |
| Kodi | page | native-cpp | other engine (not this runtime) |  | 5 s |
| Lawnchair | gh | Java/Kotlin views | screen shown (21 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 31 s |
| LibreOfficeViewer | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 1 ms, 32 views; one change 0.5 ms, 11 views) | 73 s |
| LibreTorrent | fdroid | Jetpack Compose | screen shown (73 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 46 s |
| LibreTube | fdroid | Jetpack Compose | screen shown (55 views), clean | smooth (full relayout 1.4 ms, 50 views; one change 1.04 ms, 13 views) | 73 s |
| Librera | fdroid | Jetpack Compose | screen shown (41 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.03 ms, 2 views) | 53 s |
| Lichess | fdroid | flutter | other engine (not this runtime) |  | 10 s |
| Lightning | fdroid | Java/Kotlin views | screen shown (22 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.05 ms, 4 views) | 49 s |
| Linphone | fdroid | Jetpack Compose | screen shown (31 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.03 ms, 2 views) | 69 s |
| LocalSend | fdroid | flutter | other engine (not this runtime) |  | 3 s |
| LoopHabits | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 1.3 ms, 26 views; one change 0.67 ms, 10 views) | 43 s |
| Luanti | fdroid | native-cpp | other engine (not this runtime) |  | 4 s |
| MALP | fdroid | Java/Kotlin views | screen shown (33 views), errors logged | smooth (full relayout 1.1 ms, 63 views; one change 0.33 ms, 12 views) | 57 s |
| MEGA | url | ? | download failed |  | 0 s |
| Markor | fdroid | Java/Kotlin views | screen shown (34 views), clean | smooth (full relayout 1.2 ms, 29 views; one change 0.68 ms, 10 views) | 60 s |
| Mastodon | fdroid | Java/Kotlin views | screen shown (36 views), clean | smooth (full relayout 0.2 ms, 41 views; one change 0.19 ms, 24 views) | 42 s |
| MaterialFiles | fdroid | Jetpack Compose | screen shown (19 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 52 s |
| Mindustry | fdroid | Java/Kotlin views | screen shown (25 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) | 84 s |
| MoneyManagerEx | fdroid | Java/Kotlin views | screen shown (39 views), errors logged | smooth (full relayout 0.1 ms, 14 views; one change 0.09 ms, 11 views) | 49 s |
| Moonlight | fdroid | Java/Kotlin views | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 5 views) | 48 s |
| MuPDF | fdroid | Java/Kotlin views | screen shown (41 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.04 ms, 3 views) | 40 s |
| Mullvad | fdroid | Jetpack Compose | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.07 ms, 6 views) | 60 s |
| MyExpenses | fdroid | Jetpack Compose | headless didn't run | ? | 176 s |
| NeoBackup | fdroid | Jetpack Compose | screen shown (34 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 5 views) | 93 s |
| NeoStore | fdroid | Jetpack Compose | screen shown (21 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 42 s |
| NetGuard | fdroid | Java/Kotlin views | headless didn't run | ? | 31 s |
| NewPipe | fdroid | Jetpack Compose | screen shown (173 views), clean | smooth (full relayout 5.6 ms, 193 views; one change 0.84 ms, 15 views) | 80 s |
| NextPlayer | fdroid | Jetpack Compose | screen shown (38 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.07 ms, 6 views) | 75 s |
| Nextcloud | fdroid | Jetpack Compose | screen shown (71 views), errors logged | smooth (full relayout 0.2 ms, 13 views; one change 0.19 ms, 8 views) | 153 s |
| NextcloudNotes | fdroid | Jetpack Compose | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.11 ms, 19 views) | 109 s |
| NextcloudTalk | fdroid | Jetpack Compose | screen shown (100 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) | 273 s |
| Noice | fdroid | Java/Kotlin views | screen shown (97 views), errors logged | smooth (full relayout 1.1 ms, 32 views; one change 0.59 ms, 10 views) | 54 s |
| NordVPN | url | ? | download failed |  | 0 s |
| Notally | fdroid | Java/Kotlin views | screen shown (26 views), clean | smooth (full relayout 0.6 ms, 49 views; one change 0.1 ms, 11 views) | 33 s |
| Notes | fdroid | Java/Kotlin views | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.03 ms, 8 views) | 27 s |
| Obtainium | fdroid | flutter | other engine (not this runtime) |  | 9 s |
| Odyssey | fdroid | Java/Kotlin views | screen shown (33 views), errors logged | smooth (full relayout 0.9 ms, 50 views; one change 0.31 ms, 12 views) | 58 s |
| Oeffi | fdroid | Java/Kotlin views | screen shown (57 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) | 39 s |
| Olauncher | fdroid | Java/Kotlin views | headless didn't run | ? | 326 s |
| OpenCamera | fdroid | Java/Kotlin views | screen shown (37 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.16 ms, 7 views) | 52 s |
| OpenKeychain | fdroid | Java/Kotlin views | screen shown (35 views), clean | smooth (full relayout 0.3 ms, 22 views; one change 0.17 ms, 12 views) | 65 s |
| OpenSudoku | fdroid | Jetpack Compose | screen shown (107 views), clean | smooth (full relayout 0.3 ms, 15 views; one change 0.28 ms, 10 views) | 58 s |
| OpenTracks | fdroid | Java/Kotlin views | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.11 ms, 12 views) | 67 s |
| OpenVPN | fdroid | Jetpack Compose | screen shown (43 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 69 s |
| OrganicMaps | fdroid | Java/Kotlin views | screen shown (37 views), errors logged | smooth (full relayout 0.1 ms, 13 views; one change 0.13 ms, 9 views) | 44 s |
| OsmAnd | fdroid | qt | other engine (not this runtime) |  | 13 s |
| OuterTune | izzy | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) | 48 s |
| PCAPdroid | fdroid | Java/Kotlin views | screen shown (59 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 6 views) | 59 s |
| PFDicer | fdroid | Java/Kotlin views | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 15 views; one change 0.08 ms, 10 views) | 44 s |
| PFNotes | fdroid | Java/Kotlin views | screen shown (37 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.14 ms, 11 views) | 60 s |
| PFSudoku | fdroid | Java/Kotlin views | screen shown (42 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.08 ms, 12 views) | 46 s |
| PFTodo | fdroid | Java/Kotlin views | screen shown (41 views), clean | smooth (full relayout 0.4 ms, 25 views; one change 0.3 ms, 10 views) | 65 s |
| PPSSPP | fdroid | native-cpp | other engine (not this runtime) |  | 18 s |
| Pachli | fdroid | Jetpack Compose | screen shown (23 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) | 75 s |
| PassAndroid | fdroid | Java/Kotlin views | screen shown (39 views), clean | smooth (full relayout 0.9 ms, 54 views; one change 0.32 ms, 13 views) | 47 s |
| PixelDroid | fdroid | Jetpack Compose | screen shown (19 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) | 40 s |
| PrivacyBrowser | fdroid | Jetpack Compose | screen shown (32 views), errors logged | smooth (full relayout 0.6 ms, 78 views; one change 0.15 ms, 18 views) | 33 s |
| ProtonCalendar | url | ? | download failed |  | 0 s |
| ProtonDrive | url | ? | download failed |  | 0 s |
| ProtonMail | url | ? | download failed |  | 0 s |
| ProtonPass | url | ? | download failed |  | 0 s |
| ProtonVPN | fdroid | gomobile | other engine (not this runtime) |  | 5 s |
| QuickDic | fdroid | Java/Kotlin views | screen shown (56 views), errors logged | smooth (full relayout 0.2 ms, 21 views; one change 0.16 ms, 16 views) | 39 s |
| Quillpad | fdroid | Jetpack Compose | screen shown (13 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) | 40 s |
| RadioDroid | fdroid | Java/Kotlin views | prep failed | ? | 46 s |
| ReadYou | fdroid | Jetpack Compose | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.07 ms, 8 views) | 52 s |
| RedReader | fdroid | Jetpack Compose | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 49 s |
| RethinkDNS | fdroid | gomobile | other engine (not this runtime) |  | 4 s |
| RetroArch | fdroid | native-cpp | other engine (not this runtime) |  | 4 s |
| RustDesk | gh | flutter | other engine (not this runtime) |  | 1 s |
| SDMaidSE | izzy | Jetpack Compose | screen shown (98 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 89 s |
| SGTPuzzles | fdroid | Jetpack Compose | headless didn't run | ? | 94 s |
| Seafile | fdroid | Java/Kotlin views | screen shown (50 views), errors logged | smooth (full relayout 0.1 ms, 11 views; one change 0.05 ms, 8 views) | 50 s |
| Seal | fdroid | Jetpack Compose | screen shown (42 views), errors logged | smooth (full relayout 0.1 ms, 10 views; one change 0.09 ms, 8 views) | 66 s |
| Session | gh | Jetpack Compose | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 75 s |
| ShaderEditor | fdroid | Java/Kotlin views | screen shown (53 views), clean | smooth (full relayout 0.3 ms, 29 views; one change 0.14 ms, 17 views) | 53 s |
| Shadowsocks | gh | Java/Kotlin views | screen shown (95 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 59 s |
| ShatteredPD | fdroid | libgdx | other engine (not this runtime) |  | 3 s |
| Shizuku | gh | Java/Kotlin views | screen shown (19 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 42 s |
| Signal | special | Jetpack Compose | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) | 149 s |
| SimpleKeyboard | fdroid | Java/Kotlin views | screen shown (21 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 5 views) | 34 s |
| SimpleX | gh | Jetpack Compose | headless didn't run | ? | 482 s |
| Solitaire | fdroid | Java/Kotlin views | screen shown (22 views), clean | smooth (full relayout 0.3 ms, 87 views; one change 0.06 ms, 24 views) | 27 s |
| StocksWidget | fdroid | Jetpack Compose | screen shown (210 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.11 ms, 7 views) | 68 s |
| StreetComplete | fdroid | Jetpack Compose | headless didn't run | ? | 386 s |
| Suntimes | fdroid | Java/Kotlin views | screen shown (57 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 6 views) | 34 s |
| SuperTuxKart | fdroid | native-cpp | other engine (not this runtime) |  | 15 s |
| SwiFTP | fdroid | Java/Kotlin views | screen shown (74 views), clean | smooth (full relayout 0.5 ms, 77 views; one change 0.29 ms, 21 views) | 65 s |
| Tailscale | fdroid | gomobile | other engine (not this runtime) |  | 7 s |
| Tasks | fdroid | Jetpack Compose | screen shown (86 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) | 69 s |
| Telegram | url | Java/Kotlin views | screen shown (30 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) | 167 s |
| TelegramX | fdroid | Jetpack Compose | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) | 81 s |
| Termux | fdroid | Java/Kotlin views | screen shown (87 views), errors logged | smooth (full relayout 0.2 ms, 8 views; one change 0.18 ms, 32 views) | 32 s |
| Thunderbird | fdroid | Jetpack Compose | screen shown (84 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) | 62 s |
| TorBrowser | special | Jetpack Compose | screen shown (51 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) | 117 s |
| Trackbook | fdroid | Java/Kotlin views | screen shown (23 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 57 s |
| TrailSense | fdroid | Java/Kotlin views | screen shown (29 views), clean | smooth (full relayout 0.4 ms, 17 views; one change 0.38 ms, 13 views) | 40 s |
| Transistor | fdroid | Jetpack Compose | screen shown (39 views), clean | smooth (full relayout 1.6 ms, 30 views; one change 0.44 ms, 14 views) | 40 s |
| Transportr | fdroid | Java/Kotlin views | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) | 53 s |
| Tusky | fdroid | Jetpack Compose | screen shown (23 views), clean | smooth (full relayout 0.2 ms, 33 views; one change 0.23 ms, 28 views) | 57 s |
| Tuta | fdroid | Java/Kotlin views | screen shown (21 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 39 s |
| Tuxpaint | fdroid | native-cpp | other engine (not this runtime) |  | 124 s |
| Ultrasonic | fdroid | Java/Kotlin views | screen shown (87 views), errors logged | smooth (full relayout 1.6 ms, 115 views; one change 0.29 ms, 13 views) | 62 s |
| Unciv | fdroid | libgdx | other engine (not this runtime) |  | 3 s |
| UnexpectedKeyboard | fdroid | Java/Kotlin views | screen shown (49 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.05 ms, 8 views) | 25 s |
| VLC | fdroid | Java/Kotlin views | headless didn't run | ? | 135 s |
| Vespucci | fdroid | Java/Kotlin views | screen shown (40 views), errors logged | main thread stalls while idle (1) | 65 s |
| Vivaldi | page | Java/Kotlin views | ? | ? | 72 s |
| Voice | fdroid | Jetpack Compose | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) | 61 s |
| Wallabag | fdroid | Java/Kotlin views | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 6 views) | 45 s |
| Wallflow | fdroid | Jetpack Compose | screen shown (48 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) | 61 s |
| WhatsApp | url | Jetpack Compose | screen shown (65 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.07 ms, 9 views) | 462 s |
| WiFiAnalyzer | fdroid | Java/Kotlin views | screen shown (56 views), errors logged | smooth (full relayout 0 ms, 8 views; one change 0.03 ms, 6 views) | 48 s |
| Wikipedia | fdroid | Jetpack Compose | screen shown (62 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.06 ms, 8 views) | 95 s |
| Wire | gh | Jetpack Compose | screen shown (60 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.02 ms, 3 views) | 112 s |
| Zoom | url | rn | other engine (not this runtime) |  | 16 s |
| ntfy | fdroid | Jetpack Compose | screen shown (32 views), clean | smooth (full relayout 0.5 ms, 20 views; one change 0.19 ms, 11 views) | 72 s |
| openHAB | fdroid | Java/Kotlin views | screen shown (48 views), errors logged | smooth (full relayout 0.9 ms, 30 views; one change 0.49 ms, 10 views) | 42 s |
| openScale | fdroid | Jetpack Compose | screen shown (60 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 6 views) | 80 s |
| ownCloud | fdroid | Java/Kotlin views | screen shown (16 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) | 57 s |
| v2rayNG | gh | gomobile | other engine (not this runtime) |  | 2 s |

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
| AdAway | src=fdroid:org.adaway | 98.6% | headless didn't run | ? |
| Aegis | src=fdroid:com.beemdevelopment.aegis | 98.0% | screen shown (27 views), clean | smooth (full relayout 0.5 ms, 20 views; one change 0.44 ms, 14 views) |
| AmazeFiles | src=fdroid:com.amaze.filemanager | 98.9% | screen shown (38 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| Amethyst | src=fdroid:com.vitorpamplona.amethyst | 93.5% | screen shown (24 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| AnkiDroid | src=fdroid:com.ichi2.anki | 98.4% | screen shown (49 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) |
| AntennaPod | src=fdroid:de.danoeh.antennapod | 98.7% | screen shown (81 views), clean | smooth (full relayout 0.9 ms, 119 views; one change 0.1 ms, 11 views) |
| AnyMemo | src=fdroid:org.liberty.android.fantastischmemo | 98.4% | screen shown (80 views), clean | smooth (full relayout 0.7 ms, 101 views; one change 0.24 ms, 17 views) |
| AppManager | src=fdroid:io.github.muntashirakon.AppManager | 98.1% | screen shown (91 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 4 views) |
| AudioRecorder | src=fdroid:com.dimowner.audiorecorder | 96.9% | screen shown (11 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.08 ms, 6 views) |
| AuroraStore | src=fdroid:com.aurora.store | 98.4% | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.05 ms, 6 views) |
| Auxio | src=fdroid:org.oxycblt.auxio | 98.7% | screen shown (106 views), errors logged | smooth (full relayout 0.7 ms, 49 views; one change 0.2 ms, 12 views) |
| BinaryEye | src=fdroid:de.markusfisch.android.binaryeye | 96.7% | screen shown (25 views), clean | smooth (full relayout 0.2 ms, 25 views; one change 0.17 ms, 25 views) |
| Bitwarden | src=gh:bitwarden/android:com.x8bit.bitwarden.apk | 95.0% | screen shown (91 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 6 views) |
| BitwardenAuth | src=gh:bitwarden/android:com.bitwarden.authenticator.apk | 95.7% | screen shown (65 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.08 ms, 8 views) |
| Brave | src=gh:brave/brave-browser:*arm64*.apk | 97.7% | crashed, nothing on screen | smooth (full relayout 0 ms, 1 views; one change 0.01 ms, 1 views) |
| BreezyWeather | src=fdroid:org.breezyweather | 98.2% | screen shown (40 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| Briar | src=fdroid:org.briarproject.briar.android | 98.5% | screen shown (64 views), errors logged | smooth (full relayout 1.3 ms, 70 views; one change 0.85 ms, 31 views) |
| CPUInfo | src=fdroid:com.kgurgul.cpuinfo | 96.8% | screen shown (52 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 6 views) |
| Catima | src=fdroid:me.hackerchick.catima | 98.5% | screen shown (22 views), clean | smooth (full relayout 0.2 ms, 18 views; one change 0.14 ms, 11 views) |
| ConnectBot | src=fdroid:org.connectbot | 97.3% | screen shown (13 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.09 ms, 8 views) |
| Conversations | src=fdroid:eu.siacs.conversations | ? | prep failed | ? |
| Cromite | src=gh:uazo/cromite:arm64_ChromePublic.apk | 97.6% | crashed, nothing on screen | smooth (full relayout 0 ms, 1 views; one change 0 ms, 1 views) |
| Currency | src=fdroid:org.billthefarmer.currency | 99.3% | screen shown (95 views), clean | smooth (full relayout 0.1 ms, 24 views; one change 0.05 ms, 15 views) |
| DAVx5 | src=fdroid:at.bitfire.davdroid | 94.8% | screen shown (396 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 7 views) |
| DeltaChat | src=fdroid:com.b44t.messenger | 98.0% | headless didn't run | ? |
| Diary | src=fdroid:org.billthefarmer.diary | 96.1% | screen shown (335 views), clean | smooth (full relayout 0.1 ms, 18 views; one change 0.03 ms, 8 views) |
| Droidify | src=fdroid:com.looker.droidify | 97.4% | screen shown (99 views), errors logged | smooth (full relayout 0.4 ms, 44 views; one change 0.2 ms, 26 views) |
| DuckDuckGo | src=fdroid:com.duckduckgo.mobile.android | 98.5% | screen shown (96 views), errors logged | smooth (full relayout 0.7 ms, 16 views; one change 0.61 ms, 12 views) |
| EVMap | src=fdroid:net.vonforst.evmap | 98.5% | screen shown (102 views), errors logged | smooth (full relayout 0.8 ms, 43 views; one change 0.49 ms, 13 views) |
| Editor | src=fdroid:org.billthefarmer.editor | 98.6% | screen shown (16 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.05 ms, 11 views) |
| ElementX | src=fdroid:io.element.android.x | 94.7% | screen shown (29 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| EscapePod | src=fdroid:org.y20k.escapepod | 98.1% | screen shown (62 views), errors logged | smooth (full relayout 0.9 ms, 29 views; one change 0.46 ms, 15 views) |
| Etar | src=fdroid:ws.xsoh.etar | 98.0% | screen shown (20 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| FDroid | src=fdroid:org.fdroid.fdroid | 97.6% | screen shown (93 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.07 ms, 8 views) |
| FairEmail | src=fdroid:eu.faircode.email | 98.6% | screen shown (54 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.01 ms, 2 views) |
| Fedilab | src=fdroid:fr.gouv.etalab.mastodon | 98.7% | screen shown (23 views), clean | smooth (full relayout 0.6 ms, 21 views; one change 0.51 ms, 14 views) |
| Fennec | src=fdroid:org.mozilla.fennec_fdroid | 97.9% | screen shown (85 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Firefox | src=special:firefox | 97.8% | screen shown (78 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| FirefoxFocus | src=special:focus | 98.0% | screen shown (53 views), errors logged | smooth (full relayout 0.2 ms, 10 views; one change 0.2 ms, 8 views) |
| FlorisBoard | src=fdroid:dev.patrickgold.florisboard | 95.3% | screen shown (39 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) |
| FossifyCalc | src=fdroid:org.fossify.math | 98.5% | screen shown (68 views), clean | smooth (full relayout 0.3 ms, 177 views; one change 0.15 ms, 11 views) |
| FossifyCalendar | src=fdroid:org.fossify.calendar | 98.3% | screen shown (278 views), clean | smooth (full relayout 0.8 ms, 295 views; one change 0.43 ms, 99 views) |
| FossifyCamera | src=fdroid:org.fossify.camera | 97.3% | screen shown (25 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.04 ms, 4 views) |
| FossifyClock | src=fdroid:org.fossify.clock | 98.5% | screen shown (84 views), errors logged | smooth (full relayout 1.2 ms, 88 views; one change 0.31 ms, 60 views) |
| FossifyContacts | src=fdroid:org.fossify.contacts | 98.3% | screen shown (90 views), errors logged | smooth (full relayout 0.8 ms, 89 views; one change 0.35 ms, 14 views) |
| FossifyFiles | src=fdroid:org.fossify.filemanager | 98.2% | screen shown (157 views), errors logged | smooth (full relayout 1.3 ms, 143 views; one change 0.6 ms, 18 views) |
| FossifyGallery | src=fdroid:org.fossify.gallery | 98.3% | screen shown (32 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.13 ms, 13 views) |
| FossifyKeyboard | src=fdroid:org.fossify.keyboard | 98.4% | screen shown (66 views), errors logged | smooth (full relayout 0.6 ms, 60 views; one change 0.13 ms, 16 views) |
| FossifyMessages | src=fdroid:org.fossify.messages | 98.1% | screen shown (36 views), errors logged | smooth (full relayout 0.4 ms, 25 views; one change 0.22 ms, 13 views) |
| FossifyMusic | src=fdroid:org.fossify.musicplayer | 98.2% | screen shown (70 views), clean | smooth (full relayout 1.4 ms, 157 views; one change 0.96 ms, 74 views) |
| FossifyNotes | src=fdroid:org.fossify.notes | 98.4% | screen shown (76 views), errors logged | smooth (full relayout 0.2 ms, 16 views; one change 0.17 ms, 11 views) |
| FossifyPaint | src=fdroid:org.fossify.paint | 98.6% | screen shown (55 views), errors logged | smooth (full relayout 0.4 ms, 29 views; one change 0.21 ms, 11 views) |
| FossifyPhone | src=fdroid:org.fossify.phone | 98.4% | screen shown (48 views), errors logged | smooth (full relayout 0.5 ms, 24 views; one change 0.24 ms, 13 views) |
| FossifyRecorder | src=fdroid:org.fossify.voicerecorder | 98.3% | screen shown (47 views), errors logged | smooth (full relayout 0.3 ms, 21 views; one change 0.22 ms, 13 views) |
| GPSLogger | src=fdroid:com.mendhak.gpslogger | 98.7% | screen shown (105 views), errors logged | relayouts every frame while idle (62/s) |
| Gadgetbridge | src=fdroid:nodomain.freeyourgadget.gadgetbridge | 97.1% | screen shown (46 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 6 views) |
| GitNex | src=fdroid:org.mian.gitnex | 99.0% | screen shown (67 views), clean | smooth (full relayout 0.7 ms, 112 views; one change 0.66 ms, 110 views) |
| Gotify | src=fdroid:com.github.gotify | 97.9% | screen shown (19 views), clean | smooth (full relayout 1.2 ms, 21 views; one change 1.28 ms, 19 views) |
| Gramophone | src=izzy:org.akanework.gramophone | 98.1% | screen shown (44 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 6 views) |
| HeliBoard | src=fdroid:helium314.keyboard | 96.5% | screen shown (35 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 4 views) |
| HomeAssistant | src=fdroid:io.homeassistant.companion.android.minimal | 96.6% | screen shown (30 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 6 views) |
| InnerTune | src=izzy:com.zionhuang.music | 97.9% | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| Jami | src=fdroid:cx.ring | 97.2% | screen shown (45 views), errors logged | smooth (full relayout 0.1 ms, 13 views; one change 0.09 ms, 12 views) |
| Jellyfin | src=fdroid:org.jellyfin.mobile | 97.7% | screen shown (33 views), clean | smooth (full relayout 0.2 ms, 29 views; one change 0.07 ms, 14 views) |
| Jerboa | src=fdroid:com.jerboa | 97.5% | screen shown (79 views), errors logged | smooth (full relayout 0.1 ms, 18 views; one change 0.04 ms, 8 views) |
| K9Mail | src=fdroid:com.fsck.k9 | 97.7% | headless didn't run | ? |
| KDEConnect | src=fdroid:org.kde.kdeconnect_tp | 97.7% | screen shown (33 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| KISS | src=fdroid:fr.neamar.kiss | 97.7% | screen shown (30 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| KOReader | src=fdroid:org.koreader.launcher.fdroid | 97.8% | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| KeePassDX | src=fdroid:com.kunzisoft.keepass.libre | 98.1% | screen shown (43 views), errors logged | smooth (full relayout 0.8 ms, 25 views; one change 0.4 ms, 14 views) |
| KeyMapper | src=fdroid:io.github.sds100.keymapper | 97.9% | screen shown (54 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) |
| KeyguardBW | src=gh:AChep/keyguard-app:*.apk | 94.9% | screen shown (22 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 3 views) |
| Lawnchair | src=gh:LawnchairLauncher/lawnchair:*.apk | 99.2% | screen shown (21 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| LibreOfficeViewer | src=fdroid:org.documentfoundation.libreoffice | 98.4% | screen shown (23 views), clean | smooth (full relayout 1 ms, 32 views; one change 0.5 ms, 11 views) |
| LibreTorrent | src=fdroid:org.proninyaroslav.libretorrent | 98.9% | screen shown (73 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| LibreTube | src=fdroid:com.github.libretube | 98.7% | screen shown (55 views), clean | smooth (full relayout 1.4 ms, 50 views; one change 1.04 ms, 13 views) |
| Librera | src=fdroid:com.foobnix.pro.pdf.reader | 98.5% | screen shown (41 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.03 ms, 2 views) |
| Lightning | src=fdroid:acr.browser.lightning | 98.3% | screen shown (22 views), errors logged | smooth (full relayout 0.1 ms, 5 views; one change 0.05 ms, 4 views) |
| Linphone | src=fdroid:org.linphone | 99.0% | screen shown (31 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.03 ms, 2 views) |
| LoopHabits | src=fdroid:org.isoron.uhabits | 98.8% | screen shown (34 views), clean | smooth (full relayout 1.3 ms, 26 views; one change 0.67 ms, 10 views) |
| MALP | src=fdroid:org.gateshipone.malp | 98.5% | screen shown (33 views), errors logged | smooth (full relayout 1.1 ms, 63 views; one change 0.33 ms, 12 views) |
| Markor | src=fdroid:net.gsantner.markor | 98.0% | screen shown (34 views), clean | smooth (full relayout 1.2 ms, 29 views; one change 0.68 ms, 10 views) |
| Mastodon | src=fdroid:org.joinmastodon.android | 99.0% | screen shown (36 views), clean | smooth (full relayout 0.2 ms, 41 views; one change 0.19 ms, 24 views) |
| MaterialFiles | src=fdroid:me.zhanghai.android.files | 98.2% | screen shown (19 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| Mindustry | src=fdroid:io.anuke.mindustry | 98.2% | screen shown (25 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.02 ms, 2 views) |
| MoneyManagerEx | src=fdroid:com.money.manager.ex | 99.1% | screen shown (39 views), errors logged | smooth (full relayout 0.1 ms, 14 views; one change 0.09 ms, 11 views) |
| Moonlight | src=fdroid:com.limelight | 93.3% | screen shown (5 views), clean | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 5 views) |
| MuPDF | src=fdroid:com.artifex.mupdf.viewer.app | 97.6% | screen shown (41 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.04 ms, 3 views) |
| Mullvad | src=fdroid:net.mullvad.mullvadvpn | 96.4% | screen shown (9 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.07 ms, 6 views) |
| MyExpenses | src=fdroid:org.totschnig.myexpenses | 98.3% | headless didn't run | ? |
| NeoBackup | src=fdroid:com.machiav3lli.backup | 98.1% | screen shown (34 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.04 ms, 5 views) |
| NeoStore | src=fdroid:com.machiav3lli.fdroid | 97.0% | screen shown (21 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| NetGuard | src=fdroid:eu.faircode.netguard | 97.1% | headless didn't run | ? |
| NewPipe | src=fdroid:org.schabi.newpipe | 98.2% | screen shown (173 views), clean | smooth (full relayout 5.6 ms, 193 views; one change 0.84 ms, 15 views) |
| NextPlayer | src=fdroid:dev.anilbeesetti.nextplayer | 97.3% | screen shown (38 views), errors logged | smooth (full relayout 0.1 ms, 7 views; one change 0.07 ms, 6 views) |
| Nextcloud | src=fdroid:com.nextcloud.client | 97.5% | screen shown (71 views), errors logged | smooth (full relayout 0.2 ms, 13 views; one change 0.19 ms, 8 views) |
| NextcloudNotes | src=fdroid:it.niedermann.owncloud.notes | 98.0% | screen shown (14 views), clean | smooth (full relayout 0.1 ms, 19 views; one change 0.11 ms, 19 views) |
| NextcloudTalk | src=fdroid:com.nextcloud.talk2 | 97.2% | screen shown (100 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) |
| Noice | src=fdroid:com.github.ashutoshgngwr.noice | 98.7% | screen shown (97 views), errors logged | smooth (full relayout 1.1 ms, 32 views; one change 0.59 ms, 10 views) |
| Notally | src=fdroid:com.omgodse.notally | 98.5% | screen shown (26 views), clean | smooth (full relayout 0.6 ms, 49 views; one change 0.1 ms, 11 views) |
| Notes | src=fdroid:org.billthefarmer.notes | 96.1% | screen shown (23 views), clean | smooth (full relayout 0.1 ms, 17 views; one change 0.03 ms, 8 views) |
| Odyssey | src=fdroid:org.gateshipone.odyssey | 98.4% | screen shown (33 views), errors logged | smooth (full relayout 0.9 ms, 50 views; one change 0.31 ms, 12 views) |
| Oeffi | src=fdroid:de.schildbach.oeffi | 98.8% | screen shown (57 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.04 ms, 4 views) |
| Olauncher | src=fdroid:app.olauncher | 98.4% | headless didn't run | ? |
| OpenCamera | src=fdroid:net.sourceforge.opencamera | 94.0% | screen shown (37 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.16 ms, 7 views) |
| OpenKeychain | src=fdroid:org.sufficientlysecure.keychain | 98.6% | screen shown (35 views), clean | smooth (full relayout 0.3 ms, 22 views; one change 0.17 ms, 12 views) |
| OpenSudoku | src=fdroid:org.moire.opensudoku | 96.6% | screen shown (107 views), clean | smooth (full relayout 0.3 ms, 15 views; one change 0.28 ms, 10 views) |
| OpenTracks | src=fdroid:de.dennisguse.opentracks | 97.1% | screen shown (21 views), clean | smooth (full relayout 0.1 ms, 14 views; one change 0.11 ms, 12 views) |
| OpenVPN | src=fdroid:de.blinkt.openvpn | 98.2% | screen shown (43 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |
| OrganicMaps | src=fdroid:app.organicmaps | 98.9% | screen shown (37 views), errors logged | smooth (full relayout 0.1 ms, 13 views; one change 0.13 ms, 9 views) |
| OuterTune | src=izzy:com.dd3boh.outertune | 97.5% | screen shown (32 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 6 views) |
| PCAPdroid | src=fdroid:com.emanuelef.remote_capture | 98.8% | screen shown (59 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 6 views) |
| PFDicer | src=fdroid:org.secuso.privacyfriendlydicer | 98.7% | screen shown (17 views), clean | smooth (full relayout 0.1 ms, 15 views; one change 0.08 ms, 10 views) |
| PFNotes | src=fdroid:org.secuso.privacyfriendlynotes | 98.4% | screen shown (37 views), clean | smooth (full relayout 0.3 ms, 25 views; one change 0.14 ms, 11 views) |
| PFSudoku | src=fdroid:org.secuso.privacyfriendlysudoku | 98.3% | screen shown (42 views), clean | smooth (full relayout 0.2 ms, 28 views; one change 0.08 ms, 12 views) |
| PFTodo | src=fdroid:org.secuso.privacyfriendlytodolist | 98.4% | screen shown (41 views), clean | smooth (full relayout 0.4 ms, 25 views; one change 0.3 ms, 10 views) |
| Pachli | src=fdroid:app.pachli | 98.1% | screen shown (23 views), errors logged | smooth (full relayout 0 ms, 2 views; one change 0.01 ms, 2 views) |
| PassAndroid | src=fdroid:org.ligi.passandroid | 98.8% | screen shown (39 views), clean | smooth (full relayout 0.9 ms, 54 views; one change 0.32 ms, 13 views) |
| PixelDroid | src=fdroid:org.pixeldroid.app | 98.3% | screen shown (19 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.02 ms, 4 views) |
| PrivacyBrowser | src=fdroid:com.stoutner.privacybrowser.standard | 98.6% | screen shown (32 views), errors logged | smooth (full relayout 0.6 ms, 78 views; one change 0.15 ms, 18 views) |
| QuickDic | src=fdroid:de.reimardoeffinger.quickdic | 98.1% | screen shown (56 views), errors logged | smooth (full relayout 0.2 ms, 21 views; one change 0.16 ms, 16 views) |
| Quillpad | src=fdroid:io.github.quillpad | 98.4% | screen shown (13 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) |
| RadioDroid | src=fdroid:net.programmierecke.radiodroid2 | ? | prep failed | ? |
| ReadYou | src=fdroid:me.ash.reader | 97.9% | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.07 ms, 8 views) |
| RedReader | src=fdroid:org.quantumbadger.redreader | 98.3% | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| SDMaidSE | src=izzy:eu.darken.sdmse | 96.2% | screen shown (98 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| SGTPuzzles | src=fdroid:name.boyle.chris.sgtpuzzles | 98.6% | headless didn't run | ? |
| Seafile | src=fdroid:com.seafile.seadroid2 | 98.7% | screen shown (50 views), errors logged | smooth (full relayout 0.1 ms, 11 views; one change 0.05 ms, 8 views) |
| Seal | src=fdroid:com.junkfood.seal | 98.4% | screen shown (42 views), errors logged | smooth (full relayout 0.1 ms, 10 views; one change 0.09 ms, 8 views) |
| Session | src=gh:session-foundation/session-android:*arm64*.apk | 97.6% | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| ShaderEditor | src=fdroid:de.markusfisch.android.shadereditor | 97.4% | screen shown (53 views), clean | smooth (full relayout 0.3 ms, 29 views; one change 0.14 ms, 17 views) |
| Shadowsocks | src=gh:shadowsocks/shadowsocks-android:*arm64-v8a*.apk | 97.9% | screen shown (95 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Shizuku | src=gh:RikkaApps/Shizuku:*.apk | 98.6% | screen shown (19 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |
| Signal | src=special:signal | 97.6% | screen shown (61 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) |
| SimpleKeyboard | src=fdroid:rkr.simplekeyboard.inputmethod | 90.6% | screen shown (21 views), errors logged | smooth (full relayout 0.1 ms, 8 views; one change 0.05 ms, 5 views) |
| SimpleX | src=gh:simplex-chat/simplex-chat:simplex-aarch64.apk | 96.7% | headless didn't run | ? |
| Solitaire | src=fdroid:de.tobiasbielefeld.solitaire | 98.7% | screen shown (22 views), clean | smooth (full relayout 0.3 ms, 87 views; one change 0.06 ms, 24 views) |
| StocksWidget | src=fdroid:com.github.premnirmal.tickerwidget | 97.0% | screen shown (210 views), clean | smooth (full relayout 0.1 ms, 12 views; one change 0.11 ms, 7 views) |
| StreetComplete | src=fdroid:de.westnordost.streetcomplete | 96.9% | headless didn't run | ? |
| Suntimes | src=fdroid:com.forrestguice.suntimeswidget | 98.5% | screen shown (57 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.03 ms, 6 views) |
| SwiFTP | src=fdroid:be.ppareit.swiftp_free | 98.4% | screen shown (74 views), clean | smooth (full relayout 0.5 ms, 77 views; one change 0.29 ms, 21 views) |
| Tasks | src=fdroid:org.tasks | 98.2% | screen shown (86 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) |
| Telegram | src=url:https://telegram.org/dl/android/apk | 99.4% | screen shown (30 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) |
| TelegramX | src=fdroid:org.thunderdog.challegram | 98.0% | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.03 ms, 4 views) |
| Termux | src=fdroid:com.termux | 98.3% | screen shown (87 views), errors logged | smooth (full relayout 0.2 ms, 8 views; one change 0.18 ms, 32 views) |
| Thunderbird | src=fdroid:net.thunderbird.android | 97.7% | screen shown (84 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.03 ms, 4 views) |
| TorBrowser | src=special:torbrowser | 98.3% | screen shown (51 views), errors logged | smooth (full relayout 0 ms, 3 views; one change 0.02 ms, 2 views) |
| Trackbook | src=fdroid:org.y20k.trackbook | 98.8% | screen shown (23 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |
| TrailSense | src=fdroid:com.kylecorry.trail_sense | 97.7% | screen shown (29 views), clean | smooth (full relayout 0.4 ms, 17 views; one change 0.38 ms, 13 views) |
| Transistor | src=fdroid:org.y20k.transistor | 98.1% | screen shown (39 views), clean | smooth (full relayout 1.6 ms, 30 views; one change 0.44 ms, 14 views) |
| Transportr | src=fdroid:de.grobox.liberario | 98.9% | screen shown (37 views), errors logged | smooth (full relayout 0 ms, 6 views; one change 0.02 ms, 4 views) |
| Tusky | src=fdroid:com.keylesspalace.tusky | 98.5% | screen shown (23 views), clean | smooth (full relayout 0.2 ms, 33 views; one change 0.23 ms, 28 views) |
| Tuta | src=fdroid:de.tutao.tutanota | 97.2% | screen shown (21 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |
| Ultrasonic | src=fdroid:org.moire.ultrasonic | 98.4% | screen shown (87 views), errors logged | smooth (full relayout 1.6 ms, 115 views; one change 0.29 ms, 13 views) |
| UnexpectedKeyboard | src=fdroid:juloo.keyboard2 | 90.9% | screen shown (49 views), clean | smooth (full relayout 0.2 ms, 27 views; one change 0.05 ms, 8 views) |
| VLC | src=fdroid:org.videolan.vlc | 98.6% | headless didn't run | ? |
| Vespucci | src=fdroid:de.blau.android | 98.7% | screen shown (40 views), errors logged | main thread stalls while idle (1) |
| Vivaldi | src=page:https://vivaldi.com/download/|https://downloads\.vivaldi\.com/stable/Vivaldi\.[0-9.]+_arm64-v8a\.apk | 97.7% | screen shown (4 views), errors logged | smooth (full relayout 0 ms, 4 views; one change 0.02 ms, 4 views) |
| Voice | src=fdroid:de.ph1b.audiobook | 96.5% | screen shown (54 views), clean | smooth (full relayout 0.1 ms, 8 views; one change 0.06 ms, 8 views) |
| Wallabag | src=fdroid:fr.gaulupeau.apps.InThePoche | 98.5% | screen shown (45 views), errors logged | smooth (full relayout 0 ms, 7 views; one change 0.02 ms, 6 views) |
| Wallflow | src=fdroid:com.ammar.wallflow | 97.3% | screen shown (48 views), clean | smooth (full relayout 0 ms, 6 views; one change 0.05 ms, 6 views) |
| WhatsApp | src=url:https://www.whatsapp.com/android/current/WhatsApp.apk | 98.8% | screen shown (65 views), errors logged | smooth (full relayout 0.2 ms, 19 views; one change 0.07 ms, 9 views) |
| WiFiAnalyzer | src=fdroid:com.vrem.wifianalyzer | 98.6% | screen shown (56 views), errors logged | smooth (full relayout 0 ms, 8 views; one change 0.03 ms, 6 views) |
| Wikipedia | src=fdroid:org.wikipedia | 98.4% | screen shown (62 views), errors logged | smooth (full relayout 0.1 ms, 9 views; one change 0.06 ms, 8 views) |
| Wire | src=gh:wireapp/wire-android:*.apk | 96.3% | screen shown (60 views), errors logged | smooth (full relayout 0.1 ms, 6 views; one change 0.02 ms, 3 views) |
| ntfy | src=fdroid:io.heckel.ntfy | 97.9% | screen shown (32 views), clean | smooth (full relayout 0.5 ms, 20 views; one change 0.19 ms, 11 views) |
| openHAB | src=fdroid:org.openhab.habdroid | 98.5% | screen shown (48 views), errors logged | smooth (full relayout 0.9 ms, 30 views; one change 0.49 ms, 10 views) |
| openScale | src=fdroid:com.health.openscale | 94.3% | screen shown (60 views), clean | smooth (full relayout 0.1 ms, 6 views; one change 0.05 ms, 6 views) |
| ownCloud | src=fdroid:com.owncloud.android | 98.7% | screen shown (16 views), errors logged | smooth (full relayout 0 ms, 5 views; one change 0.03 ms, 4 views) |

Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,
the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure
cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.


## What stops apps at launch (crashes, by apps hit)

- **4** StackOverflowError:   _(Brave, Cromite, Vivaldi, WiFiAnalyzer)_
- **4** UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(NextcloudTalk, Session, Signal, Wire)_
- **3** NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null  _(Auxio, KeyMapper, Signal)_
- **3** NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (in android.app.Activity.performCreate)  _(KeyMapper, PrivacyBrowser, ownCloud)_
- **3** UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(NextcloudTalk, Tuta, Wire)_
- **2** IncompatibleClassChangeError: class <app> cannot inherit from final class <app> (in android.app.Activity.performCreate)  _(Jerboa, Thunderbird)_
- **2** IncompatibleClassChangeError: class <app> cannot inherit from final class <app> (in lab.droid.Droid$5.run)  _(Tasks, Thunderbird)_
- **2** InflateException: Error inflating class <app>: android.content.res.Resources$NotFoundException: Resource ID #0x0 (in android.view.LayoutInflater.createView) <- Resources$NotFoundException: Resource ID #0x0  _(Gadgetbridge, Wikipedia)_
- **2** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.attach) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resou  _(Fennec, Firefox)_
- **2** NoSuchMethodError: 'void <app><init>(<app>)' (in lab.droid.Droid$5.run)  _(DAVx5, KDEConnect)_
- **2** NullPointerException:  (in android.app.Activity.performCreate)  _(FossifyCamera, FossifyPhone)_
- **2** NullPointerException: Cannot invoke "android.view.KeyCharacterMap.getKeyboardType()" because the return value of "android.view.KeyCharacterMap.load(int)" is null (in lab.droid.Droid.guard)  _(Nextcloud, Noice)_
- **2** NullPointerException: Cannot invoke "android.view.View.setOnCreateContextMenuListener(android.view.View$OnCreateContextMenuListener)" because "<parameter1>" is null (in android.app.Activity.registerForContextMenu)  _(MALP, Odyssey)_
- **2** NullPointerException: Cannot invoke "android.window.SplashScreen.setOnExitAnimationListener(android.window.SplashScreen$OnExitAnimationListener)" because the return value of "android (in android.app.Activity.performCreate)  _(OrganicMaps, PixelDroid)_
- **2** NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "<app>" is null (in android.content.ContentProvider.attachInfo)  _(Droidify, NeoStore)_
- **2** StackOverflowError:  (in android.content.Context.startActivity)  _(Cromite, Vivaldi)_
- **1** AbstractMethodError: Receiver class <app> does not define or inherit an implementation of the resolved method 'abstract void initialize()' of interface <app> (in lab.droid.headless.JdbcSql.open)  _(Tasks)_
- **1** AssertionError: Should not happen (in android.app.Activity.performCreate) <- IOException: Empty input  _(BreezyWeather)_
- **1** CertificateException: Could not parse certificate: java.io.IOException: Empty input (in lab.droid.Droid$5.run) <- IOException: Empty input  _(RedReader)_
- **1** ClassCastException: class android.app.Application cannot be cast to class ywc (android.app.Application and ywc are in unnamed module of loader 'app') (in android.app.Activity.performCreate)  _(KeyguardBW)_
- **1** ClassCastException: class android.os.Bundle cannot be cast to class android.media.MediaMetadata (android.os.Bundle and android.media.MediaMetadata are in unnamed module of loader ' (in android.media.MediaMetadata$1.createFromParcel)  _(Noice)_
- **1** Error: Must initialize with FileSystemProvider.installDefaultProvider() (in android.app.Activity.attach)  _(MaterialFiles)_
- **1** ExceptionInInitializerError:  (in android.app.Activity.performCreate) <- UninitializedPropertyAccessException: lateinit property androidAppContext has not been initialized  _(SimpleX)_
- **1** ExceptionInInitializerError:  (in android.content.ContentProvider.attachInfo) <- NullPointerException: Cannot invoke "android.net.Uri.buildUpon()" because "android.provider.CalendarContract$Calendars.CONTENT_URI" is null  _(MyExpenses)_
- **1** ExceptionInInitializerError:  (in lab.droid.Droid$5.run) <- InvocationTargetException:   _(AuroraStore)_
- **1** ExceptionInInitializerError:  (in lab.droid.Droid$5.run) <- NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)  _(LibreTorrent)_
- **1** ExceptionInInitializerError:  (in lab.droid.Droid$5.run) <- SecurityException: Unsafe  _(AuroraStore)_
- **1** ExceptionInInitializerError:  <- StartupException: lateinit property _application has not been initialized  _(Signal)_
- **1** HttpException: lateinit property preferences has not been initialized (in android.app.Activity.attach)  _(NeoStore)_
- **1** IllegalArgumentException: Crash handler service must run in a separate process (in android.app.Activity.performCreate)  _(FirefoxFocus)_
- **1** IllegalArgumentException: Crash handler service must run in a separate process (in lab.droid.Droid$5.run)  _(TorBrowser)_
- **1** IllegalStateException: Cannot perform this operation because the transaction has already been marked successful. (in android.database.sqlite.SQLiteDatabase.begin)  _(DuckDuckGo)_
- **1** IllegalStateException: Do you forget to initialize XLog? (in android.app.Activity.performCreate)  _(Seafile)_
- **1** IllegalStateException: Do you forget to initialize XLog? (in lab.droid.Droid$5.run)  _(Seafile)_
- **1** IllegalStateException: MediaStore returned no cursor for the video query  _(NextPlayer)_
- **1** IllegalStateException: Only one GeckoRuntime instance is allowed  _(FirefoxFocus)_
- **1** IllegalStateException: Only one GeckoRuntime instance is allowed (in android.app.Activity.attach)  _(TorBrowser)_
- **1** IllegalStateException: Only one GeckoRuntime instance is allowed (in android.view.ViewTreeObserver$2.run)  _(FirefoxFocus)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@17847a9c (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@1829f6d9 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@19115c4a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@1928392 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@196bccae (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@1a2fd878 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@1b492041 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@1c217bd7 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@1c521f54 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@1df4fe98 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2166496a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2229c0cb (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2267b7a4 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@22b6ea3a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@23bae3f7 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@244703b0 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@25453ac (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@25decf9d (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2791e15d (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2ae58871 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2b830aa3 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2c29bb54 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2cc0f388 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2d7eebd8 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@2f7da88 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@30362cd7 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@309408e5 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@3117d6d5 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@3143e3a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@36ecd0b0 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@38672310 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@38f3e0e8 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@3afd268a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@3dad7c2e (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@3dd5d7fb (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@3e6963cf (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@41259e41 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@415f7207 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@41d3c959 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@44081c9a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@44916be4 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@465b2972 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@480e2be0 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@495c34c2 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4acd3b7b (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4b048268 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4b3adb91 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4b5356d2 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4bcb109a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4caba8b (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4dd57323 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4e30c0cf (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@4fdb7953 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@502632c0 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@50f20c76 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5177d182 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@519fdc3d (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5339ab5 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@55c453d1 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5627ce97 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@57f19c1 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@587ac4cd (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@58ea604e (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@58f9b098 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5af9b6c7 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5b6ebc27 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5b7911c2 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5b81649c (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5bc97956 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5bca8889 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5e388e61 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5ee43452 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5f272100 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@5fd9502a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@61451f4f (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@622d1e9 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@623e89e2 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@62ab5e95 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@631f6149 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@63434f95 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6372c7cd (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@63be1654 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@66a34582 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6b44b330 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6c54c752 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6cad50df (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6d92d3d6 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6da1a4f3 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6eff369b (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@6f415ef8 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@70b86d72 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@7285b32e (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@72d6a7bc (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@72dbc41c (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@731422d7 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@733620b3 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@73e99f8e (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@754cc448 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@756a6f41 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@75ecfba2 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@77f39b40 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@79fa561b (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@7ae2e813 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@7b3b1bcd (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@7be8b7e7 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@7d11215a (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@7d386748 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@7e294752 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@b3482d3 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@bba61eb (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@bc841b9 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@e9bb094 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@f3a0731 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@f5ddcd3 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component <app>@feac8d3 (in android.app.Activity.performDestroy)  _(K9Mail)_
- **1** IllegalStateException: You need to call PushProcessor.install() on your Push instance from Application.onCreate().  _(Firefox)_
- **1** IllegalStateException: You need to use a Theme.AppCompat theme (or descendant) with this activity. (in android.app.Activity.performCreate)  _(NeoBackup)_
- **1** InaccessibleObjectException: Unable to make field private final byte[] java.lang.String.value accessible: module java.base does not "opens java.lang" to unnamed module @7137feef (in android.app.Application.lab$attach)  _(Vespucci)_
- **1** IncompatibleClassChangeError: class <app> cannot inherit from final class <app>  _(Thunderbird)_
- **1** InflateException: Error inflating class <app>: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_articles (in android.view.LayoutInflater.createView) <- Resources$NotFoundException: Drawable @drawable/ic_menu_articles  _(Wallabag)_
- **1** InflateException: Error inflating class <app>: android.content.res.Resources$NotFoundException: xml color/colorOnSurface is not a bundled XML file (in android.view.LayoutInflater.createView)  _(Jami)_
- **1** InflateException: Error inflating class <app>: android.content.res.Resources$NotFoundException: xml color/colorOnSurface is not a bundled XML file (in android.view.LayoutInflater.createView) <- Resources$NotFoundException: xml color/colorOnSurface is not a bundled XML file  _(Jami)_
- **1** InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class <app>: android.con (in android.view.LayoutInflater.createView) <- InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class <app>: android.content.res.Resources$N  _(Gramophone)_
- **1** InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class <app>: android.con (in android.view.LayoutInflater.createView) <- Resources$NotFoundException: Drawable @drawable/play_anim  _(Gramophone)_
- **1** InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class <app>: java.lang.IllegalStateException: Attempted to get ShapeAppearance from  (in android.view.LayoutInflater.createView) <- IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.  _(Auxio)_
- **1** InflateException: Error inflating class <app>: android.view.InflateException: Error inflating class <app>: java.lang.IllegalStateException: Attempted to get ShapeAppearance from  (in android.view.LayoutInflater.createView) <- v:   _(Auxio)_
- **1** InflateException: Error inflating class <app>: java.lang.IllegalArgumentException: Trying to set fast scroller without both required drawables. <app>{f667fe id 7f0a0218}, adapter (in android.view.LayoutInflater.createView) <- IllegalArgumentException: Trying to set fast scroller without both required drawables. <app>{f667fe id 7f0a0218}, adapter:null, layout:null, conte  _(AnkiDroid)_
- **1** InflateException: Error inflating class <app>: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background. (in android.view.LayoutInflater.createView) <- IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.  _(Auxio)_
- **1** InflateException: Error inflating class <app>: java.lang.NoSuchFieldError: SELECTED_STATE_SET (in android.view.LayoutInflater.createView) <- NoSuchFieldError: SELECTED_STATE_SET  _(OpenVPN)_
- **1** InflateException: Error inflating class <app>: java.lang.NoSuchMethodError: 'void <app>(boolean)' (in android.view.LayoutInflater.createView) <- NoSuchMethodError: 'void <app>(boolean)'  _(Oeffi)_
- **1** InflateException: Error inflating class <app>: java.lang.NullPointerException: Cannot read the array length because "<parameter1>[<local4>]" is null (in android.view.LayoutInflater.createView) <- NullPointerException: Cannot read the array length because "<parameter1>[<local4>]" is null  _(PCAPdroid)_
- **1** InflateException: Error inflating class <app>: java.lang.RuntimeException: Not implemented (in android.view.LayoutInflater.createView)  _(Briar)_
- **1** InflateException: Error inflating class <app>: java.lang.RuntimeException: Not implemented (in android.view.LayoutInflater.createView) <- RuntimeException: Not implemented  _(Briar)_
- **1** InflateException: Error inflating class ImageView: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file (in android.view.LayoutInflater.createViewFromTag)  _(EVMap)_
- **1** InflateException: Error inflating class ImageView: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file (in android.view.LayoutInflater.createViewFromTag) <- Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file  _(EVMap)_
- **1** InflateException: Error inflating class fragment: java.lang.NullPointerException: null cannot be cast to non-null type android.app.admin.DevicePolicyManager (in android.view.LayoutInflater.createViewFromTag) <- NullPointerException: null cannot be cast to non-null type android.app.admin.DevicePolicyManager  _(Olauncher)_
- **1** InflateException: xml/preferences_appearance <<app>>: Error inflating class <app> (in android.app.Activity.performCreate) <- NullPointerException: Cannot invoke "android.content.pm.LauncherApps.getApplicationInfo(String, int, android.os.UserHandle)" because the retur  _(KISS)_
- **1** InvocationTargetException:   _(Seal)_
- **1** InvocationTargetException:  (in android.app.Activity.performCreate) <- HttpException: lateinit property applicationScope has not been initialized  _(Seal)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.attach) <- ExceptionInInitializerError:   _(Firefox)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.attach) <- ExceptionInInitializerError: Exception java.lan  _(Fennec)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.performCreate) <- ExceptionInInitializerError: Exception java.lang.IncompatibleClassChangeError: class <app> cannot inherit from final class <app> [in thread "main"]  _(Tasks)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in android.app.Activity.performCreate) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resou  _(Bitwarden)_
- **1** NoClassDefFoundError: Could not initialize class <app> (in lab.droid.Droid$5.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/l  _(FairEmail)_
- **1** NoClassDefFoundError: Could not initialize class X3.D (in android.app.Activity.performCreate) <- ExceptionInInitializerError: Exception java.lang.NoSuchMethodError: 'D6.a <app>(java.lang.String)' [in thread "main"]  _(InnerTune)_
- **1** NoClassDefFoundError: Could not initialize class j$.util.DesugarCollections (in lab.droid.Droid$5.run) <- ExceptionInInitializerError: Exception java.lang.reflect.InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collectio  _(Shadowsocks)_
- **1** NoClassDefFoundError: Could not initialize class q6 (in android.app.Activity.attach) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/  _(Librera)_
- **1** NoSuchFieldError: unsafe (in lab.droid.Droid$5.run)  _(NeoStore)_
- **1** NoSuchMethodError: '<app> <app>(int, int, <app>)' (in android.content.ContentProvider.attachInfo)  _(NeoStore)_
- **1** NoSuchMethodError: 'D6.a <app>(java.lang.String)' (in lab.droid.Droid$5.run)  _(InnerTune)_
- **1** NoSuchMethodError: 'int android.os.UserHandle.myUserId()' (in android.app.Application.lab$attach)  _(AppManager)_
- **1** NoSuchMethodError: 'java.lang.Object <app>(android.content.Context, java.lang.Class)' (in android.app.Activity.performCreate)  _(ElementX)_
- **1** NoSuchMethodError: 'java.util.concurrent.CompletableFuture java.util.concurrent.CompletableFuture.whenComplete(lab.j8.function.BiConsumer)'  _(Oeffi)_
- **1** NoSuchMethodError: 'java.util.concurrent.CompletableFuture java.util.concurrent.CompletableFuture.whenComplete(lab.j8.function.BiConsumer)' (in android.app.Activity.performCreate)  _(Oeffi)_
- **1** NoSuchMethodError: 'okhttp3.Headers <app>(java.lang.String[])' (in lab.droid.Droid$5.run)  _(Jerboa)_
- **1** NoSuchMethodError: 'void <app>(android.content.Context, <app>)' (in lab.droid.Droid$5.run)  _(AmazeFiles)_
- **1** NoSuchMethodError: 'void <app>(android.view.Window, boolean)' (in android.app.Activity.performCreate)  _(KDEConnect)_
- **1** NoSuchMethodError: 'void <app>(boolean)' (in android.app.Activity.performCreate)  _(OpenCamera)_
- **1** NoSuchMethodError: 'void <app>(java.lang.AutoCloseable, java.lang.Throwable)' (in android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked)  _(NeoStore)_
- **1** NoSuchMethodError: 'void <app>(java.lang.String)' (in android.content.ContentProvider.attachInfo)  _(KDEConnect)_
- **1** NoSuchMethodError: 'void <app><init>(android.content.Context)'  _(DAVx5)_
- **1** NoSuchMethodError: 'void <app><init>(android.content.Context)' (in android.view.View.lab$attach)  _(DAVx5)_
- **1** NoSuchMethodError: 'void <app><init>(android.content.Context)' (in android.view.View.measure)  _(DAVx5)_
- **1** NoSuchMethodError: 'void <app><init>(lab.r8.java_slang_sObject)' (in android.content.ContentProvider.attachInfo)  _(ElementX)_
- **1** NullPointerException:   _(FossifyContacts)_
- **1** NullPointerException: Cannot assign field "width" because "<local8>" is null (in android.app.Activity.performCreate)  _(MoneyManagerEx)_
- **1** NullPointerException: Cannot invoke "<app>()" because "android.app.Activity.getApplication().utilsProvider" is null (in android.app.Activity.performCreate)  _(AmazeFiles)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null  _(EscapePod)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null (in android.app.Activity.performCreate)  _(FossifyRecorder)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (in android.view.ViewTreeObserver$2.run)  _(Auxio)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (in lab.droid.Droid$5.run)  _(KeyMapper)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null  _(SDMaidSE)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null (in android.app.Activity.performCreate)  _(SDMaidSE)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null (in lab.droid.Droid$5.run)  _(SDMaidSE)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local4>" is null (in android.app.Activity.performCreate)  _(HeliBoard)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local5>" is null (in android.os.Handler$Task.run)  _(FossifyMessages)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local5>" is null (in lab.droid.Droid.guard)  _(Ultrasonic)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null (in android.widget.AbsListView.lab$fillItems)  _(QuickDic)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null (in lab.droid.Droid$5.run)  _(HeliBoard)_
- **1** NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null  _(FossifyFiles)_
- **1** NullPointerException: Cannot invoke "android.app.ActivityOptions.setShareIdentityEnabled(boolean)" because "<local2>" is null (in android.os.Handler$Task.run)  _(WhatsApp)_
- **1** NullPointerException: Cannot invoke "android.app.WallpaperManager.getWallpaperColors(int)" because "<parameter1>" is null  _(ReadYou)_
- **1** NullPointerException: Cannot invoke "android.app.WallpaperManager.getWallpaperColors(int)" because "<parameter1>" is null (in android.app.Activity.performCreate)  _(ReadYou)_
- **1** NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null (in android.app.Activity.performCreate)  _(Shizuku)_
- **1** NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null (in android.app.Activity.performCreate) <- SecurityException: Unsafe  _(Shizuku)_
- **1** NullPointerException: Cannot invoke "android.content.pm.LauncherApps.registerCallback(android.content.pm.LauncherApps$Callback)" because "this.mLauncherApps" is null (in android.app.Activity.performCreate)  _(Lawnchair)_
- **1** NullPointerException: Cannot invoke "android.content.res.Resources.getString(int)" because "<app>" is null (in android.app.Activity.performCreate)  _(RedReader)_
- **1** NullPointerException: Cannot invoke "android.graphics.drawable.Drawable.mutate()" because the return value of "android.view.View.getBackground()" is null (in android.app.Activity.performCreate)  _(DuckDuckGo)_
- **1** NullPointerException: Cannot invoke "android.media.SoundPool.load(android.content.Context, int, int)" because "<local1>" is null (in android.app.Activity.performResume)  _(Termux)_
- **1** NullPointerException: Cannot invoke "android.net.Uri.getScheme()" because "<parameter1>" is null (in android.content.ContentResolver.query)  _(Etar)_
- **1** NullPointerException: Cannot invoke "android.net.Uri.toString()" because "android.provider.CalendarContract$Events.CONTENT_URI" is null (in android.app.Activity.attach)  _(Suntimes)_
- **1** NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null (in android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked)  _(FossifyClock)_
- **1** NullPointerException: Cannot invoke "android.view.View.getParent()" because the return value of "android.app.ListActivity.getListView()" is null (in android.app.Activity.performCreate)  _(SimpleKeyboard)_
- **1** NullPointerException: Cannot invoke "android.view.View.setOnClickListener(android.view.View$OnClickListener)" because the return value of "android.view.View.findViewById(int)" is nul  _(GPSLogger)_
- **1** NullPointerException: Cannot invoke "android.view.View.setOnClickListener(android.view.View$OnClickListener)" because the return value of "android.view.View.findViewById(int)" is nul (in android.app.Activity.performResume)  _(GPSLogger)_
- **1** NullPointerException: Cannot invoke "android.view.View.setOnClickListener(android.view.View$OnClickListener)" because the return value of "android.view.View.findViewById(int)" is nul (in android.os.Handler$Task.run)  _(GPSLogger)_
- **1** NullPointerException: Cannot invoke "android.window.SplashScreen.setOnExitAnimationListener(android.window.SplashScreen$OnExitAnimationListener)" because "<parameter1>" is null (in android.app.Activity.performCreate)  _(HomeAssistant)_
- **1** NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "ak5.b" is null (in android.content.ContentProvider.attachInfo)  _(KeyMapper)_
- **1** NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "py7.getService" is null (in android.content.ContentProvider.attachInfo) <- SecurityException: Unsafe  _(AuroraStore)_
- **1** NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "we3.b" is null (in android.content.ContentProvider.attachInfo)  _(MaterialFiles)_
- **1** NullPointerException: Cannot read field "width" because "<parameter1>" is null  _(Termux)_
- **1** NullPointerException: Cannot read field "width" because "<parameter1>" is null (in android.view.ViewGroup$LayoutParams.<init>)  _(Termux)_
- **1** NullPointerException: Cannot read field "width" because "<parameter1>" is null (in android.view.ViewGroup$LayoutParams.<init>) <- IOException: error=2, No such file or directory  _(Termux)_
- **1** NullPointerException: findDrawableByLayerId(...) must not be null (in android.app.Activity.performResume)  _(FossifyKeyboard)_
- **1** NullPointerException: getProgressDrawable(...) must not be null (in android.app.Activity.performResume)  _(FossifyPaint)_
- **1** NullPointerException: null cannot be cast to non-null type android.app.AppOpsManager (in lab.droid.Droid$5.run)  _(openHAB)_
- **1** NullPointerException: reflect failed. (in android.content.ContentProvider.attachInfo)  _(Seafile)_
- **1** OutOfMemoryError: Java heap space  _(AdAway)_
- **1** Resources$NotFoundException: Resource ID #0x0 (in android.content.res.Resources.name)  _(Droidify)_
- **1** Resources$NotFoundException: xml drawable/ill_authenticator is not a bundled XML file (in android.content.res.Resources.lab$parser)  _(BitwardenAuth)_
- **1** RuntimeException: Cannot create an instance of class <app> (in android.app.Activity.performCreate) <- InvocationTargetException:   _(LibreTorrent)_
- **1** RuntimeException: Cannot create an instance of class <app> (in android.app.Activity.performCreate) <- UnsatisfiedLinkError: no torrent4j in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(LibreTorrent)_
- **1** RuntimeException: Invalid environment  _(MyExpenses)_
- **1** RuntimeException: Invalid environment (in android.app.Activity.attach) <- NoSuchAlgorithmException: PBEWITHSHAAND256BITAES-CBC-BC SecretKeyFactory not available  _(MyExpenses)_
- **1** RuntimeException: Invalid environment (in android.app.Application.lab$attach) <- NoSuchAlgorithmException: PBEWITHSHAAND256BITAES-CBC-BC SecretKeyFactory not available  _(MyExpenses)_
- **1** RuntimeException: MultiDex installation failed (/tmp/wide/KeePassDX/out/work/bundle (Is a directory)). (in android.app.Application.lab$attach)  _(KeePassDX)_
- **1** RuntimeException: can't create activity <app>  _(Vespucci)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- ArcRuntimeException: Unable to read file for extraction: libarc64.so  _(Mindustry)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- ClassNotFoundException: <app>  _(Pachli)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/l  _(FairEmail)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- ExceptionInInitializerError: Exception java.lang.reflect.InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collectio  _(Shadowsocks)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- IllegalStateException: Method addObserver must be called on the main thread  _(Vespucci)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collections$SynchronizedCollection.mutex accessible: module java.b  _(VLC)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- NullPointerException:   _(FlorisBoard)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- OutOfMemoryError: Java heap space  _(K9Mail)_
- **1** RuntimeException: can't create activity <app> (in lab.droid.Droid$9.run) <- UnsatisfiedLinkError: no luajit-launcher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(KOReader)_
- **1** RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a (in lab.droid.Droid$5.run)  _(Telegram)_
- **1** RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread (in android.app.Activity.performCreate)  _(AppManager)_
- **1** RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread (in android.app.Activity.performCreate) <- ClassNotFoundException: android.app.ActivityThread  _(AppManager)_
- **1** RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread (in lab.droid.Droid$5.run) <- ClassNotFoundException: android.app.ActivityThread  _(AppManager)_
- **1** SQLiteException: [SQLITE_ERROR_MISSING_COLLSEQ] An SQL statement could not be prepared because a collating sequence named in that SQL statement could not be located (no such col (in android.database.sqlite.SQLiteDatabase.error)  _(FossifyNotes)_
- **1** StackOverflowError:  (in android.view.LayoutInflater.createViewFromTag)  _(WiFiAnalyzer)_
- **1** StartupException: java.lang.ExceptionInInitializerError (in android.content.ContentProvider.attachInfo) <- InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collections$SynchronizedCollection.mutex accessible: module java.b  _(Shadowsocks)_
- **1** StartupException: java.lang.NoSuchMethodError: 'java.lang.Object <app>(android.content.Context, java.lang.Class)' (in lab.droid.Droid$5.run) <- NoSuchMethodError: 'java.lang.Object <app>(android.content.Context, java.lang.Class)'  _(ElementX)_
- **1** StartupException: lateinit property _application has not been initialized  _(Signal)_
- **1** StartupException: lateinit property _application has not been initialized (in android.app.Activity.performCreate)  _(Signal)_
- **1** StartupException: lateinit property provider has not been initialized  _(Signal)_
- **1** StartupException: lateinit property textSecurePreferences has not been initialized (in android.content.Context.setTheme)  _(Session)_
- **1** UninitializedPropertyAccessException: lateinit property accountManager has not been initialized  _(Nextcloud)_
- **1** UninitializedPropertyAccessException: lateinit property accountManager has not been initialized (in android.app.Activity.performCreate)  _(Nextcloud)_
- **1** UninitializedPropertyAccessException: lateinit property component has not been initialized (in android.app.Activity.performCreate)  _(Transportr)_
- **1** UninitializedPropertyAccessException: lateinit property prefHandler has not been initialized (in lab.droid.Droid$5.run)  _(MyExpenses)_
- **1** UnsatisfiedLinkError: 'boolean <app>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)' (in lab.droid.Droid$5.run) <- 02Z:   _(WhatsApp)_
- **1** UnsatisfiedLinkError: 'int <app>(int)' (in android.app.Activity.performCreate)  _(Telegram)_
- **1** UnsatisfiedLinkError: 'int <app>(int)' (in android.app.Activity.performCreate) <- oe4:   _(Telegram)_
- **1** UnsatisfiedLinkError: 'int <app>(java.lang.String, int)' (in lab.droid.Droid$5.run)  _(PCAPdroid)_
- **1** UnsatisfiedLinkError: 'java.lang.String <app>()'  _(CPUInfo)_
- **1** UnsatisfiedLinkError: 'void <app>()' (in lab.droid.Droid$5.run)  _(Transportr)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/  _(Bitwarden)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/ (in lab.droid.Droid$5.run)  _(Bitwarden)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp (in lab.droid.Droid$5.run)  _(Fennec)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tm (in lab.droid.Droid$5.run)  _(Firefox)_
- **1** UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.ja (in lab.droid.Droid$5.run)  _(FirefoxFocus)_
- **1** UnsatisfiedLinkError: cannot load mupdf library: (in android.app.Activity.performCreate)  _(MuPDF)_
- **1** UnsatisfiedLinkError: no app-lib in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(SimpleX)_
- **1** UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(Linphone)_
- **1** UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(Brave)_
- **1** UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(TelegramX)_
- **1** UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(TelegramX)_
- **1** UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Application.lab$attach)  _(FairEmail)_
- **1** UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.content.ContentProvider.attachInfo)  _(MaterialFiles)_
- **1** UnsatisfiedLinkError: no maplibre in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.app.Activity.performCreate)  _(Trackbook)_
- **1** UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(Seal)_
- **1** UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(Librera)_
- **1** UnsatisfiedLinkError: no native-utils in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(DeltaChat)_
- **1** UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(OrganicMaps)_
- **1** UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in android.content.ContentProvider.attachInfo)  _(AnkiDroid)_
- **1** UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (in lab.droid.Droid$5.run)  _(AnkiDroid)_
- **1** UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(NextcloudTalk)_
- **1** UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib  _(DuckDuckGo)_
- **1** droid-crash: Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: [].  _(CPUInfo)_
- **1** droid-crash: destroy (again, x2): le: lateinit property navigationMenuController has not been initialized  _(WiFiAnalyzer)_
- **1** droid-crash: destroy (again, x3): le: lateinit property navigationMenuController has not been initialized  _(WiFiAnalyzer)_
- **1** droid-crash: destroy: le: lateinit property navigationMenuController has not been initialized  _(WiFiAnalyzer)_
- **1** droid-crash: posted (again, x2): le: lateinit property navigationMenuController has not been initialized  _(WiFiAnalyzer)_
- **1** droid-crash: posted (again, x3): le: lateinit property navigationMenuController has not been initialized  _(WiFiAnalyzer)_
- **1** droid-crash: posted: le: lateinit property navigationMenuController has not been initialized  _(WiFiAnalyzer)_
- **1** droid-crash: start acr.browser.lightning.MainActivity: i.c  _(Lightning)_
- **1** droid-crash: start com.todoroo.astri  _(Tasks)_
- **1** droid-crash: start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized  _(Linphone)_

## Missing Android features hit while running (by apps hit)

- **8** android.view.View.invalidateOutline()  _(AnyMemo, EVMap, MALP, NextcloudNotes, Odyssey, PrivacyBrowser, Ultrasonic, WhatsApp)_
- **7** system service media_metrics  _(AudioRecorder, EscapePod, FossifyMusic, OuterTune, Transistor, Ultrasonic, Voice)_
- **6** android.content.Context.registerDeviceIdChangeListener()  _(AudioRecorder, EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **5** ContentResolver.query content://media  _(FossifyFiles, FossifyGallery, FossifyMusic, NextPlayer, Nextcloud)_
- **5** android.media.AudioAttributes$Builder.setAllowedCapturePolicy()  _(EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **5** android.media.AudioAttributes$Builder.setHapticChannelsMuted()  _(EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **5** android.media.AudioAttributes$Builder.setIsContentSpatialized()  _(EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **5** android.media.AudioAttributes$Builder.setSpatializationBehavior()  _(EscapePod, FossifyMusic, Transistor, Ultrasonic, Voice)_
- **5** android.provider.DocumentsProvider.<init>  _(DAVx5, Nextcloud, Seafile, Termux, ownCloud)_
- **4** android.content.Context.getAttributionSource()  _(Bitwarden, BitwardenAuth, KeyguardBW, Telegram)_
- **4** system service android.hardware.biometrics.BiometricManager  _(BitwardenAuth, DuckDuckGo, GitNex, NeoBackup)_
- **3** android.app.Activity.getSplashScreen()  _(HomeAssistant, OrganicMaps, PixelDroid)_
- **3** android.content.ContentResolver.getPersistedUriPermissions()  _(SwiFTP, Voice, Wallflow)_
- **3** android.media.RingtoneManager.getDefaultUri()  _(FossifyClock, Jami, LibreTorrent)_
- **3** android.os.Vibrator.areAllPrimitivesSupported()  _(OuterTune, Quillpad, ReadYou)_
- **3** android.system.Os.chmod()  _(Brave, Cromite, Vivaldi)_
- **3** android.system.Os.gettid()  _(Droidify, NeoBackup, Wikipedia)_
- **3** android.webkit.WebView.getCurrentWebViewPackage()  _(AnkiDroid, DuckDuckGo, HomeAssistant)_
- **3** system service restrictions  _(Nextcloud, OpenVPN, ownCloud)_
- **2** android.app.Activity.setRecentsScreenshotEnabled()  _(FirefoxFocus, WhatsApp)_
- **2** android.content.Intent.setExtrasClassLoader()  _(AuroraStore, WhatsApp)_
- **2** android.content.SearchRecentSuggestionsProvider.<init>  _(Etar, Ultrasonic)_
- **2** android.content.SearchRecentSuggestionsProvider.onCreate()  _(Etar, Ultrasonic)_
- **2** android.content.SearchRecentSuggestionsProvider.setupSuggestions()  _(Etar, Ultrasonic)_
- **2** android.content.pm.PackageManager.isInstantApp()  _(AnkiDroid, KeyguardBW)_
- **2** android.media.AudioAttributes.getFlags()  _(Noice, OuterTune)_
- **2** android.media.SoundPool$Builder.<init>  _(FossifyCamera, Termux)_
- **2** android.media.SoundPool$Builder.build()  _(FossifyCamera, Termux)_
- **2** android.media.SoundPool$Builder.setAudioAttributes()  _(FossifyCamera, Termux)_
- **2** android.media.SoundPool$Builder.setMaxStreams()  _(FossifyCamera, Termux)_
- **2** android.media.audiofx.AudioEffect.<init>  _(FossifyMusic, Ultrasonic)_
- **2** android.media.audiofx.Equalizer.<init>  _(FossifyMusic, Ultrasonic)_
- **2** android.nfc.NfcAdapter.getDefaultAdapter()  _(OpenKeychain, openHAB)_
- **2** android.system.Os.setenv()  _(AnkiDroid, Jami)_
- **2** android.view.KeyCharacterMap.load()  _(Nextcloud, Noice)_
- **2** android.view.View.getBackgroundTintMode()  _(GitNex, Ultrasonic)_
- **2** android.view.View.saveHierarchyState()  _(SwiFTP, openHAB)_
- **2** android.view.View.setFadingEdgeLength()  _(GPSLogger, OpenKeychain)_
- **2** android.view.View.setScrollIndicators()  _(Jellyfin, Ultrasonic)_
- **2** android.view.Window.setExitTransition()  _(Briar, Markor)_
- **2** android.widget.ExpandableListView.<init>  _(PFTodo, WiFiAnalyzer)_
- **2** android.widget.GridLayout.<init>  _(PFDicer, Termux)_
- **2** android.widget.GridLayout.setColumnCount()  _(PFDicer, Termux)_
- **2** android.widget.TextView.getMinWidth()  _(Ultrasonic, WhatsApp)_
- **2** android.widget.TextView.getMovementMethod()  _(NewPipe, TrailSense)_
- **2** android.widget.TextView.setMarqueeRepeatLimit()  _(FossifyMusic, Gramophone)_
- **2** include of @layout/imageview_appbar  _(MALP, Odyssey)_
- **2** include of @layout/now_playing_layout  _(MALP, Odyssey)_
- **2** system service android.app.AppOpsManager  _(Shadowsocks, openHAB)_
- **2** system service android.app.role.RoleManager  _(FossifyMessages, FossifyPhone)_
- **2** system service camera  _(Jami, OpenCamera)_
- **2** system service display  _(BinaryEye, OuterTune)_
- **2** system service download  _(EscapePod, QuickDic)_
- **2** system service permission_controller  _(AnkiDroid, Wikipedia)_
- **2** system service search  _(Catima, Ultrasonic)_
- **1** Bitmap.compress of a drawn bitmap  _(ShaderEditor)_
- **1** Bitmap.getPixels  _(ShaderEditor)_
- **1** Bitmap.setPixels  _(ShaderEditor)_
- **1** BitmapFactory.decodeResource on a non-image drawable  _(GPSLogger)_
- **1** ContentResolver.query content://androidx.car.app.connection  _(Ultrasonic)_

## Missing Android classes the apps' code uses (static, by apps, then uses)

- **157** apps, 886 uses: android.view.KeyCharacterMap
- **150** apps, 1163 uses: android.system.Os
- **149** apps, 1382 uses: android.view.inputmethod.InputConnectionWrapper
- **149** apps, 750 uses: android.app.AppOpsManager
- **147** apps, 342 uses: android.view.textclassifier.TextClassifier
- **147** apps, 212 uses: android.view.textclassifier.TextClassificationManager
- **146** apps, 639 uses: android.view.KeyCharacterMap$KeyData
- **145** apps, 1000 uses: android.system.OsConstants
- **145** apps, 795 uses: android.view.inputmethod.InputContentInfo
- **141** apps, 621 uses: android.text.PrecomputedText$Params
- **139** apps, 155 uses: android.text.method.MetaKeyKeyListener
- **134** apps, 501 uses: android.view.ContentInfo
- **133** apps, 920 uses: android.view.ContentInfo$Builder
- **132** apps, 660 uses: android.text.PrecomputedText$Params$Builder
- **127** apps, 418 uses: android.view.RoundedCorner
- **124** apps, 1235 uses: android.media.MediaDrm
- **124** apps, 405 uses: android.accessibilityservice.AccessibilityServiceInfo
- **117** apps, 365 uses: android.view.ScrollFeedbackProvider
- **117** apps, 239 uses: android.graphics.drawable.AnimatedStateListDrawable
- **109** apps, 195 uses: android.system.StructStat
- **109** apps, 167 uses: android.view.SoundEffectConstants
- **106** apps, 1924 uses: android.provider.DocumentsContract
- **102** apps, 102 uses: android.graphics.drawable.ColorStateListDrawable
- **101** apps, 1288 uses: android.app.ActivityOptions
- **101** apps, 215 uses: android.graphics.text.PositionedGlyphs
- **100** apps, 101 uses: android.graphics.text.TextRunShaper
- **99** apps, 690 uses: android.hardware.display.DisplayManager
- **94** apps, 2775 uses: android.app.SearchableInfo
- **91** apps, 487 uses: android.app.ApplicationExitInfo
- **87** apps, 131 uses: android.text.style.TtsSpan$Builder
- **85** apps, 476 uses: android.view.inputmethod.BaseInputConnection
- **84** apps, 639 uses: android.app.RemoteAction
- **83** apps, 228 uses: android.transition.TransitionManager
- **81** apps, 2538 uses: android.transition.Transition
- **80** apps, 377 uses: android.security.NetworkSecurityPolicy
- **79** apps, 1747 uses: android.transition.TransitionSet
- **77** apps, 231 uses: android.view.translation.ViewTranslationRequest$Builder
- **77** apps, 168 uses: android.view.ScrollCaptureSession
- **77** apps, 86 uses: android.text.style.TtsSpan$VerbatimBuilder
- **77** apps, 77 uses: android.view.translation.TranslationRequestValue
- **77** apps, 77 uses: android.view.translation.TranslationResponseValue
- **77** apps, 77 uses: android.view.translation.ViewTranslationResponse
- **76** apps, 129 uses: android.view.ActionMode$Callback2
- **74** apps, 755 uses: android.widget.Magnifier
- **74** apps, 317 uses: android.text.Annotation
- **74** apps, 177 uses: android.view.inputmethod.ExtractedTextRequest
- **73** apps, 146 uses: android.view.ScrollCaptureTarget
- **71** apps, 413 uses: android.view.inputmethod.DeleteRangeGesture
- **71** apps, 363 uses: android.view.inputmethod.SelectRangeGesture
- **71** apps, 293 uses: android.view.inputmethod.DeleteGesture
- **71** apps, 243 uses: android.view.inputmethod.SelectGesture
- **71** apps, 169 uses: android.view.inputmethod.InsertGesture
- **71** apps, 169 uses: android.view.inputmethod.RemoveSpaceGesture
- **71** apps, 86 uses: android.view.inputmethod.JoinOrSplitGesture
- **70** apps, 120 uses: android.transition.Transition$EpicenterCallback
- **68** apps, 81 uses: android.view.inputmethod.HandwritingGesture
- **68** apps, 68 uses: android.text.GraphemeClusterSegmentFinder
- **67** apps, 1502 uses: android.graphics.SurfaceTexture
- **67** apps, 1227 uses: android.view.TextureView
- **66** apps, 190 uses: android.app.PictureInPictureUiState

## Missing methods in classes the runtime has (static, by apps, then uses)

- **159** apps, 984 uses: android.text.TextUtils.writeToParcel(Ljava/lang/CharSequence;Landroid/os/Parcel;I)V
- **159** apps, 893 uses: android.text.TextUtils.CHAR_SEQUENCE_CREATOR:Landroid/os/Parcelable$Creator;
- **158** apps, 947 uses: android.view.View.getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;
- **157** apps, 525 uses: android.view.View.requestFocus(ILandroid/graphics/Rect;)Z
- **157** apps, 404 uses: android.view.KeyEvent$DispatcherState.startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V
- **156** apps, 556 uses: android.content.ContentResolver.openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;
- **154** apps, 523 uses: android.view.View.restoreHierarchyState(Landroid/util/SparseArray;)V
- **154** apps, 521 uses: android.view.View.saveHierarchyState(Landroid/util/SparseArray;)V
- **153** apps, 221 uses: android.view.KeyEvent$DispatcherState.isTracking(Landroid/view/KeyEvent;)Z
- **148** apps, 243 uses: android.content.Intent.setExtrasClassLoader(Ljava/lang/ClassLoader;)V
- **148** apps, 152 uses: android.content.Context.startActivities([Landroid/content/Intent;Landroid/os/Bundle;)V
- **147** apps, 1155 uses: android.view.KeyEvent.normalizeMetaState(I)I
- **147** apps, 804 uses: android.view.View.invalidateOutline()V
- **147** apps, 437 uses: android.graphics.Region.op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z
- **147** apps, 310 uses: android.view.View.computeSystemWindowInsets(Landroid/view/WindowInsets;Landroid/graphics/Rect;)Landroid/view/WindowInsets;
- **147** apps, 147 uses: android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V
- **147** apps, 147 uses: android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V
- **146** apps, 925 uses: android.view.View.setClipBounds(Landroid/graphics/Rect;)V
- **146** apps, 352 uses: android.content.pm.ResolveInfo.specificIndex:I
- **146** apps, 292 uses: android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z
- **146** apps, 292 uses: android.widget.TextView.setFirstBaselineToTopHeight(I)V
- **146** apps, 178 uses: android.view.KeyEvent$DispatcherState.handleUpEvent(Landroid/view/KeyEvent;)V
- **145** apps, 151 uses: android.content.pm.PackageManager.queryIntentActivityOptions(Landroid/content/ComponentName;[Landroid/content/Intent;Landroid/content/Intent;I)Ljava/util/List;
- **144** apps, 453 uses: android.widget.TextView.getIncludeFontPadding()Z
- **143** apps, 244 uses: android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String;
- **142** apps, 359 uses: android.widget.TextView.getBreakStrategy()I
- **142** apps, 324 uses: android.view.View.getWindowInsetsController()Landroid/view/WindowInsetsController;
- **142** apps, 299 uses: android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
- **141** apps, 289 uses: android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
- **141** apps, 236 uses: android.view.View.drawableHotspotChanged(FF)V
- **141** apps, 224 uses: android.view.KeyEvent.metaStateHasNoModifiers(I)Z
- **139** apps, 229 uses: android.view.KeyEvent.isModifierKey(I)Z
- **139** apps, 220 uses: android.view.View.hasOverlappingRendering()Z
- **139** apps, 199 uses: android.view.View.getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;
- **138** apps, 138 uses: android.content.ClipData$Item.coerceToStyledText(Landroid/content/Context;)Ljava/lang/CharSequence;
- **137** apps, 174 uses: android.content.res.Configuration.fontWeightAdjustment:I
- **136** apps, 639 uses: android.content.res.Configuration.colorMode:I
- **136** apps, 434 uses: android.content.res.Configuration.navigationHidden:I
- **135** apps, 519 uses: android.widget.TextView.setCustomSelectionActionModeCallback(Landroid/view/ActionMode$Callback;)V
- **135** apps, 257 uses: android.view.InputDevice.getMotionRange(II)Landroid/view/InputDevice$MotionRange;
- **135** apps, 201 uses: android.util.Xml.newSerializer()Lorg/xmlpull/v1/XmlSerializer;
- **135** apps, 135 uses: android.view.ActionProvider.isVisible()Z
- **135** apps, 135 uses: android.view.ActionProvider.overridesItemVisibility()Z
- **135** apps, 135 uses: android.view.ActionProvider.setVisibilityListener(Landroid/view/ActionProvider$VisibilityListener;)V
- **134** apps, 134 uses: android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem;
- **134** apps, 134 uses: android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem;
- **133** apps, 561 uses: android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
- **133** apps, 532 uses: android.view.View.getDrawingTime()J
- **133** apps, 278 uses: android.widget.TextView.getHyphenationFrequency()I
- **133** apps, 253 uses: android.view.ViewGroup.getChildDrawingOrder(II)I
- **133** apps, 155 uses: android.graphics.drawable.LayerDrawable.setLayerHeight(II)V
- **132** apps, 146 uses: android.graphics.drawable.LayerDrawable.setLayerWidth(II)V
- **132** apps, 136 uses: android.text.method.KeyListener.onKeyDown(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **132** apps, 136 uses: android.text.method.KeyListener.onKeyOther(Landroid/view/View;Landroid/text/Editable;Landroid/view/KeyEvent;)Z
- **132** apps, 136 uses: android.text.method.KeyListener.onKeyUp(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z
- **132** apps, 134 uses: android.graphics.drawable.LayerDrawable.setLayerInsetEnd(II)V
- **132** apps, 132 uses: android.text.method.KeyListener.clearMetaKeyState(Landroid/view/View;Landroid/text/Editable;I)V
- **131** apps, 373 uses: android.view.View.getRotationY()F
- **131** apps, 372 uses: android.view.View.getRotationX()F
- **131** apps, 132 uses: android.graphics.drawable.LayerDrawable.setLayerInsetStart(II)V
