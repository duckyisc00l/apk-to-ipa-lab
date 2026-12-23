#!/bin/bash
# Build iPhone apps without a Mac (Linux, or Windows through WSL2): a stand-in "Xcode" folder that MobiVM accepts.
#   ci/nomac/setup.sh [dir]        (default ~/.nomac)  then:  export PATH=<dir>/bin:$PATH
# MobiVM's compiler already runs on Linux (it ships a Linux LLVM); for iPhone builds it only looks for Xcode's tools.
# This gives it: xcode-select/xcrun stand-ins, clang/clang++ that target iOS and link with lld's Mach-O linker,
# LLVM's lipo/strip/otool/dsymutil, a Python plutil, an iPhoneOS SDK (text stubs of Apple's libraries, from theos/sdks),
# and no-op codesign/symbols (the IPA stays unsigned; SideStore or LiveContainer signs it on install).
# Needs: clang, lld, llvm (18 or newer), python3, git. Ubuntu/WSL: sudo apt install clang lld llvm python3 git
# The Simulator app is built here too (an iPhoneSimulator SDK made from the same text stubs: simsdk.py), so a Mac is
# only needed to RUN it. Not covered: Xcode's actool (carwriter.py writes the icon pack instead).
set -euo pipefail
N="${1:-$HOME/.nomac}"; SDKV="${NOMAC_SDK:-iPhoneOS16.5}"
X="$N/Xcode.app/Contents/Developer"; P="$X/Platforms/iPhoneOS.platform"; T="$X/Toolchains/XcodeDefault.xctoolchain/usr/bin"
LV=$(ls -d /usr/lib/llvm-* 2>/dev/null | sort -V | tail -1); L="${NOMAC_LLVM:-$LV/bin}"
for t in clang clang++ ld64.lld llvm-lipo llvm-otool; do command -v "$t" >/dev/null || [ -x "$L/$t" ] || { echo "missing: $t (install clang, lld and llvm)"; exit 1; }; done
mkdir -p "$P/Developer/SDKs" "$T" "$N/bin"
if [ ! -d "$P/Developer/SDKs/$SDKV.sdk" ]; then   # SDKs/ must hold a real folder: MobiVM reads ../../../Info.plist from it
  rm -rf "$N/sdks"; GIT_LFS_SKIP_SMUDGE=1 git clone -q --depth 1 --filter=blob:none --sparse https://github.com/theos/sdks "$N/sdks"
  git -C "$N/sdks" sparse-checkout set "$SDKV.sdk"; mv "$N/sdks/$SDKV.sdk" "$P/Developer/SDKs/"; rm -rf "$N/sdks"
fi
# The app says which SDK it was linked against, and iOS switches some behaviour on that number. A GitHub Mac links with
# iOS 26's SDK, so the same number goes in here: an app built without a Mac then behaves like one built on a Mac.
AS="${NOMAC_SDK_AS:-26.2}"
python3 -I - "$P/Developer/SDKs/$SDKV.sdk" "$AS" <<'PYV'
import json, os, plistlib, sys
sdk, v = sys.argv[1:3]
for f, load, dump in (("SDKSettings.plist", lambda p: plistlib.load(open(p, "rb")), lambda o, p: plistlib.dump(o, open(p, "wb"))),
                      ("SDKSettings.json", lambda p: json.load(open(p)), lambda o, p: json.dump(o, open(p, "w")))):
    p = os.path.join(sdk, f)
    if os.path.exists(p):
        o = load(p); o["Version"] = v; o["CanonicalName"] = f"iphoneos{v}"; dump(o, p)
PYV
python3 -I "$(dirname "$0")/newer.py" "$P/Developer/SDKs/$SDKV.sdk"
# the Simulator's SDK: the same headers, the stubs relabelled from iPhone to iPhone Simulator (Apple ships the same
# libraries and names in both). Links to it carry the platform the Simulator checks for.
SP="$X/Platforms/iPhoneSimulator.platform"; SIMV="${SDKV/iPhoneOS/iPhoneSimulator}"
if [ ! -f "$SP/Developer/SDKs/$SIMV.sdk/SDKSettings.plist" ] || ! grep -q "$AS" "$SP/Developer/SDKs/$SIMV.sdk/SDKSettings.json" 2>/dev/null; then
  mkdir -p "$SP/Developer/SDKs"; rm -rf "$SP/Developer/SDKs/$SIMV.sdk"
  python3 -I "$(dirname "$0")/simsdk.py" "$P/Developer/SDKs/$SDKV.sdk" "$SP/Developer/SDKs/$SIMV.sdk"
