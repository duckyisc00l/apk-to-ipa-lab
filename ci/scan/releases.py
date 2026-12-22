#!/usr/bin/env python3
"""Look through public GitHub repos for APKs in their releases and say which
engine and which CPU types each one carries, reading only the zip's table of
contents with HTTP range requests (no full download).
usage: releases.py repos.txt out.tsv   (GH_TOKEN in the environment)"""
import json, os, struct, sys, time, urllib.request, urllib.error, zlib

TOK = os.environ.get("GH_TOKEN", "")

def api(path):
    for _ in range(3):
        r = urllib.request.Request("https://api.github.com/" + path,
            headers={"Authorization": "Bearer " + TOK, "Accept": "application/vnd.github+json"})
        try:
            with urllib.request.urlopen(r, timeout=30) as f:
                return json.load(f)
        except urllib.error.HTTPError as e:
            if e.code == 403 and e.headers.get("x-ratelimit-remaining") == "0":
                wait = int(e.headers.get("x-ratelimit-reset", time.time() + 60)) - time.time() + 5
                print(f"rate limit, waiting {int(wait)}s", flush=True)
                if wait > 3700: return None
                time.sleep(max(wait, 5)); continue
            return None
        except Exception:
            time.sleep(3)
    return None

def rng(url, a, b):
    r = urllib.request.Request(url, headers={"Range": f"bytes={a}-{b}"})
    with urllib.request.urlopen(r, timeout=60) as f:
        return f.read()

def names(url, size):
    tail = rng(url, max(0, size - 70000), size - 1)
    i = tail.rfind(b"PK\x05\x06")
    if i < 0: return None
    n, cdsize, cdoff = struct.unpack("<HII", tail[i + 10:i + 20])
    if cdoff == 0xFFFFFFFF:          # zip64
        j = tail.rfind(b"PK\x06\x06")
        cdsize, cdoff = struct.unpack("<QQ", tail[j + 40:j + 56])
    cd = rng(url, cdoff, cdoff + cdsize - 1)
    out, p = [], 0
    while p + 46 <= len(cd) and cd[p:p + 4] == b"PK\x01\x02":
        ln, le, lc = struct.unpack("<HHH", cd[p + 28:p + 34])
        usz = struct.unpack("<I", cd[p + 24:p + 28])[0]
        out.append((cd[p + 46:p + 46 + ln].decode("utf-8", "replace"), usz))
        p += 46 + ln + le + lc
    return out

def engine(ns):
    s = {n.rsplit("/", 1)[-1] for n, _ in ns}
    if "libil2cpp.so" in s: return "unity-il2cpp"
    if "libmono.so" in s or "libmonobdwgc-2.0.so" in s or any(n.startswith("assets/bin/Data/Managed/") for n, _ in ns): return "unity-mono"
    if "libunity.so" in s: return "unity"
    if "libUE4.so" in s or "libUnreal.so" in s: return "unreal"
    if any(x.startswith("libgodot") for x in s): return "godot"
    if "libgdx.so" in s: return "libgdx"
    if "libflutter.so" in s: return "flutter"
    if "libyoyo.so" in s: return "gamemaker"
    if "libcocos2dcpp.so" in s or "libcocos2djs.so" in s: return "cocos"
    return "other"

def main():
    repos = [l.strip() for l in open(sys.argv[1]) if l.strip()]
    with open(sys.argv[2], "w") as out:
        out.write("repo\tengine\tabis\tsize\tasset\tuploaded\turl\n")
        for k, repo in enumerate(repos):
            rel = api(f"repos/{repo}/releases?per_page=3")
            if k % 50 == 0: print(f"{k}/{len(repos)}", flush=True)
            if not rel: continue
            seen = False
            for r in rel:
                for a in r.get("assets", []):
                    if seen or not a["name"].lower().endswith(".apk") or a["size"] > 600_000_000: continue
                    url = a["browser_download_url"]
                    try:
                        req = urllib.request.Request(url, method="HEAD")
                        with urllib.request.urlopen(req, timeout=30) as f: url = f.geturl()
                        ns = names(url, a["size"])
                    except Exception as e:
                        ns = None
                    if ns is None: continue
                    abis = sorted({n.split("/")[1] for n, _ in ns if n.startswith("lib/") and n.count("/") == 2})
                    out.write(f"{repo}\t{engine(ns)}\t{','.join(abis) or '-'}\t{a['size']}\t{a['name']}\t{a['updated_at'][:10]}\t{a['browser_download_url']}\n")
                    out.flush(); seen = True
main()
