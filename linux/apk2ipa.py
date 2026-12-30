#!/usr/bin/env python3
"""APK to IPA for Linux: the same app as APK2IPA.exe on Windows. Drop an Android app in, press Convert, get an unsigned
iPhone IPA in a folder. It converts on this PC with the lab's translator (ci/local, no Mac, no AI unless you add a key),
or online in your own copy of the lab on GitHub (agent/apk2ipa.py's calls).

  apk2ipa                 the window (installed by linux/install.sh)
  apk2ipa --convert app.apk [--out folder] [--name Name] [--quick] [--offline]   the same from a terminal (or ci/local/convert.sh)
  apk2ipa --convert app.apk --online [--repo owner/lab]    convert in your lab on GitHub (token: APK2IPA_GH_TOKEN, else the saved one)

Settings: ~/.config/apk2ipa/settings.json. Secrets (GitHub token, AI key) go in the desktop's keyring through
secret-tool where it is installed, else ~/.config/apk2ipa/secrets.json, readable only by you (mode 600).
APK2IPA_DEMO=<app file> APK2IPA_SHOTS=<folder> goes through the window on its own and saves a picture of each step.
"""
import json, os, queue, re, shutil, subprocess, sys, threading, time, urllib.request
from pathlib import Path

LAB = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(LAB / "agent"))
sys.path.insert(0, str(LAB / "ci/local"))
sys.path.insert(0, str(LAB / "ci/report"))
H = Path(os.environ.get("APK2IPA_HOME", Path.home() / ".apk2ipa"))
CONF = Path(os.environ.get("XDG_CONFIG_HOME", Path.home() / ".config")) / "apk2ipa"
# a fine-grained token with Actions and Contents (read and write) filled in; GitHub can't pre-pick the repository, so
# the person picks their apk-to-ipa-lab under "Only select repositories"
TOKEN_PAGE = ("https://github.com/settings/personal-access-tokens/new?name=APK%20to%20IPA%20for%20Linux"
              "&description=Converts%20apps%20in%20your%20own%20apk-to-ipa-lab&expires_in=90&actions=write&contents=write")


def is_classic(tok):
    """A classic token (ghp_) reaches every repository of the account; a fine-grained one only the lab."""
    return (tok or "").strip().startswith("ghp_")
PROVS = ["Off", "Claude", "OpenAI", "Gemini", "OpenRouter", "Custom"]


# ---------------- settings and secrets ----------------
class Settings:
    def __init__(self):
        self.d = {}
        try:
            self.d = json.loads((CONF / "settings.json").read_text())
        except (OSError, ValueError):
            pass

    def get(self, k, dflt=None):
        return self.d.get(k, dflt)

    def set(self, k, v):
        self.d[k] = v

    def save(self):
        CONF.mkdir(parents=True, exist_ok=True)
        (CONF / "settings.json").write_text(json.dumps(self.d, indent=1))

    @property
    def out_dir(self):
        return self.d.get("out_dir") or str(Path.home() / "APK2IPA")


def _keyring():
    return shutil.which("secret-tool") and os.environ.get("DBUS_SESSION_BUS_ADDRESS")


def secret_get(name):
    if _keyring():
        r = subprocess.run(["secret-tool", "lookup", "app", "apk2ipa", "item", name], capture_output=True, text=True)
        if r.returncode == 0:
            return r.stdout
    try:
        return json.loads((CONF / "secrets.json").read_text()).get(name, "")
    except (OSError, ValueError):
        return ""


def secret_set(name, value):
    """Keep (or with an empty value, forget) a secret: the keyring if there is one, else a file only you can read."""
    if _keyring():
        if value:
            r = subprocess.run(["secret-tool", "store", "--label", f"APK to IPA: {name}", "app", "apk2ipa", "item", name],
                               input=value, text=True, capture_output=True)
        else:
            r = subprocess.run(["secret-tool", "clear", "app", "apk2ipa", "item", name], capture_output=True)
        if r.returncode == 0:
            return "keyring"
    CONF.mkdir(parents=True, exist_ok=True)
    p = CONF / "secrets.json"
    try:
        d = json.loads(p.read_text())
    except (OSError, ValueError):
        d = {}
    if value:
        d[name] = value
    else:
        d.pop(name, None)
    fd = os.open(p, os.O_WRONLY | os.O_CREAT | os.O_TRUNC, 0o600)
    with os.fdopen(fd, "w") as f:
        json.dump(d, f)
    os.chmod(p, 0o600)
    return "file"


# ---------------- what went wrong, and progress ----------------
def explain(text, kind):
    """(title, what to do) in plain words, from ci/local/problems.json (the same list the Windows app uses)."""
    try:
        from explain import explain as ex
        t, f, _ = ex(text, kind, "linux")
        return t, f
    except Exception:   # an old copy of the lab without the list
        return "It didn't finish", "The Activity box says where it stopped."


class Clock:
    """Keeps the progress bar honest and moving: the converter reports a few marks (a step starting), so between
    marks the bar creeps towards the next one at the pace the run has had so far, never past it or backwards. It
    also counts the steps and works out the time so far and a rough time left. Same as ProgressClock on Windows."""
    def __init__(self):
        self.start()

    def start(self, marks=()):
        self.marks, self.mark, self.shown, self.words = sorted(marks), 0, 0.0, None
        self.step, self.steps = 0, 0
        self.t0 = self.ts = time.monotonic()
        self.nxt = self._next(0)
        self.running = True

    def _next(self, p):
        return next((m for m in self.marks if m > p), min(99, p + 5))

    def set_mark(self, pct, words):
        pct = max(0, min(100, pct))
        if words and words != self.words and pct >= self.mark:
            if self.words is None or words.split(":")[0] != self.words.split(":")[0]:
                self.step += 1
                if self.steps and self.step > self.steps:
                    self.steps = self.step
            self.words = words
        if pct > self.mark or pct == 100:
            self.mark, self.nxt, self.ts = pct, self._next(pct), time.monotonic()
            self.shown = max(self.shown, pct)

    def elapsed(self):
        return time.monotonic() - self.t0

    def value(self):
        import math
        if self.mark >= 100:
            return 100.0
        el, t = self.elapsed(), time.monotonic() - self.ts
        spp = min(30, max(0.3, (el - t) / self.mark)) if self.mark >= 6 and el > 5 else 2.4
        gap = max(0, self.nxt - self.mark)
        d = max(4, gap * spp)
        self.shown = max(self.shown, self.mark + gap * 0.92 * (1 - math.exp(-1.3 * t / d)))
        return min(self.shown, 99.5)

    def left(self):
        v, el = self.value(), self.elapsed()
        if v >= 100:
            return ""
        if v < 8 or el < 15:
            return "working out how long"
        left = el * (100 - v) / v
        if left < 50:
            return "less than a minute left"
        m = round(left / 60)
        return "about a minute left" if m <= 1 else f"about {round(m / 60)} hours left" if m >= 90 else f"about {m} min left"

    @staticmethod
    def span(sec):
        sec = int(sec)
        return f"{sec} s" if sec < 60 else f"{sec // 60} min {sec % 60} s" if sec < 3600 else f"{sec // 3600} h {sec % 3600 // 60} min"


# ---------------- converting on this PC ----------------
def state():
    """ready, setup (tools missing), or nolab (the app isn't inside a copy of the lab)."""
    if not (LAB / "ci/local/convert.sh").is_file():
        return "nolab"
    if not (H / "xcode/bin").is_dir() or not shutil.which("java") or not shutil.which("clang"):
        return "setup"
    return "ready"


def run_lines(cmd, on_line, env=None, cancel=None):
    """Run a command, handing each output line to on_line. Returns the exit code (-2 when stopped)."""
    p = subprocess.Popen(cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace",
                         env={**os.environ, **(env or {})}, start_new_session=True)
    for line in p.stdout:
        on_line(line.rstrip("\n"))
        if cancel is not None and cancel.is_set():
            os.killpg(p.pid, 15)
            p.wait()
            return -2
    return p.wait()


def setup_cmds():
    """What Set up runs: the system packages as root (pkexec asks for your password), then the per-user tools."""
    s = str(LAB / "ci/local/setup.sh")
    if os.geteuid() == 0:
        return [["bash", s]]
    if subprocess.run(["sudo", "-n", "true"], capture_output=True).returncode == 0:   # sudo without a password prompt
        return [["sudo", "-n", "bash", s, "--system"], ["bash", s, "--user"]]
    if shutil.which("pkexec"):
        return [["pkexec", "bash", s, "--system"], ["bash", s, "--user"]]
    return None


def log_stem(app, name):
    """The name convert.sh gives its files (letters and digits, 24 at most)."""
    n = re.sub(r"[^A-Za-z0-9]", "", name or "")[:24] or re.sub(r"[^A-Za-z0-9]", "", Path(app).stem)[:24]
    return n or "App"


