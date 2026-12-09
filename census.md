# Native library census

2316 apps with native code scanned (newest version of each), 159 could not be read.

## By library family (apps that ship at least one)

| family | apps | share | translator plan |
|---|---|---|---|
| AndroidX graphics path iterator (Compose) | 1303 | 56.3% | Java stand-in |
| other / app's own | 1079 | 46.6% | translate |
| AndroidX DataStore multi-process counter | 877 | 37.9% | Java stand-in |
| Flutter | 431 | 18.6% | engine |
| C++ runtime (NDK) | 204 | 8.8% | comes with the translated library |
| AndroidX graphics surface helper | 197 | 8.5% | Java stand-in |
| Fresco image pipeline | 97 | 4.2% | Java stand-in |
| React Native | 90 | 3.9% | engine |
| SQLCipher encrypted database | 76 | 3.3% | translate |
| Conscrypt TLS | 58 | 2.5% | Java stand-in (iPhone TLS) |
| JNA (Java Native Access) | 55 | 2.4% | translate |
| SQLite build (AndroidX bundled / requery) | 55 | 2.4% | Java stand-in over iPhone's SQLite |
| crypto | 51 | 2.2% | translate |
| FFmpeg | 43 | 1.9% | translate |
| Sentry crash reporter (NDK) | 39 | 1.7% | no-op stand-in |
| Go (gomobile) | 37 | 1.6% | translate |
| Rust library (uniffi etc.) | 30 | 1.3% | translate |
| barcode decoder | 30 | 1.3% | translate |
| image codec | 29 | 1.3% | translate |
| WebRTC | 25 | 1.1% | translate |
| Godot engine | 24 | 1.0% | engine |
| Tencent MMKV key-value store | 18 | 0.8% | translate |
| Unity engine | 16 | 0.7% | engine |
| Python | 16 | 0.7% | engine |
| SDL | 15 | 0.6% | translate |
| mpv player | 13 | 0.6% | translate |
| audio codec | 12 | 0.5% | translate |
| Tesseract OCR | 12 | 0.5% | translate |
| compression | 12 | 0.5% | translate |
| android-gif-drawable | 12 | 0.5% | Java stand-in (ImageIO GIF) |
| Termux | 10 | 0.4% | rewrite (runs Linux programs) |
| TensorFlow Lite | 9 | 0.4% | translate |
| OpenCV | 9 | 0.4% | translate |
| Realm database | 8 | 0.3% | translate |
| WebP codec | 7 | 0.3% | Java stand-in (ImageIO WebP) |
| app's own C/C++ (default NDK name) | 7 | 0.3% | translate |
| Signal protocol / calls | 4 | 0.2% | translate |
| Rive animations | 3 | 0.1% | translate |
| Qt | 3 | 0.1% | engine |
| LOVE / Lua | 2 | 0.1% | engine |
| VLC | 2 | 0.1% | translate |
| ICU | 2 | 0.1% | translate |
| curl | 1 | 0.0% | translate |

## Top libraries by file name

