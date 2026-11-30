#!/bin/bash
# PC route, C2: unpack a downloaded PC build into a NEW empty folder. Never runs anything from it.
# usage: unpack.sh <file> <out dir>
f="$1"; out="$2"; mkdir -p "$out"
[ -z "$(ls -A "$out")" ] || { echo "out dir not empty: $out"; exit 1; }
t=$(file -b "$f"); low=$(echo "$f" | tr A-Z a-z)
echo "file type: $t"
case "$low" in
  *.tar.gz|*.tgz|*.tar.xz|*.tar.bz2|*.tar) tar xf "$f" -C "$out" ;;
  *.deb) dpkg-deb -x "$f" "$out" ;;
  *.msi) 7z x -y -o"$out" "$f" >/dev/null ;;
  *.love|*.zip|*.7z|*.rar|*.dmg|*.appimage|*.exe)
     if echo "$t" | grep -qi 'Inno Setup'; then innoextract -d "$out" "$f"; else 7z x -y -o"$out" "$f" > /tmp/7z.log 2>&1 || { tail -5 /tmp/7z.log; }; fi ;;
  *) 7z x -y -o"$out" "$f" >/dev/null 2>&1 || cp "$f" "$out/" ;;
esac
# a zip inside a zip (itch/GitHub habit): open it once
n=$(find "$out" -maxdepth 1 -type f | wc -l); d=$(find "$out" -maxdepth 1 -type d | wc -l)
if [ "$n" = 1 ] && [ "$d" = 1 ]; then g=$(find "$out" -maxdepth 1 -type f); case "$(echo $g | tr A-Z a-z)" in *.zip|*.7z|*.tar.*) "$0" "$g" "$out/inner" ;; esac; fi
echo "unpacked: $(find "$out" -type f | wc -l) files, $(du -sh "$out" | cut -f1)"
