#!/usr/bin/env python3
"""The app's home screen icon, drawn once at 1024 px from its Android launcher icon (res.py calls make()).

Android launcher icons come in three kinds, and the iPhone needs one square picture:
  - adaptive icons (mipmap-anydpi-v26, nearly every app since 2018): a background and a foreground layer, each
    108 dp, of which a launcher shows the middle 72 dp. Drawn full size, cropped to that middle.
  - vector icons: drawn through SVG at full size.
  - bitmap icons (PNG/WebP per density): the sharpest one, on white (iPhone icons can't be see-through).
Layers may be colours, bitmaps, vectors, <inset>, <layer-list>, <bitmap>, <shape>, <selector> and so on.
Writes <bundle>/lab-appicon.png; returns that path, or None when the app has no usable icon.
"""
import os, re, shutil
import xml.etree.ElementTree as ET

NS_A = "{http://schemas.android.com/apk/res/android}"
SIZE = 1024
OUT = "lab-appicon.png"


def make(b, man):
    from PIL import Image
    from res import qualifiers, keep, tree
    resdir = os.path.join(b.src, "res")
    if not os.path.isdir(resdir): return None
    files = {}   # (type, name) -> [(api, density, path)]
    for d in os.listdir(resdir):
        t, quals = qualifiers(d)
        if t not in ("drawable", "mipmap", "color"): continue
        ok, dens, api = keep(quals)
        if not ok: continue
        for f in os.listdir(os.path.join(resdir, d)):
            p = os.path.join(resdir, d, f)
            if os.path.isfile(p): files.setdefault((t, f.split(".")[0]), []).append((api, dens if dens is not None else 1, p))
    tmp = os.path.join(b.out, "lab-icon-tmp"); n = [0]
    import time
    stack, deadline = [], time.time() + 90   # never hold up a build: give up on drawing after 90 s
    tp = os.environ.get("APPICON_TRACE")   # a file to log every step to (the icon survey keeps it per app)
    def trace(*a):
        if tp: open(tp, "a").write(" ".join(str(x) for x in a) + "\n")

    def candidates(t, name):
        c = files.get((t, name)) or files.get(("drawable" if t == "mipmap" else "mipmap", name)) or []
        xml = sorted([x for x in c if x[2].endswith(".xml")], key=lambda x: -x[0])
        ras = sorted([x for x in c if not x[2].endswith(".xml")], key=lambda x: (-(x[1] or 1000), -x[0]))   # nodpi (0) counts as best
        return xml + ras

    def dim(v, whole, unit):
        """an inset or offset in pixels: 16dp, 16.0dip, 25% (of the whole), a bare fraction 0.25, @dimen/x"""
        v = str(v or "0").strip()
        if v.startswith("@dimen/"): v = b.values.get("dimen", {}).get(v[7:], "0")
        m = re.match(r"^(-?[\d.]+)\s*(dp|dip|sp|px|%)?$", v)
        if not m: return 0
        x, u = float(m.group(1)), m.group(2)
        if u == "%": return x / 100 * whole
        if u == "px": return x * unit / 3
        if u is None and "." in m.group(1) and abs(x) < 1: return x * whole
        return x * unit

    def solid(c, w, h):
        c0, c = c, (b.resolve_color(c) if c else None)
        trace("    colour", c0, "->", c)
        if not c: return None
        c = c.lstrip("#")
        if len(c) in (3, 4): c = "".join(x * 2 for x in c)
        if len(c) == 6: c = "ff" + c
        if len(c) != 8: return None
        a, r, g, bl = (int(c[i:i + 2], 16) for i in (0, 2, 4, 6))
        return Image.new("RGBA", (w, h), (r, g, bl, a))

    def ref(v, w, h, unit, depth):
        """draw a reference (@drawable/x, @mipmap/x, @color/x, #rrggbb) into w x h"""
        v = str(v or "").strip()
        trace("  " * depth + "ref", v, f"{w}x{h}")
        if not v or v == "@null" or depth > 12: return None
        if v.startswith("#") or v.startswith("@color/") or v.startswith("@android:color/") or v.startswith("?"):
            im = solid(v, w, h)
            if im is not None or not v.startswith("@color/"): return im
        m = re.match(r"^@(?:\+)?(drawable|mipmap|color)/(.+)$", v)
        if not m: return None
        key = m.group(2); cyc = key in stack   # a name that leads back to itself: only its bitmaps
        stack.append(key)
        try:
            for api, dens, p in candidates(m.group(1), key):
                if cyc and p.endswith(".xml"): continue
                im = file(p, dens, w, h, unit, depth)
                if im is not None: return im
        finally: stack.pop()
        return None

    def file(p, dens, w, h, unit, depth):
        trace("  " * depth + "file", os.path.relpath(p, resdir), f"{w}x{h}")
        if p.endswith(".xml"):
            try: return node(tree(ET.parse(p).getroot()), w, h, unit, depth + 1)
            except ET.ParseError: return None
        try:
            im = Image.open(p).convert("RGBA")
            if p.endswith(".9.png"): im = im.crop((1, 1, im.width - 1, im.height - 1))
            return im.resize((w, h), Image.LANCZOS)
        except Exception as e:
            trace("  " * depth + "  could not read:", e); return None

    def child(tr, w, h, unit, depth, attr="android:drawable"):
        a = tr["attrs"]
        if a.get(attr): return ref(a[attr], w, h, unit, depth)
        for k in tr.get("children", []):
            if k["tag"] not in ("item", "background", "foreground", "monochrome", "corners", "padding", "size", "stroke", "solid", "gradient"):
                return node(k, w, h, unit, depth + 1)
        return None

    def node(tr, w, h, unit, depth):
        if depth > 12 or w < 1 or h < 1 or time.time() > deadline: return None
        tag, a = tr["tag"], tr["attrs"]
        trace("  " * depth + "node", tag, {k: v for k, v in a.items() if not k.endswith("pathData")})
        if tag == "adaptive-icon":
            out = Image.new("RGBA", (w, h), (0, 0, 0, 0))
            for k in tr.get("children", []):
                if k["tag"] in ("background", "foreground"):
                    im = child(k, w, h, unit, depth)
                    if im is not None: out.alpha_composite(im)
            return out
        if tag in ("vector",):
            os.makedirs(tmp, exist_ok=True); n[0] += 1
            rel = b.vector_png("drawable", "icon", None, tr, px=w, rel=f"lab-icon-tmp/v{n[0]}.png")
            if not rel: return None
            return Image.open(os.path.join(b.out, rel)).convert("RGBA").resize((w, h), Image.LANCZOS)
        if tag == "color": return solid(a.get("android:color"), w, h)
        if tag == "inset":
            l = dim(a.get("android:insetLeft", a.get("android:inset", "0")), w, unit); r = dim(a.get("android:insetRight", a.get("android:inset", "0")), w, unit)
            t = dim(a.get("android:insetTop", a.get("android:inset", "0")), h, unit); bt = dim(a.get("android:insetBottom", a.get("android:inset", "0")), h, unit)
            iw, ih = int(round(w - l - r)), int(round(h - t - bt))
            im = child(tr, iw, ih, unit * iw / w if w else unit, depth)
            if im is None: return None
            out = Image.new("RGBA", (w, h), (0, 0, 0, 0)); out.alpha_composite(im, (int(round(l)), int(round(t)))); return out
        if tag == "layer-list":
            out = Image.new("RGBA", (w, h), (0, 0, 0, 0)); drew = False
            for it in tr.get("children", []):
                if it["tag"] != "item": continue
                ia = it["attrs"]
                l, t = dim(ia.get("android:left", "0"), w, unit), dim(ia.get("android:top", "0"), h, unit)
                r, bt = dim(ia.get("android:right", "0"), w, unit), dim(ia.get("android:bottom", "0"), h, unit)
                iw, ih = int(round(w - l - r)), int(round(h - t - bt))
                if ia.get("android:width"): iw = int(dim(ia["android:width"], w, unit))
                if ia.get("android:height"): ih = int(dim(ia["android:height"], h, unit))
                im = child(it, iw, ih, unit, depth)
                if im is None: continue
                g = ia.get("android:gravity", "")
                x = int(round(l)) if not ("center" in g and ia.get("android:width")) else (w - iw) // 2
                y = int(round(t)) if not ("center" in g and ia.get("android:height")) else (h - ih) // 2
                out.alpha_composite(im, (max(0, x), max(0, y))); drew = True
            return out if drew else None
        if tag in ("bitmap", "nine-patch"):
            src = a.get("android:src", "")
            g = a.get("android:gravity", "fill")
            if "fill" in g or not g: return ref(src, w, h, unit, depth)
            m = re.match(r"^@(?:\+)?(drawable|mipmap)/(.+)$", src)
            c = [x for x in candidates(m.group(1), m.group(2)) if not x[2].endswith(".xml")] if m else []
            if not c: return ref(src, w, h, unit, depth)
            try: iw0, ih0 = Image.open(c[0][2]).size
            except Exception: return None
            d = c[0][1] or 1
            iw, ih = max(1, int(iw0 / d * unit)), max(1, int(ih0 / d * unit))
            im = file(c[0][2], d, iw, ih, unit, depth)
            if im is None: return None
            out = Image.new("RGBA", (w, h), (0, 0, 0, 0)); out.alpha_composite(im, ((w - iw) // 2, (h - ih) // 2)); return out
        if tag == "shape":
            out = None
            for k in tr.get("children", []):
                ka = k["attrs"]
                if k["tag"] == "solid": out = solid(ka.get("android:color"), w, h)
                if k["tag"] == "gradient":
                    c0, c1 = solid(ka.get("android:startColor"), 1, 1), solid(ka.get("android:endColor"), 1, 1)
                    if c0 and c1:
                        ang = int(float(ka.get("android:angle", "0") or 0)) % 360
                        ramp = Image.linear_gradient("L")   # start colour at 0 (top), end colour at 255 (bottom)
                        ramp = {0: ramp.rotate(90), 90: ramp.transpose(Image.FLIP_TOP_BOTTOM), 180: ramp.rotate(270), 270: ramp}.get(ang - ang % 90, ramp).resize((w, h))
                        out = Image.composite(c1.resize((w, h)), c0.resize((w, h)), ramp)
            if out is not None and a.get("android:shape") == "oval":
                from PIL import ImageDraw
                mask = Image.new("L", (w, h), 0); ImageDraw.Draw(mask).ellipse((0, 0, w - 1, h - 1), fill=255)
                clear = Image.new("RGBA", (w, h), (0, 0, 0, 0)); out = Image.composite(out, clear, mask)
            return out
        if tag in ("selector", "level-list", "animation-list", "transition", "ripple"):
            for it in tr.get("children", []):
                if it["tag"] == "item":
                    im = child(it, w, h, unit, depth)
                    if im is not None: return im
            return None
        if tag in ("animated-vector", "clip", "scale", "rotate", "animated-selector", "drawable"):
            return child(tr, w, h, unit, depth)
        return None

    def icon_refs():
        """the launcher's icon first (an activity or alias may have its own), then the app's, then round icons"""
        out = []; own_less = False
        try: root = ET.parse(os.path.join(b.src, "AndroidManifest.xml")).getroot()
        except Exception: return [man.get("icon")]
        app = root.find("application")
        if app is None: return []
        for el in app:
            if el.tag not in ("activity", "activity-alias"): continue
            en = el.get(NS_A + "enabled") or "true"   # icon-choice aliases start disabled; a debug tool's may be off by a @bool
            if en.startswith("@bool/"): en = b.values.get("bool", {}).get(en[6:], "true")
            if en.strip() == "false" or "leakcanary" in (el.get(NS_A + "name") or "").lower(): continue
            for f in el.findall("intent-filter"):
                acts = [x.get(NS_A + "name") for x in f.findall("action")]; cats = [x.get(NS_A + "name") for x in f.findall("category")]
                if "android.intent.action.MAIN" in acts and "android.intent.category.LAUNCHER" in cats:
                    if el.get(NS_A + "icon"): out += [el.get(NS_A + "icon"), el.get(NS_A + "roundIcon")]
                    else: own_less = True   # a launcher entry with no icon of its own shows the app's
        appi = [app.get(NS_A + "icon"), app.get(NS_A + "roundIcon")]
        # two launcher entries (an app and its settings, say): the one that shows the app's own icon is the app
        out = appi + out if own_less else out + appi
        seen = []
        for r in out:
            if r and r not in seen: seen.append(r)
        return seen

    result = None
    try:
        for r in icon_refs():
            m = re.match(r"^@(?:\+)?(drawable|mipmap)/(.+)$", r)
            if not m: continue
            for api, dens, p in candidates(m.group(1), m.group(2)):
                adaptive = False
                if p.endswith(".xml"):
                    try: adaptive = ET.parse(p).getroot().tag == "adaptive-icon"
                    except ET.ParseError: continue
                if adaptive:
                    big = SIZE * 3 // 2   # 108 dp drawn, the middle 72 dp kept
                    im = file(p, dens, big, big, big / 108, 0)
                    if im is not None: im = im.crop(((big - SIZE) // 2,) * 2 + ((big + SIZE) // 2,) * 2)
                else:
                    im = file(p, dens, SIZE, SIZE, SIZE / 48, 0)
                if im is None or im.getbbox() is None: continue
                bg = Image.new("RGBA", im.size, (255, 255, 255, 255)); bg.alpha_composite(im)
                bg.convert("RGB").save(os.path.join(b.out, OUT))
                result = OUT; b.notes.insert(0, f"app icon: {r} ({os.path.relpath(p, resdir)}{', adaptive' if adaptive else ''})")
                break
            if result: break
    finally:
        shutil.rmtree(tmp, ignore_errors=True)
    if not result: b.notes.insert(0, "app icon: none found")
    return result


def from_apk(apk, png):
    """CLI for the other routes (web, GameMaker, LOVE, ...): an APK's home screen icon as a 1024 px PNG.
    Decodes only the resources and manifest with apktool (no code, no assets), then draws as above."""
    import subprocess, sys, tempfile
    sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
    from res import Builder, qualifiers, keep
    at = os.environ.get("APKTOOL", "/tmp/apktool.jar")
    if not os.path.exists(at):
        subprocess.run(["gh", "release", "download", "-R", "iBotPeaches/Apktool", "-p", "apktool_*.jar", "-O", at, "--clobber"], check=True)
    work = tempfile.mkdtemp(prefix="appicon-")
    try:
        dec, out = os.path.join(work, "dec"), os.path.join(work, "out")
        subprocess.run(["java", "-jar", at, "d", "-s", "--no-assets", "-f", "-o", dec, apk], check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
        b = Builder(dec, out); os.makedirs(out, exist_ok=True)
        resdir = os.path.join(dec, "res")
        vals = []   # colours, dimens and themes only (what layers and vectors refer to); no other files
        for d in sorted(os.listdir(resdir)) if os.path.isdir(resdir) else []:
            t, quals = qualifiers(d); ok, dens, api = keep(quals)
            if t == "values" and ok: vals.append((api, d))
        for api, d in sorted(vals):
            for f in sorted(os.listdir(os.path.join(resdir, d))):
                if f.endswith(".xml") and f != "public.xml": b.values_file(os.path.join(resdir, d, f), api)
        rel = make(b, {})
        print("\n".join(n for n in b.notes if n.startswith("app icon")))
        if not rel: return 1
        shutil.copyfile(os.path.join(out, rel), png); return 0
    finally:
        shutil.rmtree(work, ignore_errors=True)


if __name__ == "__main__":
    import sys
    if len(sys.argv) != 3: sys.exit("usage: appicon.py <app.apk> <icon.png>")
    sys.exit(from_apk(sys.argv[1], sys.argv[2]))
