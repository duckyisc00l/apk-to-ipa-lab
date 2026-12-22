#!/bin/bash
# Build LabOffline.dylib on a Mac (iPhone arm64, and a Simulator copy for arm64 + x86_64). Usage: build.sh OUTDIR
set -e
H="$(cd "$(dirname "$0")" && pwd)"; O="$1"; mkdir -p "$O"
F=(-dynamiclib -fobjc-arc -O2 -framework Foundation -install_name @executable_path/Frameworks/LabOffline.dylib)
xcrun -sdk iphoneos clang -arch arm64 -miphoneos-version-min=12.0 "${F[@]}" -o "$O/LabOffline.dylib" "$H/LabOffline.m"
xcrun -sdk iphonesimulator clang -arch arm64 -arch x86_64 -mios-simulator-version-min=12.0 "${F[@]}" -o "$O/LabOffline-sim.dylib" "$H/LabOffline.m"
lipo -info "$O/LabOffline.dylib" "$O/LabOffline-sim.dylib"
