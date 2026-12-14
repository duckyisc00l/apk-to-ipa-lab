"""Native translation scout: runs ci/natives/lx/translate.py on the real libraries of real apps, picked from the census.

For each library family in census.json (Flutter, AndroidX helpers, SQLCipher, JNA, FFmpeg, ...) it takes the few
smallest apps that ship it, downloads each APK, extracts lib/arm64-v8a/*.so and translates them together (as the
converter would). Then it ranks what is still missing: imports with no shim (by how many apps need them) and
libraries the translator rejects. Nothing is run here; this only finds the work.

Usage: python3 -I ci/natives/scout.py CENSUS_JSON OUTDIR [apps per family, default 3]
Writes OUTDIR/scout.md and OUTDIR/scout.json.
"""
import collections, json, os, subprocess, sys, tempfile, time, urllib.request, zipfile

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
from census import kind  # noqa: E402

UA = {"User-Agent": "apk-to-ipa-lab-scout/1.0"}


def pick(apps, per):
    fam = collections.defaultdict(list)
    for a in apps:
        if not any(d["abi"] == "arm64-v8a" for d in a["libs"].values()):
            continue
        for lib in a["libs"]:
            fam[kind(lib)[0] or "other / app's own"].append(a)
    chosen, seen = [], set()
    for f, lst in sorted(fam.items(), key=lambda kv: -len(kv[1])):
        n = per * (4 if f == "other / app's own" else 1)
        for a in sorted(lst, key=lambda a: a["size"])[:n]:
            if a["pkg"] not in seen and a["size"] < 150 << 20:
                seen.add(a["pkg"]); chosen.append((f, a))
    return chosen


def run(app, names, work):
    apk = os.path.join(work, "app.apk")
    with urllib.request.urlopen(urllib.request.Request(app["apk"], headers=UA), timeout=300) as r, open(apk, "wb") as f:
        while True:
            b = r.read(1 << 20)
            if not b:
                break
            f.write(b)
    libdir = os.path.join(work, "so"); os.makedirs(libdir, exist_ok=True)
    sos = []
    with zipfile.ZipFile(apk) as z:
        for n in z.namelist():
            if n.startswith("lib/arm64-v8a/") and n.endswith(".so"):
                p = os.path.join(libdir, os.path.basename(n)); open(p, "wb").write(z.read(n)); sos.append(p)
    out = os.path.join(work, "lx")
    t = time.time()
    pr = subprocess.run([sys.executable, "-I", os.path.join(HERE, "lx", "translate.py"), out, "--shim-names", names + "/names.txt",
                         "--passthrough", names + "/passthrough.txt"] + sos, capture_output=True, text=True, timeout=1800)
    res = {"pkg": app["pkg"], "name": app["name"], "libs": sorted(os.path.basename(s) for s in sos), "seconds": round(time.time() - t, 1),
           "rc": pr.returncode, "stdout": pr.stdout[-3000:], "stderr": pr.stderr[-3000:]}
    try:
        j = json.load(open(os.path.join(out, "lx.json")))
        res["missing"] = j.get("missing", [])
        res["asm_mb"] = round(os.path.getsize(os.path.join(out, "lx.s")) / 1048576, 1)
    except Exception:  # noqa: BLE001
        res["missing"] = None
    return res


def main():
    census, out = sys.argv[1], sys.argv[2]
    per = int(sys.argv[3]) if len(sys.argv) > 3 else 3
    os.makedirs(out, exist_ok=True)
    names = os.path.join(out, "names")
    subprocess.run(["sh", os.path.join(HERE, "lx", "shim", "mknames.sh"), names], check=True)
    chosen = pick(json.load(open(census))["apps"], per)
    deadline = time.time() + 60 * float(os.environ.get("MINUTES", "45"))
    results = []
    for fam, a in chosen:
        if time.time() > deadline:
            break
        with tempfile.TemporaryDirectory() as w:
            try:
                r = run(a, names, w)
            except Exception as e:  # noqa: BLE001
                r = {"pkg": a["pkg"], "name": a["name"], "rc": -1, "missing": None, "stderr": str(e)}
        r["family"] = fam
        results.append(r)
        print(f"{fam}: {a['name']} rc={r['rc']} missing={len(r['missing']) if r['missing'] is not None else '?'} {r.get('seconds', '')}s", flush=True)
        json.dump(results, open(os.path.join(out, "scout.json"), "w"), indent=1)
    report(results, out)


def report(results, out):
    miss = collections.Counter()
    for r in results:
        for m in r.get("missing") or []:
            miss[m] += 1
    ok = [r for r in results if r["rc"] == 0]
    md = ["# Native translation scout", "", f"{len(results)} apps, translated without error: {len(ok)}.", "",
          "## Per app", "", "| family | app | libraries | result | missing imports | seconds |", "|---|---|---|---|---|---|"]
    for r in results:
        res = "ok" if r["rc"] == 0 else "FAILED: " + (r.get("stderr") or "").strip().splitlines()[-1][:120] if (r.get("stderr") or "").strip() else "FAILED"
        md.append(f"| {r['family']} | {r['name']} | {len(r.get('libs', []))} | {res} | {len(r['missing']) if r.get('missing') is not None else '?'} | {r.get('seconds', '')} |")
    md += ["", "## Missing imports by number of apps", "", "| import | apps |", "|---|---|"]
    md += [f"| {m} | {c} |" for m, c in miss.most_common(300)]
    open(os.path.join(out, "scout.md"), "w").write("\n".join(md) + "\n")
    print("\n".join(md[:60]))


if __name__ == "__main__":
    if sys.argv[1] == "--report":
        report(json.load(open(sys.argv[2])), os.path.dirname(sys.argv[2]))
    else:
        main()
