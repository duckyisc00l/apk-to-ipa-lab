#!/usr/bin/env python3
"""Turn an app's resources into the Android-lite runtime's bundle: res.json + image files + assets.

  python3 ci/droid/res.py <decoded dir> <bundle out dir> [--android-jar android.jar] [--rjava R.java]

<decoded dir> is either `apktool d -s` output of an APK (res/, AndroidManifest.xml, apktool.yml, assets/) or an
app's source tree laid out the same way (res/ + AndroidManifest.xml), in which case ids are assigned here and
--rjava writes the matching R.java (used for local tests without an Android SDK).
"""
import json, os, re, shutil, struct, subprocess, sys, zipfile
import xml.etree.ElementTree as ET

NS_A = "{http://schemas.android.com/apk/res/android}"
DENS = {"ldpi": 0.75, "mdpi": 1, "tvdpi": 1.33, "hdpi": 1.5, "xhdpi": 2, "xxhdpi": 3, "xxxhdpi": 4, "nodpi": 0, "anydpi": 0}
SKIP_QUAL = re.compile(r"^(land|port|night|notnight|sw\d+dp|w\d+dp|h\d+dp|small|large|xlarge|long|notlong|round|notround|car|television|watch|desk|appliance|vrheadset|ldrtl|ldltr|keyshidden|keysexposed|nokeys|qwerty|nonav|dpad|finger|notouch|stylus|mcc\d+|mnc\d+|b\+.*|[a-z]{2,3}|r[A-Z]{2}|watch|television|highdr|lowdr|widecg|nowidecg)$")
FALLBACK_ANDROID = {  # android.R ids apps use by number, if android.jar isn't available
    0x01090003: "layout/simple_list_item_1", 0x01090004: "layout/simple_list_item_2", 0x01090005: "layout/simple_list_item_checked",
    0x01090008: "layout/simple_spinner_item", 0x01090009: "layout/simple_spinner_dropdown_item", 0x0109000a: "layout/simple_dropdown_item_1line",
    0x0109000f: "layout/simple_list_item_single_choice", 0x01090010: "layout/simple_list_item_multiple_choice", 0x01090011: "layout/select_dialog_item",
    0x01090012: "layout/select_dialog_singlechoice", 0x01090013: "layout/select_dialog_multichoice", 0x01090014: "layout/simple_selectable_list_item",
    0x01020014: "id/text1", 0x01020015: "id/text2", 0x01020002: "id/content", 0x0102002c: "id/home", 0x0102000a: "id/list", 0x01020004: "id/empty",
    0x01040000: "string/cancel", 0x0104000a: "string/ok", 0x01040013: "string/yes", 0x01040009: "string/no",
    0x0106000b: "color/white", 0x0106000c: "color/black", 0x0106000d: "color/transparent",
}


def qualifiers(dirname):
    """res folder name -> (type, qualifier list) or None to skip"""
    parts = dirname.split("-")
    return parts[0], parts[1:]


def keep(quals):
    """use this resource folder? returns (ok, density, api)"""
    dens, api = None, 0
    for q in quals:
        if q in DENS: dens = DENS[q]; continue
        m = re.match(r"^v(\d+)$", q)
        if m: api = int(m.group(1)); continue
        if SKIP_QUAL.match(q): return False, None, 0
    if api > 34: return False, None, 0
    return True, dens, api


def attr_key(k):
    if k.startswith(NS_A): return "android:" + k[len(NS_A):]
    if k.startswith("{"): return "app:" + k.split("}")[1]
    return k


PATH_ARGS = {"m": 2, "l": 2, "h": 1, "v": 1, "c": 6, "s": 4, "q": 4, "t": 2, "a": 7, "z": 0}
PATH_NUM = re.compile(r"[-+]?(?:\d+\.?\d*|\.\d+)(?:[eE][-+]?\d+)?")


def clean_path(d):
    """an Android pathData in a form any SVG reader takes, read as Android's PathParser reads it: numbers after a
    close (z) are dropped (CairoSVG loops on them forever, growing until the machine runs out of memory), arc flags
    may be written together ("a1,1 0 011,1"), a run that stops short of a whole set of numbers is left out"""
    out, i, n = [], 0, len(d)
    cmd, args = None, []
    def flush():
        if cmd is None: return
        k = PATH_ARGS[cmd.lower()]
        if k == 0: out.append(cmd); return
        whole = len(args) - len(args) % k
        if whole: out.append(cmd + " " + " ".join(args[:whole]))
    while i < n:
        c = d[i]
        if c.isalpha():
            flush()
            if c.lower() in PATH_ARGS: cmd, args = c, []
            else: cmd, args = None, []   # not a path command: skip it and its numbers
            i += 1; continue
        if c in " \t\r\n,": i += 1; continue
        if cmd is not None and cmd.lower() == "a" and len(args) % 7 in (3, 4) and c in "01":
            args.append(c); i += 1; continue
        m = PATH_NUM.match(d, i)
        if not m: i += 1; continue
        if cmd is not None and cmd.lower() != "z": args.append(m.group(0))
        i = m.end()
    flush()
    return " ".join(out)


