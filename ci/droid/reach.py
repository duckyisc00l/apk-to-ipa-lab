#!/usr/bin/env python3
"""Which of an app's classes can ever run, for dropping the rest from a very large app's iPhone build.

  reach.py APP.JAR OUTDIR [--above METHODS] [--jar CUT.JAR] [TEXT_DIR_OR_FILE ...]

With --above, an app with fewer methods than that is left as it is (exit 3). With --jar, CUT.JAR gets the kept classes
and every non-class file of APP.JAR (Java resources, META-INF/services).

A class is kept when it is
  - named in any text the app or the runtime ships: the manifest, layouts and other XML, JSON from the resource bundle,
    META-INF/services, ProGuard/R8 keep rules, string constants in the runtime's own sources, and class names inside
    the app's native libraries (JNI looks classes up as "com/example/Foo");
  - named by a string constant in a kept class (Class.forName, reflection, kotlinx.serialization), or that string is
    a whole package ("com.example.plugins." + name): then every class of that package, and under it, is kept (Google's
    ads library finds its module as "com.google.android.gms.dynamite.descriptors." + module + ".ModuleDescriptor");
  - a generated companion of a kept class, found by adding to its name: Room's Foo_Impl, Lifecycle's Foo_LifecycleAdapter,
    Dagger's Foo_Factory and Foo_MembersInjector, kotlinx.serialization's Foo$$serializer, Moshi's FooJsonAdapter,
    JetPref's FooImpl (FlorisBoard: its settings model is found as the model's name + "Impl");
  - a class with native methods (JNI calls into it), or a class whose static initializer registers itself somewhere;
  - referenced in any way by a kept class (calls, fields, types, annotations, catch clauses, signatures).

Writes OUTDIR/keep.txt (every kept class), OUTDIR/roots.txt (the ones kept for a by-name reason; the compiler follows
ordinary references from those itself) and prints one line of numbers."""
import bisect, os, re, struct, sys, zipfile

args = sys.argv[1:]; above = 0; cut = None
if '--above' in args: i = args.index('--above'); above = int(args[i + 1]); del args[i:i + 2]
if '--jar' in args: i = args.index('--jar'); cut = args[i + 1]; del args[i:i + 2]
jar, outdir, texts = args[0], args[1], args[2:]
z = zipfile.ZipFile(jar)
classes = {n[:-6]: n for n in z.namelist() if n.endswith('.class')}
by_pkg = {}
for c in classes: by_pkg.setdefault(c.rpartition('/')[0], []).append(c)


def parse(b):
    """constant pool class names, string constants, all UTF8s, method count and whether any method is native"""
    n = struct.unpack('>H', b[8:10])[0]; i = 10; k = 1; utf = {}; cls = []; strs = []
    while k < n:
        t = b[i]
        if t == 1:
            l = struct.unpack('>H', b[i + 1:i + 3])[0]; utf[k] = b[i + 3:i + 3 + l].decode('utf-8', 'replace'); i += 3 + l
        elif t in (7, 8, 16, 19, 20):
            v = struct.unpack('>H', b[i + 1:i + 3])[0]
            if t == 7: cls.append(v)
            elif t == 8: strs.append(v)
            i += 3
        elif t in (3, 4, 9, 10, 11, 12, 17, 18): i += 5
        elif t in (5, 6): i += 9; k += 1
        elif t == 15: i += 4
        else: raise ValueError('constant tag %d' % t)
        k += 1
    i += 6; ni = struct.unpack('>H', b[i:i + 2])[0]; i += 2 + 2 * ni
    for _ in range(2):   # fields, then methods
        cnt = struct.unpack('>H', b[i:i + 2])[0]; i += 2; native = False
        if _ == 1: nmeth = cnt
        for _m in range(cnt):
            if _ == 1 and struct.unpack('>H', b[i:i + 2])[0] & 0x0100: native = True
            i += 6; na = struct.unpack('>H', b[i:i + 2])[0]; i += 2
            for _a in range(na): i += 6 + struct.unpack('>I', b[i + 2:i + 6])[0]
    return utf, [utf[c] for c in cls], [utf[s] for s in strs], nmeth, native


DESC = re.compile(r'L([\w/$]+);')
deps, strings, methods, why = {}, {}, {}, {}
for c, n in classes.items():
    try: utf, cl, st, nm, native = parse(z.read(n))
    except Exception:   # unreadable: keep it, and everything it might name
        deps[c] = set(); strings[c] = []; methods[c] = 0; why[c] = 'unreadable'; continue
    d = set()
    for x in cl:
        x = x.lstrip('[')
        d.add(x[1:-1] if x.startswith('L') and x.endswith(';') else x)
    for u in utf.values():
        if 'L' in u and ';' in u: d.update(m.group(1) for m in DESC.finditer(u))
    deps[c] = d; strings[c] = st; methods[c] = nm
    if native: why[c] = 'native methods'

if above and sum(methods.values()) < above:
    print('reach: %d methods, under %d: every class is kept' % (sum(methods.values()), above)); sys.exit(3)

# names in shipped text: dotted (com.example.Foo, .Foo relative to the package), slashed (JNI), inner classes ($)
NAME = re.compile(rb'[A-Za-z_][\w$]*(?:[./][A-Za-z_][\w$]*)+')
pkg_names = set()
# XML that names a class without its package: settings screens (<PreferenceCategory>) are inflated with these packages
# put in front (PrivacyBrowser, Vespucci); layout views without one are the runtime's own (android.widget., android.view.)
BARE = re.compile(rb'(?<![\w.$/])[A-Z][A-Za-z0-9_]{2,}(?![\w$])')
BARE_PKGS = ('androidx/preference/', 'android/preference/', 'android/support/v7/preference/', 'android/support/v14/preference/',
             'androidx/leanback/preference/')