| # | library | apps | share | median size | what | examples |
|---|---|---|---|---|---|---|
| 1 | libandroidx.graphics.path.so | 1303 | 56.3% | 0.0 MB | AndroidX graphics path iterator (Compose) | Nocean, PeerPop - PeerTube facilitator for Podcini.A, Immich, PipePipe |
| 2 | libdatastore_shared_counter.so | 877 | 37.9% | 0.0 MB | AndroidX DataStore multi-process counter | Immich, Bematist, geteduroam, Flicky |
| 3 | libflutter.so | 431 | 18.6% | 11.2 MB | Flutter | Immich, TV Viewer - IPTV Streaming, Onde Guardei?, RZR |
| 4 | libapp.so | 428 | 18.5% | 7.2 MB | Flutter | Immich, TV Viewer - IPTV Streaming, Onde Guardei?, RZR |
| 5 | libimage_processing_util_jni.so | 226 | 9.8% | 0.0 MB |  | DevSwitch, Chompass - Calorie Tracker, Knit, Suivi compteurs: meter tracker |
| 6 | libc++_shared.so | 204 | 8.8% | 1.2 MB | C++ runtime (NDK) | OpenDocument Reader, IED, Infra Arcana, BVD |
| 7 | libdartjni.so | 199 | 8.6% | 0.1 MB |  | Immich, Chaldea, Suspension Setup, Phylum Drive |
| 8 | libsurface_util_jni.so | 197 | 8.5% | 0.0 MB | AndroidX graphics surface helper | DevSwitch, Chompass - Calorie Tracker, Knit, P.CASH Crypto Wallet |
| 9 | libimagepipeline.so | 97 | 4.2% | 0.0 MB | Fresco image pipeline | NyaaPantsu, Swiss Bitcoin Pay, Pocket Relay, Alovoa |
| 10 | libnative-filters.so | 92 | 4.0% | 0.0 MB | Fresco image pipeline | Swiss Bitcoin Pay, Pocket Relay, Alovoa, AddictoLogs |
| 11 | libnative-imagetranscoder.so | 92 | 4.0% | 0.6 MB | Fresco image pipeline | Swiss Bitcoin Pay, Pocket Relay, Alovoa, AddictoLogs |
| 12 | libfbjni.so | 86 | 3.7% | 0.2 MB | Fresco image pipeline | Swiss Bitcoin Pay, Pocket Relay, Alovoa, AddictoLogs |
| 13 | libjsi.so | 82 | 3.5% | 0.4 MB | React Native | Swiss Bitcoin Pay, Pocket Relay, Alovoa, AddictoLogs |
| 14 | libsqlite3.so | 78 | 3.4% | 1.6 MB |  | Immich, Phylum Drive, Jass board, Die Simulator |
| 15 | libsqlcipher.so | 76 | 3.3% | 2.0 MB | SQLCipher encrypted database | Knit, Tryst, NoteSR - Encrypted Notes, P.CASH Crypto Wallet |
| 16 | libhermestooling.so | 67 | 2.9% | 0.1 MB | React Native | Swiss Bitcoin Pay, Pocket Relay, Alovoa, AddictoLogs |
| 17 | libreactnative.so | 67 | 2.9% | 6.3 MB | React Native | Swiss Bitcoin Pay, Pocket Relay, Alovoa, AddictoLogs |
| 18 | libconscrypt_jni.so | 58 | 2.5% | 2.0 MB | Conscrypt TLS | SmartTube F-Droid, DAVx⁵, ICSx⁵, HTTP Request Shortcuts |
| 19 | libappmodules.so | 58 | 2.5% | 1.3 MB |  | Alovoa, AddictoLogs, AwakeOnLANMobile, Do The Thing |
| 20 | libjnidispatch.so | 55 | 2.4% | 0.2 MB | JNA (Java Native Access) | Proton VPN (non-reproducible builds), Proton VPN - Secure and Free VPN, Threema Libre, SchildiChat Next |
| 21 | libreact_codegen_safeareacontext.so | 55 | 2.4% | 0.2 MB | React Native | Alovoa, AddictoLogs, AwakeOnLANMobile, Do The Thing |
| 22 | librnscreens.so | 53 | 2.3% | 0.1 MB |  | Pocket Relay, Alovoa, AddictoLogs, AwakeOnLANMobile |
| 23 | libgifimage.so | 49 | 2.1% | 0.3 MB | Fresco image pipeline | Pocket Relay, Alovoa, Do The Thing, PsstPsst |
| 24 | libstatic-webp.so | 48 | 2.1% | 0.5 MB | Fresco image pipeline | Pocket Relay, Alovoa, Do The Thing, PsstPsst |
| 25 | libsqliteJni.so | 48 | 2.1% | 1.2 MB | SQLite build (AndroidX bundled / requery) | Gravel, Kahon, Aurora Droid, Do The Thing |
| 26 | libreact_codegen_rnscreens.so | 45 | 1.9% | 1.1 MB | React Native | Alovoa, AddictoLogs, AwakeOnLANMobile, Do The Thing |
| 27 | libreanimated.so | 45 | 1.9% | 1.3 MB |  | Alovoa, AddictoLogs, PsstPsst, Bookaccio Book Tracker |
| 28 | libexpo-modules-core.so | 44 | 1.9% | 1.4 MB |  | Pocket Relay, Alovoa, Do The Thing, PsstPsst |
| 29 | libhermesvm.so | 42 | 1.8% | 2.4 MB | React Native | Do The Thing, Colota - GPS Location Tracker, PsstPsst, VaultX - Secure Password Manager |
| 30 | libzstd-kmp.so | 40 | 1.7% | 0.7 MB |  | Winterkongress 2026 Schedule, Kahon, Do The Thing, PsstPsst |
| 31 | libmaplibre.so | 39 | 1.7% | 11.2 MB |  | Immich, Onloc, Threema Libre, SchildiChat Next |
| 32 | libsentry-android.so | 39 | 1.7% | 0.0 MB |  | BlockAds: Clean Internet, Proton VPN (non-reproducible builds), Proton VPN - Secure and Free VPN, FitBuddy |
| 33 | libsentry.so | 39 | 1.7% | 0.7 MB | Sentry crash reporter (NDK) | BlockAds: Clean Internet, Proton VPN (non-reproducible builds), Proton VPN - Secure and Free VPN, FitBuddy |
| 34 | libworklets.so | 39 | 1.7% | 1.0 MB |  | Alovoa, AddictoLogs, PsstPsst, Bookaccio Book Tracker |
| 35 | libgesturehandler.so | 38 | 1.6% | 0.0 MB |  | Alovoa, AddictoLogs, PsstPsst, Bookaccio Book Tracker |
| 36 | libgojni.so | 37 | 1.6% | 20.1 MB | Go (gomobile) | DumDum, BlockAds: Clean Internet, Proton VPN (non-reproducible builds), P.CASH Crypto Wallet |
| 37 | libhermes.so | 35 | 1.5% | 2.1 MB | React Native | Swiss Bitcoin Pay, Pocket Relay, Alovoa, AddictoLogs |
| 38 | libreact_codegen_rnsvg.so | 35 | 1.5% | 0.7 MB | React Native | Alovoa, AddictoLogs, Colota - GPS Location Tracker, PsstPsst |
| 39 | libonnxruntime.so | 33 | 1.4% | 24.6 MB |  | Knit, Marmalade STT, Anti-Vocale, Supertonic TTS |
| 40 | libavutil.so | 28 | 1.2% | 0.6 MB | FFmpeg | PipePipe, BVD, FFShare, Vault Explorer |
| 41 | libavcodec.so | 27 | 1.2% | 11.1 MB | FFmpeg | PipePipe, BVD, FFShare, Vault Explorer |
| 42 | libswresample.so | 27 | 1.2% | 0.1 MB | FFmpeg | PipePipe, BVD, FFShare, Vault Explorer |
| 43 | libswscale.so | 26 | 1.1% | 0.6 MB | FFmpeg | PipePipe, BVD, FFShare, Vault Explorer |
| 44 | libgdx.so | 26 | 1.1% | 0.2 MB |  | Rocket Guardian, Burger Party, Critical Velocity, Pixel Wheels |
| 45 | libflutter_zxing.so | 26 | 1.1% | 1.9 MB |  | BlockDrop: Block Puzzle, Anywherelan, Mill, Open Eats Journal |
| 46 | libavformat.so | 25 | 1.1% | 2.8 MB | FFmpeg | PipePipe, BVD, FFShare, FadCam |
| 47 | libjingle_peerconnection_so.so | 25 | 1.1% | 11.0 MB | WebRTC | Knit, Threema Libre, ArcaneChat Private Messenger, FluffyChat Matrix Messenger |
| 48 | libzxingcpp_android.so | 24 | 1.0% | 1.7 MB | barcode decoder | Chompass - Calorie Tracker, Zodl: Zcash Wallet, SchildiChat Next, FitBuddy |
| 49 | libgodot_android.so | 24 | 1.0% | 65.8 MB | Godot engine | IED, Astro Strike, Cascada, Cavern Cravers |
| 50 | libonnxruntime4j_jni.so | 23 | 1.0% | 0.1 MB |  | Marmalade STT, Supertonic TTS, ReFra, Sentinel Lens |
| 51 | libglog.so | 23 | 1.0% | 0.1 MB | React Native | atop, Controlloid, Databag, Elfeed Mobile |
| 52 | libjsinspector.so | 23 | 1.0% | 0.0 MB | React Native | atop, Controlloid, Databag, Elfeed Mobile |
| 53 | libreactnativejni.so | 23 | 1.0% | 0.8 MB | React Native | atop, Controlloid, Databag, Elfeed Mobile |
| 54 | libyoga.so | 23 | 1.0% | 0.2 MB | React Native | atop, Controlloid, Databag, Elfeed Mobile |
| 55 | libavif_android.so | 22 | 0.9% | 0.9 MB |  | Swiss Bitcoin Pay, PsstPsst, Summit for Lemmy and PieFed, Iris Gallery |
| 56 | libfb.so | 21 | 0.9% | 0.0 MB | Fresco image pipeline | atop, Controlloid, Databag, Elfeed Mobile |
| 57 | libglog_init.so | 21 | 0.9% | 0.0 MB | React Native | atop, Controlloid, Databag, Elfeed Mobile |
| 58 | libavfilter.so | 20 | 0.9% | 3.5 MB | FFmpeg | PipePipe, BVD, FFShare, FadCam |
| 59 | libjsijniprofiler.so | 20 | 0.9% | 0.0 MB | React Native | Controlloid, Databag, Elfeed Mobile, Bangumi |
| 60 | libreactnativeblob.so | 20 | 0.9% | 0.0 MB | React Native | Controlloid, Databag, Elfeed Mobile, Bangumi |
| 61 | libavdevice.so | 19 | 0.8% | 0.1 MB | FFmpeg | PipePipe, BVD, FFShare, FadCam |
| 62 | libanimation-decoder-gif.so | 19 | 0.8% | 0.3 MB |  | Swiss Bitcoin Pay, PsstPsst, Bati: Fitness RPG, Tusky |
| 63 | libmmkv.so | 18 | 0.8% | 0.6 MB | Tencent MMKV key-value store | FreezeYou!, Aiyo, AutoPie, Al-Azan - Prayer Times |
| 64 | libreact_nativemodule_core.so | 17 | 0.7% | 0.2 MB | React Native | Databag, Elfeed Mobile, Bangumi, BootBoi |
| 65 | libreactperfloggerjni.so | 17 | 0.7% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, BootBoi |
| 66 | libturbomodulejsijni.so | 17 | 0.7% | 0.1 MB | React Native | Databag, Elfeed Mobile, Bangumi, BootBoi |
| 67 | libmain.so | 16 | 0.7% | 0.0 MB | Unity engine | Infra Arcana, Die Simulator, zbarcamdemo, Alex vs Bus: The Race |
| 68 | libjpeg.so | 16 | 0.7% | 0.3 MB | image codec | CircleToSearch App, Translate You, aFreeRDP, HFUT-Schedule |
| 69 | libsodium.so | 16 | 0.7% | 0.3 MB | crypto | Baby Monito, ThreatScoopOnionChat, Fauxx - Privacy Through Deception, EteSync Notes - End-to-end Encrypted Notes |
| 70 | libfabricjni.so | 16 | 0.7% | 1.2 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 71 | libmapbufferjni.so | 16 | 0.7% | 0.1 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 72 | libreact_codegen_rncore.so | 16 | 0.7% | 0.6 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 73 | libreact_debug.so | 16 | 0.7% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 74 | libreact_render_componentregistry.so | 16 | 0.7% | 0.1 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 75 | libreact_render_core.so | 16 | 0.7% | 0.2 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 76 | libreact_render_debug.so | 16 | 0.7% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 77 | libreact_render_graphics.so | 16 | 0.7% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 78 | libreact_render_imagemanager.so | 16 | 0.7% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 79 | libreact_render_mapbuffer.so | 16 | 0.7% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 80 | libreact_utils.so | 16 | 0.7% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 81 | librrc_image.so | 16 | 0.7% | 0.1 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 82 | librrc_view.so | 16 | 0.7% | 0.3 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 83 | libfolly_json.so | 15 | 0.6% | 0.3 MB | React Native | atop, Controlloid, Bangumi, EteSync Notes - End-to-end Encrypted Notes |
| 84 | libffmpegkit.so | 14 | 0.6% | 0.4 MB | FFmpeg | PipePipe, BVD, FFShare, FadCam |
| 85 | libffmpegkit_abidetect.so | 14 | 0.6% | 0.0 MB | FFmpeg | PipePipe, BVD, FFShare, FadCam |
| 86 | libjscexecutor.so | 14 | 0.6% | 0.3 MB | React Native | atop, Bangumi, EteSync Notes - End-to-end Encrypted Notes, BootBoi |
| 87 | libexpo-sqlite.so | 14 | 0.6% | 1.8 MB |  | Do The Thing, PsstPsst, Bati: Fitness RPG, Marlin |
| 88 | libreact_render_animations.so | 14 | 0.6% | 0.2 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 89 | libreact_render_attributedstring.so | 14 | 0.6% | 0.1 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 90 | libreact_render_leakchecker.so | 14 | 0.6% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 91 | libreact_render_mounting.so | 14 | 0.6% | 0.3 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 92 | libreact_render_runtimescheduler.so | 14 | 0.6% | 0.1 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 93 | libreact_render_scheduler.so | 14 | 0.6% | 0.2 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 94 | libreact_render_telemetry.so | 14 | 0.6% | 0.0 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 95 | libreact_render_templateprocessor.so | 14 | 0.6% | 0.1 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 96 | libreact_render_textlayoutmanager.so | 14 | 0.6% | 0.2 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 97 | libreact_render_uimanager.so | 14 | 0.6% | 0.2 MB | React Native | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 98 | librrc_root.so | 14 | 0.6% | 0.0 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 99 | librrc_text.so | 14 | 0.6% | 0.2 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 100 | librrc_unimplementedview.so | 14 | 0.6% | 0.1 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 101 | libSDL2.so | 13 | 0.6% | 1.2 MB | SDL | Infra Arcana, Die Simulator, Arx Libertatis, PocketTracker |
| 102 | libjsc.so | 13 | 0.6% | 8.5 MB | React Native | atop, EteSync Notes - End-to-end Encrypted Notes, BootBoi, drip period & cycle tracker |
| 103 | liblogger.so | 13 | 0.6% | 0.0 MB |  | Databag, Elfeed Mobile, Bangumi, drip period & cycle tracker |
| 104 | libleptonica.so | 12 | 0.5% | 2.7 MB | Tesseract OCR | CircleToSearch App, Translate You, HFUT-Schedule, EBT New Note |
| 105 | libtesseract.so | 12 | 0.5% | 4.1 MB | Tesseract OCR | CircleToSearch App, Translate You, HFUT-Schedule, EBT New Note |
| 106 | libffi.so | 12 | 0.5% | 0.1 MB |  | Die Simulator, CBG -- Clavierhaus BackGammon, zbarcamdemo, QRCode & Barcode scanner |
| 107 | libfolly_futures.so | 12 | 0.5% | 1.1 MB | React Native | Controlloid, Bangumi, EteSync Notes - End-to-end Encrypted Notes, BootBoi |
| 108 | libpl_droidsonroids_gif.so | 12 | 0.5% | 0.0 MB | android-gif-drawable | Bible Notify, OctoDroid, GitFox, LabNex for GitLab |
| 109 | librrc_scrollview.so | 12 | 0.5% | 0.1 MB |  | Databag, Elfeed Mobile, Bangumi, Sushi - Personal Finance |
| 110 | librrc_textinput.so | 12 | 0.5% | 0.2 MB |  | Databag, Elfeed Mobile, Bangumi, Sushi - Personal Finance |
| 111 | libargon2jni.so | 11 | 0.5% | 0.2 MB | crypto | Simple Text Crypt, CryptoSafe, SnapSafe, PassVault |
| 112 | libpngx.so | 11 | 0.5% | 0.2 MB | image codec | CircleToSearch App, Translate You, HFUT-Schedule, EBT New Note |
| 113 | libexpo-modules-jsi.so | 11 | 0.5% | 0.1 MB |  | VaultX - Secure Password Manager, Bati: Fitness RPG, null-pointer, Volksverpetzer |
| 114 | libexpo-modules-v2.so | 11 | 0.5% | 0.3 MB |  | VaultX - Secure Password Manager, Bati: Fitness RPG, null-pointer, Volksverpetzer |
| 115 | libreact_codegen_rngesturehandler_codegen.so | 11 | 0.5% | 0.3 MB | React Native | CO3, Bati: Fitness RPG, null-pointer, Scale Practice |
| 116 | libmpv.so | 11 | 0.5% | 11.4 MB | mpv player | knkpanime, PiliPala, Coppelia, Kazumi |
| 117 | libNitroModules.so | 11 | 0.5% | 0.9 MB |  | FocusBuddy, null-pointer, Notesnook - Private notes app, Spix - Privacy Fitness Tracker |
| 118 | libproot.so | 10 | 0.4% | 0.3 MB |  | Buddy, Complete Linux Installer, Kai 9000, Mobile Harness |
| 119 | librenderscript-toolkit.so | 10 | 0.4% | 0.4 MB |  | Inure App Manager (Trial), OpenTune, WallFlow, WallFlow Plus |
| 120 | libgdx-box2d.so | 10 | 0.4% | 0.2 MB |  | Rocket Guardian, Critical Velocity, Pixel Wheels, Caramelos |
| 121 | libtor.so | 10 | 0.4% | 7.2 MB |  | P.CASH Crypto Wallet, Mempal, PaperPhoneLite, Amber |
| 122 | libffmpegJNI.so | 10 | 0.4% | 1.4 MB | FFmpeg | Rhythm, DebForge, Just (Video) Player, Tempus |
| 123 | libargon2native.so | 10 | 0.4% | 0.0 MB | crypto | Simple Text Crypt, CryptoSafe, SnapSafe, PassVault |
| 124 | libtermux.so | 10 | 0.4% | 0.0 MB | Termux | AutoPie, YTDLnis, ReTerminal, Xed-Editor |
| 125 | libruntimeexecutor.so | 10 | 0.4% | 0.0 MB |  | Databag, Elfeed Mobile, drip period & cycle tracker, SilverDict |
| 126 | libSDL2_mixer.so | 9 | 0.4% | 0.3 MB | SDL | Infra Arcana, Die Simulator, zbarcamdemo, QRCode & Barcode scanner |
| 127 | libsecp256k1-jni.so | 9 | 0.4% | 1.3 MB |  | P.CASH Crypto Wallet, MetroVault, Amber, Citrine |
| 128 | libpdfium.so | 9 | 0.4% | 4.7 MB |  | Saber, Episteme Reader, Librera Reader, SyncUp |
| 129 | libcrypto1.1.so | 9 | 0.4% | 2.6 MB |  | Die Simulator, zbarcamdemo, QRCode & Barcode scanner, NiDeau |
| 130 | libssl1.1.so | 9 | 0.4% | 0.6 MB |  | Die Simulator, zbarcamdemo, QRCode & Barcode scanner, NiDeau |
| 131 | libquickjs.so | 9 | 0.4% | 0.9 MB |  | Kahon, Taison, Xime IME, SimpMusic |
| 132 | libggml-base.so | 9 | 0.4% | 0.9 MB |  | maid, Wristotle Companion, Agora, Ramblr |
| 133 | libggml.so | 9 | 0.4% | 0.1 MB |  | maid, Wristotle Companion, Agora, Ramblr |
| 134 | libcrypto.so | 9 | 0.4% | 5.0 MB | crypto | aFreeRDP, phiola, Nextcloud Dev, Nextcloud |
| 135 | libexpo-modules-worklets.so | 9 | 0.4% | 0.1 MB |  | Bati: Fitness RPG, null-pointer, Volksverpetzer, Language Dex |
| 136 | liblitertlm_jni.so | 8 | 0.3% | 21.6 MB |  | Chompass - Calorie Tracker, Anti-Vocale, Kai 9000, PennyWise: SMS Expense Tracker |
| 137 | libtensorflowlite_jni.so | 8 | 0.3% | 4.1 MB | TensorFlow Lite | Knit, Archiv, ChineseTtsTflite, Atmo Engine |
| 138 | libSDL2_image.so | 8 | 0.3% | 0.6 MB | SDL | Infra Arcana, Die Simulator, zbarcamdemo, QRCode & Barcode scanner |
| 139 | libwebcrypto.so | 8 | 0.3% | 0.5 MB |  | FluffyChat Matrix Messenger, Enclavd, Aria for Misskey, Secluso |
| 140 | libgdx-freetype.so | 8 | 0.3% | 0.8 MB |  | Pixel Wheels, Caramelos, TicTacToe Game, Apple Flinger |
| 141 | libsqlite3x.so | 8 | 0.3% | 1.8 MB | SQLite build (AndroidX bundled / requery) | News, Transport Widgets, Food You - Calorie Tracker & Food Diary, Dagger: Dota 2 Stats |
| 142 | libspake2.so | 8 | 0.3% | 0.0 MB |  | ShizuWall, ColorBlendr, JemRec, Permission Manager X |
| 143 | libhev-socks5-tunnel.so | 8 | 0.3% | 0.3 MB |  | XrayFA, Unbar, SimpleXray, SocksTun |
| 144 | liboboe.so | 8 | 0.3% | 0.3 MB |  | PocketTracker, Prog Metronome, Kords , Metronome |
| 145 | libpython.so | 8 | 0.3% | 0.0 MB | Python | YTDLnis, Hazel, Seal, SuperX Video Downloader |
| 146 | libfolly_runtime.so | 8 | 0.3% | 0.8 MB | React Native | Databag, Elfeed Mobile, SilverDict, TEA Kids |
| 147 | libhermes_executor.so | 8 | 0.3% | 0.2 MB | React Native | Databag, Elfeed Mobile, SilverDict, TEA Kids |
| 148 | libreact_config.so | 8 | 0.3% | 0.0 MB | React Native | Databag, Elfeed Mobile, drip period & cycle tracker, Improvement Roll |
| 149 | libreact_newarchdefaults.so | 8 | 0.3% | 0.2 MB | React Native | Databag, Elfeed Mobile, SilverDict, TEA Kids |
| 150 | libreactnativeutilsjni.so | 8 | 0.3% | 0.8 MB | React Native | Bangumi, BootBoi, Improvement Roll, Sushi - Personal Finance |

