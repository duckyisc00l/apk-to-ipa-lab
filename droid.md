# Android-lite: PersonalDNSfilter

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 158 classes
ctorfix: 28 shared return tails copied onto their paths in 15 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 41 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 158 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 5 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.4% (2306 of 2319 framework uses), 2 missing classes, 0 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 595 classes, 3516 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.TileService (10)
- android.service.quicksettings.Tile (3)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
- android.service.quicksettings: 13
verify: 0 of 3516 app methods have code the JVM cannot map
autostub: 2 classes generated (1 overrides inherited from the runtime), 0 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- VPN: this build can't make an iPhone VPN (no Network Extension)

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 42 views measured
- one-view relayout: 0.09 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dnsfilter.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: VPN: this build can't make an iPhone VPN (no Network Extension)
```

## Not covered yet: Android parts the app called while running (calls)
- VPN: this build can't make an iPhone VPN (no Network Extension) (2)
missing parts: 1 Android part called but not translated; 99.4% of Android uses covered
java library: 12 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 2 classes generated (1 overrides inherited from the runtime), 0 members added, 0 filled in
app: personalDNSfilter 1.50.61.5 (1506105), orientation any
icon: lab-appicon.png, with an asset catalog
iPhone extensions: vpn
reach: 3938 methods, under 60000: every class is kept
case fix: no class names that differ only in case
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 8601m
classes unchanged since the last x86_64-simulator build: 0 of 2843 (no earlier build here)
Simulator build: exit 0 in 341 s
appex: VPN extension com.duckyisc00l.personaldnsfilter.vpn added for dnsfilter.android.DNSFilterService (75 MB, a copy of the app's program); it switches on only with a paid Apple developer account's signing (Network Extensions)
classes unchanged since the last arm64 build: 0 of 2843 (no earlier build here)
iPhone build: exit 0 in 237 s
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-ph27492n/Payload/PersonalDNSfilter.app/PlugIns/VPN.appex: replacing existing signature
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-ph27492n/Payload/PersonalDNSfilter.app: replacing existing signature
appex: VPN extension com.duckyisc00l.personaldnsfilter.vpn added for dnsfilter.android.DNSFilterService (34 MB, a copy of the app's program); it switches on only with a paid Apple developer account's signing (Network Extensions)
IPA: debug symbols moved out to PersonalDNSfilter-symbols.zip (28.7 MB -> 20.6 MB)
total 56736
drwxr-xr-x   6 runner  staff       192 Dec 29 22:59 .
drwxr-xr-x  17 runner  staff       544 Dec 29 22:55 ..
-rw-r--r--   1 runner  staff   8096870 Dec 29 22:59 PersonalDNSfilter-symbols.zip
drwxrwxrwx  17 runner  staff       544 Dec 29 22:59 PersonalDNSfilter.app
drwxrwxrwx   3 runner  staff        96 Dec 29 22:59 PersonalDNSfilter.app.dSYM
-rw-r--r--   1 runner  staff  20649575 Dec 29 22:59 PersonalDNSfilter.ipa
missing parts: 1 Android part called but not translated; 99.4% of Android uses covered; IPA built
