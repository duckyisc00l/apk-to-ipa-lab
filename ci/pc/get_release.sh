#!/bin/bash
# PC route, C1: download one release asset of a public GitHub repo into a NEW empty folder.
# usage: get_release.sh <owner/repo> <tag or "latest"> <asset name regex> <out dir>
# Uses the REST API (works where `gh release download` is blocked). Prints the licence and the file it saved.
set -e
repo="$1"; tag="$2"; rx="$3"; out="$4"
mkdir -p "$out"
[ -z "$(ls -A "$out")" ] || { echo "out dir not empty: $out"; exit 1; }
echo "licence: $(gh api repos/$repo --jq '.license.spdx_id // "none"')"
# pick in Python (jq chokes on regex escapes like \.)
if [ "$tag" = latest ]; then gh api "repos/$repo/releases?per_page=30" > /tmp/rels.$$.json; else gh api "repos/$repo/releases/tags/$tag" > /tmp/rels.$$.json; fi
python3 -I -c "
import json,re,sys
r=json.load(open(sys.argv[2])); rx=re.compile(sys.argv[1])
rels=r if isinstance(r,list) else [r]
for rel in rels:
    a=[x for x in rel['assets'] if rx.search(x['name'])]
    if a: print(rel['tag_name'], a[0]['id'], a[0]['name'], a[0]['size']); sys.exit(0)
sys.exit('no asset matches '+sys.argv[1])" "$rx" /tmp/rels.$$.json > /tmp/pick.$$; rm -f /tmp/rels.$$.json
read -r t id name size < /tmp/pick.$$; rm /tmp/pick.$$
echo "release $t asset $name ($((size/1048576)) MB)"
gh api -H "Accept: application/octet-stream" "repos/$repo/releases/assets/$id" > "$out/$name"
ls -la "$out/$name"; sha256sum "$out/$name"
