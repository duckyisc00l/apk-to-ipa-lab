#!/bin/bash
# ci/natives/lx/robovm.sh OUT LIB.so...   (Mac)
# Translates an app's Android arm64 libraries and builds, for each MobiVM target (arm64 = iPhone, arm64-simulator):
#   OUT/<arch>/liblxapp.a     the translated code, the shim (bionic + JNI bridge) and Java_lab_natives_Lx_start0
#   OUT/<arch>/lib<name>.a    one tiny archive per library, so MobiVM counts it as linked in and
#                             System.loadLibrary("<name>") succeeds (lab.natives.Lx.start runs JNI_OnLoad)
#   OUT/libs.xml              <lib> lines for robovm.xml, pointing at OUT/current/ (link it to the arch being built)
#   OUT/translate.txt         what the translator did, per library
# LX_JAR (optional): the app's classes, so Java_* functions with arguments on the stack get them where Android puts them
set -euo pipefail
OUT="$1"; shift
HERE="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$OUT"; OUT="$(cd "$OUT" && pwd)"
# LX_ASSEMBLE_ONLY=1 (Linux, in build.sh prep): translate and assemble lx.s for both targets, then stop; the Mac finds
# OUT/<arch>/o/lx.o and OUT/translate.txt already there and skips both steps (assembling a big library takes GBs)
NAMES=""; for so in "$@"; do n="$(basename "$so" .so)"; NAMES="$NAMES ${n#lib}"; done
PRE=0; [ -f "$OUT/arm64/o/lx.o" ] && [ -f "$OUT/arm64-simulator/o/lx.o" ] && [ -f "$OUT/translate.txt" ] && [ -z "${LX_ASSEMBLE_ONLY:-}" ] && PRE=1
sh "$HERE/shim/mknames.sh" "$OUT/names" > /dev/null
if [ "$PRE" = 0 ]; then
  python3 -I "$HERE/translate.py" "$OUT/tr" --shim-names "$OUT/names/names.txt" --passthrough "$OUT/names/passthrough.txt" ${LX_JAR:+--jar "$LX_JAR"} "$@" > "$OUT/translate.txt"
fi
# Vulkan (Unreal 5, Godot 4, Unity's Vulkan builds): when a library names libvulkan or Vulkan's loader entry, MoltenVK
# (Vulkan over Metal, Apache-2.0, Khronos's release) is linked in and shim/lx_vulkan.c hands it Vulkan's calls
# For now only for the engines that need it (Unreal 5 has no OpenGL ES 3.0 path; Godot 4); Unity keeps its OpenGL ES
# renderer, which runs, until Vulkan on MoltenVK is proven. LX_VULKAN=1 turns it on for any app, LX_VULKAN=0 off.
VKENG=""; for so in "$@"; do case "$(basename "$so")" in libUnreal.so|libUE4.so|libgodot_android.so) VKENG=1;; esac; done
[ "${LX_VULKAN:-}" = 1 ] && VKENG=1; [ "${LX_VULKAN:-}" = 0 ] && VKENG=""
VK=""; if [ -z "${LX_ASSEMBLE_ONLY:-}" ] && [ -n "$VKENG" ] && grep -lqa -e 'libvulkan.so' -e 'vkGetInstanceProcAddr' "$@" 2>/dev/null; then
  MVK="${LX_MOLTENVK:-$HOME/.cache/lx-moltenvk}"
  if [ ! -d "$MVK/MoltenVK" ]; then
    # MoltenVK-all.tar has the iPhone and the Simulator libraries (the -ios one had no Simulator library, Dec 22)
    mkdir -p "$MVK"; for t in MoltenVK-all.tar MoltenVK-ios.tar; do
      curl -sSfL --retry 3 -o "$MVK/mvk.tar" "https://github.com/KhronosGroup/MoltenVK/releases/latest/download/$t" && tar -xf "$MVK/mvk.tar" -C "$MVK" && rm -f "$MVK/mvk.tar" && break
    done
    [ -d "$MVK/MoltenVK" ] || echo "lx: MoltenVK could not be fetched; Vulkan stays off (engines use OpenGL ES)"
  fi
  [ -d "$MVK/MoltenVK" ] && VK=1
