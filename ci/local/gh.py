#!/usr/bin/env python3
"""A small stand-in for the GitHub CLI, for converting on your own PC (ci/local/convert.sh puts it first on PATH).

The lab's scripts fetch their tools (apktool, dex2jar, APKEditor, bundletool) and the prebuilt app shells from
public GitHub releases with `gh release download`. On your PC there is no need to sign in to GitHub for that, so this
answers the two forms the scripts use, from GitHub's public API:
  gh release download [TAG] -R owner/repo -p PATTERN [-O FILE | -D DIR] [--clobber]
  gh release view TAG -R owner/repo [--json assets -q '.assets[].name']     (lists the release's files)
GH_TOKEN or GITHUB_TOKEN is used when set (more requests an hour); nothing else is read or stored.
Anything else exits 1 with a note, so a script never thinks it did something it didn't.
"""
import fnmatch, json, os, shutil, sys, urllib.request

API = "https://api.github.com"


def get(url, accept="application/vnd.github+json"):
    h = {"Accept": accept, "User-Agent": "apk2ipa-local"}
    tok = os.environ.get("GH_TOKEN") or os.environ.get("GITHUB_TOKEN")
    if tok and url.startswith(API):
        h["Authorization"] = "Bearer " + tok
    return urllib.request.urlopen(urllib.request.Request(url, headers=h), timeout=120)


def release(repo, tag):
    u = f"{API}/repos/{repo}/releases/" + (f"tags/{tag}" if tag else "latest")
    return json.load(get(u))


def main(a):
    if a[:2] not in (["release", "download"], ["release", "view"]):
        sys.exit(f"gh (local stand-in): only 'release download' and 'release view' are handled, not: {' '.join(a)}")
    verb, rest = a[1], a[2:]
    tag, repo, pats, out, outdir = None, os.environ.get("GITHUB_REPOSITORY", ""), [], None, "."
    i = 0
    while i < len(rest):
        x = rest[i]
        if x in ("-R", "--repo"): repo = rest[i + 1]; i += 1
        elif x in ("-p", "--pattern"): pats.append(rest[i + 1]); i += 1
        elif x in ("-O", "--output"): out = rest[i + 1]; i += 1
        elif x in ("-D", "--dir"): outdir = rest[i + 1]; i += 1
        elif x in ("--json", "-q", "--jq", "-t", "--template"): i += 1
        elif x.startswith("-"): pass
        elif tag is None: tag = x
        i += 1
    if not repo:
        sys.exit("gh (local stand-in): no repository (-R owner/repo)")
    try:
        r = release(repo, tag)
    except Exception as e:
        sys.exit(f"gh (local stand-in): release {tag or 'latest'} of {repo}: {e}")
    if verb == "view":
        for x in r.get("assets", []):
            print(x["name"])
        return
    hits = [x for x in r.get("assets", []) if not pats or any(fnmatch.fnmatch(x["name"], p) for p in pats)]
    if not hits:
        sys.exit(f"gh (local stand-in): no file matching {pats} in {repo} {r.get('tag_name')}")
    if out and len(hits) > 1:
        hits = hits[:1]
    for x in hits:
        dest = out or os.path.join(outdir, x["name"])
        os.makedirs(os.path.dirname(os.path.abspath(dest)), exist_ok=True)
        tmp = dest + ".part"
        with get(x["browser_download_url"], "application/octet-stream") as s, open(tmp, "wb") as f:
            shutil.copyfileobj(s, f, 1 << 20)
        os.replace(tmp, dest)
        print(f"downloaded {x['name']} from {repo}", file=sys.stderr)


if __name__ == "__main__":
    main(sys.argv[1:])
