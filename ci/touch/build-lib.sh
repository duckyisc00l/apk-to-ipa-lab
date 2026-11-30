#!/bin/bash
# Build the touch overlay as a static library for an SDL2 app (LÖVE iOS): libtouch.a, device or simulator, universal.
# usage: build-lib.sh <iphoneos|iphonesimulator> <dir with SDL.h> <out.a>
set -e
sdk="$1"; sdlinc="$2"; out="$3"; here="$(cd "$(dirname "$0")" && pwd)/src"
if [ "$sdk" = iphoneos ]; then targets="arm64-apple-ios15.0"; else targets="arm64-apple-ios15.0-simulator x86_64-apple-ios15.0-simulator"; fi
tmp=$(mktemp -d); libs=""
for t in $targets; do
  mkdir -p "$tmp/$t"
  for f in TouchControls.m TCKeys.c TCAdapterSDL.m TCLoveHook.m; do
    xcrun -sdk "$sdk" clang -target "$t" -isysroot "$(xcrun --sdk "$sdk" --show-sdk-path)" -fobjc-arc -O2 -I"$here" -I"$sdlinc" -I"$sdlinc/.." \
      -c "$here/$f" -o "$tmp/$t/$f.o"
  done
  libtool -static -o "$tmp/$t.a" "$tmp/$t"/*.o; libs="$libs $tmp/$t.a"
done
if [ "$(echo $libs | wc -w)" = 1 ]; then cp $libs "$out"; else lipo -create $libs -output "$out"; fi
lipo -info "$out"