fi
for arch in arm64 arm64-simulator; do
  case "$arch" in
    arm64) T=(-target arm64-apple-ios14.0);         SDK=iphoneos;;
    *)     T=(-target arm64-apple-ios14.0-simulator); SDK=iphonesimulator;;
  esac
  D="$OUT/$arch"; mkdir -p "$D/o" "$D/stub"
  if [ "$PRE" = 0 ]; then (cd "$OUT/tr" && clang "${T[@]}" -c lx.s -o "$D/o/lx.o"); fi   # .incbin finds lx*.bin beside lx.s
  [ -n "${LX_ASSEMBLE_ONLY:-}" ] && continue
  T+=(-isysroot "$(xcrun --sdk "$SDK" --show-sdk-path)")
  (cd "$D/o" && clang "${T[@]}" -O2 -w -c "$HERE"/shim/*.c "$HERE"/shim/*.s "$OUT/names/lx_names.c")
  if [ -n "$VK" ]; then
    case "$arch" in arm64) want='/ios-arm64/';; *) want='/ios-arm64*simulator/';; esac   # not tvOS's or visionOS's
    A=$(find "$MVK/MoltenVK" -name 'libMoltenVK.a' -path "*$want*" | head -1)
    if [ -n "$A" ]; then cp "$A" "$D/libMoltenVK.a"; (cd "$D/o" && clang "${T[@]}" -O2 -w -c "$HERE/vk/on.c" -o vk.o); echo "lx: $arch: Vulkan from ${A#$MVK/}" >> "$OUT/translate.txt"
    else
      echo "lx: $arch: no MoltenVK library ($(find "$MVK/MoltenVK" -name 'libMoltenVK.a' | sed "s|$MVK/||" | tr '\n' ' ')); Vulkan stays off there" | tee -a "$OUT/translate.txt"
      (cd "$D/o" && clang "${T[@]}" -O2 -w -c "$HERE/vk/off.c" -o vk.o)
      echo "char lx_no_moltenvk;" > "$D/stub/nomvk.c"; clang "${T[@]}" -c "$D/stub/nomvk.c" -o "$D/stub/nomvk.o"; libtool -static -o "$D/libMoltenVK.a" "$D/stub/nomvk.o" 2>/dev/null   # same link line for both targets
    fi
  else (cd "$D/o" && clang "${T[@]}" -O2 -w -c "$HERE/vk/off.c" -o vk.o); fi
  libtool -static -o "$D/liblxapp.a" "$D"/o/*.o 2>/dev/null
  for n in $NAMES; do
    echo "char lx_linked_$(echo "$n" | tr -c 'A-Za-z0-9_' '_');" > "$D/stub/$n.c"
    clang "${T[@]}" -c "$D/stub/$n.c" -o "$D/stub/$n.o"
    libtool -static -o "$D/lib$n.a" "$D/stub/$n.o" 2>/dev/null
  done
done
if [ -n "${LX_ASSEMBLE_ONLY:-}" ]; then rm -rf "$OUT/tr"; echo "lx: assembled$NAMES for the Mac to link"; exit 0; fi
[ "$PRE" = 1 ] && echo "lx: translation and assembly done on Linux; compiled the shim here"
ln -sfn arm64 "$OUT/current"
{ echo "<lib>$OUT/current/liblxapp.a</lib>"; for n in $NAMES; do echo "<lib>$OUT/current/lib$n.a</lib>"; done
  [ -f "$OUT/arm64/libMoltenVK.a" ] && echo "<lib>$OUT/current/libMoltenVK.a</lib>"; } > "$OUT/libs.xml"
if [ -f "$OUT/arm64/libMoltenVK.a" ]; then echo "<framework>Metal</framework><framework>IOSurface</framework>" > "$OUT/frameworks.xml"; echo "lx: Vulkan on MoltenVK linked in"
  L=$(find "$MVK" -maxdepth 3 -iname 'LICENSE*' | head -1); [ -n "$L" ] && cp "$L" "$OUT/MoltenVK-LICENSE.txt"   # Apache-2.0: shipped with the app
else rm -f "$OUT/frameworks.xml"; fi
echo "lx: translated$NAMES for MobiVM ($(grep -c . "$OUT/libs.xml") archives per target)"
