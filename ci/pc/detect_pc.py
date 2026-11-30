"""PC route, C3: name the engine of an unpacked PC game by its signs, in the skill's order (first match wins).
usage: python3 -I ci/pc/detect_pc.py <unpacked dir> [out.json]
Only READS files (never runs them). Prints one line per sign it saw, then a verdict and writes it as JSON:
  {engine, route, details{...}, signs[...]}
Engines: unity, gamemaker, gm8, godot, unreal, renpy, love, rpgmaker-mv, rpgmaker-xp, rpgmaker-2k, electron, nwjs,
xna-fna, flash, dos, libgdx, pyinstaller, unknown."""
import json, os, re, struct, sys, zipfile

root = sys.argv[1]
files = []   # (relative path, size)
for d, ds, fs in os.walk(root):
    for f in fs:
        p = os.path.join(d, f)
        rel = os.path.relpath(p, root)
        if "__MACOSX" in rel or rel.endswith(".DS_Store"): continue   # Mac zip junk
        files.append((rel, os.path.getsize(p)))
low = {r.lower(): r for r, _ in files}
signs = []
def has(sub): return [r for r, _ in files if sub in r.lower()]
def ext(e): return [r for r, _ in files if r.lower().endswith(e)]
def base(r): return os.path.basename(r).lower()
def sign(s): signs.append(s); print("sign:", s)
def read(r, n=None):
    with open(os.path.join(root, r), "rb") as f: return f.read(n) if n else f.read()
def tail(r, n):
    p = os.path.join(root, r)
    with open(p, "rb") as f:
        f.seek(max(0, os.path.getsize(p) - n)); return f.read()

def zip_names(r):
    try:
        with zipfile.ZipFile(os.path.join(root, r)) as z: return z.namelist()
    except Exception: return None

def gm_info(r):
    d = read(r)
    if d[:4] != b"FORM": return {"file": r, "form": False}
    i, chunks = 8, {}
    while i + 8 <= len(d):
        n, s = d[i:i+4].decode("latin1"), struct.unpack("<I", d[i+4:i+8])[0]
        chunks[n] = s
        if n == "GEN8": g = d[i+8:i+8+s]; bc = g[1]; ver = struct.unpack("<4I", g[44:60]); win = struct.unpack("<2I", g[60:68])
        i += 8 + s
    return {"file": r, "form": True, "bytecode": bc, "gm_version_field": ".".join(map(str, ver)), "code_chunk_bytes": chunks.get("CODE"),
            "yyc": chunks.get("CODE", 0) <= 8, "window": f"{win[0]}x{win[1]}", "mb": round(len(d) / 1048576, 1)}

def godot_pck(r):
    """Return (kind, version string) for a .pck file or an .exe with an embedded pck (Godot 3 and 4)."""
    p = os.path.join(root, r); size = os.path.getsize(p)
    with open(p, "rb") as f:
        if f.read(4) == b"GDPC":
            f.seek(4); fmt, ma, mi, pa = struct.unpack("<4I", f.read(16)); return "pck", f"{ma}.{mi}.{pa} (pck format {fmt})"
        # embedded: the file ends with <pck size u64> 'GDPC'
        f.seek(size - 12); sz, magic = struct.unpack("<Q4s", f.read(12))
        if magic == b"GDPC" and sz < size:
            f.seek(size - 12 - sz); head = f.read(4)
            if head == b"GDPC":
                fmt, ma, mi, pa = struct.unpack("<4I", f.read(16)); return "embedded", f"{ma}.{mi}.{pa} (pck format {fmt})"
        # Godot 4 can also put the pck at a section offset: look for the magic near the end of a big exe
        data = tail(r, min(size, 200 * 1048576))
        k = data.rfind(b"GDPC")
        if k >= 0:
            fmt, ma, mi, pa = struct.unpack("<4I", data[k+4:k+20])
            if ma in (2, 3, 4) and mi < 20: return "embedded(scan)", f"{ma}.{mi}.{pa} (pck format {fmt})"
    return None

def love_version(game_zip_path, game_dir):
    """LÖVE version: the game's conf.lua (t.version) if it says; else version strings inside love.dll next to the exe."""
    v = {}
    try:
        with zipfile.ZipFile(game_zip_path) as z:
            c = [n for n in z.namelist() if n.endswith("conf.lua")]
            if c:
                m = re.search(rb"version\s*=\s*[\"']([0-9][0-9.]*)[\"']", z.read(c[0]))
                if m: v["conf_lua"] = m.group(1).decode()
    except Exception: pass
    for d in [x for x in files if base(x[0]) == "love.dll"][:1]:
        data = read(d[0])
        found = sorted(set(m.decode() for m in re.findall(rb"(?<![0-9.])(0\.\d{1,2}\.\d|11\.\d)(?![0-9.])", data)))
        v["love_dll_strings"] = found[:12]
    return v

verdict = {"engine": "unknown", "route": "step R or build from source (nothing matched)", "details": {}}
def done(engine, route, **details):
    verdict.update(engine=engine, route=route, details=details); out(); sys.exit(0)
def out():
    verdict["signs"] = signs
    print("VERDICT:", json.dumps(verdict, ensure_ascii=False))
    if len(sys.argv) > 2: json.dump(verdict, open(sys.argv[2], "w"), indent=1)

