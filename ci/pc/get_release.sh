#!/bin/bash
# PC route, C1: download one release asset of a public GitHub repo into a NEW empty folder.
# usage: get_release.sh <owner/repo> <tag or "latest"> <asset name regex> <out dir>
# Uses the REST API (works where `gh release download` is blocked). Prints the licence and the file it saved.
set -e
repo="$1"; tag="$2"; rx="$3"; out="$4"
mkdir -p "$out"
[ -z "$(ls -A "$out")" ] || { echo "out dir not empty: $out"; exit 1; }
echo "licence: $(gh api repos/$repo --jq '.license.spdx_id // "none"')"
if [ "$tag" = latest ]; then rel=$(gh api "repos/$repo/releases?per_page=30" --jq "[.[]|select(.assets|map(.name|test(\"$rx\"))|any)][0]")
else rel=$(gh api "repos/$repo/releases/tags/$tag"); fi
echo "$rel" | python3 -I -c "
import json,re,sys
r=json.load(sys.stdin); rx=re.compile(sys.argv[1])
a=[x for x in r['assets'] if rx.search(x['name'])]
assert a, 'no asset matches '+sys.argv[1]+' in '+r.get('tag_name','?')
print(r['tag_name'], a[0]['id'], a[0]['name'], a[0]['size'])" "$rx" > /tmp/pick.$$
read -r t id name size < /tmp/pick.$$; rm /tmp/pick.$$
echo "release $t asset $name ($((size/1048576)) MB)"
gh api -H "Accept: application/octet-stream" "repos/$repo/releases/assets/$id" > "$out/$name"
ls -la "$out/$name"; sha256sum "$out/$name"
