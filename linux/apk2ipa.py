#!/usr/bin/env python3
"""APK to IPA for Linux: the same app as APK2IPA.exe on Windows. Drop an Android app in, press Convert, get an unsigned
iPhone IPA in a folder. It converts on this PC with the lab's translator (ci/local, no Mac, no AI unless you add a key),
or online in your own copy of the lab on GitHub (agent/apk2ipa.py's calls).

  apk2ipa                 the window (installed by linux/install.sh)
  apk2ipa --convert app.apk [--out folder] [--name Name] [--quick]      the same from a terminal (or ci/local/convert.sh)

Settings: ~/.config/apk2ipa/settings.json. Secrets (GitHub token, AI key) go in the desktop's keyring through
secret-tool where it is installed, else ~/.config/apk2ipa/secrets.json, readable only by you (mode 600).
APK2IPA_DEMO=<app file> APK2IPA_SHOTS=<folder> goes through the window on its own and saves a picture of each step.
"""
import json, os, queue, re, shutil, subprocess, sys, threading, time, urllib.request
from pathlib import Path

LAB = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(LAB / "agent"))
H = Path(os.environ.get("APK2IPA_HOME", Path.home() / ".apk2ipa"))
CONF = Path(os.environ.get("XDG_CONFIG_HOME", Path.home() / ".config")) / "apk2ipa"
TOKEN_PAGE = "https://github.com/settings/tokens/new?scopes=repo,workflow&description=APK%20to%20IPA%20for%20Linux"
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