fi
plist() { printf '<?xml version="1.0" encoding="UTF-8"?>\n<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">\n<plist version="1.0"><dict>%s</dict></plist>\n' "$2" > "$1"; }
plist "$N/Xcode.app/Contents/Info.plist" '<key>CFBundleShortVersionString</key><string>14.3</string><key>DTXcode</key><string>1430</string><key>DTXcodeBuild</key><string>14E222b</string>'
plist "$N/Xcode.app/Contents/version.plist" '<key>ProductBuildVersion</key><string>14E222b</string><key>CFBundleShortVersionString</key><string>14.3</string>'
plist "$P/Info.plist" '<key>CFBundleIdentifier</key><string>com.apple.platform.iphoneos</string><key>AdditionalInfo</key><dict><key>DTPlatformVersion</key><string>'"$AS"'</string><key>DTPlatformName</key><string>iphoneos</string></dict>'
plist "$P/version.plist" '<key>ProductBuildVersion</key><string>20F65</string>'
plist "$SP/Info.plist" '<key>CFBundleIdentifier</key><string>com.apple.platform.iphonesimulator</string><key>AdditionalInfo</key><dict><key>DTPlatformVersion</key><string>'"$AS"'</string><key>DTPlatformName</key><string>iphonesimulator</string></dict>'
cp "$P/version.plist" "$SP/version.plist"
printf '#!/bin/sh\necho "%s"\n' "$X" > "$N/bin/xcode-select"
cat > "$N/bin/xcrun" <<E
#!/bin/bash
# xcrun stand-in: -f/--find prints a tool's path, --show-sdk-* the SDK, otherwise runs the tool
T="$T"; SDK="$P/Developer/SDKs/$SDKV.sdk"; SIMSDK="$SP/Developer/SDKs/$SIMV.sdk"; find=""; show=""; SDKVER="$AS"
E
cat >> "$N/bin/xcrun" <<'E'
while [ $# -gt 0 ]; do case "$1" in
  -sdk|--sdk) shift; case "$1" in iphonesimulator*) SDK="$SIMSDK" ;; esac ;; -f|--find) find=1 ;; --show-sdk-path) show=path ;; --show-sdk-version) show=ver ;; --show-sdk-platform-path) show=plat ;;
  -v|--verbose|-l|--log|-n|--no-cache|-r|--run) ;; *) break ;; esac; shift; done
case "$show" in path) echo "$SDK"; exit 0;; ver) echo "$SDKVER"; exit 0;; plat) echo "$(dirname "$(dirname "$(dirname "$SDK")")")"; exit 0;; esac
t="$1"; shift; p="$T/$t"; [ -x "$p" ] || p=$(command -v "$t" || true)
if [ -n "$find" ]; then [ -n "$p" ] && { echo "$p"; exit 0; }; echo "xcrun: error: unable to find utility \"$t\"" >&2; exit 1; fi
exec "$p" "$@"
E
# (the -rename_section options: lld puts each section after the last in the order it meets them, and a big engine's 200 MB of
#  code then sits between MobiVM's functions and what they call, further than a branch reaches; Apple's linker keeps
#  the small code sections beside __text)
for c in clang clang++; do cat > "$T/$c" <<E
#!/bin/bash
# $c for iPhone: -arch X becomes an iOS target, linking goes through lld's Mach-O linker
a=(); arch=arm64; min=14.0; rt="$N/lib/librt-ios.a"
while [ \$# -gt 0 ]; do case "\$1" in
  -c|-E|-S|-fsyntax-only) rt=""; a+=("\$1") ;; --target=*simulator|*-ios*-simulator) [ -n "\$rt" ] && rt="$N/lib/librt-sim.a"; a+=("\$1") ;;
  -arch) arch="\$2"; shift ;; -miphoneos-version-min=*|-mios-version-min=*) min="\${1#*=}" ;; *) a+=("\$1") ;; esac; shift; done
exec "$(command -v $c || echo "$L/$c")" -target \$arch-apple-ios\$min -fuse-ld=lld -Wno-unused-command-line-argument "\${a[@]}" \${rt:+-Wl,\$rt -Wl,-adhoc_codesign -Wl,-rename_section,__TEXT,__textcoal_nt,__TEXT,__text -Wl,-rename_section,__TEXT,__lx_jni,__TEXT,__text -Wl,-rename_section,__TEXT,__lx_stubs,__TEXT,__text -Wl,-rename_section,__TEXT,__lx_missing,__TEXT,__text}
E
done
# clang's own run-time helpers for Apple systems come with Xcode only: the ones apps use (the "is this iOS version new
# enough" check behind @available), one small library per target
mkdir -p "$N/lib"; for v in arm64-apple-ios14.0:ios arm64-apple-ios14.0-simulator:sim; do
  CL="$(command -v clang || echo "$L/clang")"; "$CL" -target "${v%%:*}" -O2 -ffreestanding -c "$(dirname "$0")/rt.c" -o "$N/lib/rt-${v#*:}.o" && rm -f "$N/lib/librt-${v#*:}.a" \
    && "$( [ -x "$L/llvm-ar" ] && echo "$L/llvm-ar" || command -v llvm-ar)" rcs --format=darwin "$N/lib/librt-${v#*:}.a" "$N/lib/rt-${v#*:}.o"; done
for p in otool:llvm-otool install_name_tool:llvm-install-name-tool nm:llvm-nm lipo:llvm-lipo strip:llvm-strip dsymutil:dsymutil bitcode_strip:llvm-bitcode-strip ld:ld64.lld; do
  src="$L/${p#*:}"; [ -x "$src" ] || src=$(command -v "${p#*:}"); ln -sf "$src" "$T/${p%%:*}"; done
src="$L/llvm-libtool-darwin"; [ -x "$src" ] || src=$(command -v llvm-libtool-darwin || true); [ -n "$src" ] && { ln -sf "$src" "$T/libtool"; ln -sf "$src" "$N/bin/libtool"; }
cp "$(dirname "$0")/plutil.py" "$T/plutil"
for t in codesign codesign_allocate symbols; do printf '#!/bin/sh\n# stand-in: nothing to do for an unsigned IPA\nexit 0\n' > "$T/$t"; done
cp "$T/codesign" "$N/bin/codesign"
for f in "$N/bin/"* "$T/"*; do [ -L "$f" ] || chmod +x "$f"; done   # links point at the system's own LLVM tools, already runnable
echo "ready: export PATH=$N/bin:\$PATH   (then: ci/droid/build.sh <apk> <Name> out all)"
