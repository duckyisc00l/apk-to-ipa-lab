#!/bin/bash
# Build iPhone apps without a Mac (Linux, or Windows through WSL2): a stand-in "Xcode" folder that MobiVM accepts.
#   ci/nomac/setup.sh [dir]        (default ~/.nomac)  then:  export PATH=<dir>/bin:$PATH
# MobiVM's compiler already runs on Linux (it ships a Linux LLVM); for iPhone builds it only looks for Xcode's tools.
# This gives it: xcode-select/xcrun stand-ins, clang/clang++ that target iOS and link with lld's Mach-O linker,
# LLVM's lipo/strip/otool/dsymutil, a Python plutil, an iPhoneOS SDK (text stubs of Apple's libraries, from theos/sdks),
# and no-op codesign/symbols (the IPA stays unsigned; SideStore or LiveContainer signs it on install).
# Needs: clang, lld, llvm (18 or newer), python3, git. Ubuntu/WSL: sudo apt install clang lld llvm python3 git
# Not covered: the iPhone Simulator test run and Xcode's actool (build.sh then ships the icon as loose files).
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
plist() { printf '<?xml version="1.0" encoding="UTF-8"?>\n<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">\n<plist version="1.0"><dict>%s</dict></plist>\n' "$2" > "$1"; }
plist "$N/Xcode.app/Contents/Info.plist" '<key>CFBundleShortVersionString</key><string>14.3</string><key>DTXcode</key><string>1430</string><key>DTXcodeBuild</key><string>14E222b</string>'
plist "$N/Xcode.app/Contents/version.plist" '<key>ProductBuildVersion</key><string>14E222b</string><key>CFBundleShortVersionString</key><string>14.3</string>'
plist "$P/Info.plist" '<key>CFBundleIdentifier</key><string>com.apple.platform.iphoneos</string><key>AdditionalInfo</key><dict><key>DTPlatformVersion</key><string>16.5</string><key>DTPlatformName</key><string>iphoneos</string></dict>'
plist "$P/version.plist" '<key>ProductBuildVersion</key><string>20F65</string>'
printf '#!/bin/sh\necho "%s"\n' "$X" > "$N/bin/xcode-select"
cat > "$N/bin/xcrun" <<E
#!/bin/bash
# xcrun stand-in: -f/--find prints a tool's path, --show-sdk-* the SDK, otherwise runs the tool
T="$T"; SDK="$P/Developer/SDKs/$SDKV.sdk"; find=""; show=""
E
cat >> "$N/bin/xcrun" <<'E'
while [ $# -gt 0 ]; do case "$1" in
  -sdk|--sdk) shift ;; -f|--find) find=1 ;; --show-sdk-path) show=path ;; --show-sdk-version) show=ver ;; --show-sdk-platform-path) show=plat ;;
  -v|--verbose|-l|--log|-n|--no-cache|-r|--run) ;; *) break ;; esac; shift; done
case "$show" in path) echo "$SDK"; exit 0;; ver) echo 16.5; exit 0;; plat) echo "$(dirname "$(dirname "$(dirname "$SDK")")")"; exit 0;; esac
t="$1"; shift; p="$T/$t"; [ -x "$p" ] || p=$(command -v "$t" || true)
if [ -n "$find" ]; then [ -n "$p" ] && { echo "$p"; exit 0; }; echo "xcrun: error: unable to find utility \"$t\"" >&2; exit 1; fi
exec "$p" "$@"
E
for c in clang clang++; do cat > "$T/$c" <<E
#!/bin/bash
# $c for iPhone: -arch X becomes an iOS target, linking goes through lld's Mach-O linker
a=(); arch=arm64; min=14.0
while [ \$# -gt 0 ]; do case "\$1" in
  -arch) arch="\$2"; shift ;; -miphoneos-version-min=*|-mios-version-min=*) min="\${1#*=}" ;; *) a+=("\$1") ;; esac; shift; done
exec "$(command -v $c || echo "$L/$c")" -target \$arch-apple-ios\$min -fuse-ld=lld -Wno-unused-command-line-argument "\${a[@]}"
E
done
for p in otool:llvm-otool install_name_tool:llvm-install-name-tool nm:llvm-nm lipo:llvm-lipo strip:llvm-strip dsymutil:dsymutil bitcode_strip:llvm-bitcode-strip ld:ld64.lld; do
  src="$L/${p#*:}"; [ -x "$src" ] || src=$(command -v "${p#*:}"); ln -sf "$src" "$T/${p%%:*}"; done
cp "$(dirname "$0")/plutil.py" "$T/plutil"
for t in codesign codesign_allocate symbols; do printf '#!/bin/sh\n# stand-in: nothing to do for an unsigned IPA\nexit 0\n' > "$T/$t"; done
cp "$T/codesign" "$N/bin/codesign"
for f in "$N/bin/"* "$T/"*; do [ -L "$f" ] || chmod +x "$f"; done   # links point at the system's own LLVM tools, already runnable
echo "ready: export PATH=$N/bin:\$PATH   (then: ci/droid/build.sh <apk> <Name> out all)"
