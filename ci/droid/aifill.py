#!/usr/bin/env python3
"""Optional AI fill-in for the Android-lite route: an AI model writes real bodies for the Android members the runtime
lacks, so the app gets working code where it would otherwise get a do-nothing stand-in. OFF unless the user turns it on.

  aifill.py --spec SPEC --tsv out/autostub.tsv --console out/headless-console.log --app-jar work/app.jar \
            --rt work/rt-plain --android-jar android.jar --robovm-rt robovm-rt.jar --out work/fill \
            --report out/ai-fill.md --json out/ai-fill.json [--app NAME] [--max-classes 12]

SPEC picks the model; the key comes from the environment, never from an argument:
  off | ""                         no AI (the default everywhere)
  on | claude                      Claude, model claude-opus-5-5 (key: AI_API_KEY or ANTHROPIC_API_KEY)
  claude:<model id>                another Claude model, e.g. claude:claude-sonnet-5-5
  openai:<model>                   OpenAI (key: AI_API_KEY or OPENAI_API_KEY)
  gemini:<model>                   Google Gemini, through its OpenAI-style endpoint (AI_API_KEY or GEMINI_API_KEY)
  openrouter:<model>               any model on OpenRouter (AI_API_KEY or OPENROUTER_API_KEY)
  custom:<model>@<base url>        any OpenAI-style chat endpoint (Ollama, LM Studio, Groq, Together ...) (AI_API_KEY)

What is sent to the model: the list of missing Android members (their signatures from Android's public API), what the
runtime already has of those classes, and the app's own bytecode that calls them. Nothing else: no key, no token, no
file from the runner. What comes back is Java source for lab.droid.fill.F_<class> (see AutoStub.java), compiled
against MobiVM's library; code that doesn't compile, or that starts processes or reads the environment, is dropped.
Everything it writes is marked AI-generated, in the source files, the report and the JSON.
Standard library only, except the Claude path, which uses Anthropic's SDK (pip install anthropic) when it's there.
"""
import argparse, collections, datetime, json, os, re, shutil, subprocess, sys, tempfile, urllib.error, urllib.request

DEFAULT_CLAUDE = "claude-opus-5-5"
# models that take Anthropic's server-side refusal fallback ("default" routing)
FALLBACK_OK = {"claude-fable-5-2", "claude-fable-5-1", "claude-opus-5-5", "claude-opus-5", "claude-sonnet-5-5"}
BASES = {"openai": "https://api.openai.com/v1", "gemini": "https://generativelanguage.googleapis.com/v1beta/openai",
         "openrouter": "https://openrouter.ai/api/v1"}
KEYS = {"claude": "ANTHROPIC_API_KEY", "openai": "OPENAI_API_KEY", "gemini": "GEMINI_API_KEY", "openrouter": "OPENROUTER_API_KEY"}
FORBIDDEN = [r"\bProcessBuilder\b", r"Runtime\s*\.\s*getRuntime", r"System\s*\.\s*getenv", r"System\s*\.\s*exit",
             r"\bjava\.lang\.ProcessHandle\b", r"\bsun\.misc\b", r"\bClassLoader\b", r"\bNative\s*\.\s*load"]


def parse_spec(spec):
    """(provider, model, base url) or None for off; raises ValueError on a spec it can't read"""
    s = (spec or "").strip()
    if s.lower() in ("", "off", "no", "false", "none", "0"):
        return None
    if s.lower() in ("on", "yes", "true", "1", "claude"):
        return ("claude", DEFAULT_CLAUDE, None)
    prov, _, rest = s.partition(":")
    prov = prov.strip().lower(); rest = rest.strip()
    if prov == "claude":
        return ("claude", rest or DEFAULT_CLAUDE, None)
    if prov in BASES:
        if not rest:
            raise ValueError(f"name the model too, like {prov}:<model id>")
        return (prov, rest, BASES[prov])
    if prov == "custom":
        model, _, base = rest.partition("@")
        if not model or not base.startswith(("http://", "https://")):
            raise ValueError("custom needs custom:<model>@<base url>, like custom:llama3@https://example.com/v1")
        return ("custom", model, base.rstrip("/"))
    raise ValueError(f"unknown AI provider {prov!r}: use claude, openai, gemini, openrouter or custom")


def api_key(prov):
    return os.environ.get("AI_API_KEY") or os.environ.get(KEYS.get(prov, ""), "") or ""


