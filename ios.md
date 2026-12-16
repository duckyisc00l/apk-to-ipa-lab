# iPhone SDK

// swift-tools-version:5.3

// Copyright 2021 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//      http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

import PackageDescription

let package = Package(
  name: "GoogleMobileAds",
  platforms: [.iOS(.v13)],
  products: [
    .library(
      name: "GoogleMobileAds",
      targets: ["GoogleMobileAdsTarget"]
    )
  ],
  dependencies: [
    .package(
      name: "GoogleUserMessagingPlatform",
      url: "https://github.com/googleads/swift-package-manager-google-user-messaging-platform.git",
      "1.1.0"..<"4.0.0"
    )
  ],
  targets: [
    .target(
      name: "GoogleMobileAdsTarget",
      dependencies: [
        .target(name: "GoogleMobileAds"),
        .product(name: "GoogleUserMessagingPlatform", package: "GoogleUserMessagingPlatform"),
      ],
      path: "GoogleMobileAdsTarget",
      // System frameworks and libraries required by GoogleMobileAds. Explicitly declared here to
      // support users with Clang modules disabled (e.g., Unity-exported Xcode projects), where
      // module map autolinking does not apply.
      linkerSettings: [
        .linkedLibrary("sqlite3"),
        .linkedLibrary("z"),
        .linkedFramework("AdSupport"),
        .linkedFramework("AudioToolbox"),
        .linkedFramework("AVFoundation"),
        .linkedFramework("CFNetwork"),
        .linkedFramework("CoreGraphics"),
        .linkedFramework("CoreMedia"),
        .linkedFramework("CoreTelephony"),
        .linkedFramework("CoreVideo"),
        .linkedFramework("Foundation"),
        .linkedFramework("JavaScriptCore"),
        .linkedFramework("MarketplaceKit"),
        .linkedFramework("MediaPlayer"),
        .linkedFramework("MessageUI"),
        .linkedFramework("MobileCoreServices"),
        .linkedFramework("Network"),
        .linkedFramework("QuartzCore"),
        .linkedFramework("SafariServices"),
        .linkedFramework("Security"),
        .linkedFramework("StoreKit"),
        .linkedFramework("SystemConfiguration"),
        .linkedFramework("UIKit"),
        .linkedFramework("WebKit"),
      ]
    ),
    .binaryTarget(
      name: "GoogleMobileAds",
      url:
        "https://dl.google.com/googleadmobadssdk/9721b8258709181c/googlemobileadsios-spm-13.13.0.zip",
      checksum: "9721b8258709181c07ccb886f1acb60d2675e56992f70ef0780161ef2cee555b"
    ),
  ]
)
zip: https://dl.google.com/googleadmobadssdk/googlemobileadssdkios.zip
## files
```
gma
gma/GoogleMobileAdsSdkiOS-13.13.0
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAdsPlaceholder.swift
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/Info.plist
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/UserMessagingPlatform
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/Modules
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/Modules/module.modulemap
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/Headers
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/_CodeSignature
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/_CodeSignature/CodeSignature
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/_CodeSignature/CodeDirectory
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/_CodeSignature/CodeResources
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/_CodeSignature/CodeRequirements
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/_CodeSignature/CodeRequirements-1
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/Info.plist
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/Info.plist
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/UserMessagingPlatform
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/Modules
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/Modules/module.modulemap
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/Headers
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Info.plist
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GoogleMobileAds_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADRewardedAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADPictureInPictureAdDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADSqueezebackAdOptions_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADMobileAds_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADPictureInPictureAd_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADInterstitialAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADSwipeableInterstitialAdDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADPreloadConfigurationV2_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADRewardedInterstitialAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADSwipeableInterstitialAd_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADRequest_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADSwipeableInterstitialAdOptions_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADAppOpenAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADPictureInPictureAdOptions_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADPreloadDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/Mediation
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/Request
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADSqueezebackAd_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivateHeaders/GADSqueezebackAdDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Modules
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Modules/module.modulemap
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Modules/module.private.modulemap
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/GoogleMobileAds
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Headers
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Headers/RTBMediation
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Headers/Mediation
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Headers/Request
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/_CodeSignature
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/_CodeSignature/CodeSignature
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/_CodeSignature/CodeDirectory
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/_CodeSignature/CodeResources
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/_CodeSignature/CodeRequirements
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/_CodeSignature/CodeRequirements-1
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/Info.plist
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Info.plist
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GoogleMobileAds_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADRewardedAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADPictureInPictureAdDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADSqueezebackAdOptions_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADMobileAds_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADPictureInPictureAd_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADInterstitialAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADSwipeableInterstitialAdDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADPreloadConfigurationV2_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADRewardedInterstitialAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADSwipeableInterstitialAd_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADRequest_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADSwipeableInterstitialAdOptions_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADAppOpenAdPreloader_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADPictureInPictureAdOptions_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADPreloadDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/Mediation
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/Request
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADSqueezebackAd_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivateHeaders/GADSqueezebackAdDelegate_Beta.h
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Modules
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Modules/module.modulemap
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Modules/module.private.modulemap
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/GoogleMobileAds
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Headers
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Headers/RTBMediation
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Headers/Mediation
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/Headers/Request
gma/GoogleMobileAdsSdkiOS-13.13.0/Licenses
gma/GoogleMobileAdsSdkiOS-13.13.0/Licenses/OpenSSL-LICENSE
gma/GoogleMobileAdsSdkiOS-13.13.0/Licenses/NanoPB-LICENSE
gma/GoogleMobileAdsSdkiOS-13.13.0/Licenses/TCMalloc-LICENSE
gma/GoogleMobileAdsSdkiOS-13.13.0/Licenses/OpenMeasurement-LICENSE
gma/GoogleMobileAdsSdkiOS-13.13.0/Licenses/CCTZ-LICENSE
```
### gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/PrivacyInfo.xcprivacy: XML 1.0 document, ASCII text
swift symbols: 0
swift libs named: 
linker options: 
### gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/UserMessagingPlatform
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/UserMessagingPlatform: current ar archive
swift symbols: 0
swift libs named: 
linker options: -framework 
### gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/PrivacyInfo.xcprivacy: XML 1.0 document, ASCII text
swift symbols: 0
swift libs named: 
linker options: 
### gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/UserMessagingPlatform
gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64_x86_64-simulator/UserMessagingPlatform.framework/UserMessagingPlatform: Mach-O universal binary with 2 architectures: [x86_64:\012- current ar archive] [\012- arm64:\012- current ar archive]
swift symbols: 0
swift libs named: 
linker options: -framework 
### gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/PrivacyInfo.xcprivacy: XML 1.0 document, ASCII text
swift symbols: 0
swift libs named: 
linker options: 
### gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/GoogleMobileAds
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/GoogleMobileAds: Mach-O universal binary with 1 architecture: [arm64:\012- current ar archive]
swift symbols: 0
swift libs named: swiftCompatibility51 swiftCompatibility51_ swiftCompatibility56 swiftCompatibility56_ swiftCompatibilityConcurrency swiftCompatibilityConcurrency_ swiftCompatibilityPacks swiftCore swiftCoreFoundation swiftCoreFoundation_ swiftDarwin swiftFoundation swiftFoundation_ swiftObjectiveC swiftObjectiveC_ swift_Concurrency 
linker options: -framework -l+	 -lF	 -lI	 -lK	 -lT	 -lX	 -lcompression -lobjc -lsqlite3 -lswiftCompatibility51 -lswiftCompatibility56 -lswiftCompatibilityConcurrency -lswiftCompatibilityPacks -lswiftCore -lswiftCoreFoundation -lswiftDarwin -lswiftDispatch -lswiftDistributed -lswiftFoundation -lswiftNetwork -lswiftOSLog -lswiftObjectiveC -lswiftObservation -lswiftSystem -lswiftXPC -lswift_Builtin_float -lswift_Concurrency -lswift_DarwinFoundation1 -lswift_DarwinFoundation2 -lswift_DarwinFoundation3 -lswift_StringProcessing -lswiftos -lu	 -lx	 
### gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivacyInfo.xcprivacy
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/PrivacyInfo.xcprivacy: XML 1.0 document, ASCII text
swift symbols: 0
swift libs named: 
linker options: 
### gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/GoogleMobileAds
gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64_x86_64-simulator/GoogleMobileAds.framework/GoogleMobileAds: Mach-O universal binary with 2 architectures: [x86_64:\012- current ar archive] [\012- arm64]
swift symbols: 0
swift libs named: swiftCompatibility51 swiftCompatibility51_ swiftCompatibility56 swiftCompatibility56_ swiftCompatibilityConcurrency swiftCompatibilityConcurrency_ swiftCompatibilityPacks swiftCore swiftCoreFoundation swiftCoreFoundation_ swiftDarwin swiftFoundation swiftFoundation_ swiftObjectiveC swiftObjectiveC_ swift_Concurrency 
linker options: -framework -lC	 -lG	 -lS	 -lcompression -lf	 -lobjc -lsqlite3 -lswiftCompatibility51 -lswiftCompatibility56 -lswiftCompatibilityConcurrency -lswiftCompatibilityPacks -lswiftCore -lswiftCoreFoundation -lswiftDarwin -lswiftDispatch -lswiftDistributed -lswiftFoundation -lswiftNetwork -lswiftOSLog -lswiftObjectiveC -lswiftObservation -lswiftSystem -lswiftXPC -lswift_Builtin_float -lswift_Concurrency -lswift_DarwinFoundation1 -lswift_DarwinFoundation2 -lswift_DarwinFoundation3 -lswift_StringProcessing -lswiftos -lu	 -ly! 
### LC_LINKER_OPTION in gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/GoogleMobileAds
### LC_LINKER_OPTION in gma/GoogleMobileAdsSdkiOS-13.13.0/UserMessagingPlatform.xcframework/ios-arm64/UserMessagingPlatform.framework/UserMessagingPlatform
headers: gma/GoogleMobileAdsSdkiOS-13.13.0/GoogleMobileAds.xcframework/ios-arm64/GoogleMobileAds.framework/Headers
39M	gma