def tree(el):
    t = {"tag": el.tag.split("}")[-1] if el.tag.startswith("{") else el.tag, "attrs": {attr_key(k): v for k, v in el.attrib.items()}}
    kids = [tree(c) for c in el if isinstance(c.tag, str)]
    if kids: t["children"] = kids
    text = (el.text or "").strip()
    if text and not kids: t["text"] = text
    return t


def text_of(el):
    """string value with inline markup flattened"""
    s = (el.text or "") + "".join(ET.tostring(c, encoding="unicode", method="text") + (c.tail or "") for c in el)
    if el.get("formatted") is not None: pass
    return s


class Builder:
    def __init__(self, src, out):
        self.src, self.out = src, out
        self.ids, self.next = {}, {}
        self.values = {}
        self.layouts, self.drawables, self.styles, self.xml, self.files = {}, {}, {}, {}, {}
        self.best = {}   # (type,name) -> (api, density) of the chosen file
        self.notes = []

    def id_for(self, t, n):
        k = (t, n)
        if k not in self.ids:
            base = {"attr": 1, "drawable": 2, "mipmap": 3, "layout": 4, "anim": 5, "animator": 6, "xml": 7, "raw": 8, "string": 9, "color": 10, "dimen": 11,
                    "style": 12, "id": 13, "integer": 14, "bool": 15, "array": 16, "plurals": 17, "menu": 18, "font": 19, "interpolator": 20, "fraction": 21, "styleable": 22, "transition": 23, "navigation": 24}.get(t, 30)
            self.next[t] = self.next.get(t, 0) + 1
            self.ids[k] = 0x7f000000 | (base << 16) | self.next[t]
        return self.ids[k]

    def load_public(self):
        p = os.path.join(self.src, "res", "values", "public.xml")
        if not os.path.exists(p): return False
        for e in ET.parse(p).getroot():
            if e.tag == "public": self.ids[(e.get("type"), e.get("name"))] = int(e.get("id"), 16)
        return True

    def scan_refs(self, s):
        if isinstance(s, str):
            for m in re.finditer(r"@\+?id/([A-Za-z0-9_.]+)", s): self.id_for("id", m.group(1))

    def values_file(self, path, api):
        try: root = ET.parse(path).getroot()
        except ET.ParseError as e: self.notes.append(f"bad xml {path}: {e}"); return
        for e in root:
            if not isinstance(e.tag, str): continue
            tag, name = e.tag, e.get("name")
            if tag == "public" or name is None: continue
            if tag == "item": tag = e.get("type") or "item"
            if tag == "eat-comment" or tag == "skip": continue
            if tag in ("declare-styleable",):
                for a in e:
                    if a.tag == "attr" and a.get("name") and not a.get("name").startswith("android:"): self.id_for("attr", a.get("name")); self.attr_symbols(a)
                continue
            if tag == "attr": self.id_for("attr", name); self.attr_symbols(e); continue
            if tag == "style":
                items = {}
                for it in e:
                    if it.tag == "item" and it.get("name"): items[it.get("name")] = (it.text or "").strip()
                self.styles[name] = {"parent": e.get("parent") or "", "items": items}
                self.id_for("style", name); continue
            if tag in ("string-array", "integer-array", "array"):
                self.values.setdefault("array", {})[name] = [text_of(i).strip() if i.text or len(i) else "" for i in e if i.tag == "item"]
                self.id_for("array", name); continue
            if tag == "plurals":
                self.values.setdefault("plurals", {})[name] = {i.get("quantity"): text_of(i) for i in e if i.tag == "item"}
                self.id_for("plurals", name); continue
            if tag == "id": self.id_for("id", name); continue
            val = text_of(e) if tag == "string" else (e.text or "").strip()
            if tag == "string": val = val.strip() if not (val.startswith(" ") or val.endswith(" ")) or '"' not in val else val
            prev = self.values.setdefault(tag, {}).get(name)
            if tag == "color" and prev is not None and prev != val:   # kept: a newer API's colour may be a system one we can't know
                self.__dict__.setdefault("_older_colors", {}).setdefault(name, []).append(prev)
            self.values[tag][name] = val
            self.id_for(tag, name)

    def attr_symbols(self, a):
        """an attr's <enum>/<flag> names and values, so "disjoint" or "start|top" read as numbers"""
        syms = {}
        for k in a:
            if k.tag in ("enum", "flag") and k.get("name") is not None and k.get("value") is not None:
                v = k.get("value").strip()
                try: syms[k.get("name")] = int(v, 16) if v.lower().startswith("0x") else int(v)
                except ValueError: pass
        if syms: self.values.setdefault("attrsym", {})[a.get("name")] = syms

    def file_res(self, t, name, path, dens, api):
        """choose the best file per name: highest api (<=34), then highest density"""
        key = (t, name)
        rank = (api, dens if dens is not None else 1)
        if key in self.best and self.best[key] > rank: return
        self.best[key] = rank
        self.id_for(t, name)
        ext = os.path.splitext(path)[1].lower()
        # a drawable and a mipmap of the same name are two resources (RadioDroid's drawable/ic_launcher.png beside its
        # adaptive mipmap one): the drawable keeps the bare name, and the mipmap then answers as "mipmap/<name>"
        dkey = name
        if t in ("drawable", "mipmap"):
            owner = self.__dict__.setdefault("_dtype", {})
            if t == "mipmap" and owner.get(name) == "drawable": dkey = "mipmap/" + name
            elif t == "drawable" and owner.get(name) == "mipmap":
                if name in self.drawables: self.drawables["mipmap/" + name] = self.drawables[name]
                owner[name] = "drawable"
            else: owner[name] = t
        if t == "layout":
            self.layouts[name] = tree(ET.parse(path).getroot()); self.walk_ids(self.layouts[name])
        elif t in ("drawable", "mipmap", "color") and ext == ".xml":
            tr = tree(ET.parse(path).getroot()); self.walk_ids(tr)
            if tr["tag"] in ("vector", "animated-vector"):
                png = self.vector_png(t, name, path, tr)
                ttint = getattr(self, "_vector_tint", None)
                self.drawables[dkey] = ({"file": png, "d": 3, "vector": True, "tree": self.vector_tree(t, name, tr), **({"animated": True} if tr["tag"] == "animated-vector" else {}), **({"tint": ttint, "tintDefault": self.resolve_color(ttint) or "#de000000"} if ttint else {})}) if png else tr
            else:
                self.drawables[dkey] = tr
        elif t in ("drawable", "mipmap") and ext in (".png", ".jpg", ".jpeg", ".webp", ".gif", ".bmp"):
            rel = self.copy(path, f"res/{t}/{name}{'.png' if path.endswith('.9.png') else ext}", ninepatch=path.endswith(".9.png"))
            self.drawables[dkey] = {"file": rel, "d": dens if dens else 1}
        elif t in ("menu", "anim", "animator", "xml", "interpolator", "transition", "navigation", "font") and ext == ".xml":
            try: tr = tree(ET.parse(path).getroot()); self.walk_ids(tr); self.xml[f"{t}/{name}"] = tr
            except ET.ParseError: self.files[f"{t}/{name}"] = self.copy(path, f"res/{t}/{os.path.basename(path)}")
        else:
            self.files[f"{t}/{name}"] = self.copy(path, f"res/{t}/{os.path.basename(path)}")

    def walk_ids(self, t):
        for v in t.get("attrs", {}).values(): self.scan_refs(v)
        for k in t.get("children", []): self.walk_ids(k)

    def vector_tree(self, t, name, tr):
        """the vector's own XML, kept beside its picture for code that reads it (Compose's ImageVector.vectorResource,
        getXml): a file of its own, read only when asked for, so start-up doesn't parse every icon"""
        rel = f"res/vtree/{t}/{name}.json"; dst = os.path.join(self.out, rel); os.makedirs(os.path.dirname(dst), exist_ok=True)
        with open(dst, "w", encoding="utf-8") as f: json.dump(tr, f, ensure_ascii=False, separators=(",", ":"))
        return rel

    def copy(self, path, rel, ninepatch=False):
        dst = os.path.join(self.out, rel); os.makedirs(os.path.dirname(dst), exist_ok=True)
        if ninepatch:
            try:
                from PIL import Image
                im = Image.open(path); w, h = im.size
                im.crop((1, 1, w - 1, h - 1)).save(dst); return rel
            except Exception as e: self.notes.append(f"9-patch {path}: {e}")
        if path.lower().endswith(".webp"):
            try:
                from PIL import Image
                dst2 = dst[:-5] + ".png"; Image.open(path).save(dst2); return rel[:-5] + ".png"
            except Exception as e: self.notes.append(f"webp {path}: {e}")
        shutil.copyfile(path, dst)
        return rel

    def vector_png(self, t, name, path, tr, px=None, rel=None):
        """render an Android vector drawable to PNG (3x, or px wide) through SVG"""
        try:
            import cairosvg
        except ImportError:
            self.notes.append("cairosvg missing: vector drawables stay blank"); return None
        a = tr["attrs"]
        def num(v, d=24.0):
            try: return float(re.sub(r"[a-z]+$", "", str(v)))
            except Exception: return d
        vw, vh = num(a.get("android:viewportWidth")), num(a.get("android:viewportHeight"))
        w, h = num(a.get("android:width")), num(a.get("android:height"))
        tint = a.get("android:tint")
        # a colour from the theme (?attr/colorControlNormal, ?attr/colorOnSurface) can't be drawn once at build time: the
        # same icon is white on a dark toolbar and dark on a light list. Draw it white and let the runtime tint it from
        # the theme of the context that loads it, when the whole icon is that one theme colour.
        self._vector_tint = None
        def pcols(node):
            out = []
            for k in node.get("children", []):
                if k["tag"] == "group": out += pcols(k)
                elif k["tag"] == "path":
                    for at in ("android:fillColor", "android:strokeColor"):
                        v = k["attrs"].get(at)
                        if v and not str(v).startswith("#00") and str(v) not in ("@android:color/transparent",): out.append(str(v))
            return out
        if tint and str(tint).startswith("?"): self._vector_tint = str(tint)
        elif not tint:
            cs = set(pcols(tr))
            if len(cs) == 1 and next(iter(cs)).startswith("?"): self._vector_tint = next(iter(cs))
        def col(c):
            if not c or not str(c).startswith("#"):
                r = self.resolve_color(c)
                if not r: return (("#ffffff", 1) if self._vector_tint else ("#000000", 0.87)) if c and str(c).startswith("?") else ("none", 1)
                c = r
            c = c[1:]
            if len(c) == 3: c = "".join(x * 2 for x in c)
            if len(c) == 4: c = "".join(x * 2 for x in c)
            if len(c) == 8: return "#" + c[2:], int(c[:2], 16) / 255
            return "#" + c, 1
        defs = []
        def grad(v):
            """a gradient fill (aapt moves inline <gradient>s into their own @drawable/$name__0 files) -> SVG paint"""
            m = re.match(r"^@(?:drawable|color)/(.+)$", str(v or ""))
            g = self.drawable_tree(m.group(1)) if m else None
            if not isinstance(g, dict) or g.get("tag") != "gradient": return None
            ga = g["attrs"]; gid = f"g{len(defs)}"
            stops = [(num(i["attrs"].get("android:offset"), 0), i["attrs"].get("android:color")) for i in g.get("children", []) if i["tag"] == "item"]
            if not stops:
                cs = [ga.get("android:startColor"), ga.get("android:centerColor"), ga.get("android:endColor")]
                stops = [(0, cs[0]), (0.5, cs[1]), (1, cs[2])] if cs[1] else [(0, cs[0]), (1, cs[2])]
            st = "".join(f'<stop offset="{o}" stop-color="{col(c)[0]}" stop-opacity="{col(c)[1] if col(c)[0] != "none" else 0}"/>' for o, c in stops)
            sp = {"clamp": "pad", "repeat": "repeat", "mirror": "reflect"}.get(ga.get("android:tileMode", ""), "pad")
            if ga.get("android:type") in ("radial", "1"):
                defs.append(f'<radialGradient id="{gid}" gradientUnits="userSpaceOnUse" cx="{num(ga.get("android:centerX"), 0)}" cy="{num(ga.get("android:centerY"), 0)}" '
                            f'r="{num(ga.get("android:gradientRadius"), 1)}" spreadMethod="{sp}">{st}</radialGradient>')
            elif ga.get("android:type") in ("sweep", "2"):
                return (col(stops[0][1])[0], col(stops[0][1])[1])   # SVG has no sweep gradient: its first colour
            else:
                defs.append(f'<linearGradient id="{gid}" gradientUnits="userSpaceOnUse" x1="{num(ga.get("android:startX"), 0)}" y1="{num(ga.get("android:startY"), 0)}" '
                            f'x2="{num(ga.get("android:endX"), 0)}" y2="{num(ga.get("android:endY"), 0)}" spreadMethod="{sp}">{st}</linearGradient>')
            return f"url(#{gid})", 1
        def paths(node, xf=""):
            out = []
            for k in node.get("children", []):
                ka = k["attrs"]
                if k["tag"] == "group":
                    g = []
                    tx, ty = num(ka.get("android:translateX"), 0), num(ka.get("android:translateY"), 0)
                    px, py = num(ka.get("android:pivotX"), 0), num(ka.get("android:pivotY"), 0)
                    sx, sy, rot = num(ka.get("android:scaleX"), 1), num(ka.get("android:scaleY"), 1), num(ka.get("android:rotation"), 0)
                    g.append(f'<g transform="translate({tx + px} {ty + py}) rotate({rot}) scale({sx} {sy}) translate({-px} {-py})">')
                    g += paths(k); g.append("</g>"); out += g
                elif k["tag"] == "path":
                    fc, fa = grad(ka.get("android:fillColor")) or col(ka.get("android:fillColor"))
                    sc, sa = grad(ka.get("android:strokeColor")) or col(ka.get("android:strokeColor"))
                    fa *= num(ka.get("android:fillAlpha"), 1); sa *= num(ka.get("android:strokeAlpha"), 1)
                    rule = "evenodd" if ka.get("android:fillType") in ("evenOdd", "1") else "nonzero"
                    d = ka.get("android:pathData", "")
                    if str(d).startswith("@string/"): d = self.values.get("string", {}).get(d[8:], "")
                    out.append(f'<path d="{clean_path(str(d))}" fill="{fc}" fill-opacity="{fa}" fill-rule="{rule}" stroke="{sc}" stroke-opacity="{sa}" stroke-width="{num(ka.get("android:strokeWidth"), 0)}"/>')
            return out
        body = "".join(paths(tr))
        if self._vector_tint:   # white, keeping each path's alpha; the runtime gives the colour
            body = re.sub(r'(fill|stroke)="#[0-9a-fA-F]{6}"', r'\1="#ffffff"', body)
        elif tint:
            tc, ta = col(tint)
            if tc != "none":
                body = re.sub(r'(fill|stroke)="(#[0-9a-fA-F]{6}|url\(#g\d+\))"', lambda m: f'{m.group(1)}="{tc}"', body)
                body = f'<g opacity="{ta}">{body}</g>' if ta < 1 else body
        if defs: body = "<defs>" + "".join(defs) + "</defs>" + body
        svg = f'<svg xmlns="http://www.w3.org/2000/svg" width="{w * 3}" height="{h * 3}" viewBox="0 0 {vw} {vh}">{body}</svg>'
        rel = rel or f"res/{t}/{name}.png"; dst = os.path.join(self.out, rel); os.makedirs(os.path.dirname(dst), exist_ok=True)
        import signal
        def too_long(*a): raise TimeoutError("took over 10 s")
        alarm = hasattr(signal, "SIGALRM")
        if alarm: old_h = signal.signal(signal.SIGALRM, too_long); signal.setitimer(signal.ITIMER_REAL, 10)
        ow, oh = (px, px * h / w) if px else (w * 3, h * 3)
        try:
            cairosvg.svg2png(bytestring=svg.encode(), write_to=dst, output_width=max(1, int(ow)), output_height=max(1, int(oh)))
            return rel
        except Exception as e:
            self.notes.append(f"vector {name}: {e}"); return None
        finally:
            if alarm: signal.setitimer(signal.ITIMER_REAL, 0); signal.signal(signal.SIGALRM, old_h)

    def color_list(self, name):
        """a colour state list from res/color*/name.xml (its last item is the default state); read once, kept"""
        cache = self.__dict__.setdefault("_color_lists", {})
        if name in cache: return cache[name]
        if "_color_dirs" not in self.__dict__:
            resdir = os.path.join(self.src, "res")
            self._color_dirs = [os.path.join(resdir, d) for d in (sorted(os.listdir(resdir)) if os.path.isdir(resdir) else [])
                                if d.split("-")[0] == "color" and "night" not in d]
        r = None
        for d in self._color_dirs:
            p = os.path.join(d, name + ".xml")
            if os.path.isfile(p):
                try: r = tree(ET.parse(p).getroot())
                except ET.ParseError: pass
                break
        cache[name] = r
        return r

    def drawable_tree(self, name):
        """a drawable's XML tree, also one whose folder hasn't been read yet"""
        if name in self.drawables: return self.drawables[name]
        cache = self.__dict__.setdefault("_trees", {})
        if name in cache: return cache[name]
        if "_tree_dirs" not in self.__dict__:
            resdir = os.path.join(self.src, "res")
            self._tree_dirs = [os.path.join(resdir, d) for d in (sorted(os.listdir(resdir)) if os.path.isdir(resdir) else [])
                               if d.split("-")[0] in ("drawable", "mipmap", "color")]
        r = None
        for d in self._tree_dirs:
            p = os.path.join(d, name + ".xml")
            if os.path.isfile(p):
                try: r = tree(ET.parse(p).getroot())
                except ET.ParseError: pass
                break
        cache[name] = r
        return r

    def resolve_color(self, v, depth=0):
        if v is None or depth > 10: return None
        v = str(v)
        if v.startswith("#"): return v
        m = re.match(r"^@(?:\+)?color/(.+)$", v)
        if m:
            nv = self.values.get("color", {}).get(m.group(1))
            if nv is None:
                tr = self.drawables.get(m.group(1)) or self.color_list(m.group(1))
                if isinstance(tr, dict) and tr.get("children"):
                    return self.resolve_color(tr["children"][-1]["attrs"].get("android:color"), depth + 1)
            r = self.resolve_color(nv, depth + 1)
            for older in reversed(self.__dict__.get("_older_colors", {}).get(m.group(1), [])) if not r else []:
                r = self.resolve_color(older, depth + 1)   # e.g. values-v31 says @android:color/system_accent1_400: use the plain one
                if r: break
            return r
        if v.startswith("?"):
            # a theme attribute: look it up in the app's light themes (the picture is drawn once, at build time)
            attr = v[1:].replace("attr/", "").replace("android:", "")
            for th in self.light_themes():
                val = self.style_item(th, attr)
                if val is not None and val != v:
                    r = self.resolve_color(val, depth + 1)
                    if r: return r
            return None
        if v.startswith("@android:color/"):
            return {"white": "#ffffff", "black": "#000000", "transparent": "#00000000"}.get(v.split("/")[1])
        return None

    def light_themes(self):
        if getattr(self, "_themes", None) is None:
            bad = ("Dark", "Night", "Black", "Splash", "TrueBlack", "Overlay", "Base.", "Platform.")
            names = [n for n in self.styles if (n.startswith("Theme") or n.startswith("AppTheme") or ".Theme" in n) and not any(b in n for b in bad)]
            names.sort(key=lambda n: (0 if "Light" in n else 1, len(n), n))
            self._themes = names[:40]
        return self._themes

    def style_item(self, style, attr, depth=0):
        """an item of a style or its parents (explicit or dotted)"""
        while style and depth < 25:
            st = self.styles.get(style)
            if st:
                items = st["items"]
                for k in ("android:" + attr, attr):
                    if k in items: return items[k]
                parent = st["parent"].replace("@style/", "")
            else: parent = ""
            if not parent: parent = style.rsplit(".", 1)[0] if "." in style else ""
            if parent.startswith("@android:") or parent.startswith("android:"): return None
            style, depth = parent, depth + 1
        return None

    def run(self):
        have_public = self.load_public()
        resdir = os.path.join(self.src, "res")
        folders = sorted(os.listdir(resdir)) if os.path.isdir(resdir) else []
        # values first (lowest api first so higher -vNN override)
        vals = []
        for d in folders:
            t, quals = qualifiers(d)
            ok, dens, api = keep(quals)
            if t == "values" and ok: vals.append((api, d))
        for api, d in sorted(vals):
            for f in sorted(os.listdir(os.path.join(resdir, d))):
                if f.endswith(".xml") and f != "public.xml": self.values_file(os.path.join(resdir, d, f), api)
        for d in folders:
            t, quals = qualifiers(d)
            if t == "values": continue
            ok, dens, api = keep(quals)
            if not ok: continue
            for f in sorted(os.listdir(os.path.join(resdir, d))):
                p = os.path.join(resdir, d, f)
                if os.path.isdir(p): continue
                name = f.split(".")[0]
                try: self.file_res(t, name, p, dens, api)
                except ET.ParseError as e: self.notes.append(f"bad xml {p}: {e}")
        # Android picks a resource from any folder that fits the device; a name that only exists for tablets, landscape
        # or night (layout-sw600dp/now_playing.xml, an alias in values-land) would be missing here. Take the closest fit.
        def fit(d):
            q = qualifiers(d)[1]
            if any(re.match(r"^([a-z]{2,3}|r[A-Z]{2}|b\+.*|mcc\d+|mnc\d+)$", x) for x in q): return 9   # another language or country
            if "port" in q or "notnight" in q: return 0
            m = [int(re.match(r"^(?:sw|w|h)(\d+)dp$", x).group(1)) for x in q if re.match(r"^(?:sw|w|h)\d+dp$", x)]
            if m: return 1 + min(m) / 10000.0
            if "land" in q: return 3
            if "night" in q: return 4
            return 5
        rest = sorted((fit(d), d) for d in folders if not keep(qualifiers(d)[1])[0])
        filled = 0
        for f_, d in rest:
            t, quals = qualifiers(d)
            if t == "values":
                if f_ >= 9: continue
                before = {(tt, n) for tt, m in self.values.items() if isinstance(m, dict) for n in m}
                saved = {tt: dict(m) for tt, m in self.values.items() if isinstance(m, dict)}; saved_styles = dict(self.styles)
                for f in sorted(os.listdir(os.path.join(resdir, d))):
                    if f.endswith(".xml") and f != "public.xml": self.values_file(os.path.join(resdir, d, f), 0)
                # keep only names nothing else defined
                for tt, m in list(self.values.items()):
                    if not isinstance(m, dict): continue
                    for n in list(m):
                        if (tt, n) in before: m[n] = saved[tt][n]
                        else: filled += 1
                for n in list(self.styles):
                    if n in saved_styles: self.styles[n] = saved_styles[n]
                continue
            for f in sorted(os.listdir(os.path.join(resdir, d))):
                p = os.path.join(resdir, d, f)
                if os.path.isdir(p): continue
                name = f.split(".")[0]
                if (t, name) in self.best: continue
                dens = next((DENS[x] for x in quals if x in DENS), None)
                try: self.file_res(t, name, p, dens, -1); filled += 1
                except ET.ParseError as e: self.notes.append(f"bad xml {p}: {e}")
        if filled: self.notes.append(f"{filled} resources only in other folders (tablet, landscape, night...) taken from the closest fit")
        # colour selectors live in drawables (res/color/*.xml) so values.color lookups can fall back to them
        return have_public

    def manifest(self):
        p = os.path.join(self.src, "AndroidManifest.xml")
        root = ET.parse(p).getroot()
        pkg = root.get("package")
        app = root.find("application")
        def full(n):
            if not n: return n
            return pkg + n if n.startswith(".") else (n if "." in n else pkg + "." + n)
        def chain(theme):
            out, seen = [], set()
            t = (theme or "").replace("@style/", "")
            while t and t not in seen:
                seen.add(t); out.append(t)
                st = self.styles.get(t)
                if st and st["parent"]: t = st["parent"].replace("@style/", "").replace("@android:style/", "android:")
                elif "." in t: t = t.rsplit(".", 1)[0]
                else: t = ""
            return " ".join(out)
        m = {"package": pkg, "versionName": root.get(NS_A + "versionName"), "versionCode": root.get(NS_A + "versionCode")}
        m["permissions"] = sorted({el.get(NS_A + "name") for el in root if el.tag in ("uses-permission", "uses-permission-sdk-23") and el.get(NS_A + "name")})
        if app is not None:
            m["application"] = full(app.get(NS_A + "name"))
            m["label"] = app.get(NS_A + "label"); m["usesCleartextTraffic"] = app.get(NS_A + "usesCleartextTraffic"); m["theme"] = app.get(NS_A + "theme"); m["themeParents"] = chain(app.get(NS_A + "theme"))
            m["icon"] = app.get(NS_A + "icon") or app.get(NS_A + "roundIcon")
            acts, launcher, receivers, meta, components, links = {}, None, {}, {}, {}, []
            for el in app:
                tag = el.tag; nm = el.get(NS_A + "name")
                if tag == "meta-data" and nm: meta[nm] = el.get(NS_A + "value") if el.get(NS_A + "resource") is None else {"r": el.get(NS_A + "resource")}
                if tag in ("activity", "activity-alias"):
                    cls = full(el.get(NS_A + "targetActivity") if tag == "activity-alias" else nm)
                    if tag == "activity":
                        acts[cls] = {k: v for k, v in {"theme": el.get(NS_A + "theme"), "label": el.get(NS_A + "label"),
                                    "orientation": el.get(NS_A + "screenOrientation"), "themeParents": chain(el.get(NS_A + "theme"))}.items() if v}
                    for f in el.findall("intent-filter"):
                        a = [x.get(NS_A + "name") for x in f.findall("action")]; c = [x.get(NS_A + "name") for x in f.findall("category")]
                        if "android.intent.action.MAIN" in a and "android.intent.category.LAUNCHER" in c and launcher is None: launcher = cls
                        elif a:   # links other apps can open this app with (custom URL schemes, shared files): lab.droid.links + Info.plist
                            d = [{k: x.get(NS_A + k) for k in ("scheme", "host", "pathPrefix", "mimeType") if x.get(NS_A + k)} for x in f.findall("data")]
                            links.append({"activity": cls, "actions": a, "categories": c, "data": d})
                if tag == "receiver":
                    receivers[full(nm)] = [x.get(NS_A + "name") for f in el.findall("intent-filter") for x in f.findall("action")]
                if tag in ("activity", "service", "receiver", "provider") and nm:
                    # every component, with its own meta-data (AndroidX reads these: App Startup, locales, WorkManager)
                    cm = {}
                    for x in el.findall("meta-data"):
                        k = x.get(NS_A + "name")
                        if not k: continue
                        if x.get(NS_A + "resource") is not None: cm[k] = {"r": x.get(NS_A + "resource")}
                        else: cm[k] = x.get(NS_A + "value")
                    c = {"kind": tag, "metaData": cm, "label": el.get(NS_A + "label"), "exported": el.get(NS_A + "exported"), "enabled": el.get(NS_A + "enabled"),
                         "permission": el.get(NS_A + "permission"), "authorities": el.get(NS_A + "authorities"), "process": el.get(NS_A + "process"),
                         "grantUriPermissions": el.get(NS_A + "grantUriPermissions"), "initOrder": el.get(NS_A + "initOrder"), "configChanges": el.get(NS_A + "configChanges"),
                         "actions": [x.get(NS_A + "name") for f in el.findall("intent-filter") for x in f.findall("action")],
                         # each filter's actions and categories: an intent matches a filter only when the filter has all its
                         # categories (Unreal asks for MAIN + com.oculus.intent.category.VR to tell a headset build)
                         "filters": [{"actions": [x.get(NS_A + "name") for x in f.findall("action")], "categories": [x.get(NS_A + "name") for x in f.findall("category")]}
                                     for f in el.findall("intent-filter")]}
                    components[full(nm)] = {k: v for k, v in c.items() if v not in (None, [], {}) or k in ("kind", "metaData")}
            orient = {"portrait": 1, "landscape": 0, "sensorPortrait": 7, "sensorLandscape": 6, "reverseLandscape": 8, "reversePortrait": 9, "userPortrait": 12, "userLandscape": 11}
            for a in acts.values():
                if "orientation" in a: a["orientation"] = str(orient.get(a["orientation"], a["orientation"]))
            m.update(activities=acts, launcher=launcher or (next(iter(acts)) if acts else None), receivers=receivers, metaData=meta, components=components, links=links)
        m["permissions"] = sorted({x.get(NS_A + "name") for x in root.findall("uses-permission") + root.findall("uses-permission-sdk-23") if x.get(NS_A + "name")})
        m["features"] = sorted({x.get(NS_A + "name") for x in root.findall("uses-feature") if x.get(NS_A + "name")})
        gles = [x.get(NS_A + "glEsVersion") for x in root.findall("uses-feature") if x.get(NS_A + "glEsVersion")]
        if gles: m["glEsVersion"] = gles[0]
        yml = os.path.join(self.src, "apktool.yml")
        if os.path.exists(yml):
            y = open(yml, encoding="utf-8", errors="replace").read()
            for k, key in (("minSdk", "minSdkVersion"), ("targetSdk", "targetSdkVersion"), ("versionCode", "versionCode"), ("versionName", "versionName")):
                mm = re.search(rf"{key}:\s*'?([^'\n]+)'?", y)
                if mm and not m.get(k): m[k] = mm.group(1).strip()
        return m