# ---- Java signatures from JVM descriptors ----
PRIM = {"V": "void", "Z": "boolean", "C": "char", "B": "byte", "S": "short", "I": "int", "J": "long", "F": "float", "D": "double"}

def types(desc):
    """argument types and return type of a method descriptor, as Java source names"""
    def one(d, i):
        dims = 0
        while d[i] == "[":
            dims += 1; i += 1
        if d[i] == "L":
            j = d.index(";", i); t = d[i + 1:j].replace("/", ".").replace("$", "."); i = j + 1
        else:
            t = PRIM[d[i]]; i += 1
        return t + "[]" * dims, i
    args, i = [], 1
    while desc[i] != ")":
        t, i = one(desc, i); args.append(t)
    ret, _ = one(desc, i + 1)
    return args, ret

def jname(cls):
    return cls.replace("$", ".")

def fill_name(cls):
    return "F_" + cls.replace(".", "_").replace("$", "_")

def fill_sig(cls, name, desc, static):
    """the Java signature AutoStub looks for in the fill-in class"""
    args, ret = types(desc)
    params = ([] if static else [f"{jname(cls)} self"]) + [f"{t} a{i}" for i, t in enumerate(args)]
    if name == "<init>":
        return f"public static void _init({', '.join(params)})"
    return f"public static {ret} {name}({', '.join(params)})"

def fill_desc(cls, name, desc, static):
    """the descriptor of that method"""
    if static:
        return desc
    own = "L" + cls.replace(".", "/") + ";"
    d = "(" + own + desc[1:]
    return d[:d.rindex(")") + 1] + "V" if name == "<init>" else d


# ---- reading the build's outputs ----
def read_tsv(path):
    rows = []
    with open(path, errors="replace") as f:
        head = f.readline().rstrip("\n").split("\t")
        for l in f:
            v = l.rstrip("\n").split("\t")
            if len(v) >= len(head) - 1:
                r = dict(zip(head, v + [""] * (len(head) - len(v)))); rows.append(r)
    return rows

def log_key(r):
    return r["class"] + "." + r["name"] + ("" if r["name"] == "<init>" else "()")

def called_counts(console):
    c = collections.Counter()
    if console and os.path.exists(console):
        with open(console, errors="replace") as f:
            for l in f:
                i = l.find("droid-missing: ")
                if i >= 0:
                    c[l[i + 15:].strip()] += 1
    return c

def javap(cp, cls, *flags, limit=120):
    try:
        out = subprocess.run(["javap", *flags, "-cp", cp, cls], capture_output=True, text=True, timeout=60).stdout
    except (OSError, subprocess.SubprocessError):
        return ""
    lines = [l for l in out.splitlines() if not l.startswith("Picked up") and not l.startswith("Compiled from")]
    return "\n".join(lines[:limit])

def caller_code(app_jar, caller, limit=70):
    """the bytecode of one app method (javap -c), for the model to see how the app uses the member"""
    cls, _, meth = caller.rpartition(".")
    out = javap(app_jar, cls, "-c", "-p", limit=5000)
    keep, on = [], False
    for l in out.splitlines():
        if re.match(r"^  \S.*\(.*\).*;?$", l) or re.match(r"^  \S.*\);$", l):
            on = (" " + meth + "(") in l or (meth == "<init>" and (" " + cls + "(") in l)
        if on:
            keep.append(l)
            if len(keep) >= limit:
                keep.append("    ... (cut)"); break
    return "\n".join(keep)


# ---- talking to the model ----
SYSTEM = """You write Java 8 code for an Android compatibility runtime that runs Android apps on iPhone (compiled ahead of time by MobiVM, whose Java library is Android's own libcore: java.*, javax.*, org.json, no java.util.function, java.util.stream, java.time or java.nio.file).

The runtime lacks some Android framework members. Today each one is a stand-in that returns 0, false, null or an empty value. You write real bodies for them, as static methods of one class, so the app behaves as it would on Android.

Rules:
- Reply with exactly one ```java code block holding the whole file: package lab.droid.fill; then one public final class with the exact name given.
- Write each method with exactly the signature given (same name, parameter types and return type; parameter names are free). An instance member gets the instance as its first parameter, named self. A constructor's body is a method named _init that gets the new instance first; the superclass constructor has already run.
- Keep state for an instance in a static java.util.WeakHashMap keyed by the instance (never add fields to Android classes).
- You may use any public Android API (android.*) and Java 7 library calls. To make an instance of an Android class with no public constructor, call lab.droid.fill.Fill.newInstance(SomeClass.class, args...).
- Do what Android does as closely as a phone without Google's services can: real computation where possible, sensible defaults for device facts (an iPhone, online, English locale), and never pretend a security check (licence, integrity, purchase signature) passed.
- No processes, no environment variables, no class loaders, no System.exit, no native code, no network calls the app did not ask for. No comments longer than one line. No other classes or files."""

