"""When Google's ads are swapped for the iPhone kit, Google's Android ads engine (thousands of classes) never runs: leave
out every class of it that nothing else can reach, so MobiVM has far less to compile.

python3 cut.py APP.JAR RUNTIME_DIR

Roots: every app class outside Google's ads packages, and the runtime's own ads classes (RUNTIME_DIR). A class of
Google's ads packages stays when a root reaches it through any reference in the class file (constant pool class names
and type descriptors), so the app's AdRequest, AdSize, listeners and what they use are all kept. APP.JAR is rewritten."""
import os, re, struct, sys, zipfile

ADS = ("com/google/android/gms/ads/", "com/google/android/gms/internal/ads/")
DESC = re.compile(rb"L([A-Za-z0-9_$/]+);")


def refs(b):
    """class names a class file mentions: Class constants and every L...; in its UTF8 constants"""
    out = set()
    try:
        n = struct.unpack(">H", b[8:10])[0]; i = 10; k = 1; utf = {}; cls = []
        while k < n:
            t = b[i]
            if t == 1:
                ln = struct.unpack(">H", b[i + 1:i + 3])[0]; utf[k] = b[i + 3:i + 3 + ln]; i += 3 + ln
            elif t == 7: cls.append(struct.unpack(">H", b[i + 1:i + 3])[0]); i += 3
            elif t in (8, 16, 19, 20): i += 3
            elif t == 15: i += 4
            elif t in (3, 4, 9, 10, 11, 12, 17, 18): i += 5
            elif t in (5, 6): i += 9; k += 1
            else: return None   # unknown constant: keep everything this class could mean
            k += 1
        for c in cls:
            s = utf.get(c, b"")
            if s.startswith(b"["):
                out.update(m.decode("latin-1") for m in DESC.findall(s))
            elif s: out.add(s.decode("latin-1"))
        for s in utf.values():
            if b"L" in s and b";" in s: out.update(m.decode("latin-1") for m in DESC.findall(s))
    except Exception:
        return None
    return out


def main():
    jar, rt = sys.argv[1], sys.argv[2]
    z = zipfile.ZipFile(jar)
    names = z.namelist()
    classes = {n[:-6]: n for n in names if n.endswith(".class")}
    google = {c for c in classes if c.startswith(ADS)}
    if not google:
        return
    todo = [c for c in classes if c not in google]
    for d, _, fs in os.walk(rt):
        for f in fs:
            if f.endswith(".class"):
                p = os.path.join(d, f); rel = os.path.relpath(p, rt)[:-6].replace(os.sep, "/")
                if rel.startswith(ADS) or rel.startswith("lab/droid/gms/") or rel.startswith("com/google/android/ump/"):
                    todo.append(("rt", p))
    keep = set(); seen = set()
    while todo:
        c = todo.pop()
        if isinstance(c, tuple):
            r = refs(open(c[1], "rb").read())
        else:
            if c in seen: continue
            seen.add(c)
            r = refs(z.read(classes[c]))
            if r is None:
                print(f"ads: {c} could not be read, Google's ads classes are all kept"); return
        if r is None: continue
        for x in r:
            if x in classes and x not in seen:
                if x in google: keep.add(x)
                todo.append(x)
    # an inner class goes with its outer one
    for c in list(google):
        if "$" in c and c.split("$")[0] in keep: keep.add(c)
    drop = google - keep
    if not drop:
        print("ads: every class of Google's Android ads kit is still used"); return
    tmp = jar + ".cut"
    with zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as o:
        for n in names:
            if n.endswith(".class") and n[:-6] in drop: continue
            o.writestr(z.getinfo(n), z.read(n))
    z.close(); os.replace(tmp, jar)
    print(f"ads: {len(drop)} classes of Google's Android ads engine left out (never run with the iPhone kit); {len(keep)} kept for the app's own ad code")


main()