def convert_local(app, out, name, ai_spec, ai_key, quick, on_line, on_progress, cancel=None, offline=False, on_steps=None, res=None):
    """Returns (exit code, ipa path or None, online reason or None). res (a dict) also gets problem and fix when it
    stops: what went wrong in plain words."""
    res = res if res is not None else {}
    res.update(ipa=None, online=None, problem=None, fix=None, log=str(Path(out) / (log_stem(app, name) + "-log.txt")))

    def line(s):
        m = re.match(r"PROGRESS (\d+) (.*)", s)
        if m:
            on_progress(int(m.group(1)), m.group(2))
            return
        m = re.match(r"STEPS (\d+)$", s)
        if m:
            on_steps and on_steps(int(m.group(1)))
            return
        if s.startswith("PROBLEM "):
            res["problem"] = s[8:]
            return
        if s.startswith("FIX "):
            res["fix"] = s[4:]
            return
        if s.startswith("DONE "):
            res["ipa"] = re.sub(r" \(.*\)$", "", s[5:])
        if s.startswith("ONLINE "):
            res["online"] = s[7:]
        on_line(s)

    env = {"QUICK": "1" if quick else "", "AI_SPEC": ai_spec or "off", "OFFLINE": "1" if offline else ""}
    if ai_spec and ai_spec != "off" and ai_key:
        env["AI_API_KEY"] = ai_key   # environment only: never on the command line, never written to disk
    rc = run_lines(["bash", str(LAB / "ci/local/convert.sh"), app, out] + ([name] if name else []), line, env, cancel)
    return rc, res["ipa"], res["online"]


# ---------------- converting online, in your own lab on GitHub ----------------
class Lab:
    def __init__(self, tok, repo=None):
        os.environ["GH_TOKEN"] = tok
        import apk2ipa
        self.g = apk2ipa
        self.repo = repo or None
        self.login = None

    def sign_in(self):
        try:
            self.login = self.g.call("GET", "/user")["login"]
        except self.g.Apk2IpaError as e:
            # a token made only for one repository (a GitHub App's or Actions' own) can't read /user: fine when named
            if not self.repo or " 401 " in str(e):
                raise
            self.login = "GitHub token"
        if not self.repo:
            self.g.DEFAULT_REPO = None
            os.environ.pop("APK2IPA_REPO", None)
            self.repo = self.g.default_repo()
        r = self.g.call("GET", f"/repos/{self.repo}")
        # an app's or Actions' own token answers push: false even where it may run workflows; only a person's is checked
        if self.login != "GitHub token" and not r.get("permissions", {"push": True}).get("push"):
            raise self.g.Apk2IpaError(f"{self.login} can't run {self.repo}. Make your own copy of the lab (Fork or "
                                      f"'Use this template' on GitHub), then sign in again.")
        return self.login, self.repo

    def ai_key_date(self):
        try:
            return self.g.call("GET", f"/repos/{self.repo}/actions/secrets/AI_API_KEY").get("updated_at", "")[:10] or None
        except self.g.Apk2IpaError:
            return None

    def save_ai_key(self, key):
        """Lock the key with the lab's own public key (a sealed box), so GitHub only ever stores the locked value."""
        from base64 import b64decode, b64encode
        from nacl.public import PublicKey, SealedBox
        pk = self.g.call("GET", f"/repos/{self.repo}/actions/secrets/public-key")
        sealed = SealedBox(PublicKey(b64decode(pk["key"]))).encrypt(key.encode())
        self.g.call("PUT", f"/repos/{self.repo}/actions/secrets/AI_API_KEY",
                    {"encrypted_value": b64encode(sealed).decode(), "key_id": pk["key_id"]})

    def delete_ai_key(self):
        self.g.call("DELETE", f"/repos/{self.repo}/actions/secrets/AI_API_KEY")

    def start(self, app, name, ai, offline=False):
        return self.g.convert(app, name=name, repo=self.repo, ai=ai, offline=offline)

    def status(self, run_id):
        return self.g.status(run_id, self.repo)

    def download(self, tag, out):
        rel = self.g.call("GET", f"/repos/{self.repo}/releases/tags/{tag}")
        Path(out).mkdir(parents=True, exist_ok=True)
        ipa = None
        for a in rel.get("assets", []):
            if not a["name"].endswith((".ipa", "-missing-parts.md", "-report-for-developer.txt")):
                continue
            req = urllib.request.Request(f"{self.g.API}/repos/{self.repo}/releases/assets/{a['id']}", headers={
                "Authorization": f"Bearer {os.environ['GH_TOKEN']}", "Accept": "application/octet-stream", "User-Agent": "apk2ipa"})
            dest = Path(out) / a["name"]
            with urllib.request.urlopen(req, timeout=600) as r, open(dest, "wb") as f:
                shutil.copyfileobj(r, f)
            if a["name"].endswith(".ipa"):
                ipa = str(dest)
        return ipa


# ---------------- the window ----------------
# ---------------- the window ----------------
def theme():
    """Colours for light or dark, to match the desktop (GNOME's colour scheme or a dark GTK theme);
    APK2IPA_THEME=light|dark overrides it. The accent is the app icon's orange."""
    o = os.environ.get("APK2IPA_THEME", "")
    dark = o == "dark"
    if not o:
        try:
            cs = subprocess.run(["gsettings", "get", "org.gnome.desktop.interface", "color-scheme"],
                                capture_output=True, text=True, timeout=3).stdout
            dark = "dark" in cs
        except (OSError, subprocess.SubprocessError):
            pass
        dark = dark or "dark" in os.environ.get("GTK_THEME", "").lower()
    if dark:
        return dict(dark=True, bg="#111111", card="#1f1f21", border="#2e2e31", text="#f5f5f5", sub="#a1a1aa",
                    field="#161618", fborder="#3a3a3e", track="#2c2c2f", soft="#3a2416", good="#34c759",
                    goodsoft="#173322", warn="#ffb340", warnsoft="#3a2c12", bad="#ff453a", badsoft="#3a1715",
                    sec="#2a2a2d", sechover="#343438", accent="#f26a1b", accenthover="#ff7d33", seg="#343438")
    return dict(dark=False, bg="#f2f2f4", card="#ffffff", border="#e4e4e7", text="#18181b", sub="#6b6b73",
                field="#f8f8fa", fborder="#d4d4d8", track="#e9e9ec", soft="#fdebdd", good="#1e9e46",
                goodsoft="#ddf3e4", warn="#c77700", warnsoft="#fdf0d8", bad="#d92d20", badsoft="#fde3e1",
                sec="#f4f4f5", sechover="#e9e9ec", accent="#f26a1b", accenthover="#e05e12", seg="#ffffff")