def ask_claude(model, key, messages, log):
    try:
        import anthropic
    except ImportError:
        raise RuntimeError("the Claude path needs Anthropic's SDK: pip install anthropic")
    client = anthropic.Anthropic(api_key=key, max_retries=3, timeout=600)
    kw = dict(model=model, max_tokens=32000, system=SYSTEM, messages=messages, output_config={"effort": "high"})
    if model in FALLBACK_OK:
        kw.update(betas=["server-side-fallback-2026-07-01"], fallbacks="default")
    try:
        with client.beta.messages.stream(**kw) as s:
            r = s.get_final_message()
    except anthropic.BadRequestError as e:
        if "fallbacks" in kw and "fallback" in str(e).lower():   # an account without the fallback beta: plain request
            kw.pop("fallbacks"); kw.pop("betas")
            with client.beta.messages.stream(**kw) as s:
                r = s.get_final_message()
        else:
            raise
    if r.stop_reason == "refusal":
        cat = getattr(getattr(r, "stop_details", None), "category", None)
        raise RuntimeError(f"the model declined this request ({cat or 'no category'})")
    u = getattr(r, "usage", None)
    if u is not None:
        log["input_tokens"] += getattr(u, "input_tokens", 0) or 0
        log["output_tokens"] += getattr(u, "output_tokens", 0) or 0
    return "".join(b.text for b in r.content if getattr(b, "type", "") == "text")

def ask_openai_style(base, model, key, messages, log):
    body = {"model": model, "messages": [{"role": "system", "content": SYSTEM}] + messages}
    req = urllib.request.Request(base + "/chat/completions", data=json.dumps(body).encode(), method="POST",
                                 headers={"Content-Type": "application/json", "User-Agent": "apk-to-ipa-lab-aifill",
                                          **({"Authorization": "Bearer " + key} if key else {})})
    try:
        with urllib.request.urlopen(req, timeout=600) as r:
            j = json.loads(r.read())
    except urllib.error.HTTPError as e:   # the error body, never the request (it carries the key in a header)
        raise RuntimeError(f"HTTP {e.code} from the model's API: {e.read().decode('utf-8', 'replace')[:300]}")
    u = j.get("usage") or {}
    log["input_tokens"] += u.get("prompt_tokens", 0) or 0
    log["output_tokens"] += u.get("completion_tokens", 0) or 0
    return ((j.get("choices") or [{}])[0].get("message") or {}).get("content") or ""

def ask(prov, model, base, key, messages, log):
    log["requests"] += 1
    if prov == "claude":
        return ask_claude(model, key, messages, log)
    return ask_openai_style(base, model, key, messages, log)

def java_block(text, cname):
    m = re.findall(r"```(?:java)?\s*\n(.*?)```", text, re.S)
    src = max(m, key=len) if m else text
    if f"class {cname}" not in src:
        return None
    return src.strip() + "\n"


# ---- compile and check ----
def compile_one(src_path, classes, cp, rtjar):
    r = subprocess.run(["javac", "-nowarn", "-encoding", "UTF-8", "-source", "8", "-target", "8", "-bootclasspath", rtjar,
                        "-cp", cp, "-d", classes, src_path], capture_output=True, text=True, timeout=300)
    err = "\n".join(l for l in (r.stdout + r.stderr).splitlines()
                    if not l.startswith(("Picked up", "Note:", "warning:")) and "warning: [options]" not in l and l.strip() != "1 warning")
    return r.returncode == 0, err.strip()

def have_methods(classes, cname):
    out = javap(classes, "lab.droid.fill." + cname, "-s", "-public", limit=5000)
    have, last = set(), None
    for l in out.splitlines():
        l = l.strip()
        m = re.match(r".*\s(\w+)\(.*\);$", l)
        if m:
            last = m.group(1); continue
        if l.startswith("descriptor:") and last:
            have.add(last + l.split(":", 1)[1].strip()); last = None
    return have


