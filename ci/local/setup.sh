#!/bin/bash
# One-time setup for converting on your own PC: Linux, or Windows through WSL (the Windows app runs this for you).
#   ci/local/setup.sh            run as root (or with sudo): installs the system packages, then the per-user tools
#   ci/local/setup.sh --user     only the per-user part (no root needed): the stand-in Xcode and the cached tools
#   ci/local/setup.sh --system   only the system packages (the Linux app runs this through pkexec, then --user)
# Then convert with:  ci/local/convert.sh <app.apk|.xapk|.apkm|.apks|.aab> <out folder> [Name]
# Everything per-user goes in $APK2IPA_HOME (default ~/.apk2ipa), about 1 GB once a first app has been converted.
set -euo pipefail
LAB="$(cd "$(dirname "$0")/../.." && pwd)"
H="${APK2IPA_HOME:-$HOME/.apk2ipa}"
say() { echo "[setup] $*"; }

if [ "${1:-}" != --user ]; then
  if [ "$(id -u)" != 0 ]; then SUDO=sudo; else SUDO=""; fi
  command -v apt-get > /dev/null || { say "this needs an apt-based Linux (Ubuntu, Debian, Mint, Pop!_OS...): install Java 17, clang, lld, llvm, lzfse, python3-pil and jq yourself, then run: $0 --user"; exit 1; }
  say "system packages (Java 17, Python, LLVM/clang/lld, lzfse, zip tools)"
  export DEBIAN_FRONTEND=noninteractive
  $SUDO apt-get update -qq
  $SUDO apt-get install -y -qq --no-install-recommends ca-certificates curl git unzip zip file binutils jq \
    openjdk-17-jdk-headless python3 python3-pip python3-pil python3-cairosvg python3-venv \
    clang lld llvm lzfse $( [ -n "${WSL_DISTRO_NAME:-}" ] || echo python3-tk python3-nacl) > /dev/null
  say "Python packages (androguard for web apps, anthropic for the optional AI fill-in)"
  for p in androguard anthropic; do
    PIP_BREAK_SYSTEM_PACKAGES=1 python3 -m pip install -q --root-user-action=ignore "$p" || say "($p didn't install: only needed for web apps or the AI fill-in)"
  done
  [ "${1:-}" = --system ] && { say "system packages done"; exit 0; }
fi

mkdir -p "$H/tmp" "$H/bin"
say "stand-in Xcode (iPhone SDK from theos/sdks, LLVM's Mach-O tools)"
"$LAB/ci/nomac/setup.sh" "$H/xcode" | tail -1
cp "$LAB/ci/local/gh.py" "$H/bin/gh"; chmod +x "$H/bin/gh"
# the tools the converter downloads on first use, fetched now so the first conversion is quicker
export PATH="$H/bin:$H/xcode/bin:$PATH" BUNDLE_TOOLS="$H/bundle-tools"
"$LAB/ci/bundle/tools.sh" > /dev/null 2>&1 || say "APKEditor/bundletool not fetched now (only split packages need them; tried again later)"
[ -s "$H/tmp/apktool.jar" ] || gh release download -R iBotPeaches/Apktool -p 'apktool_*.jar' -O "$H/tmp/apktool.jar" 2>/dev/null || say "apktool not fetched now (tried again on first use)"
java -version 2>&1 | head -1
say "ready. Convert with: $LAB/ci/local/convert.sh <app file> <out folder> [Name]"