def android_ids(jar):
    """android.R constants from android.jar (type/name for each id), via javap"""
    out = {}
    if not jar or not os.path.exists(jar): return out
    for t in ("layout", "id", "attr", "string", "color", "drawable", "style", "dimen", "anim", "integer", "array", "bool"):
        r = subprocess.run(["javap", "-constants", "-cp", jar, f"android.R${t}"], capture_output=True, text=True)
        for mm in re.finditer(r"public static final int (\w+) = (-?\d+);", r.stdout): out[int(mm.group(2))] = f"{t}/{mm.group(1)}"
    return out


def main():
    args = sys.argv[1:]
    jar = rjava = None
    if "--android-jar" in args: i = args.index("--android-jar"); jar = args[i + 1]; del args[i:i + 2]
    if "--rjava" in args: i = args.index("--rjava"); rjava = args[i + 1]; del args[i:i + 2]
    src, out = args[0], args[1]
    os.makedirs(out, exist_ok=True)
    b = Builder(src, out)
    have_public = b.run()
    man = b.manifest()
    if os.path.isdir(os.path.join(src, "assets")):
        shutil.copytree(os.path.join(src, "assets"), os.path.join(out, "assets"), dirs_exist_ok=True)
    andr = android_ids(jar)
    for k, v in FALLBACK_ANDROID.items(): andr.setdefault(k, v)
    attrs = {str(k): v.split("/", 1)[1] for k, v in andr.items() if v.startswith("attr/")}
    # image sizes in pixels, so the app needn't decode a picture just to learn its size while a screen inflates
    try:
        from PIL import Image
        for e in b.drawables.values():
            if isinstance(e, dict) and e.get("file"):
                try:
                    with Image.open(os.path.join(out, e["file"])) as im: e["w"], e["h"] = im.size
                except Exception: pass
    except ImportError: pass
    data = {"package": man["package"], "ids": {str(v): list(k) for k, v in b.ids.items()}, "values": b.values, "layouts": b.layouts,
            "drawables": b.drawables, "styles": b.styles, "xml": b.xml, "files": b.files, "manifest": man, "attrs": attrs,
            "android": {str(k): v for k, v in andr.items() if not v.startswith("attr/")}, "extensions": []}
    try:   # the home screen icon, drawn once here at 1024 px (adaptive, vector or bitmap launcher icons)
        import appicon; rel = appicon.make(b, man)
        if rel: man["appIcon"] = rel
    except Exception as e: b.notes.append(f"app icon: {e!r}")
    json.dump(data, open(os.path.join(out, "res.json"), "w", encoding="utf-8"), ensure_ascii=False, separators=(",", ":"))
    if rjava:
        types = {}
        for (t, n), v in b.ids.items(): types.setdefault(t, []).append((n, v))
        lines = [f"package {man['package']};", "public final class R {"]
        for t, items in sorted(types.items()):
            lines.append(f"  public static final class {t} {{")
            for n, v in sorted(items): lines.append(f"    public static final int {n.replace('.', '_')} = 0x{v:08x};")
            lines.append("  }")
        lines.append("}")
        os.makedirs(os.path.dirname(os.path.abspath(rjava)), exist_ok=True)
        open(rjava, "w").write("\n".join(lines) + "\n")
    report = {"package": man["package"], "launcher": man.get("launcher"), "ids": len(b.ids), "layouts": len(b.layouts), "drawables": len(b.drawables),
              "styles": len(b.styles), "public.xml": have_public, "notes": b.notes[:40]}
    print(json.dumps(report, indent=1))


if __name__ == "__main__":
    main()
