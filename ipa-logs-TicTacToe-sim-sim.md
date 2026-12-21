SUMMARY: PASS. launched, still running, crash reports 0, steps 11 ok / 0 failed, expects 2 passed / 0 failed

app: com.duckyisc00l.tictactoe (App)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.tictactoe: 16464
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-start
tapon "Start" (at 301 846)
expect "Restart Game": PASS
tap 50% 50% (try 5)
shot 1-centre
tap 31% 41% (input stopped part way: may have gone through)
tap 69% 59% (try 4)
tap 69% 41%
tap 31% 59% (try 6)
tap 50% 41% (try 3)
tap 31% 50% (try 4)
tap 69% 50% (try 6)
tap 50% 59% (try 3)
shot 2-end
tap 50% 20% (try 5)
shot 3-score
ui score: Tic-Tac-Toe | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page
expect "Restart Game": PASS
after the steps: still running
fps: median 9, p10 3, best 9 over 2 seconds of motion (124 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:1: objc[16464]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x139828310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:76: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:83: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:172: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 3EA68071-D913-4C39-B3C0-C34456341B02])
sim-applog.log:228: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:229: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:303: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:304: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:305: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:386: [com.apple.xpc:connection] [0x135c6a080] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:397: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:423: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:456: [com.apple.WebKit:ResourceLoadStatistics] WebContent[16529] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:462: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:524: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:701: [com.apple.BoardServices:XPCErrors] WebContent[16529] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:729: [com.apple.DataDeliveryServices:Query] WebContent[16529] Error for queryMetaDataSync: 2
sim-applog.log:883: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:887: [com.apple.xpc:connection] [0x1063e3340] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x2 similar]
sim-applog.log:888: [com.apple.xpc:connection] [0x1063e3340] invalidated after a failed init   [x2 similar]
sim-applog.log:923: [com.apple.TextInputUI:CandidateGeneration] Attempted to update accumulator from source type: 0, after completion has already been called for token:[4B011B23]. This is an error and will be ignored.
## last lines of the app's output
objc[16464]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x139828310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x1393a8398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
## app's system log (last lines, full in sim-applog.log)
}>> final result: (
) was cached: 1, cachedOnly: 0
2026-12-21 21:15:00.744 Df App[16464:c58b] [com.apple.DataDeliveryServices:Query] WebContent[16529] assetsForQuery: <query: com.apple.MobileAsset.LinguisticData, locO: 1, iO: 1, latO: 1, cO: 0, <filter: {
    AssetLocale = "{(\134n    \134"en_US\134",\134n    en\134n)}";
}>> final result: (
    "Optional-en::9e5af7e2cffff3cded5db21909fd7d3a58b4ed43.asset"
) was cached
2026-12-21 21:15:00.745 Df App[16464:c58b] [com.apple.DataDeliveryServices:Query] WebContent[16529] assetsForQuery: <query: com.apple.MobileAsset.LinguisticDataAuto, locO: 1, iO: 1, latO: 1, cO: 0, <filter: {
    AssetLocale = "{(\134n    \134"en_US\134",\134n    en\134n)}";
}>> final result: (
) was cached: 1, cachedOnly: 0
2026-12-21 21:15:00.745 Df App[16464:c58b] [com.apple.DataDeliveryServices:Query] WebContent[16529] assetsForQuery: <query: com.apple.MobileAsset.LinguisticData, locO: 1, iO: 1, latO: 1, cO: 0, <filter: {
    AssetLocale = "{(\134n    \134"en_US\134",\134n    en\134n)}";
}>> final result: (
    "Optional-en::9e5af7e2cffff3cded5db21909fd7d3a58b4ed43.asset"
) was cached
2026-12-21 21:15:00.745 Df App[16464:c58b] [com.apple.DataDeliveryServices:Query] WebContent[16529] assetsForQuery: <query: com.apple.MobileAsset.LinguisticDataAuto, locO: 1, iO: 1, latO: 1, cO: 0, <filter: {
    AssetLocale = "{(\134n    \134"en_US\134",\134n    en\134n)}";
}>> final result: (
) was cached: 1, cachedOnly: 0
2026-12-21 21:15:00.745 Df App[16464:c58b] [com.apple.DataDeliveryServices:Query] WebContent[16529] assetsForQuery: <query: com.apple.MobileAsset.LinguisticData, locO: 1, iO: 1, latO: 1, cO: 0, <filter: {
    AssetLocale = "{(\134n    \134"en_US\134",\134n    en\134n)}";
}>> final result: (
    "Optional-en::9e5af7e2cffff3cded5db21909fd7d3a58b4ed43.asset"
) was cached
## where the time went
+0s start
+3s signed
+345s booted, home screen up
+366s installed
+452s launched
+567s watched 30s
+567s input tool ready
+948s steps done
+987s recording turned into GIF and contact sheet
+996s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+7s] Pillow ready
[+27s] frames.swift compiled
[+27s] all ready