def convert_local(app, out, name, ai_spec, ai_key, quick, on_line, on_progress, cancel=None):
    """Returns (exit code, ipa path or None, online reason or None)."""
    res = {"ipa": None, "online": None}

    def line(s):
        m = re.match(r"PROGRESS (\d+) (.*)", s)
        if m:
            on_progress(int(m.group(1)), m.group(2))
            return
        if s.startswith("DONE "):
            res["ipa"] = re.sub(r" \(.*\)$", "", s[5:])
        if s.startswith("ONLINE "):
            res["online"] = s[7:]
        on_line(s)

    env = {"QUICK": "1" if quick else "", "AI_SPEC": ai_spec or "off"}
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
        self.login = self.g.call("GET", "/user")["login"]
        if not self.repo:
            self.g.DEFAULT_REPO = None
            os.environ.pop("APK2IPA_REPO", None)
            self.repo = self.g.default_repo()
        r = self.g.call("GET", f"/repos/{self.repo}")
        if not r.get("permissions", {}).get("push"):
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

    def start(self, app, name, ai):
        return self.g.convert(app, name=name, repo=self.repo, ai=ai)

    def status(self, run_id):
        return self.g.status(run_id, self.repo)

    def download(self, tag, out):
        rel = self.g.call("GET", f"/repos/{self.repo}/releases/tags/{tag}")
        Path(out).mkdir(parents=True, exist_ok=True)
        ipa = None
        for a in rel.get("assets", []):
            if not (a["name"].endswith(".ipa") or a["name"].endswith("-missing-parts.md")):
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
def window():
    import tkinter as tk
    from tkinter import filedialog, messagebox, ttk

    st = Settings()
    root = tk.Tk()
    root.title("APK to IPA")
    root.geometry("800x760")
    root.minsize(680, 600)
    try:
        root.iconphoto(True, tk.PhotoImage(file=str(LAB / "linux/apk2ipa.png")))
    except tk.TclError:
        pass
    style = ttk.Style()
    if "clam" in style.theme_names():
        style.theme_use("clam")
    style.configure("Horizontal.TProgressbar", background="#2e9b46", troughcolor="#e4e4e4", bordercolor="#c8c8c8",
                    lightcolor="#45b05c", darkcolor="#24813a")
    style.configure("Big.TButton", font=("TkDefaultFont", 11, "bold"))
    style.configure("Head.TLabel", font=("TkDefaultFont", 10, "bold"))
    style.configure("Note.TLabel", foreground="#666")
    style.configure("Drop.TLabel", font=("TkDefaultFont", 12), anchor="center", justify="center", relief="solid",
                    borderwidth=1, padding=24, background="#fafafa")

    q = queue.Queue()            # work threads talk to the window through this
    busy = {"cancel": None}
    v = {k: tk.StringVar() for k in ("file", "name", "out", "model", "url", "step", "repo", "token", "who", "key",
                                     "labkey", "status")}
    mode = tk.StringVar(value="online" if st.get("online") else "pc")
    quick = tk.BooleanVar(value=bool(st.get("quick")))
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

    nb = ttk.Notebook(root)
    nb.pack(fill="both", expand=True)
    t1, t2, t3 = (ttk.Frame(nb, padding=10) for _ in range(3))
    nb.add(t1, text="Convert")
    nb.add(t2, text="Keys and GitHub")
    nb.add(t3, text="Converter on this PC")

    def row(parent, *widgets, pady=4):
        f = ttk.Frame(parent)
        f.pack(fill="x", pady=pady)
        for w in widgets:
            w(f).pack(side="left", padx=(0, 6))
        return f

    # Convert tab
    drop = ttk.Label(t1, text="Choose an Android app\n(APK, XAPK, APKM, APKS or AAB)", style="Drop.TLabel", cursor="hand2")
    drop.pack(fill="x", pady=(0, 6))
    row(t1, lambda f: ttk.Button(f, text="Choose file…", command=lambda: browse()),
        lambda f: ttk.Label(f, text="Name:"), lambda f: ttk.Entry(f, textvariable=v["name"], width=36))
    row(t1, lambda f: ttk.Label(f, text="Convert:"),
        lambda f: ttk.Radiobutton(f, text="On this PC", variable=mode, value="pc", command=lambda: buttons()),
        lambda f: ttk.Radiobutton(f, text="Online, in my lab on GitHub", variable=mode, value="online", command=lambda: buttons()))
    row(t1, lambda f: ttk.Label(f, text="Save IPAs in:"), lambda f: ttk.Entry(f, textvariable=v["out"], width=44),
        lambda f: ttk.Button(f, text="Change…", command=lambda: v["out"].set(filedialog.askdirectory(initialdir=v["out"].get()) or v["out"].get())))
    qbox = ttk.Checkbutton(t1, text="Quick: skip the test run (faster, shorter missing-parts report)", variable=quick)
    qbox.pack(anchor="w", pady=4)
    aif = row(t1, lambda f: ttk.Label(f, text="AI fill-in:"))
    pbox = ttk.Combobox(aif, textvariable=prov, values=PROVS, state="readonly", width=11)
    pbox.pack(side="left", padx=(0, 6))
    mbox = ttk.Entry(aif, textvariable=v["model"], width=26)
    mbox.pack(side="left", padx=(0, 6))
    ubox = ttk.Entry(aif, textvariable=v["url"], width=24)
    ubox.pack(side="left")
    acts = ttk.Frame(t1)
    acts.pack(fill="x", pady=6)
    bconv = ttk.Button(acts, text="Convert", style="Big.TButton", command=lambda: do_convert())
    bstop = ttk.Button(acts, text="Stop", command=lambda: busy["cancel"] and busy["cancel"].set())
    bopen = ttk.Button(acts, text="Open IPA folder", command=lambda: opendir(v["out"].get()))
    for b in (bconv, bstop, bopen):
        b.pack(side="left", padx=(0, 6))
    ttk.Label(acts, textvariable=v["step"]).pack(side="left")
    bar = ttk.Progressbar(t1, maximum=100)
    bar.pack(fill="x", pady=(2, 6))
    logf = ttk.Frame(t1)
    logf.pack(fill="both", expand=True)
    log = tk.Text(logf, height=12, font=("DejaVu Sans Mono", 9), wrap="none", state="disabled", bg="#fbfbfb")
    sb = ttk.Scrollbar(logf, command=log.yview)
    log.configure(yscrollcommand=sb.set)
    sb.pack(side="right", fill="y")
    log.pack(side="left", fill="both", expand=True)

    # Keys and GitHub tab
    ttk.Label(t2, text="GitHub: your own copy of the lab, for converting online and keeping your AI key there", style="Head.TLabel").pack(anchor="w", pady=(4, 2))
    row(t2, lambda f: ttk.Label(f, text="Lab:  "), lambda f: ttk.Entry(f, textvariable=v["repo"], width=50))
    row(t2, lambda f: ttk.Label(f, text="Token:"), lambda f: ttk.Entry(f, textvariable=v["token"], width=50, show="•"))
    row(t2, lambda f: ttk.Button(f, text="Make a token on GitHub", command=lambda: opendir(TOKEN_PAGE)),
        lambda f: ttk.Button(f, text="Sign in", command=lambda: work(sign_in)),
        lambda f: ttk.Button(f, text="Sign out", command=lambda: sign_out()),
        lambda f: ttk.Label(f, textvariable=v["who"]))
    ttk.Label(t2, style="Note.TLabel", wraplength=740, text="Leave Lab blank to use your own copy named apk-to-ipa-lab. The token needs the repo and workflow permissions; \"Make a token on GitHub\" opens the page with both ticked. It is kept in your keyring (or a file only you can read) and only sent to GitHub.").pack(anchor="w", pady=4)
    ttk.Label(t2, text="Your AI key (for the optional AI fill-in)", style="Head.TLabel").pack(anchor="w", pady=(12, 2))
    row(t2, lambda f: ttk.Label(f, text="Key:  "), lambda f: ttk.Entry(f, textvariable=v["key"], width=50, show="•"))
    ttk.Checkbutton(t2, text="Remember it on this PC (in your keyring) for converting here", variable=remember).pack(anchor="w", pady=4)
    row(t2, lambda f: ttk.Button(f, text="Save key to my lab on GitHub", command=lambda: work(lab_key, True)),
        lambda f: ttk.Button(f, text="Remove it from my lab", command=lambda: work(lab_key, False)),
        lambda f: ttk.Label(f, textvariable=v["labkey"]))
    ttk.Label(t2, style="Note.TLabel", wraplength=740, text="On this PC the key only goes to the AI step of the conversion, as an environment variable. For online conversions it has to be in your lab: \"Save key to my lab\" locks it with your lab's own key first, so GitHub only ever stores the locked value (the AI_API_KEY secret).").pack(anchor="w", pady=4)

    # This PC tab
    ttk.Label(t3, textvariable=v["status"], style="Head.TLabel").pack(anchor="w", pady=(4, 8))
    btns3 = ttk.Frame(t3)
    btns3.pack(fill="x")
    bsetup = ttk.Button(btns3, text="Set up converter", command=lambda: work(setup))
    bupdate = ttk.Button(btns3, text="Update translator", command=lambda: work(update))
    ttk.Label(t3, style="Note.TLabel", wraplength=740, text=f"Converting on this PC uses the lab's translator in {LAB} and its tools in {H} (Java 17, LLVM, the iPhone SDK: about 1 GB, set up once). Ubuntu, Debian, Mint, Pop!_OS and other apt-based Linux on x86-64. Set up asks for your password once, for the system packages.").pack(anchor="w", pady=10)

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
        log.configure(state="normal")
        log.insert("end", s + "\n")
        log.see("end")
        log.configure(state="disabled")

    def progress(p, s):
        bar["value"] = max(0, min(100, p))
        v["step"].set(s)

    def opendir(p):
        Path(p).mkdir(parents=True, exist_ok=True) if not str(p).startswith("http") else None
        subprocess.Popen(["xdg-open", str(p)], stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)

    def ai_fields(*_):
        i = PROVS.index(prov.get())
        mbox.configure(state="normal" if i else "disabled")
        ubox.configure(state="normal" if i == 5 else "disabled")
    pbox.bind("<<ComboboxSelected>>", ai_fields)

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
        bsetup.pack_forget()
        bupdate.pack_forget()
        (bupdate if s == "ready" else bsetup).pack(side="left", padx=(0, 6))
        buttons()

    def buttons():
        idle = busy["cancel"] is None
        f = v["file"].get()
        bconv.configure(state="normal" if idle and f and (mode.get() == "online" or cur["state"] == "ready") else "disabled")
        bstop.configure(state="disabled" if idle else "normal")
        bsetup.configure(state="normal" if idle else "disabled")
        bupdate.configure(state="normal" if idle else "disabled")
        qbox.configure(state="normal" if mode.get() == "pc" else "disabled")

    def pick(f):
        v["file"].set(f)
        drop.configure(text=Path(f).name + "\n(choose another to change)")
        buttons()

    def browse():
        f = filedialog.askopenfilename(title="Choose an Android app", filetypes=[
            ("Android apps", "*.apk *.xapk *.apkm *.apks *.aab"), ("All files", "*")])
        if f:
            pick(f)
    drop.bind("<Button-1>", lambda e: browse())

    def work(fn, *a, done=None):
        """Run fn on a worker thread with the buttons locked; done(result) runs back in the window."""
        if busy["cancel"] is not None:
            return
        busy["cancel"] = threading.Event()
        buttons()

        def go():
            r = None
            try:
                r = fn(*a)
            except Exception as e:   # shown in the log, the window carries on
                ui(logln, f"Error: {e}")
            def fin():
                busy["cancel"] = None
                refresh()
                if done:
                    done(r)
            ui(fin)
        threading.Thread(target=go, daemon=True).start()

    def setup():
        cmds = setup_cmds()
        ui(nb.select, 0)
        if cmds is None:
            ui(messagebox.showinfo, "APK to IPA", f"Run this once in a terminal, then press Set up again:\n\nsudo bash {LAB}/ci/local/setup.sh --system")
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
            if rc != 0:
                ui(progress, 0, "Set up didn't finish (see the log)")
                return
        ui(progress, 100, "Converter ready")

    def update():
        ui(nb.select, 0)
        ui(progress, 20, "Getting the newest translator")
        run_lines(["git", "-C", str(LAB), "pull", "--ff-only"], lambda s: ui(logln, s))
        run_lines(["bash", str(LAB / "ci/local/setup.sh"), "--user"], lambda s: ui(logln, s), cancel=busy["cancel"])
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
        ui(v["who"].set, f"Signed in as {login} · lab {repo}")
        k = g.ai_key_date()
        ui(v["labkey"].set, f"AI key in your lab (set {k})" if k else "No AI key in your lab")
        ui(save)
        return g

    def sign_out():
        secret_set("github_token", "")
        st.set("login", None)
        v["token"].set("")
        v["who"].set("Not signed in")
        v["labkey"].set("")
        save()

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
        v["step"].set("Done: " + Path(ipa).name)
        bar["value"] = 100
        if shots["dir"] is None and messagebox.askyesno("APK to IPA", Path(ipa).name + " is ready (unsigned: install it with SideStore, AltStore, LiveContainer or TrollStore).\n\nOpen the folder?"):
            opendir(Path(ipa).parent)

    def do_convert(demo_done=None):
        s, problem = ai_spec()
        if s is None:
            messagebox.showinfo("APK to IPA", problem)
            return
        if mode.get() == "pc" and s != "off" and not s.startswith("custom:") and not v["key"].get().strip():
            messagebox.showinfo("APK to IPA", f"The AI fill-in needs your API key for {prov.get()} (Keys and GitHub tab), or set it to Off.")
            return
        save()
        log.configure(state="normal")
        log.delete("1.0", "end")
        log.configure(state="disabled")
        app, out, name, key = v["file"].get(), v["out"].get(), v["name"].get().strip(), v["key"].get().strip()

        if mode.get() == "online":
            def online_job():
                g = sign_in()
                if s != "off" and not g.ai_key_date():
                    ui(logln, f"Note: your lab {g.repo} has no AI key yet, so the AI fill-in will be skipped (Keys and GitHub: Save key to my lab).")
                ui(progress, 5, f"Sending {Path(app).name} to {g.repo}")
                r = g.start(app, name, s)
                ui(logln, f"Converting online: {r.get('run_url', '')}")
                t0 = time.time()
                while True:
                    if busy["cancel"].wait(20):
                        ui(logln, "Stopped watching (the run carries on in your lab on GitHub).")
                        return None
                    stt = g.status(r["run_id"])
                    mins = int((time.time() - t0) / 60)
                    ui(progress, min(90, 10 + mins * 3), f"Converting online ({mins} min so far; usually 5 to 30)")
                    if stt["done"]:
                        break
                if not stt["ok"]:
                    ui(logln, "No IPA: " + stt.get("why", "") + "\n" + stt["run_url"])
                    ui(progress, 0, "No IPA")
                    return None
                ui(progress, 95, "Downloading the IPA")
                ipa = g.download(stt["result"]["tag"], out)
                ui(logln, f"Saved {ipa}")
                return ipa
            work(online_job, done=lambda ipa: (ipa and finished(ipa), demo_done and demo_done(ipa)))
            return

        def local_job():
            rc, ipa, why = convert_local(app, out, name, s, key, quick.get(), lambda x: ui(logln, x),
                                         lambda p, t: ui(progress, p, t), busy["cancel"])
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
            elif rc not in (0, -2) and shots["dir"] is None:
                messagebox.showinfo("APK to IPA", "The conversion didn't finish. The log, and the -log.txt file in the IPA folder, say where it stopped.")
            if demo_done:
                demo_done(ipa if rc == 0 else None)
        work(local_job, done=after)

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
                if not v["file"].get() and bar["value"] >= 15:
                    shot("2-setting-up")
                if v["file"].get() and bar["value"] >= 35:
                    shot("5-converting")
            root.after(500, watch_progress)
        watch_progress()

        def s1():
            shot("1-first-launch")
            if cur["state"] != "ready":
                work(setup, done=lambda _: root.after(800, s3))
            else:
                s3()

        def s3():
            nb.select(2)
            root.after(800, lambda: (shot("3-converter-ready"), nb.select(0), pick(app), v["name"].set(Path(app).stem),
                                     root.after(800, s4)))

        def s4():
            shot("4-app-chosen")
            do_convert(demo_done=lambda ipa: root.after(800, lambda: s6(ipa)))

        def s6(ipa):
            shot("6-done")
            shots["rc"] = 0 if ipa else 1
            nb.select(1)
            root.after(800, lambda: (shot("7-keys-and-github"), root.destroy()))
        nb.select(2 if cur["state"] != "ready" else 0)
        root.after(1500, s1)

    ai_fields()
    refresh()
    if cur["state"] != "ready" and not st.get("online"):
        nb.select(2)
    pump()
    if os.environ.get("APK2IPA_DEMO"):
        demo(os.environ["APK2IPA_DEMO"])
    root.mainloop()
    return shots["rc"]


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
    rc, ipa, why = convert_local(f, arg("--out") or st.out_dir, arg("--name") or "", arg("--ai") or "off",
                                 os.environ.get("APK2IPA_AI_KEY") or secret_get("ai_key"), "--quick" in a,
                                 print, lambda p, s: print(f"[{p:3}%] {s}"))
    print("IPA: " + ipa if rc == 0 and ipa else ("Needs the online converter: " + why if why else f"Failed, exit {rc}"))
    return rc


if __name__ == "__main__":
    sys.exit(cli(sys.argv[1:]) if len(sys.argv) > 1 else window())
