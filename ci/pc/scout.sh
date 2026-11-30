#!/bin/bash
# PC route: list licence + the newest releases (asset names, sizes) of each repo in a file. usage: scout.sh <list> <out.md>
while read -r r; do
  [ -z "$r" ] && continue
  lic=$(gh api repos/$r --jq '.license.spdx_id // "none"' 2>/dev/null || echo "?")
  echo "## $r  licence=$lic"
  gh api "repos/$r/releases?per_page=3" --jq '.[]|"- \(.tag_name): " + ([.assets[]|"\(.name) (\(.size/1048576|floor) MB)"]|join(", "))' 2>/dev/null | cut -c1-500
done < "$1" > "$2"
