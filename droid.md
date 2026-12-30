# Android-lite: VpnCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 9 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 0 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 29 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 9 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (128 of 128 framework uses), 0 missing classes, 0 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 446 classes, 2303 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2303 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-app` -> saved 01-app.png
- `expect text:VPN: off` -> PASS
- `tap text:Connect` -> ok
- `wait 1000` -> ok
- `shot 02-after-connect` -> saved 02-after-connect.png
- `expect text:VPN: not allowed` -> PASS

## Missing Android features hit
- VPN: this build can't make an iPhone VPN (no Network Extension)

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 11 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.vpncheck density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: VPN: this build can't make an iPhone VPN (no Network Extension)
```

## Not covered yet: Android parts the app called while running (calls)
- VPN: this build can't make an iPhone VPN (no Network Extension) (2)
missing parts: 1 Android part called but not translated; 100.0% of Android uses covered
java library: 14 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: VPN Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
iPhone extensions: vpn
reach: 2664 methods, under 60000: every class is kept
case fix: no class names that differ only in case
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 8601m
classes unchanged since the last x86_64-simulator build: 0 of 3130 (no earlier build here)
Simulator build: exit 0 in 275 s
appex: VPN extension com.duckyisc00l.vpncheck.vpn added for lab.vpncheck.CheckVpn (78 MB, a copy of the app's program); it switches on only with a paid Apple developer account's signing (Network Extensions)
classes unchanged since the last arm64 build: 0 of 3130 (no earlier build here)
iPhone build: exit 0 in 255 s
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-rb7fzdc0/Payload/VpnCheck.app/PlugIns/VPN.appex: replacing existing signature
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-rb7fzdc0/Payload/VpnCheck.app: replacing existing signature
appex: VPN extension com.duckyisc00l.vpncheck.vpn added for lab.vpncheck.CheckVpn (35 MB, a copy of the app's program); it switches on only with a paid Apple developer account's signing (Network Extensions)
IPA: debug symbols moved out to VpnCheck-symbols.zip (29.0 MB -> 20.6 MB)
total 58664
drwxr-xr-x   6 runner  staff       192 Dec 30 01:31 .
drwxr-xr-x  17 runner  staff       544 Dec 30 01:27 ..
-rw-r--r--   1 runner  staff   8354609 Dec 30 01:31 VpnCheck-symbols.zip
drwxrwxrwx  10 runner  staff       320 Dec 30 01:31 VpnCheck.app
drwxrwxrwx   3 runner  staff        96 Dec 30 01:31 VpnCheck.app.dSYM
-rw-r--r--   1 runner  staff  20631904 Dec 30 01:31 VpnCheck.ipa
missing parts: 1 Android part called but not translated; 100.0% of Android uses covered; IPA built