def main():
    ap = argparse.ArgumentParser()
    for a in ("spec", "tsv", "console", "app-jar", "rt", "android-jar", "robovm-rt", "out", "report", "json"):
        ap.add_argument("--" + a, default="")
    ap.add_argument("--app", default="the app")
    ap.add_argument("--max-classes", type=int, default=12)
    ap.add_argument("--max-members", type=int, default=25)
    a = ap.parse_args()
    now = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%d %H:%M UTC")
    res = {"enabled": False, "status": "off", "provider": "", "model": "", "reason": "", "classes": [],
           "filled": 0, "asked": 0, "requests": 0, "input_tokens": 0, "output_tokens": 0, "when": now,
           "note": "Code in ai-fill/ is AI-generated. It runs only in builds where the AI step was turned on."}

    def finish(md_lines):
        with open(a.json, "w") as f: json.dump(res, f, indent=1)
        with open(a.report, "w") as f: f.write("\n".join(md_lines) + "\n")
        print(md_lines[0] if md_lines else "")

    try:
        p = parse_spec(a.spec)
    except ValueError as e:
        res.update(status="error", reason=str(e)); return finish([f"AI fill-in: not run: {e}"])
    if not p:
        return finish(["AI fill-in: off (the conversion used no AI)"])
    prov, model, base = p
    res.update(enabled=True, provider=prov, model=model)
    key = api_key(prov)
    if not key and prov != "custom":
        res.update(status="skipped", reason=f"no API key: add the repository secret AI_API_KEY ({prov})")
        return finish([f"AI fill-in: skipped, no API key for {prov} (add the repository secret AI_API_KEY)"])

    rows = [r for r in read_tsv(a.tsv) if r["class"].startswith(("android.", "dalvik.")) and "lab/j8" not in r["desc"]]
    called = called_counts(a.console)
    by_cls = collections.OrderedDict()
    for r in rows:
        by_cls.setdefault(r["class"], []).append(r)
    def weight(c):   # what the app really called on the test run first, then what its code reaches most
        rs = by_cls[c]
        return (-sum(called.get(log_key(r), 0) for r in rs), -sum(1 for r in rs if called.get(log_key(r))),
                -sum(len([x for x in r["callers"].split(",") if x]) for r in rs), c)
    order = sorted(by_cls, key=weight)
    if called:   # with a test run, only classes it really reached (others may sit on paths the app never takes)
        hit = [c for c in order if any(called.get(log_key(r)) for r in by_cls[c])]
        order = hit or order
    order = order[:a.max_classes]
    if not order:
        res.update(status="ok", reason="nothing to fill: the app reaches no missing Android member")
        return finish(["AI fill-in: nothing to fill, the app reaches no missing Android member"])

    os.makedirs(os.path.join(a.out, "src"), exist_ok=True); os.makedirs(os.path.join(a.out, "classes"), exist_ok=True)
    cp = os.pathsep.join([a.rt, a.android_jar])
    tmp = tempfile.mkdtemp(prefix="aifill-")
    for cls in order:
        members = by_cls[cls][:a.max_members]
        cname = fill_name(cls)
        entry = {"class": cls, "fill_class": "lab.droid.fill." + cname, "members": [], "attempts": 0, "error": ""}
        res["classes"].append(entry)
        want = {}
        lines = []
        for r in members:
            st = r["static"] == "1"
            sig = fill_sig(cls, r["name"], r["desc"], st)
            want[("_init" if r["name"] == "<init>" else r["name"]) + fill_desc(cls, r["name"], r["desc"], st)] = r
            n = called.get(log_key(r), 0)
            lines.append(f"- {sig};   // Android: {r['name']}{r['desc']}" + (f", called {n}x on the test run" if n else ""))
        api = javap(a.android_jar, cls, "-public", limit=90)
        rt_has = javap(a.rt, cls, "-public", limit=60)
        code, seen = [], set()
        for r in members:
            for c in [x for x in r["callers"].split(",") if x][:2]:
                if c in seen or c.startswith("lab.") or len(code) >= 6: continue
                seen.add(c); b = caller_code(a.app_jar, c)
                if b: code.append(f"// {c}\n{b}")
        prompt = (f"Write class {cname} in package lab.droid.fill for the Android class {cls}.\n\n"
                  f"Methods to write (exact signatures):\n" + "\n".join(lines) + "\n\n"
                  f"Android's public API for {cls} (javap):\n```\n{api}\n```\n\n"
                  + (f"What the runtime already has of this class (use it, don't redo it):\n```\n{rt_has}\n```\n\n" if rt_has else
                     "The runtime has nothing else of this class: every member is a stand-in, constructors call the superclass.\n\n")
                  + ("How the app's own code calls them (javap -c):\n```\n" + "\n\n".join(code)[:24000] + "\n```\n" if code else ""))
        msgs = [{"role": "user", "content": prompt}]
        res["asked"] += len(members)
        ok = False
        for attempt in (1, 2):
            entry["attempts"] = attempt
            try:
                text = ask(prov, model, base, key, msgs, res)
            except Exception as e:   # one class failing never stops the build
                entry["error"] = f"{type(e).__name__}: {str(e)[:300]}"; break
            src = java_block(text, cname)
            problem = ""
            if not src:
                problem = f"The reply had no ```java block with class {cname}."
            else:
                bad = [f for f in FORBIDDEN if re.search(f, src)]
                if bad:
                    problem = "Not allowed here: " + ", ".join(b.replace("\\b", "").replace("\\s*", "") for b in bad) + ". Rewrite without it."
                elif not re.search(r"^\s*package\s+lab\.droid\.fill\s*;", src, re.M):
                    problem = "The file must start with: package lab.droid.fill;"
            if not problem:
                sp = os.path.join(tmp, cname + ".java"); open(sp, "w").write(src)
                cd = os.path.join(tmp, "c-" + cname); shutil.rmtree(cd, ignore_errors=True); os.makedirs(cd)
                good, err = compile_one(sp, cd, cp, a.robovm_rt)
                if good:
                    have = have_methods(cd, cname)
                    for k, r in want.items():
                        entry["members"].append({"name": r["name"], "desc": r["desc"], "filled": k in have,
                                                 "called": called.get(log_key(r), 0)})
                    stamp = (f"// AI-GENERATED by {prov} {model} on {now} for {a.app}, by ci/droid/aifill.py.\n"
                             f"// Not reviewed by a person. It fills Android members the runtime lacks; see the build's gaps.md.\n")
                    open(os.path.join(a.out, "src", cname + ".java"), "w").write(stamp + src)
                    for root, _, fs in os.walk(cd):
                        for f in fs:
                            d = os.path.join(a.out, "classes", os.path.relpath(root, cd)); os.makedirs(d, exist_ok=True)
                            shutil.copy2(os.path.join(root, f), d)
                    ok = True; break
                problem = "It didn't compile (javac -source 8 against MobiVM's library and the runtime):\n" + "\n".join(err.splitlines()[:60])
            entry["error"] = problem.splitlines()[0]
            if attempt == 1:
                msgs = msgs + [{"role": "assistant", "content": text if src is None else "```java\n" + src + "```"},
                               {"role": "user", "content": problem + "\nSend the whole corrected file."}]
        if ok:
            entry["error"] = ""
    shutil.rmtree(tmp, ignore_errors=True)
    res["filled"] = sum(1 for c in res["classes"] for m in c["members"] if m["filled"])
    res["status"] = "ok" if res["filled"] else "error"
    if not res["filled"] and not res["reason"]:
        res["reason"] = next((c["error"] for c in res["classes"] if c["error"]), "no fill-in compiled")
    md = [f"AI fill-in: {res['filled']} of {res['asked']} missing Android members filled by {prov} {model} "
          f"({res['requests']} requests, {res['input_tokens']} tokens in, {res['output_tokens']} out)", "",
          "## AI fill-in (AI-generated code)", "",
          f"The parts below were written by **{prov} {model}**, not by the translator, and nobody has reviewed them. "
          "They only go into builds where the AI step is on. The source is in `ai-fill/`.", ""]
    for c in res["classes"]:
        n = sum(1 for m in c["members"] if m["filled"])
        md.append(f"- `{c['class']}`: {n} of {len(c['members']) or len(by_cls[c['class']][:a.max_members])} filled"
                  + (f" (not used: {c['error']})" if c["error"] else ""))
    finish(md)


if __name__ == "__main__":
    main()
