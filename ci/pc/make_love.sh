#!/bin/bash
# PC route, LÖVE: turn a fused exe (zip glued to love.exe) or a loose game folder into a plain game.love.
# usage: make_love.sh <fused exe or .love> <out.love>      (reads only; the exe is never run)
set -e
in="$1"; out="$(cd "$(dirname "$2")" && pwd)/$(basename "$2")"
d=$(mktemp -d)
unzip -q -o "$in" -d "$d" 2>/tmp/unzip.err || { head -3 /tmp/unzip.err; }   # "extra bytes at the beginning" is the exe part: harmless
find "$d" -maxdepth 2 -name main.lua | head -3
root=$(dirname "$(find "$d" -maxdepth 2 -name main.lua | awk '{print length, $0}' | sort -n | head -1 | cut -d' ' -f2-)")
rm -f "$out"; (cd "$root" && zip -qr "$out" .)
ls -la "$out"; unzip -l "$out" | tail -1
