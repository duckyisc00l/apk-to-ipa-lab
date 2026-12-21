# Third-party code

The lab's own code is under the MIT licence in [LICENSE](LICENSE). The files below came from other projects
and keep their own licences. They are not covered by the MIT licence.

## Included in this repo

| File | From | Licence | Notes |
|---|---|---|---|
| `ci/droid/runtime/fonts/Roboto-Regular.ttf`, `Roboto-Medium.ttf`, `Roboto-Bold.ttf` | Roboto 2.138, Google | Apache 2.0 | Bundled into translated apps as their default font. |
| `ci/droid/d2j/NewTransformer.java` | dex2jar (ThexXTURBOXx/dex2jar) | Apache 2.0 | Patched copy; the lab's change is marked "apk-to-ipa lab" in the file. Compiled into dex2jar at build time. |
| `ci/gamemaker/ios/ios_runner.c` | Modelled on Butterscotch's `src/android/main.c` (ButterscotchRunner/Butterscotch) | AGPL-3.0 (upstream) | Because it is based on AGPL code, treat this file as AGPL-3.0, not MIT. See the note below. |

`ci/droid/runtime/jdkstubs/org/xmlpull/` holds stubs with the same members as the XmlPull v1 API, written for the
Linux test build only. The Android runtime under `ci/droid/runtime/src` is the lab's own code that follows
Android's public API names; no Android Open Source Project source text was found in it.

## Downloaded at build time (not in this repo)

The workflows fetch these when they run. Each keeps its own licence, so check the project before you
redistribute anything built with it.

- Apktool (iBotPeaches/Apktool): Apache 2.0
- dex2jar (ThexXTURBOXx/dex2jar): Apache 2.0
- APKEditor (REAndroid/APKEditor): Apache 2.0
- bundletool (google/bundletool): Apache 2.0
- MobiVM / RoboVM: see the project; its compiler and its runtime libraries are licensed separately
- Butterscotch GameMaker runner (ButterscotchRunner/Butterscotch): AGPL-3.0
- stb_image and stb_image_write (nothings/stb): public domain or MIT, your choice
- Google Mobile Ads SDK and User Messaging Platform for iOS (Google): only for apps that use Google's ads. Google's
  own terms apply (developers.google.com/admob/terms and the AdMob policies), and its open source parts (OpenSSL,
  nanopb, TCMalloc, Open Measurement, CCTZ) keep their licences, which the build copies beside the SDK
- Engine and tool routes (Godot, LÖVE, cocos2d-x, Ren'Py, AssetRipper, GDRE Tools, UEViewer, CUE4Parse and others
  named in `.github/workflows`): see each project

## What this means for converted apps

An IPA the lab builds contains the app you converted plus parts of the tools above (for example the Roboto fonts
and the Android-lite runtime, or the Butterscotch runner for GameMaker games). The original app keeps its own
licence and copyright; the lab's MIT licence does not cover it. IPAs from the GameMaker route include Butterscotch,
so they fall under AGPL-3.0.