exes = ext(".exe")
# 1. Unity
unity_data = [r for r in files if r[0].lower().endswith("_data/globalgamemanagers") or r[0].lower().endswith("_data/data.unity3d") or "/resources/data/globalgamemanagers" in r[0].lower()]
if unity_data or has("unityplayer."):
    sign("Unity: " + ", ".join(has("unityplayer.")[:2] + [u[0] for u in unity_data][:2]))
    il2 = bool(has("gameassembly.") or has("libil2cpp") or has("il2cpp_data"))
    done("unity", "step U (" + ("IL2CPP: U6 rewrite" if il2 else "Mono: U7") + ")", il2cpp=il2)
# 2. GameMaker Studio
gm = [r for r in ext("data.win") + ext("game.unx") + ext("game.ios") + ext("game.droid") if base(r) in ("data.win", "game.unx", "game.ios", "game.droid")]
if gm:
    info = gm_info(gm[0]); sign(f"GameMaker data file: {gm[0]} {info}")
    if info.get("yyc"): done("gamemaker", "step R (YYC: CODE chunk empty, logic is in the exe; reuse sprites/sounds/rooms)", **info)
    done("gamemaker", "step G (Butterscotch runner)", **info)
# 2b. Godot
gp = [r for r in ext(".pck")]
gx = []
for r, s in files:
    if r.lower().endswith(".exe") and s > 4_000_000:
        try:
            g = godot_pck(r)
            if g: gx.append((r, g))
        except Exception: pass
for r in gp:
    g = godot_pck(r)
    if g: sign(f"Godot pck {r}: {g[1]}"); done("godot", "step E (Godot): GDRE recover, same Godot version", pck=r, version=g[1], kind=g[0])
if gx:
    sign(f"Godot exe with embedded pck {gx[0][0]}: {gx[0][1][1]}"); done("godot", "step E (Godot): GDRE recover from the exe", pck=gx[0][0], version=gx[0][1][1], kind=gx[0][1][0])
# 3. Unreal
if [r for r in files if re.search(r"content/paks/.*\.pak$", r[0].lower())]:
    sign("Unreal Paks"); done("unreal", "step X")
# 4. Ren'Py
if has("renpy/") and has("game/"):
    sign("Ren'Py: renpy/ + game/"); done("renpy", "step E (Ren'Py)")
# 5. LÖVE: a .love, or a fused exe (a zip with main.lua)
for r in ext(".love"):
    n = zip_names(r)
    if n and any(x.endswith("main.lua") for x in n): sign(f"LÖVE game file {r}"); done("love", "step E (LÖVE)", game=r, fused=False, **love_version(os.path.join(root, r), root))
for r in exes:
    n = zip_names(r)
    if n and any(x == "main.lua" or x.endswith("/main.lua") for x in n):
        sign(f"fused LÖVE exe {r} (zip with main.lua and {len(n)} entries)")
        done("love", "step E (LÖVE): unzip the exe into game.love", game=r, fused=True, **love_version(os.path.join(root, r), root))
if (has("love.dll") or has("lovec.exe")) and has("game.love"):
    done("love", "step E (LÖVE)", game=has("game.love")[0], fused=False)
# 6. RPG Maker MV/MZ (nw.js)
if has("js/rpg_core.js") or has("js/rmmz_core.js"):
    sign("RPG Maker MV/MZ: js/rpg_core.js or rmmz_core.js"); done("rpgmaker-mv", "web route, steps 2-5")
# 7. RPG Maker XP/VX/Ace
if ext(".rxdata") + ext(".rvdata") + ext(".rvdata2") + ext(".rgssad") + ext(".rgss2a") + ext(".rgss3a"):
    sign("RPG Maker XP/VX/Ace data"); done("rpgmaker-xp", "mkxp-z via Empo (untested)")
if has("rpg_rt.ldb") or has("rpg_rt.exe"):
    sign("RPG Maker 2000/2003"); done("rpgmaker-2k", "EasyRPG Player (untested)")
# 8. Electron / NW.js
if has("resources/app.asar") or has("resources/app/package.json") or has("package.nw") or has("nw.dll"):
    sign("Electron/NW.js: " + ", ".join((has("app.asar") + has("package.nw") + has("nw.dll"))[:3]))
    done("electron" if has("app.asar") else "nwjs", "web route, steps 2-5")
# 9. XNA / FNA / MonoGame
if has("microsoft.xna.framework") or has("fna.dll") or has("monogame.framework"):
    sign("XNA/FNA/MonoGame DLLs"); done("xna-fna", "ILSpy + FNA iOS (untested)")
if ext(".swf") or has("meta-inf/air/application.xml"): sign("Flash/AIR"); done("flash", "Ruffle web (untested)")
if has("dosbox") and (ext(".conf")): sign("DOSBox"); done("dos", "js-dos (untested)")
for r in ext(".jar"):
    n = zip_names(r)
    if n and any(x.startswith("com/badlogic/gdx") for x in n): sign("libGDX jar " + r); done("libgdx", "step E libGDX", jar=r)
if has("python3") and ext(".exe"):
    for r in exes:
        if b"pyi-" in tail(r, 20_000_000) or b"PYZ-00.pyz" in tail(r, 20_000_000): sign("PyInstaller exe " + r); done("pyinstaller", "step R")
sign("nothing matched; files: " + ", ".join(r for r, _ in files[:15]))
out()
