"""Let MobiVM reuse what it compiled last time for classes that haven't changed.

MobiVM recompiles a class when its file is newer than the machine code in its cache, and the converter writes every
runtime class and the app's jar afresh on each run, so everything was compiled again each round (4 to 8 minutes for a
game) although a round usually changes a handful of classes. This compares contents instead: files that are the same as
at the last finished build get an old date, so MobiVM keeps their machine code (it still recompiles any class that
depends on one that did change).

  keepclasses.py before CACHE_DIR ARCH CLASSES_DIR [JAR...]   just before MobiVM runs
  keepclasses.py after  CACHE_DIR ARCH CLASSES_DIR [JAR...]   only when MobiVM finished without an error
"""
import glob, hashlib, json, os, shutil, sys, time, zipfile

mode, cache, arch, classes, *jars = sys.argv[1:]
# one record per app folder: MobiVM keeps machine code by the class's full path, and two apps' runtimes differ
where = hashlib.sha256(os.path.abspath(classes).encode()).hexdigest()[:10]
man = os.path.join(cache, f"lab-kept-{arch}-{where}.json")
OLD = 1262304000   # 2010-01-01: older than any machine code in the cache


def digest_file(p):
    with open(p, "rb") as f:
        return hashlib.sha256(f.read()).hexdigest()[:32]


def digest_jar(p):   # by its entries, not its bytes: a jar written again has new dates inside
    h = hashlib.sha256()
    with zipfile.ZipFile(p) as z:
        for i in sorted(z.infolist(), key=lambda i: i.filename):
            h.update(f"{i.filename} {i.CRC} {i.file_size}\n".encode())
    return h.hexdigest()[:32]


now = {}
for d, _, fs in os.walk(classes):
    for f in fs:
        p = os.path.join(d, f); now[os.path.relpath(p, classes)] = digest_file(p)
for j in jars:
    if os.path.isfile(j):
        now["jar:" + os.path.basename(j)] = digest_jar(j)

if mode == "after":
    os.makedirs(cache, exist_ok=True)
    json.dump(now, open(man + ".tmp", "w")); os.replace(man + ".tmp", man)
    sys.exit(0)

try:
    was = json.load(open(man))
except (OSError, ValueError):
    was = {}
t = time.time(); same = 0
for k, h in now.items():
    p = next(j for j in jars if os.path.basename(j) == k[4:]) if k.startswith("jar:") else os.path.join(classes, k)
    keep = was.get(k) == h; same += keep
    os.utime(p, (OLD, OLD) if keep else (t, t))
    if k.startswith("jar:") and not keep:   # another jar at the same place (another app, or changed): its old machine code only takes space
        for q in glob.glob(os.path.join(glob.escape(cache), "*", arch, "*", glob.escape(os.path.abspath(p).lstrip("/")) + "*")):
            shutil.rmtree(q, ignore_errors=True)
# from here until "after", a changed file counts as unknown: if this build stops half way, it is compiled again next time
if was:
    json.dump({k: h for k, h in was.items() if now.get(k) == h}, open(man + ".tmp", "w")); os.replace(man + ".tmp", man)
print(f"classes unchanged since the last {arch} build: {same} of {len(now)}" + ("" if was else " (no earlier build here)"))