def from_text(blob, base_pkg=None):
    for m in NAME.finditer(blob):
        s = m.group(0).decode('latin-1').replace('.', '/')
        if s in classes: why.setdefault(s, 'named in the app or runtime')
        elif s in by_pkg: pkg_names.add(s)
    for w in set(BARE.findall(blob)):
        for p in BARE_PKGS:
            c = p + w.decode('latin-1')
            if c in classes: why.setdefault(c, 'named in a settings screen')
rel = re.compile(rb'"(\.[A-Za-z_][\w$.]*)"')
manifest_pkg = None
SKIP = ('.png', '.jpg', '.jpeg', '.webp', '.gif', '.ttf', '.otf', '.ogg', '.mp3', '.mp4', '.wav', '.dex', '.apk', '.jar', '.zip', '.class')
for n in z.namelist():   # the app's own Java resources: META-INF/services, properties
    if not n.endswith('/') and not n.lower().endswith(SKIP): from_text(z.read(n))
    if n.startswith('META-INF/services/') and not n.endswith('/'):
        # one provider class per line, which R8 may have renamed into no package at all (Aurora Store's "th")
        for line in z.read(n).decode('utf-8', 'replace').splitlines():
            c = line.split('#', 1)[0].strip().replace('.', '/')
            if c in classes: why.setdefault(c, 'a service provider (META-INF/services)')
for t in texts:
    paths = [t] if os.path.isfile(t) else [os.path.join(dp, f) for dp, _, fs in os.walk(t) for f in fs]
    for p in paths:
        if os.path.getsize(p) > 64 << 20 or p.lower().endswith(SKIP): continue   # dex and APKs name every class
        blob = open(p, 'rb').read()
        if p.endswith(('.java', '.kt', '.py', '.sh')):   # source: only its string constants name classes it looks up
            blob = b'\n'.join(re.findall(rb'"([^"\n]*)"', blob))
        from_text(blob)
        m = re.search(rb'package="([\w.]+)"|"package"\s*:\s*"([\w.]+)"', blob)
        if m and manifest_pkg is None: manifest_pkg = (m.group(1) or m.group(2)).decode()
        if manifest_pkg:   # android:name=".MainActivity"
            for r in rel.finditer(blob):
                s = (manifest_pkg + r.group(1).decode()).replace('.', '/')
                if s in classes: why.setdefault(s, 'named in the manifest')
# a package named in text keeps that whole package (plugins found by "package." + name)
for p in pkg_names:
    for c in by_pkg[p]: why.setdefault(c, 'its package is named')

SUFFIX = ('Impl', '_Impl', '_LifecycleAdapter', '_Factory', '_MembersInjector', '$$serializer', '$Companion', '_ViewBinding', 'JsonAdapter')
ordered = sorted(classes)
roots = set(why)
keep, stack = set(), list(roots)
while stack:
    c = stack.pop()
    if c in keep or c not in classes: continue
    keep.add(c)
    stack.extend(deps[c])
    for s in strings[c]:
        if s.endswith('.') and s.count('.') >= 3 and ' ' not in s:   # "com.example.descriptors." + id + ".Name": all under it
            pre = s.replace('.', '/'); i = bisect.bisect_left(ordered, pre)
            while i < len(ordered) and ordered[i].startswith(pre):
                x = ordered[i]; i += 1
                if x not in keep: why.setdefault(x, 'its package is named in ' + c); roots.add(x); stack.append(x)
            continue
        s2 = s.replace('.', '/').rstrip('/$')
        if s2 in classes and s2 not in keep:
            why.setdefault(s2, 'named by a string in ' + c); roots.add(s2); stack.append(s2)
        elif s2 in by_pkg and s2.count('/') >= 1:
            for x in by_pkg[s2]:
                if x not in keep: why.setdefault(x, 'its package is named in ' + c); roots.add(x); stack.append(x)
    for suf in SUFFIX:   # generated companions found by adding to a name
        for cand in (c + suf, c.replace('$', '_') + suf):
            if cand in classes and cand not in keep:
                why.setdefault(cand, 'generated for ' + c); roots.add(cand); stack.append(cand)

os.makedirs(outdir, exist_ok=True)
with open(os.path.join(outdir, 'keep.txt'), 'w') as f: f.write(''.join(c + '\n' for c in sorted(keep)))
with open(os.path.join(outdir, 'roots.txt'), 'w') as f: f.write(''.join('%s\t%s\n' % (c, why[c]) for c in sorted(roots & keep)))
if cut:
    with zipfile.ZipFile(cut, 'w', zipfile.ZIP_DEFLATED) as zo:
        for n in z.namelist():
            if not n.endswith('.class') or n[:-6] in keep: zo.writestr(z.getinfo(n), z.read(n))
tm = sum(methods.values()); km = sum(methods[c] for c in keep)
print('reach: %d of %d classes (%d%%), %d of %d methods (%d%%) can run; %d kept by name'
      % (len(keep), len(classes), 100 * len(keep) // max(1, len(classes)), km, tm, 100 * km // max(1, tm), len(roots & keep)))