def window():
    import tkinter as tk
    from tkinter import filedialog, messagebox, font as tkfont

    T = theme()
    st = Settings()
    root = tk.Tk(className="apk2ipa")
    root.title("APK to IPA")
    # tall enough for the status card with a problem showing (the pages don't scroll), where the screen allows
    root.geometry(f"1040x{max(790, min(900, root.winfo_screenheight() - 70))}")
    root.minsize(900, 700)
    root.configure(bg=T["bg"])
    try:
        root.iconphoto(True, tk.PhotoImage(file=str(LAB / "linux/apk2ipa.png")))
    except tk.TclError:
        pass
    fams = set(tkfont.families())
    fam = next((f for f in ("Inter", "Cantarell", "Ubuntu", "Noto Sans", "DejaVu Sans") if f in fams), "TkDefaultFont")
    mono = next((f for f in ("JetBrains Mono", "Ubuntu Mono", "DejaVu Sans Mono") if f in fams), "TkFixedFont")
    F = dict(body=(fam, 10), small=(fam, 9), strong=(fam, 10, "bold"), title=(fam, 24, "bold"), head=(fam, 14, "bold"),
             big=(fam, 18, "bold"), value=(fam, 11), button=(fam, 12, "bold"), icon=(fam, 14), mono=(mono, 9))

    def rrect(c, x1, y1, x2, y2, r, **kw):
        """A rounded rectangle on a canvas (a smoothed polygon)."""
        r = min(r, (x2 - x1) / 2, (y2 - y1) / 2)
        pts = [x1 + r, y1, x2 - r, y1, x2, y1, x2, y1 + r, x2, y2 - r, x2, y2, x2 - r, y2, x1 + r, y2, x1, y2,
               x1, y2 - r, x1, y1 + r, x1, y1]
        return c.create_polygon(pts, smooth=True, **kw)

    class Card(tk.Canvas):
        """A rounded card with a heading and a grey line under it; put widgets in .body (a frame). The card is as
        tall as its body needs, or fills the rest of its column when fill=True."""
        def __init__(self, parent, heading=None, subtitle=None, fill=False):
            super().__init__(parent, bg=T["bg"], highlightthickness=0, bd=0)
            self.fill, self.heading, self.subtitle = fill, heading, subtitle
            self.body = tk.Frame(self, bg=T["card"])
            top = 18 + (32 if heading else 0) + (22 if subtitle else 0) + (6 if heading else 0)
            self.top = top
            self.win = self.create_window(22, top, window=self.body, anchor="nw")
            self.body.bind("<Configure>", lambda e: self.after_idle(self.size))
            self.bind("<Configure>", lambda e: self.after_idle(self.draw))

        def size(self):
            h = self.top + self.body.winfo_reqheight() + 22
            if not self.fill and int(self["height"]) != h:
                self.configure(height=h)
            self.draw()

        def draw(self):
            w, h = self.winfo_width(), self.winfo_height()
            if w < 50:
                return
            self.delete("bg")
            rrect(self, 1, 1, w - 2, h - 2, 18, fill=T["card"], outline=T["border"], tags="bg")
            y = 16
            if self.heading:
                self.create_text(22, y, text=self.heading, font=F["head"], fill=T["text"], anchor="nw", tags="bg")
                y += 32
            if self.subtitle:
                self.create_text(22, y, text=self.subtitle, font=F["body"], fill=T["sub"], anchor="nw", tags="bg")
            self.tag_lower("bg")
            self.itemconfigure(self.win, width=w - 44)
            if self.fill:
                self.itemconfigure(self.win, height=max(40, h - self.top - 22))

    class Pill(tk.Canvas):
        """A flat rounded button: primary (the big orange pill), danger (the red one) or secondary (grey)."""
        def __init__(self, parent, text, command, kind="secondary", width=None):
            self.kind, self.text, self.command, self.enabled, self.hover = kind, text, command, True, False
            big = kind in ("primary", "danger")
            f = F["button"] if big else F["body"]
            w = width or tkfont.Font(font=f).measure(text) + (60 if big else 32)
            super().__init__(parent, width=w, height=52 if big else 36, bg=parent["bg"], highlightthickness=0, bd=0,
                             cursor="hand2", takefocus=1)
            self.bind("<Configure>", lambda e: self.draw())
            self.bind("<Enter>", lambda e: self._h(True))
            self.bind("<Leave>", lambda e: self._h(False))
            self.bind("<ButtonRelease-1>", lambda e: self.enabled and self.command())
            self.bind("<Return>", lambda e: self.enabled and self.command())
            self.bind("<space>", lambda e: self.enabled and self.command())

        def _h(self, on):
            self.hover = on
            self.draw()

        def set(self, text=None, kind=None, enabled=None):
            if text is not None:
                self.text = text
            if kind is not None:
                self.kind = kind
            if enabled is not None:
                self.enabled = enabled
                self.configure(cursor="hand2" if enabled else "arrow")
            self.draw()

        def draw(self):
            self.delete("all")
            w, h = self.winfo_width(), self.winfo_height()
            if w < 10:
                w, h = int(self["width"]), int(self["height"])
            big = self.kind in ("primary", "danger")
            if not self.enabled:
                fill, fg = T["track"], T["sub"]
            elif self.kind == "primary":
                fill, fg = (T["accenthover"] if self.hover else T["accent"]), "white"
            elif self.kind == "danger":
                fill, fg = T["bad"], "white"
            else:
                fill, fg = (T["sechover"] if self.hover else T["sec"]), T["text"]
            rrect(self, 1, 1, w - 2, h - 2, h / 2 if big else 10, fill=fill, outline=fill)
            self.create_text(w / 2, h / 2, text=self.text, font=F["button"] if big else F["body"], fill=fg)

    class Toggle(tk.Canvas):
        """An on/off switch with its words beside it."""
        def __init__(self, parent, text, var):
            super().__init__(parent, height=28, bg=parent["bg"], highlightthickness=0, bd=0, cursor="hand2", takefocus=1)
            self.text, self.var, self.enabled = text, var, True
            var.trace_add("write", lambda *a: self.draw())
            self.bind("<Configure>", lambda e: self.draw())
            self.bind("<ButtonRelease-1>", lambda e: self.enabled and var.set(not var.get()))
            self.bind("<space>", lambda e: self.enabled and var.set(not var.get()))

        def set_enabled(self, on):
            self.enabled = on
            self.draw()

        def draw(self):
            self.delete("all")
            on = bool(self.var.get())
            fill = T["track"] if not self.enabled else T["accent"] if on else T["field"]
            rrect(self, 1, 3, 43, 25, 11, fill=fill, outline=fill if on and self.enabled else T["fborder"])
            d = 14 if on else 12
            x = 43 - 4 - d if on else 6
            self.create_oval(x, 14 - d / 2, x + d, 14 + d / 2, fill="white" if on and self.enabled else T["sub"], outline="")
            self.create_text(54, 14, text=self.text, font=F["body"], fill=T["text"] if self.enabled else T["sub"], anchor="w")

    class Segmented(tk.Canvas):
        """Two choices in a rounded track, the chosen one raised."""
        def __init__(self, parent, options, var, values):
            super().__init__(parent, height=40, bg=parent["bg"], highlightthickness=0, bd=0, cursor="hand2", takefocus=1)
            self.options, self.var, self.values, self.enabled = options, var, values, True
            var.trace_add("write", lambda *a: self.draw())
            self.bind("<Configure>", lambda e: self.draw())
            self.bind("<ButtonRelease-1>", self.click)

        def click(self, e):
            if self.enabled:
                i = min(len(self.options) - 1, max(0, e.x * len(self.options) // max(1, self.winfo_width())))
                self.var.set(self.values[i])

        def draw(self):
            self.delete("all")
            w, h = self.winfo_width(), self.winfo_height()
            rrect(self, 0, 0, w - 1, h - 1, h / 2, fill=T["track"], outline=T["track"])
            sw = (w - 8) / len(self.options)
            for i, o in enumerate(self.options):
                sel = self.var.get() == self.values[i]
                if sel:
                    rrect(self, 4 + i * sw, 4, 4 + (i + 1) * sw, h - 5, (h - 9) / 2, fill=T["seg"], outline=T["border"])
                self.create_text(4 + i * sw + sw / 2, h / 2, text=o, font=F["strong"] if sel else F["body"],
                                 fill=T["text"] if sel and self.enabled else T["sub"])

    class Orb(tk.Canvas):
        """The big round status light: a soft disc and a ring that fills as work goes on, with the status beside it."""
        def __init__(self, parent):
            super().__init__(parent, height=104, bg=parent["bg"], highlightthickness=0, bd=0)
            self.look, self.words, self.pct = "checking", "Checking…", 0
            self.bind("<Configure>", lambda e: self.draw())

        def show(self, look, words, pct=0):
            self.look, self.words, self.pct = look, words, max(0, min(100, pct))
            self.draw()

        def draw(self):
            self.delete("all")
            main, soft, mark = {"ready": (T["good"], T["goodsoft"], "check"), "done": (T["good"], T["goodsoft"], "check"),
                                "needs": (T["warn"], T["warnsoft"], "!"), "failed": (T["bad"], T["badsoft"], "x"),
                                "busy": (T["accent"], T["soft"], None)}.get(self.look, (T["sub"], T["track"], "…"))
            d = 96
            self.create_oval(4, 4, 4 + d, 4 + d, fill=soft, outline="")
            self.create_oval(8, 8, d, d, outline=main if self.look != "busy" else T["track"], width=6)
            cx = cy = 4 + d / 2
            if self.look == "busy":
                if self.pct:
                    self.create_arc(8, 8, d, d, start=90, extent=-3.6 * self.pct, style="arc", outline=main, width=6)
                self.create_text(cx, cy, text=f"{self.pct}%", font=F["big"], fill=T["text"])
            else:
                self.create_oval(cx - 22, cy - 22, cx + 22, cy + 22, fill=main, outline="")
                if mark == "check":
                    self.create_line(cx - 10, cy + 1, cx - 3, cy + 8, cx + 11, cy - 8, fill="white", width=4,
                                     capstyle="round", joinstyle="round")
                elif mark == "x":
                    self.create_line(cx - 8, cy - 8, cx + 8, cy + 8, fill="white", width=4, capstyle="round")
                    self.create_line(cx + 8, cy - 8, cx - 8, cy + 8, fill="white", width=4, capstyle="round")
                else:
                    self.create_text(cx, cy, text=mark, font=F["big"], fill="white")
            self.create_text(d + 30, 52, text=self.words, font=F["big"], fill=T["text"], anchor="w",
                             width=max(60, self.winfo_width() - d - 34))

    class Detail(tk.Canvas):
        """A detail line: a symbol in a soft square, a small grey label and the value under it."""
        def __init__(self, parent, sym, label, command=None):
            super().__init__(parent, height=50, bg=parent["bg"], highlightthickness=0, bd=0,
                             cursor="hand2" if command else "arrow")
            self.sym, self.label, self.value, self.hover = sym, label, "", False
            self.bind("<Configure>", lambda e: self.draw())
            if command:
                self.bind("<ButtonRelease-1>", lambda e: command())
                self.bind("<Enter>", lambda e: (setattr(self, "hover", True), self.draw()))
                self.bind("<Leave>", lambda e: (setattr(self, "hover", False), self.draw()))
            self.command = command

        def set(self, v):
            self.value = v
            self.draw()

        def draw(self):
            self.delete("all")
            w = self.winfo_width()
            if self.hover:
                rrect(self, 0, 1, w - 1, 49, 10, fill=T["sec"], outline=T["sec"])
            rrect(self, 4, 7, 40, 43, 10, fill=T["soft"], outline=T["soft"])
            self.create_text(22, 25, text=self.sym, font=F["icon"], fill=T["accent"])
            self.create_text(54, 15, text=self.label, font=F["small"], fill=T["sub"], anchor="w")
            v = self.value
            fnt = tkfont.Font(font=F["value"])
            while len(v) > 8 and fnt.measure(v) > w - 80:
                v = "…" + v[len(v) // 8 + 1:] if v.startswith(("/", "…")) else v[:-4] + "…"
            self.create_text(54, 34, text=v, font=F["value"], fill=T["text"], anchor="w")
            if self.command:
                self.create_text(w - 14, 25, text="›", font=F["head"], fill=T["sub"])

    class Drop(tk.Canvas):
        """The big dashed box to click (or drop on, where the desktop allows it) to choose an app."""
        def __init__(self, parent, command):
            super().__init__(parent, height=116, bg=parent["bg"], highlightthickness=0, bd=0, cursor="hand2", takefocus=1)
            self.title, self.hint, self.picked, self.hover = ("Choose an Android app",
                                                               "click here  ·  APK, XAPK, APKM, APKS or AAB", False, False)
            self.bind("<Configure>", lambda e: self.draw())
            self.bind("<ButtonRelease-1>", lambda e: command())
            self.bind("<Return>", lambda e: command())
            self.bind("<Enter>", lambda e: (setattr(self, "hover", True), self.draw()))
            self.bind("<Leave>", lambda e: (setattr(self, "hover", False), self.draw()))

        def show(self, title, hint, picked):
            self.title, self.hint, self.picked = title, hint, picked
            self.draw()

        def draw(self):
            self.delete("all")
            w, h = self.winfo_width(), self.winfo_height()
            on = self.hover or self.picked
            rrect(self, 2, 2, w - 3, h - 3, 14, fill=T["soft"] if on else T["field"],
                  outline=T["accent"] if on else T["fborder"], width=1.6, dash=() if self.picked else (6, 4))
            cy = h / 2 - 25
            self.create_oval(w / 2 - 22, cy - 22, w / 2 + 22, cy + 22, fill=T["accent"] if self.picked else T["soft"], outline="")
            if self.picked:
                self.create_line(w / 2 - 9, cy + 1, w / 2 - 3, cy + 7, w / 2 + 10, cy - 7, fill="white", width=3, capstyle="round")
            else:
                self.create_line(w / 2, cy - 10, w / 2, cy + 8, fill=T["accent"], width=3, capstyle="round")
                self.create_line(w / 2 - 8, cy + 1, w / 2, cy + 9, w / 2 + 8, cy + 1, fill=T["accent"], width=3,
                                 capstyle="round", joinstyle="round")
            self.create_text(w / 2, cy + 38, text=self.title, font=F["strong"], fill=T["text"])
            self.create_text(w / 2, cy + 58, text=self.hint, font=F["small"], fill=T["sub"])

    class Info(tk.Canvas):
        """A line of small grey text with a symbol in front."""
        def __init__(self, parent, var, sym="i"):
            super().__init__(parent, height=24, bg=parent["bg"], highlightthickness=0, bd=0)
            self.var, self.sym = var, sym
            var.trace_add("write", lambda *a: self.draw())
            self.bind("<Configure>", lambda e: self.draw())

        def draw(self):
            self.delete("all")
            if not self.var.get():
                return
            self.create_oval(2, 4, 18, 20, outline=T["sub"], width=1.3)
            self.create_text(10, 12, text=self.sym, font=F["small"], fill=T["sub"])
            t = self.create_text(28, 3, text=self.var.get(), font=F["body"], fill=T["sub"], anchor="nw",
                                 width=max(60, self.winfo_width() - 30))
            h = max(24, self.bbox(t)[3] + 3)
            if int(self["height"]) != h:
                self.configure(height=h)

    class Bar(tk.Canvas):
        """The progress bar under the status ring: which step of how many, the percentage, a bar that fills, and the
        time so far with a rough time left."""
        def __init__(self, parent):
            super().__init__(parent, height=60, bg=parent["bg"], highlightthickness=0, bd=0)
            self.pct, self.left, self.under = 0, "", ""
            self.bind("<Configure>", lambda e: self.draw())

        def show(self, pct, left, under):
            self.pct, self.left, self.under = max(0, min(100, pct)), left, under
            self.draw()

        def draw(self):
            self.delete("all")
            w = max(60, self.winfo_width())
            self.create_text(0, 9, text=self.left, font=F["strong"], fill=T["text"], anchor="w")
            self.create_text(w - 2, 9, text=f"{int(self.pct)}%", font=F["strong"], fill=T["text"], anchor="e")
            rrect(self, 1, 26, w - 2, 36, 5, fill=T["track"], outline=T["track"])
            fw = (w - 3) * self.pct / 100
            if fw >= 2:
                rrect(self, 1, 26, 1 + max(10, fw), 36, 5, fill=T["accent"], outline=T["accent"])
            self.create_text(0, 50, text=self.under, font=F["small"], fill=T["sub"], anchor="w")

    class ProblemBox(tk.Canvas):
        """What went wrong, in a soft red panel: the problem in bold and what to do under it."""
        def __init__(self, parent):
            super().__init__(parent, height=80, bg=parent["bg"], highlightthickness=0, bd=0)
            self.title, self.fix = "", ""
            self.bind("<Configure>", lambda e: self.draw())

        def show(self, title, fix):
            if (title, fix) != (self.title, self.fix):
                self.title, self.fix = title, fix
                self.draw()

        def draw(self):
            self.delete("all")
            w = max(120, self.winfo_width())
            box = rrect(self, 1, 1, w - 2, int(self["height"]) - 2, 12, fill=T["badsoft"], outline=T["badsoft"])
            self.create_oval(16, 15, 34, 33, fill=T["bad"], outline="")
            self.create_text(25, 24, text="!", font=F["strong"], fill="white")
            a = self.create_text(48, 14, text=self.title, font=F["strong"], fill=T["text"], anchor="nw", width=w - 64)
            y = self.bbox(a)[3] + 6
            b = self.create_text(48, y, text="What to do: " + self.fix, font=F["body"], fill=T["text"], anchor="nw", width=w - 64)
            h = self.bbox(b)[3] + 16
            if int(self["height"]) != h:
                self.configure(height=h)
                self.after_idle(self.draw)
            self.tag_lower(box)

    def label(parent, text, small=False, wrap=440):
        return tk.Label(parent, text=text, bg=parent["bg"], fg=T["sub"], font=F["small"] if small else F["body"],
                        justify="left", anchor="w", wraplength=wrap)

    def entry(parent, var, show=None, hint=None):
        f = tk.Frame(parent, bg=T["field"], highlightthickness=1, highlightbackground=T["fborder"],
                     highlightcolor=T["accent"])
        e = tk.Entry(f, textvariable=var, bg=T["field"], fg=T["text"], insertbackground=T["text"], relief="flat",
                     font=F["body"], highlightthickness=0, bd=0, show=show or "")
        e.pack(fill="x", padx=10, pady=8)
        e.bind("<FocusIn>", lambda ev: f.configure(highlightbackground=T["accent"]))
        e.bind("<FocusOut>", lambda ev: f.configure(highlightbackground=T["fborder"]))
        if hint:   # grey words in the empty box, gone once there's text in it
            ph = tk.Label(f, text=hint, bg=T["field"], fg=T["sub"], font=F["body"], anchor="w", cursor="xterm")
            ph.bind("<Button-1>", lambda ev: e.focus_set())

            def placeholder(*_):
                if var.get() or root.focus_get() is e:
                    ph.place_forget()
                else:
                    ph.place(x=10, rely=0.5, anchor="w")
            var.trace_add("write", placeholder)
            e.bind("<FocusIn>", lambda ev: (f.configure(highlightbackground=T["accent"]), placeholder()), add=False)
            e.bind("<FocusOut>", lambda ev: (f.configure(highlightbackground=T["fborder"]), placeholder()), add=False)
            f.after_idle(placeholder)
        f.entry = e
        return f

    def hrule(parent):
        return tk.Frame(parent, bg=T["border"], height=1)

    def btnrow(parent, *btns):
        f = tk.Frame(parent, bg=parent["bg"])
        for b in btns:
            b.pack(in_=f, side="left", padx=(0, 8))
            b.tk.call("raise", b._w, f._w)
        return f

    q = queue.Queue()            # work threads talk to the window through this
    busy = {"cancel": None, "words": "Working", "pct": 0, "ipa": None, "failed": False, "problem": None, "log": None,
            "url": None, "again": None, "step": None, "online": False}
    clock = Clock()
    lines = []   # what the Activity box shows, for working out what went wrong
    v = {k: tk.StringVar() for k in ("file", "name", "out", "model", "url", "step", "repo", "token", "who", "key",
                                     "labkey", "status")}
    mode = tk.StringVar(value="online" if st.get("online") else "pc")
    quick = tk.BooleanVar(value=bool(st.get("quick")))
    offline = tk.BooleanVar(value=bool(st.get("offline")))
    share = tk.BooleanVar(value=bool(st.get("share")))   # off unless the person turns it on
    remember = tk.BooleanVar(value=bool(secret_get("ai_key")))
    prov = tk.StringVar()
    v["out"].set(st.out_dir)
    v["repo"].set(st.get("repo") or "")
    v["token"].set(secret_get("github_token"))
    v["key"].set(secret_get("ai_key"))
    v["who"].set(f"Signed in as {st.get('login')} · lab {st.get('repo')}" if st.get("login") else "Not signed in")
    spec = st.get("ai_spec") or "off"
    p0, _, rest = spec.partition(":")
    pi = {"claude": 1, "on": 1, "openai": 2, "gemini": 3, "openrouter": 4, "custom": 5}.get(p0.lower(), 0)
    prov.set(PROVS[pi])
    if pi == 5:
        m, _, u = rest.partition("@")
        v["model"].set(m)
        v["url"].set(u)
    elif pi:
        v["model"].set(rest)

    # ---- pages: the main one and Settings (behind the cog) ----
    pages = {}

    def page(key, title, back=False):
        p = tk.Frame(root, bg=T["bg"])
        head = tk.Frame(p, bg=T["bg"])
        head.pack(fill="x", padx=24, pady=(16, 10))
        if back:
            b = tk.Canvas(head, width=42, height=42, bg=T["bg"], highlightthickness=0, cursor="hand2")
            rrect(b, 1, 1, 41, 41, 20, fill=T["card"], outline=T["border"])
            b.create_text(21, 20, text="‹", font=(fam, 20), fill=T["text"])
            b.bind("<ButtonRelease-1>", lambda e: show_page("main"))
            b.pack(side="left", padx=(0, 12))
        tk.Label(head, text=title, font=F["title"], bg=T["bg"], fg=T["text"]).pack(side="left")
        cols = tk.Frame(p, bg=T["bg"])
        cols.pack(fill="both", expand=True, padx=24, pady=(0, 20))
        cols.columnconfigure(0, weight=1, uniform="c")
        cols.columnconfigure(1, weight=1, uniform="c")
        left, right = tk.Frame(cols, bg=T["bg"]), tk.Frame(cols, bg=T["bg"])
        left.grid(row=0, column=0, sticky="nsew", padx=(0, 7))
        right.grid(row=0, column=1, sticky="nsew", padx=(7, 0))
        cols.rowconfigure(0, weight=1)
        pages[key] = p
        return head, left, right

    def show_page(k):
        for n, p in pages.items():
            if n == k:
                p.pack(fill="both", expand=True)
            else:
                p.pack_forget()

    def card(col, *a, fill=False):
        c = Card(col, *a, fill=fill)
        c.pack(fill="both" if fill else "x", expand=fill, pady=(0, 14))
        return c

    head, left, right = page("main", "APK to IPA")
    cog = tk.Canvas(head, width=42, height=42, bg=T["bg"], highlightthickness=0, cursor="hand2")
    rrect(cog, 1, 1, 41, 41, 20, fill=T["card"], outline=T["border"])
    cog.create_text(21, 21, text="⚙", font=(fam, 17), fill=T["text"])
    cog.bind("<ButtonRelease-1>", lambda e: show_page("settings"))
    cog.pack(side="right")

    c = card(left, "Current status")
    orb = Orb(c.body)
    orb.pack(fill="x")
    pbar = Bar(c.body)
    prule = hrule(c.body)
    prule.pack(fill="x", pady=(14, 12))
    Info(c.body, v["step"]).pack(fill="x")
    probbox = ProblemBox(c.body)
    bretry = Pill(c.body, "Try again", lambda: busy["again"] and busy["cancel"] is None and busy["again"]())
    prow = btnrow(c.body, bretry, Pill(c.body, "Open log", lambda: open_log()), Pill(c.body, "Copy details", lambda: copy_details()))
    bsetup = Pill(c.body, "Set up converter", lambda: do_setup())
    setup_row = btnrow(c.body, bsetup)

    c = card(left, "Details", "Where things go and what's switched on.")
    hrule(c.body).pack(fill="x", pady=(0, 8))
    d_out = Detail(c.body, "↓", "IPAs are saved in", lambda: v["out"].set(filedialog.askdirectory(initialdir=v["out"].get()) or v["out"].get()))
    d_conv = Detail(c.body, "⚙", "Converter")
    d_lab = Detail(c.body, "☁", "GitHub lab", lambda: show_page("settings"))
    d_ai = Detail(c.body, "✦", "AI fill-in", lambda: show_page("settings"))
    for d in (d_out, d_conv, d_lab, d_ai):
        d.pack(fill="x")
    bopen = Pill(c.body, "Open IPA folder", lambda: opendir(Path(busy["ipa"]).parent if busy["ipa"] else v["out"].get()))
    btnrow(c.body, bopen).pack(fill="x", pady=(10, 0))

    c = card(right, "Convert", "Turn an Android app into an iPhone app.")
    drop = Drop(c.body, lambda: busy["cancel"] is None and browse())
    drop.pack(fill="x")
    ename = entry(c.body, v["name"], hint="App name (optional: blank uses the file name)")
    ename.pack(fill="x", pady=(12, 0))
    seg = Segmented(c.body, ["On this PC", "Online, in my lab"], mode, ["pc", "online"])
    seg.pack(fill="x", pady=(12, 0))
    qbox = Toggle(c.body, "Quick: skip the test run (faster, shorter report)", quick)
    qbox.pack(fill="x", pady=(10, 0))
    obox = Toggle(c.body, "Offline: the app runs with no internet, as in airplane mode", offline)
    obox.pack(fill="x", pady=(4, 0))
    bconv = Pill(c.body, "Convert", lambda: busy["cancel"].set() if busy["cancel"] else do_convert(), kind="primary")
    bconv.pack(fill="x", pady=(16, 0))

    c = card(right, "Activity", "What the converter is doing, line by line.", fill=True)
    logf = tk.Frame(c.body, bg=T["field"], highlightthickness=1, highlightbackground=T["fborder"])
    logf.pack(fill="both", expand=True, pady=(10, 0))
    log = tk.Text(logf, height=6, font=F["mono"], wrap="word", state="disabled", bg=T["field"], fg=T["text"],
                  relief="flat", bd=0, highlightthickness=0, padx=10, pady=8)
    sb = tk.Scrollbar(logf, command=log.yview, bg=T["card"], troughcolor=T["field"], activebackground=T["sechover"],
                      highlightthickness=0, bd=0, relief="flat", width=10)
    log.configure(yscrollcommand=sb.set)
    sb.pack(side="right", fill="y")
    log.pack(side="left", fill="both", expand=True)

    # Settings page
    _, left, right = page("settings", "Settings", back=True)
    c = card(left, "GitHub", "Your own copy of the lab, for converting online.")
    label(c.body, "Lab", small=True).pack(fill="x")
    entry(c.body, v["repo"], hint="owner/apk-to-ipa-lab (blank: your own copy)").pack(fill="x", pady=(4, 0))
    label(c.body, "Token", small=True).pack(fill="x", pady=(10, 0))
    entry(c.body, v["token"], show="•", hint="Fine-grained GitHub token, for your lab only").pack(fill="x", pady=(4, 0))
    btnrow(c.body, Pill(c.body, "Make a token on GitHub", lambda: opendir(TOKEN_PAGE)),
           Pill(c.body, "Sign in", lambda: work(sign_in)), Pill(c.body, "Sign out", lambda: sign_out())).pack(fill="x", pady=(12, 0))
    Info(c.body, v["who"], "@").pack(fill="x", pady=(8, 0))
    label(c.body, "Leave Lab blank to use your own copy named apk-to-ipa-lab. Use a fine-grained token that can only reach that copy: \"Make a token on GitHub\" opens the page with Actions and Contents set to Read and write; under Repository access, pick Only select repositories and choose your apk-to-ipa-lab. It stays in your keyring (or a file only you can read) and only goes to GitHub.", small=True).pack(fill="x", pady=(8, 0))

    c = card(left, "Converter on this PC", "The lab's translator and its tools, set up once.")
    Info(c.body, v["status"], "⚙").pack(fill="x")
    bupdate = Pill(c.body, "Update translator", lambda: (busy.update(again=None), work(update, words="Updating", kind="setup", marks=(20, 60, 100))))
    update_row = btnrow(c.body, bupdate)
    update_row.pack(fill="x", pady=(12, 0))
    label(c.body, f"Uses the lab's translator in {LAB} and its tools in {H} (Java 17, LLVM, the iPhone SDK: about 1 GB). Ubuntu, Debian, Mint, Pop!_OS and other apt-based Linux on x86-64.", small=True).pack(fill="x", pady=(10, 0))

    c = card(right, "AI fill-in", "Optional: an AI fills in the parts the translator can't.")
    label(c.body, "Provider", small=True).pack(fill="x")
    pbox = tk.OptionMenu(c.body, prov, *PROVS, command=lambda *_: ai_fields())
    pbox.configure(bg=T["field"], fg=T["text"], activebackground=T["sechover"], activeforeground=T["text"], relief="flat",
                   highlightthickness=1, highlightbackground=T["fborder"], font=F["body"], width=14, anchor="w", bd=0,
                   indicatoron=True, padx=10, pady=6)
    pbox["menu"].configure(bg=T["card"], fg=T["text"], activebackground=T["accent"], activeforeground="white", font=F["body"], bd=0)
    pbox.pack(anchor="w", pady=(4, 0))
    label(c.body, "Model", small=True).pack(fill="x", pady=(10, 0))
    mbox = entry(c.body, v["model"], hint="model name (Claude: blank uses its default)")
    mbox.pack(fill="x", pady=(4, 0))
    label(c.body, "Address (Custom only)", small=True).pack(fill="x", pady=(10, 0))
    ubox = entry(c.body, v["url"], hint="https://…/v1")
    ubox.pack(fill="x", pady=(4, 0))
    label(c.body, "Your API key", small=True).pack(fill="x", pady=(10, 0))
    entry(c.body, v["key"], show="•", hint="AI API key").pack(fill="x", pady=(4, 0))
    Toggle(c.body, "Remember the key on this PC (in your keyring)", remember).pack(fill="x", pady=(10, 0))
    btnrow(c.body, Pill(c.body, "Save key to my lab", lambda: work(lab_key, True)),
           Pill(c.body, "Remove it from my lab", lambda: work(lab_key, False))).pack(fill="x", pady=(10, 0))
    Info(c.body, v["labkey"], "✦").pack(fill="x", pady=(8, 0))
    label(c.body, "Save key to my lab needs one more permission on your token: Secrets, Read and write.", small=True).pack(fill="x", pady=(6, 0))

    c = card(right, "Saving", "Where finished IPAs and their reports go.")
    row = tk.Frame(c.body, bg=T["card"])
    row.pack(fill="x")
    entry(row, v["out"]).pack(side="left", fill="x", expand=True, padx=(0, 8))
    Pill(row, "Change…", lambda: v["out"].set(filedialog.askdirectory(initialdir=v["out"].get()) or v["out"].get())).pack(side="right")

    c = card(right, "Sharing reports", "Help the converter's developer fill in what's missing.")
    Toggle(c.body, "Offer to share each report with the developer", share).pack(fill="x")
    label(c.body, "Off unless you turn it on. When it's on, you see the report first, and sharing it opens a GitHub issue "
                  "on duckyisc00l/apk-to-ipa-lab with it filled in, for you to submit or close. Only the report goes: no "
                  "app, IPA, token, links or user names. Issues there are public.", small=True).pack(fill="x", pady=(6, 0))

    show_page("main")

    # ---- behaviour ----
    def ui(fn, *a):
        q.put((fn, a))

    def pump():
        try:
            while True:
                fn, a = q.get_nowait()
                fn(*a)
        except queue.Empty:
            pass
        root.after(80, pump)

    def logln(s):
        lines.append(s)
        del lines[:-500]
        log.configure(state="normal")
        log.insert("end", s + "\n")
        log.see("end")
        log.configure(state="disabled")

    def progress(p, s):
        clock.set_mark(p, s)
        if s:
            v["step"].set(s)
            busy["step"] = s
        tock(again=False)

    def tock(again=True):
        """A few times a second while something runs: the ring and the bar move on."""
        if busy["cancel"] is not None and busy["words"]:
            val = clock.value()
            busy["pct"] = int(val)
            step = (f"Step {min(clock.step, clock.steps)} of {clock.steps}" if clock.steps else
                    f"Step {clock.step}" if clock.step else "Starting")
            pbar.show(val, step, Clock.span(clock.elapsed()) + " so far  ·  " +
                      ("online runs usually take 5 to 30 min" if busy["online"] else clock.left()))
            orb.show("busy", busy["words"], busy["pct"])
        if again:
            root.after(400, tock)

    def fail(kind, extra="", given=None):
        """Stopped by a problem: work out what went wrong from what it printed, in plain words."""
        busy["failed"] = True
        busy["problem"] = given or explain("\n".join(lines) + "\n" + (extra or ""), kind)
        show_status()

    def open_log():
        if busy["url"]:
            return opendir(busy["url"])
        f = busy["log"]
        if not f or not Path(f).is_file():
            H.mkdir(parents=True, exist_ok=True)
            f = H / "last-activity.txt"
            f.write_text("\n".join(lines) + "\n")
        opendir(f)

    def copy_details():
        t, fx = busy["problem"] or ("", "")
        text = (f"APK to IPA (Linux) problem: {t}\nWhat to do: {fx}\n" + (f"Stopped during: {busy['step']}\n" if busy["step"] else "")
                + (f"Run: {busy['url']}\n" if busy["url"] else "") + "\nLast lines of the Activity box:\n"
                + "\n".join([x for x in lines if x.strip()][-60:]))
        root.clipboard_clear()
        root.clipboard_append(text)

    def show_status():
        """The big status light and the line under it, from what's going on now."""
        running = busy["cancel"] is not None and busy["words"]
        if running and not pbar.winfo_ismapped():
            pbar.pack(fill="x", pady=(14, 0), before=prule)
        elif not running and pbar.winfo_manager():
            pbar.pack_forget()
        shown = busy["failed"] and busy["cancel"] is None and busy["problem"]
        if shown:
            probbox.show(*busy["problem"])
            if not probbox.winfo_manager():
                probbox.pack(fill="x", pady=(12, 0), before=setup_row if setup_row.winfo_manager() else None)
                prow.pack(fill="x", pady=(10, 0), after=probbox)
            bretry.set(enabled=busy["again"] is not None)
        elif probbox.winfo_manager():
            probbox.pack_forget()
            prow.pack_forget()
        if running:
            orb.show("busy", busy["words"], busy["pct"])
        elif busy["failed"]:
            orb.show("failed", "Didn't finish")
            v["step"].set("Stopped during: " + busy["step"] if busy["step"] else "Stopped before it got going")
        elif busy["ipa"]:
            orb.show("done", "Done")
            v["step"].set(f"Saved {Path(busy['ipa']).name} (unsigned: install it with SideStore, AltStore, LiveContainer or TrollStore)")
        elif mode.get() == "online":
            signed = bool(st.get("login"))
            orb.show("ready" if signed else "needs", "Ready to convert" if signed else "Sign in to GitHub")
            v["step"].set(f"Converts online in {st.get('repo')}" if signed else "Converting online needs your lab: open Settings (the cog) and sign in")
        elif cur["state"] == "ready":
            orb.show("ready", "Ready to convert")
            v["step"].set("Converter ready on this PC")
        elif cur["state"] == "setup":
            orb.show("needs", "Set up needed")
            v["step"].set("First time: press Set up converter (downloads about 1 GB, once)")
        else:
            orb.show("failed", "Not installed")
            v["step"].set("This copy of the app isn't inside the lab: install it with linux/install.sh")

    def details(*_):
        d_out.set(v["out"].get())
        d_conv.set({"ready": "Ready on this PC", "setup": "Not set up yet"}.get(cur["state"], "Not installed"))
        d_lab.set(st.get("repo") if st.get("login") else "Not signed in")
        m = v["model"].get().strip()
        d_ai.set("Off" if prov.get() == "Off" else prov.get() + (f" · {m}" if m else ""))

    def opendir(p):
        Path(p).mkdir(parents=True, exist_ok=True) if not str(p).startswith("http") else None
        subprocess.Popen(["xdg-open", str(p)], stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)

    def ai_fields(*_):
        i = PROVS.index(prov.get())
        for box, on in ((mbox, i), (ubox, i == 5)):
            box.entry.configure(state="normal" if on else "disabled", disabledbackground=T["field"], disabledforeground=T["sub"])
        details()

    def ai_spec():
        i = PROVS.index(prov.get())
        m, u = v["model"].get().strip(), v["url"].get().strip()
        if i == 0:
            return "off", None
        if i == 1:
            return ("claude:" + m if m else "claude"), None
        if i == 5:
            return (f"custom:{m}@{u}", None) if m and u else (None, "Custom needs a model name and the endpoint's address.")
        return (PROVS[i].lower() + ":" + m, None) if m else (None, f"{PROVS[i]} needs a model name.")

    def save():
        st.set("out_dir", v["out"].get())
        st.set("quick", quick.get())
        st.set("offline", offline.get())
        st.set("share", share.get())
        st.set("online", mode.get() == "online")
        s, _ = ai_spec()
        if s:
            st.set("ai_spec", s)
        secret_set("ai_key", v["key"].get().strip() if remember.get() else "")
        try:
            st.save()
        except OSError:
            pass

    cur = {"state": state()}

    def refresh():
        s = cur["state"] = state()
        v["status"].set({"ready": "Converter ready on this PC",
                         "setup": "First time: press Set up converter (downloads about 1 GB, once)",
                         "nolab": "This copy of the app isn't inside the lab: install it with linux/install.sh"}[s])
        if s == "ready":
            setup_row.pack_forget()
            bupdate.pack(in_=update_row, side="left", padx=(0, 8))
        else:
            setup_row.pack(fill="x", pady=(12, 0))
            bupdate.pack_forget()
        buttons()
        details()
        show_status()

    def buttons():
        idle = busy["cancel"] is None
        f = v["file"].get()
        if idle:
            bconv.set("Convert", "primary", bool(f and (mode.get() == "online" or cur["state"] == "ready")))
        else:
            bconv.set("Stop", "danger", True)
        bsetup.set(enabled=idle)
        bupdate.set(enabled=idle)
        qbox.set_enabled(mode.get() == "pc" and idle)
        obox.set_enabled(idle)
        seg.enabled = idle
        seg.draw()

    def pick(f):
        v["file"].set(f)
        busy["ipa"], busy["failed"] = None, False
        try:
            n = Path(f).stat().st_size
            mb = (f"{n / 1048576:.1f} MB" if n >= 1048576 else f"{max(1, n // 1024)} KB") + "  ·  "
        except OSError:
            mb = ""
        drop.show(Path(f).name, mb + "click to choose another", True)
        buttons()
        show_status()

    def browse():
        f = filedialog.askopenfilename(title="Choose an Android app", filetypes=[
            ("Android apps", "*.apk *.xapk *.apkm *.apks *.aab"), ("All files", "*")])
        if f:
            pick(f)

    def work(fn, *a, done=None, words=None, kind="convert", marks=()):
        """Run fn on a worker thread with the buttons locked; done(result) runs back in the window. With words, the
        status light shows them, the ring and the bar fill with the progress, and if it stops with an error the
        problem is explained for that kind of job (convert, setup or online). marks: where its steps usually start."""
        if busy["cancel"] is not None:
            return
        busy["cancel"] = threading.Event()
        busy["words"], busy["pct"] = words, 0
        if words:
            busy.update(failed=False, problem=None, log=None, url=None, step=None)
            clock.start(marks)
            lines.clear()
        buttons()
        show_status()

        def go():
            r = None
            try:
                r = fn(*a)
            except Exception as e:   # shown in the log and explained; the window carries on
                ui(logln, f"Error: {e}")
                if words:
                    ui(fail, kind, str(e))
            def fin():
                busy["cancel"] = None
                refresh()
                if done:
                    done(r)
            ui(fin)
        threading.Thread(target=go, daemon=True).start()

    def do_setup():
        busy["again"] = do_setup
        work(setup, words="Setting up", kind="setup", marks=(5, 15, 35, 50, 95, 100))

    def setup():
        cmds = setup_cmds()
        ui(show_page, "main")
        if cmds is None:
            ui(fail, "setup", given=("Set up needs a password prompt this PC doesn't have",
                                     f"Open a terminal, type: sudo bash {LAB}/ci/local/setup.sh --system  then press Try again."))
            return
        ui(progress, 5, "Installing the converter's tools (Java, LLVM, the iPhone SDK; about 1 GB, once)")
        marks = [("system packages", 15, "Installing Java 17, LLVM and Python (asks for your password)"),
                 ("Python packages", 35, "Installing the Python extras"),
                 ("stand-in Xcode", 50, "Getting the iPhone SDK and Apple's build tools"),
                 ("ready.", 95, "Nearly ready")]

        def setup_line(s):
            ui(logln, s)
            for key, p, text in marks:
                if s.startswith("[setup]") and key in s:
                    ui(progress, p, text)
        for c in cmds:
            rc = run_lines(c, setup_line, cancel=busy["cancel"])
            if rc == -2:
                return
            if rc != 0:
                ui(fail, "setup")
                return
        ui(progress, 100, "Converter ready")

    def update():
        ui(show_page, "main")
        ui(progress, 20, "Getting the newest translator")
        rc = run_lines(["git", "-C", str(LAB), "pull", "--ff-only"], lambda s: ui(logln, s))
        ui(progress, 60, "Updating the tools")
        rc = rc or run_lines(["bash", str(LAB / "ci/local/setup.sh"), "--user"], lambda s: ui(logln, s), cancel=busy["cancel"])
        if rc not in (0, -2):
            ui(fail, "setup")
            return
        ui(progress, 100, "Translator up to date")

    def lab():
        t = v["token"].get().strip()
        if not t:
            raise RuntimeError('paste a GitHub token first ("Make a token on GitHub" makes one)')
        return Lab(t, v["repo"].get().strip() or None)

    def sign_in():
        g = lab()
        ui(v["who"].set, "Checking…")
        try:
            login, repo = g.sign_in()
        except Exception:
            ui(v["who"].set, "Not signed in")
            raise
        secret_set("github_token", v["token"].get().strip())
        st.set("login", login)
        st.set("repo", repo)
        ui(v["repo"].set, repo)
        ui(v["who"].set, f"Signed in as {login} · lab {repo}" + (" · this is a classic token, which reaches all your repositories: a fine-grained one (Make a token on GitHub) is safer" if is_classic(v["token"].get()) else ""))
        k = g.ai_key_date()
        ui(v["labkey"].set, f"AI key in your lab (set {k})" if k else "No AI key in your lab")
        ui(save)
        ui(details)
        ui(show_status)
        return g

    def sign_out():
        secret_set("github_token", "")
        st.set("login", None)
        v["token"].set("")
        v["who"].set("Not signed in")
        v["labkey"].set("")
        save()
        details()
        show_status()

    def lab_key(put):
        g = sign_in()
        if put:
            k = v["key"].get().strip()
            if not k:
                raise RuntimeError("type your AI key first")
            g.save_ai_key(k)
            ui(v["labkey"].set, f"AI key saved in {g.repo}")
        else:
            g.delete_ai_key()
            ui(v["labkey"].set, f"AI key removed from {g.repo}")

    def finished(ipa):
        busy["ipa"], busy["failed"] = ipa, False
        show_status()
        if shots["dir"] is None and messagebox.askyesno("APK to IPA", Path(ipa).name + " is ready (unsigned: install it with SideStore, AltStore, LiveContainer or TrollStore).\n\nOpen the folder?"):
            opendir(Path(ipa).parent)
        rep = report_for_developer(ipa)
        if shots["dir"] is None and share.get() and rep:
            share_window(rep)

    def report_for_developer(ipa):
        f = Path(ipa).with_name(Path(ipa).stem + "-report-for-developer.txt")
        return f if f.is_file() else None

    def share_window(f):
        """The report exactly as it would be shared; nothing goes anywhere unless they open GitHub and submit it there."""
        from share import url_for
        text = f.read_text(errors="replace")
        w = tk.Toplevel(root, bg=T["bg"])
        w.title("Share the report with the developer?")
        body = tk.Frame(w, bg=T["bg"], padx=18, pady=16)
        body.pack(fill="both", expand=True)
        label(body, "This is all that would be shared. \"Open on GitHub\" fills in a new issue on duckyisc00l/apk-to-ipa-lab "
                    "with it; read it there and press Submit, or close the page. Issues there are public and show your GitHub name.",
              wrap=560).pack(fill="x")
        box = tk.Text(body, height=18, width=80, wrap="none", bg=T["field"], fg=T["text"], relief="flat", font=F["small"],
                      highlightthickness=1, highlightbackground=T["fborder"])
        box.insert("1.0", text)
        box.configure(state="disabled")
        box.pack(fill="both", expand=True, pady=(10, 12))
        btnrow(body, Pill(body, "Open on GitHub", lambda: (opendir(url_for(text)), w.destroy()), kind="primary"),
               Pill(body, "Not now", w.destroy)).pack(fill="x")
        return w

    def do_convert(demo_done=None):
        s, problem = ai_spec()
        if s is None:
            messagebox.showinfo("APK to IPA", problem)
            return
        if mode.get() == "pc" and s != "off" and not s.startswith("custom:") and not v["key"].get().strip():
            messagebox.showinfo("APK to IPA", f"The AI fill-in needs your API key for {prov.get()} (Settings, the cog at the top), or set it to Off.")
            return
        save()
        log.configure(state="normal")
        log.delete("1.0", "end")
        log.configure(state="disabled")
        busy["ipa"] = None
        busy["again"] = lambda: do_convert(demo_done)
        app, out, name, key = v["file"].get(), v["out"].get(), v["name"].get().strip(), v["key"].get().strip()

        if mode.get() == "online":
            def online_job():
                g = sign_in()
                if s != "off" and not g.ai_key_date():
                    ui(logln, f"Note: your lab {g.repo} has no AI key yet, so the AI fill-in will be skipped (Settings: Save key to my lab).")
                ui(progress, 5, f"Sending {Path(app).name} to {g.repo}")
                r = g.start(app, name, s, offline.get())
                ui(logln, f"Converting online: {r.get('run_url', '')}")
                busy["url"] = r.get("run_url") or None
                t0 = time.time()
                while True:
                    if busy["cancel"].wait(20):
                        ui(logln, "Stopped watching (the run carries on in your lab on GitHub).")
                        return None
                    stt = g.status(r["run_id"])
                    mins = int((time.time() - t0) / 60)
                    ui(progress, min(90, 10 + mins * 3), f"Converting online in {g.repo}")
                    if stt["done"]:
                        break
                if not stt["ok"]:
                    ui(logln, "No IPA: " + stt.get("why", "") + "\n" + stt["run_url"])
                    ui(fail, "online", stt.get("why", ""))
                    return None
                ui(progress, 95, "Downloading the IPA")
                ipa = g.download(stt["result"]["tag"], out)
                ui(logln, f"Saved {ipa}")
                return ipa
            busy["online"] = True
            work(online_job, done=lambda ipa: (busy.update(online=False), ipa and finished(ipa), demo_done and demo_done(ipa)),
                 words="Converting online", kind="online", marks=(5, 10, 90, 95, 100))
            return
        busy["online"] = False
        res = {}

        def set_steps(n):
            clock.steps = n

        def local_job():
            rc, ipa, why = convert_local(app, out, name, s, key, quick.get(), lambda x: ui(logln, x),
                                         lambda p, t: ui(progress, p, t), busy["cancel"], offline.get(),
                                         on_steps=lambda n: ui(set_steps, n), res=res)
            return rc, ipa, why

        def after(r):
            if r is None:
                return demo_done and demo_done(None)
            rc, ipa, why = r
            if rc == 0 and ipa:
                finished(ipa)
            elif why and shots["dir"] is None:
                if messagebox.askyesno("APK to IPA", f"This app can't be converted on this PC yet: {why}\n\nSend it to your lab on GitHub to convert it online?"):
                    mode.set("online")
                    do_convert()
            elif rc not in (0, -2):
                busy["log"] = res.get("log")
                fail("convert", given=(res["problem"], res.get("fix") or "") if res.get("problem") else None)
            if demo_done:
                demo_done(ipa if rc == 0 else None)
        work(local_job, done=after, words="Converting", kind="convert", marks=(2, 6, 10, 35, 42, 46, 50, 95, 100))

    root.protocol("WM_DELETE_WINDOW", lambda: (save(), root.destroy()))

    # ---- pictures of the window (APK2IPA_DEMO) ----
    shots = {"dir": None, "taken": set(), "rc": 0}

    def shot(n):
        if shots["dir"] is None or n in shots["taken"]:
            return
        shots["taken"].add(n)
        root.update()
        Path(shots["dir"]).mkdir(parents=True, exist_ok=True)
        out = str(Path(shots["dir"]) / f"{n}.png")
        # the window with its title bar (the window manager's frame), else just the window's own area of the screen
        if subprocess.run(["import", "-window", root.wm_frame(), out], capture_output=True).returncode != 0:
            x, y, w, h = root.winfo_rootx(), root.winfo_rooty(), root.winfo_width(), root.winfo_height()
            subprocess.run(["import", "-window", "root", "-crop", f"{w}x{h}+{x}+{y}", "+repage", out], capture_output=True)

    def demo(app):
        shots["dir"] = os.environ.get("APK2IPA_SHOTS", "shots")
        steps = []

        def at(ms, fn):
            steps.append((ms, fn))

        def watch_progress():   # pictures part-way through setup and the conversion
            if busy["cancel"] is not None:
                if not v["file"].get() and busy["pct"] >= 15:
                    shot("2-setting-up")
                if v["file"].get() and busy["pct"] >= 35:
                    shot("5-converting")
            root.after(500, watch_progress)
        watch_progress()

        def s1():
            shot("1-first-launch")
            if cur["state"] != "ready":
                busy["again"] = do_setup
                work(setup, done=lambda _: root.after(800, s3), words="Setting up", kind="setup", marks=(5, 15, 35, 50, 95, 100))
            else:
                s3()

        def s3():
            root.after(800, lambda: (shot("3-converter-ready"), pick(app), v["name"].set(Path(app).stem),
                                     root.after(800, s4)))

        def s4():
            shot("4-app-chosen")
            do_convert(demo_done=lambda ipa: root.after(800, lambda: s6(ipa)))

        def s6(ipa):
            shot("6-done")
            rep = ipa and report_for_developer(ipa)
            if rep:   # the share window, as it shows with the switch on (nothing is opened or sent here)
                w = share_window(rep)
                root.update()
                w.update()
                subprocess.run(["import", "-window", w.wm_frame(), str(Path(shots["dir"]) / "9-share.png")], capture_output=True)
                print(f"share check: {rep.name}, link {len(__import__('share').url_for(rep.read_text()))} characters")
                w.destroy()
            shots["rc"] = 0 if ipa else 1
            # what a problem looks like: a file that isn't an Android app (a text file named .apk)
            bad = Path(shots["dir"]).parent / "Holiday photos.apk"
            bad.write_text("This is a text file, not an app.\n")
            pick(str(bad))
            v["name"].set("")
            do_convert(demo_done=lambda r: root.after(800, s8))

        def s8():
            shot("8-problem")
            p = busy["problem"] or ("", "")
            ok = busy["failed"] and "isn't an Android app" in p[0]
            print(f"picture check: the made-up app {'stopped with a plain explanation' if ok else 'did NOT stop as expected'}: {p[0]}")
            if not ok:
                shots["rc"] = 1
            show_page("settings")
            root.after(800, lambda: (shot("7-settings"), root.destroy()))
        root.after(1500, s1)

    mode.trace_add("write", lambda *a: (buttons(), show_status()))
    v["out"].trace_add("write", details)
    v["model"].trace_add("write", details)
    ai_fields()
    refresh()
    pump()
    tock()
    if os.environ.get("APK2IPA_DEMO"):
        demo(os.environ["APK2IPA_DEMO"])
    root.mainloop()
    return shots["rc"]


def cli_online(f, arg, st):
    """The window's "Online, in my lab" from a terminal: send, start, follow, download."""
    tok = os.environ.get("APK2IPA_GH_TOKEN") or secret_get("github_token")
    if not tok:
        print("No GitHub token: set APK2IPA_GH_TOKEN, or sign in once in the window.")
        return 2
    try:
        g = Lab(tok, arg("--repo") or st.get("repo"))
        login, repo = g.sign_in()
        print(f"Signed in as {login}, lab {repo}" + (" (classic token)" if is_classic(tok) else ""))
        r = g.start(f, arg("--name") or "", arg("--ai") or "off", False)
        print("Converting online: " + r.get("run_url", ""))
        t0 = time.time()
        while True:
            time.sleep(30)
            s = g.status(r["run_id"])
            print(f"[{int((time.time() - t0) / 60)} min] {s.get('status')}")
            if s["done"]:
                break
        if not s["ok"]:
            t, fx = explain(s.get("why", ""), "online")
            print("No IPA: " + s.get("why", ""), f"Problem: {t}", f"What to do: {fx}", sep="\n")
            return 1
        ipa = g.download(s["result"]["tag"], arg("--out") or st.out_dir)
        print("IPA: " + str(ipa))
        return 0 if ipa else 1
    except Exception as e:
        t, fx = explain(str(e), "online")
        print("Failed: " + str(e), f"Problem: {t}", f"What to do: {fx}", sep="\n")
        return 1


def cli(a):
    def arg(n):
        return a[a.index(n) + 1] if n in a and a.index(n) + 1 < len(a) else None
    if "--status" in a:
        print(state())
        return 0 if state() == "ready" else 1
    f = arg("--convert")
    if not f:
        print(__doc__)
        return 2
    st = Settings()
    if "--online" in a:
        return cli_online(f, arg, st)
    res = {}
    rc, ipa, why = convert_local(f, arg("--out") or st.out_dir, arg("--name") or "", arg("--ai") or "off",
                                 os.environ.get("APK2IPA_AI_KEY") or secret_get("ai_key"), "--quick" in a,
                                 print, lambda p, s: print(f"[{p:3}%] {s}"), offline="--offline" in a, res=res)
    print("IPA: " + ipa if rc == 0 and ipa else ("Needs the online converter: " + why if why else f"Failed, exit {rc}"))
    if rc not in (0, 3) and res.get("problem"):
        print("Problem: " + res["problem"])
        print("What to do: " + (res.get("fix") or ""))
    return rc


if __name__ == "__main__":
    sys.exit(cli(sys.argv[1:]) if len(sys.argv) > 1 else window())