## Apps whose libraries are all known families

1237 of 2316 apps ship only libraries from known families; 1079 ship at least one library of their own (or an unlisted SDK).

## Not read

- agersant.polaris: HTTP Error 502: Bad Gateway
- adb.captain: HTTP Error 502: Bad Gateway
- allen.town.focus.podcast: HTTP Error 502: Bad Gateway
- acidburn.stims: HTTP Error 502: Bad Gateway
- app.auriel.realm.nekochat: HTTP Error 502: Bad Gateway
- app.cbdm.qrcodedisplayer: HTTP Error 502: Bad Gateway
- allen.town.focus.mastodon: HTTP Error 502: Bad Gateway
- ac.stresa.uturn: HTTP Error 502: Bad Gateway
- ac.mdiq.podcini.X: HTTP Error 502: Bad Gateway
- app.atrium: HTTP Error 502: Bad Gateway
- alt.nainapps.sharepaste.fdroid: HTTP Error 502: Bad Gateway
- app.cclauncher: HTTP Error 502: Bad Gateway
- ai.privatebydesign.albi: HTTP Error 502: Bad Gateway
- app.areada: HTTP Error 502: Bad Gateway
- app.cleartray: HTTP Error 502: Bad Gateway
- app.bitbag: HTTP Error 502: Bad Gateway
- ac.amalfi.cloudsound: HTTP Error 502: Bad Gateway
- ace.software.pocketsense: HTTP Error 502: Bad Gateway
- ac.mdiq.Podcini.A: HTTP Error 502: Bad Gateway
- app.crossword.yourealwaysbe.forkyz: HTTP Error 502: Bad Gateway
- app.crossword.yourealwaysbe.forkyzscanner: HTTP Error 502: Bad Gateway
- app.fayaz.otgmaster: HTTP Error 502: Bad Gateway
- app.fedilab.castlab: HTTP Error 502: Bad Gateway
- app.fedilab.fediplan: HTTP Error 502: Bad Gateway
- app.govroam.getgovroam: HTTP Error 502: Bad Gateway
- app.gridlink: HTTP Error 502: Bad Gateway
- app.fluffy: HTTP Error 502: Bad Gateway
- app.halma: HTTP Error 502: Bad Gateway
- app.hypostats: HTTP Error 502: Bad Gateway
- app.intra: HTTP Error 502: Bad Gateway
- app.justyo.android.floss: HTTP Error 502: Bad Gateway
- app.kotowski.keepsimalive.vanilla: HTTP Error 502: Bad Gateway
- app.local1st.files: HTTP Error 502: Bad Gateway
- app.ladefuchs.android: HTTP Error 502: Bad Gateway
- app.nightdrop: HTTP Error 502: Bad Gateway
- app.kryfo: HTTP Error 502: Bad Gateway
- app.linkclear: HTTP Error 502: Bad Gateway
- app.marmalade.tts: HTTP Error 502: Bad Gateway
- app.knotwork.android: HTTP Error 502: Bad Gateway
- app.myzel394.alibi: HTTP Error 502: Bad Gateway
- app.nasmanager: HTTP Error 502: Bad Gateway
- app.maskan.chat: HTTP Error 502: Bad Gateway
- app.michaelwuensch.bitbanana: HTTP Error 502: Bad Gateway
- app.pagedrop: HTTP Error 502: Bad Gateway
- app.palimpsest: HTTP Error 502: Bad Gateway
- app.panoramax: HTTP Error 502: Bad Gateway
- app.passwordstore.agrahn: HTTP Error 502: Bad Gateway
- app.plugbrain.android: HTTP Error 502: Bad Gateway
- app.podiumpodcasts.podium: HTTP Error 502: Bad Gateway
- app.pomodorot: HTTP Error 502: Bad Gateway
