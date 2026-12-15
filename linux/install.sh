#!/bin/bash
# APK to IPA for Linux: installs the app (a window like APK2IPA.exe on Windows) and the converter it uses.
#   curl -fsSL https://raw.githubusercontent.com/duckyisc00l/apk-to-ipa-lab/main/linux/install.sh | bash
#   bash install.sh --remove       takes it all off again (your IPAs in ~/APK2IPA stay)
# Needs an apt-based Linux (Ubuntu, Debian, Mint, Pop!_OS...) on x86-64. Asks for your password once, for the
# system packages (Java 17, LLVM/clang, Python's Tk). Everything else goes in ~/.apk2ipa (about 1 GB).
# APK2IPA_LAB=owner/repo installs from another copy of the lab (your own fork, say).
set -euo pipefail
LABREPO="${APK2IPA_LAB:-duckyisc00l/apk-to-ipa-lab}"
H="${APK2IPA_HOME:-$HOME/.apk2ipa}"
BIN="$HOME/.local/bin"; APPS="${XDG_DATA_HOME:-$HOME/.local/share}/applications"
say() { echo "[APK to IPA] $*"; }

if [ "${1:-}" = --remove ]; then
  rm -rf "$H" "$BIN/apk2ipa" "$APPS/apk2ipa.desktop" "${XDG_CONFIG_HOME:-$HOME/.config}/apk2ipa"
  command -v secret-tool > /dev/null && { secret-tool clear app apk2ipa item github_token; secret-tool clear app apk2ipa item ai_key; } 2>/dev/null || true
  say "removed (the system packages it installed stay; your IPAs in ~/APK2IPA stay)"; exit 0
fi

[ "$(uname -m)" = x86_64 ] || { say "this needs a 64-bit Intel or AMD PC (x86-64); yours is $(uname -m)"; exit 1; }
command -v apt-get > /dev/null || { say "this needs an apt-based Linux (Ubuntu, Debian, Mint, Pop!_OS...)"; exit 1; }
if [ "$(id -u)" != 0 ]; then SUDO=sudo; else SUDO=""; fi
command -v git > /dev/null || { say "installing git"; $SUDO apt-get update -qq; $SUDO apt-get install -y -qq git > /dev/null; }

if [ -d "$H/lab/.git" ]; then
  say "getting the newest translator"; git -C "$H/lab" pull -q --ff-only
else
  say "downloading the translator ($LABREPO)"; mkdir -p "$H"; git clone -q --depth 1 "https://github.com/$LABREPO" "$H/lab"
fi
say "installing the converter's tools (your password is asked once, for the system packages)"
APK2IPA_HOME="$H" bash "$H/lab/ci/local/setup.sh"

mkdir -p "$BIN" "$APPS"
printf '#!/bin/sh\nexec python3 "%s/lab/linux/apk2ipa.py" "$@"\n' "$H" > "$BIN/apk2ipa"; chmod +x "$BIN/apk2ipa"
cat > "$APPS/apk2ipa.desktop" <<DESK
[Desktop Entry]
Type=Application
Name=APK to IPA
Comment=Convert Android apps to iPhone apps
Exec=$BIN/apk2ipa
Icon=$H/lab/linux/apk2ipa.png
Terminal=false
Categories=Development;Utility;
DESK
command -v update-desktop-database > /dev/null && update-desktop-database -q "$APPS" 2>/dev/null || true
say "done. Open \"APK to IPA\" from your apps menu, or type: apk2ipa"
