#!/usr/bin/env python3
"""Missing-parts report for one Android-lite conversion: everything the translator could not turn into working iPhone
code, in one place, with a block to copy and send back so the next version of the translator covers it.

  gaps.py <out dir>              after the Linux stages: writes <out>/gaps.md and <out>/gaps.json
  gaps.py <out dir> --add-ios    after the Mac stage: adds the iPhone build and Simulator results to both

It only reads what build.sh, aifill.py and ci/sim already wrote; any file may be missing.
"""
import collections, datetime, json, os, re, sys

LIMIT = 40   # lines per list in gaps.md (gaps.json keeps up to 300)


def rd(*p):
    f = os.path.join(*p)
    try:
        with open(f, errors="replace") as h:
            return h.read()
    except OSError:
        return ""


def counts(text, tag):
    c = collections.Counter()
    for l in text.splitlines():
        i = l.find(tag)
        if i >= 0:
            c[l[i + len(tag):].strip()[:220]] += 1
    return c


def app_info(out):
    try:
        d = json.load(open(os.path.join(out, "work", "bundle", "res.json")))
    except (OSError, ValueError):
        return {}
    m = d.get("manifest", {}); v = d.get("values", {})
    lab = m.get("label") or ""
    mm = re.match(r"@(?:\+)?string/(.+)", lab or "")
    if mm:
        lab = v.get("string", {}).get(mm.group(1), lab)
    return {"package": d.get("package", ""), "label": (lab or "").strip(), "version": m.get("versionName") or "",
            "version_code": str(m.get("versionCode") or ""), "min_sdk": str(m.get("minSdk") or ""),
            "target_sdk": str(m.get("targetSdk") or "")}


def read_tsv(f):
    rows = []
    t = rd(f).splitlines()
    if not t:
        return rows
    head = t[0].split("\t")
    for l in t[1:]:
        v = l.split("\t")
        rows.append(dict(zip(head, v + [""] * (len(head) - len(v)))))
    return rows


def md_list(text, heading):
    """the '- ' lines under one '## heading' of a markdown file"""
    out, on = [], False
    for l in text.splitlines():
        if l.startswith("## "):
            on = l[3:].strip().startswith(heading)
            continue
        if on and l.startswith("- "):
            out.append(l[2:].strip())
    return out


def linux(out, name):
    con = rd(out, "headless-console.log")
    before = rd(out, "headless-console-before.log")
    ai = {}
    try:
        ai = json.load(open(os.path.join(out, "ai-fill.json")))
    except (OSError, ValueError):
        pass
    missing = counts(con, "droid-missing: ")
    filled = counts(con, "droid-fill: ")
    crashes = counts(con, "droid-crash: ")
    miss_before = counts(before, "droid-missing: ") if before else None
    rows = read_tsv(os.path.join(out, "autostub.tsv"))
    called_keys = set(missing) | set(filled)
    def key(r):
        return r["class"] + "." + r["name"] + ("" if r["name"] == "<init>" else "()")
    reached = [r for r in rows if r.get("callers") and key(r) not in called_keys and "lab/j8" not in r.get("desc", "")]
    reached.sort(key=lambda r: (-len(r["callers"].split(",")), r["class"], r["name"]))
    cov = rd(out, "coverage.md")
    covm = re.search(r"COVERAGE: ([\d.]+)%", cov)
    compat = rd(out, "compat.md")
    jdk = [l for l in rd(out, "headless", "jdk-use.txt").splitlines() if l.strip() and l.strip() != "none"]
    gms = [l for l in rd(out, "gms.md").splitlines() if l.startswith("| ") and not l.startswith("| Feature") and not l.startswith("|---")]
    natives = sorted({os.path.basename(p) for p in _ls(os.path.join(out, "work", "dec", "lib", "arm64-v8a")) if p.endswith(".so")})
    hang = rd(out, "hang-main.txt").splitlines()[:12]
    first = ""
    ls = con.splitlines()
    for i, l in enumerate(ls):
        if "droid-crash: " in l:
            first = l[l.find("droid-crash: ") + 13:].strip()[:300]
            causes = [x.strip()[:200] for x in ls[i + 1:i + 120] if x.startswith("Caused by")]
            if causes:
                first += " | " + " | ".join(causes[-2:])
            break
    verify = md_list(rd(out, "verify.md"), "")[:LIMIT]
    g = {
        "app": dict(app_info(out), name=name),
        "when": datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%d %H:%M UTC"),
        "run": _run_url(), "commit": os.environ.get("GITHUB_SHA", "")[:10], "route": "droid (Android-lite)",
        "coverage_percent": float(covm.group(1)) if covm else None,
        "called_missing": [{"member": k, "times": n} for k, n in missing.most_common(300)],
        "called_missing_before_ai": ([{"member": k, "times": n} for k, n in miss_before.most_common(300)] if miss_before is not None else None),
        "ai_filled_called": [{"member": k, "times": n} for k, n in filled.most_common(300)],
        "reached_not_called": [{"member": key(r), "desc": r["desc"], "callers": r["callers"].split(",")} for r in reached[:300]],
        "missing_classes": md_list(cov, "Missing Android classes")[:300],
        "java_gaps": [l for l in md_list(compat, "Java calls") if not l.startswith("fixed")][:300],
        "java_used_at_run_time": jdk[:300],
        "play_services": gms,
        "native_libraries": natives,
        "native_translation": [l.rstrip() for l in rd(out, "work", "lx", "translate.txt").splitlines() if l.strip()][:120],
        "native_methods_hit": [l for l in rd(out, "native-methods.txt").splitlines() if l.strip()][:60],
        "errors_caught": [{"error": k, "times": n} for k, n in crashes.most_common(60)],
        "first_error": first,
        "hung": hang,
        "bytecode_problems": verify,
        "ai": {k: ai.get(k) for k in ("enabled", "status", "provider", "model", "reason", "filled", "asked", "requests",
                                       "input_tokens", "output_tokens")} if ai else {"enabled": False, "status": "off"},
        "ai_classes": ai.get("classes", []) if ai else [],
        "ios": None,
    }
    g["became_iphone_parts"], g["iphone_keeps_to_apple"] = roles(out)
    return g


def roles(out):
    """what the app does for the whole phone on Android: what became part of iPhone itself, and what iPhone keeps to Apple"""
    try:
        m = json.load(open(os.path.join(out, "work", "bundle", "res.json"))).get("manifest", {})
    except (OSError, ValueError):
        return [], []
    comps = m.get("components") or {}
    links = m.get("links") or []
    def svc(action):
        return any(c.get("kind") == "service" and action in (c.get("actions") or []) for c in comps.values())
    def rcv(action):
        return any(c.get("kind") == "receiver" and action in (c.get("actions") or []) for c in comps.values())
    def act(action, category=None, scheme=None):
        return any(action in (l.get("actions") or []) and (category is None or category in (l.get("categories") or []))
                   and (scheme is None or any(d.get("scheme") == scheme for d in l.get("data") or [])) for l in links)
    became, stays = [], []
    if svc("android.view.InputMethod"):
        became.append("Keyboard: an iPhone keyboard (Settings > General > Keyboard > Keyboards > Add New Keyboard). With Full Access off it "
                      "can't read the app's own settings or make sounds; iPhone uses its own keyboard for passwords and phone numbers; it "
                      "can't put pictures or stickers into a text box, open links, or draw key previews above its own area. It carries its own "
                      "copy of the app's program (about 45 MB more in the IPA), and iPhone stops a keyboard that uses much over about "
                      "70 MB of memory, so a keyboard with a big dictionary may close itself.")
    if any(c.get("kind") == "receiver" and "android.appwidget.action.APPWIDGET_UPDATE" in (c.get("actions") or []) for c in comps.values()):
        became.append("Home screen widgets: iPhone widgets (small, medium, large). They show what the app last drew, refreshed when the app "
                      "draws again or every 15 minutes; a tap opens the app at what was tapped (a button that works quietly on Android, like "
                      "'add one', opens the app too). Moving parts (lists that scroll, flipping pages, clocks that tick) show as a still "
                      "picture. Needs a Mac build (the widget part is Swift).")
    if act("android.intent.action.SEND") or act("android.intent.action.SEND_MULTIPLE"):
        became.append("Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet "
                      "closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).")
    if act("android.intent.action.MAIN", "android.intent.category.HOME"):
        stays.append("Home screen (launcher): iPhone never lets an app replace its home screen. It runs as an ordinary app.")
    if rcv("android.provider.Telephony.SMS_DELIVER") or svc("android.intent.action.RESPOND_VIA_MESSAGE"):
        stays.append("Texting app (default SMS): iPhone keeps texting to Messages. The app can't read or send texts.")
    if svc("android.telecom.InCallService") or act("android.intent.action.DIAL", scheme="tel") or svc("android.telecom.CallScreeningService"):
        stays.append("Phone (dialler, call screen): iPhone keeps calls to its own Phone app. Links to phone numbers open Phone.")
    if svc("android.accessibilityservice.AccessibilityService"):
        stays.append("Accessibility helper: iPhone doesn't let apps read or control other apps' screens.")
    if svc("android.service.notification.NotificationListenerService"):
        stays.append("Reading other apps' notifications: not allowed on iPhone.")
    if svc("android.service.wallpaper.WallpaperService"):
        stays.append("Live wallpaper: iPhone wallpapers are pictures; the app's moving wallpaper stays inside the app.")
    if rcv("android.app.action.DEVICE_ADMIN_ENABLED"):
        stays.append("Device admin: iPhone leaves device management to Apple's MDM.")
    if svc("android.service.autofill.AutofillService"):
        stays.append("Autofill service: iPhone's password autofill needs a credential provider extension, which isn't made yet.")
    if svc("android.net.VpnService"):
        stays.append("VPN: iPhone VPNs need Apple's Network Extension and its entitlement from Apple; the VPN stays off.")
    if svc("android.service.quicksettings.action.QS_TILE"):
        stays.append("Quick settings tile: iPhone's Control Center takes no tiles from this app.")
    return became, stays


def _ls(d):
    try:
        return os.listdir(d)
    except OSError:
        return []


def _run_url():
    s, r, i = (os.environ.get(k, "") for k in ("GITHUB_SERVER_URL", "GITHUB_REPOSITORY", "GITHUB_RUN_ID"))
    return f"{s}/{r}/actions/runs/{i}" if s and r and i else ""


def ios(out, g):
    def errs(f):
        """compiler errors, and a Java exception that stopped MobiVM with its first frames"""
        out_, ls = [], rd(out, f).splitlines()
        for i, l in enumerate(ls):
            if "[DEBUG]" in l or "phantom class" in l:
                continue
            if re.search(r"\bERROR\b|error:|^robovm: ", l):
                out_.append(l.strip()[:300])
            elif re.match(r"^[\w.$]+(Exception|Error)(: |$)", l):
                out_.append(l.strip()[:300])
                out_.extend("  " + x.strip()[:200] for x in ls[i + 1:i + 5] if x.lstrip().startswith("at "))
        return list(dict.fromkeys(out_))[:30]
    sim = rd(out, "sim", "sim.md")
    simissing = counts(rd(out, "sim", "sim-console.log") + rd(out, "sim", "sim-applog.log"), "droid-missing: ")
    ipa = [f for f in _ls(os.path.join(out, "ipa")) if f.endswith(".ipa")]
    g["ios"] = {"ipa_built": bool(ipa), "simulator_build_errors": errs("robovm-sim.log"), "ipa_build_errors": errs("robovm-ipa.log"),
                "simulator_summary": [l for l in sim.splitlines() if l.strip()][:15],
                "called_missing_on_simulator": [{"member": k, "times": n} for k, n in simissing.most_common(100)]}
    return g


NATIVE = re.compile(r"UnsatisfiedLinkError|java\.library\.path|LIBRARY_UNAVAILABLE|Failed to load native|load native librar|load shared librar|Could not find .lib\S*\.so")
LIB = re.compile(r"\bno ([\w.+-]+) in java\.library\.path|lib([\w.+-]+)\.so|'([\w.+-]+)'")


def verdict(g):
    """one plain line: what stopped the app, and whether that can be fixed"""
    i = g.get("ios")
    if i is not None and not i.get("ipa_built"):
        e = (i.get("simulator_build_errors") or i.get("ipa_build_errors") or ["no error text"])[0]
        return f"Stopped by: the iPhone build failed ({e[:120]}). Fixable: yes, in the translator."
    first = g.get("first_error") or ""
    gms = " ".join(g.get("play_services") or [])
    if NATIVE.search(first):
        m = LIB.search(first); lib = next((x for x in (m.groups() if m else ()) if x), "")
        return (f"Stopped by: native code{(' (' + lib + ')') if lib else ''} that the Linux test run can't load. "
                "Fixable: yes on iPhone where the native-code translation covers that library.")
    if "asked to quit" in first or "closed its first screen" in first:
        why = "it asked to quit" if "asked to quit" in first else "it kept closing its first screen"
        return f"Stopped by: the app closed itself at start ({why}). Fixable: usually, once the check that made it quit is found."
    if first:
        return f"Stopped by: an error the runtime caught ({first[:140]}). Fixable: yes, in the translator's Android runtime."
    if g.get("hung"):
        return "Stopped by: the app waited forever at start on the test run. Fixable: usually; it often waits on native code."
    if re.search(r"Play Integrity|[Ll]icen[cs]e|SafetyNet", gms):
        return "Stopped by: nothing in the translator; Google's integrity or licence check is flagged, not faked, so that check fails on iPhone. Fixable: no, by design."
    n = len(g.get("called_missing") or [])
    if n:
        return f"Stopped by: nothing; it runs, and {n} Android part{'s' if n != 1 else ''} it used still do nothing. Fixable: yes, in the translator's Android runtime."
    return "Stopped by: nothing; it ran with no errors and no missing parts on the test run."


def summary(g):
    n = len(g["called_missing"]); f = len(g["ai_filled_called"])
    bits = [f"{n} Android part{'s' if n != 1 else ''} called but not translated"]
    if g["ai"].get("enabled"):
        bits.append(f"AI {g['ai'].get('status')}: {f} filled" if g["ai"].get("status") == "ok" else f"AI {g['ai'].get('status')}")
    if g["errors_caught"]:
        bits.append(f"{sum(e['times'] for e in g['errors_caught'])} errors caught")
    if g["hung"]:
        bits.append("hung on the test run")
    if g["native_libraries"]:
        bits.append(f"{len(g['native_libraries'])} native libraries")
    if g["coverage_percent"] is not None:
        bits.append(f"{g['coverage_percent']}% of Android uses covered")
    if g["ios"] is not None:
        bits.append("IPA built" if g["ios"]["ipa_built"] else "IPA build failed")
    return "; ".join(bits)


def feedback(g):
    """compact plain text, made to be pasted back into a chat with Claude"""
    a = g["app"]; L = []
    L.append("APK2IPA missing-parts feedback v1")
    L.append(f"app: {a.get('label') or a.get('name')} | package {a.get('package') or '?'} | version {a.get('version') or '?'} | sdk {a.get('min_sdk') or '?'}-{a.get('target_sdk') or '?'}")
    L.append(f"converter: {g.get('commit') or 'local'} | {g['when']}" + (f" | {g['run']}" if g["run"] else ""))
    L.append(f"summary: {summary(g)}")
    L.append(f"verdict: {verdict(g)}")
    if g["ai"].get("enabled"):
        L.append(f"ai: {g['ai'].get('provider')} {g['ai'].get('model')} {g['ai'].get('status')}"
                 + (f" ({g['ai'].get('reason')})" if g["ai"].get("reason") else ""))
    def sec(title, items, n=60):
        if items:
            L.append(f"{title}:")
            L.extend("  " + s for s in items[:n])
            if len(items) > n:
                L.append(f"  ... and {len(items) - n} more")
    sec("called-missing", [f"{m['member']} x{m['times']}" for m in g["called_missing"]])
    sec("ai-filled", [f"{m['member']} x{m['times']}" for m in g["ai_filled_called"]], 40)
    sec("errors", [f"{e['error']} x{e['times']}" for e in g["errors_caught"]], 25)
    sec("hung", g["hung"], 12)
    sec("reached-not-called", [m["member"] for m in g["reached_not_called"]], 40)
    sec("missing-classes", g["missing_classes"], 30)
    sec("java", g["java_gaps"] + g["java_used_at_run_time"], 25)
    sec("native", g["native_libraries"] + g["native_methods_hit"], 25)
    sec("bytecode", g["bytecode_problems"], 15)
    sec("iphone-parts", [x.split(":")[0] for x in g.get("became_iphone_parts") or []], 10)
    sec("kept-to-apple", [x.split(":")[0] for x in g.get("iphone_keeps_to_apple") or []], 10)
    if g["ios"] is not None:
        sec("ios-build-errors", g["ios"]["simulator_build_errors"] + g["ios"]["ipa_build_errors"], 20)
        sec("ios-called-missing", [f"{m['member']} x{m['times']}" for m in g["ios"]["called_missing_on_simulator"]], 40)
    L.append("end")
    return "\n".join(L)


def render(g):
    a = g["app"]; title = a.get("label") or a.get("name") or "app"
    M = [f"# Missing parts: {title}", "", verdict(g), "",
         f"{a.get('package', '')} {a.get('version', '')}".strip() + f" · converted {g['when']}" + (f" · [run]({g['run']})" if g["run"] else ""), "",
         f"**{summary(g)}**", "",
         "These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the "
         "block at the end and send it to Claude.", ""]
    ai = g["ai"]
    if ai.get("enabled"):
        M += ["## AI fill-in", ""]
        if ai.get("status") == "ok":
            M += [f"**{ai.get('provider')} {ai.get('model')}** wrote code for {ai.get('filled')} of {ai.get('asked')} missing members. "
                  "That code is AI-generated and unreviewed, and it is only in this build (the plain no-AI conversion has none). "
                  f"Its source is in `ai-fill/`. It used {ai.get('requests')} requests, {ai.get('input_tokens')} tokens in and {ai.get('output_tokens')} out.", ""]
            for c in g["ai_classes"]:
                n = sum(1 for m in c.get("members", []) if m.get("filled"))
                M.append(f"- `{c['class']}`: {n} filled" + (f" (dropped: {c['error']})" if c.get("error") else ""))
            if g["called_missing_before_ai"] is not None:
                M += ["", f"Called but missing on the test run: {len(g['called_missing_before_ai'])} before the AI step, {len(g['called_missing'])} after."]
            M.append("")
        else:
            M += [f"Not used: {ai.get('status')}" + (f", {ai.get('reason')}" if ai.get("reason") else "") + ".", ""]
    def lst(h, items, fmt, note=""):
        if not items:
            return
        M.extend([f"## {h}", ""] + ([note, ""] if note else []))
        M.extend("- " + fmt(i) for i in items[:LIMIT])
        if len(items) > LIMIT:
            M.append(f"- ... and {len(items) - LIMIT} more (all in gaps.json)")
        M.append("")
    lst("Phone-wide jobs that became part of iPhone", g.get("became_iphone_parts") or [], str)
    lst("Phone-wide jobs iPhone keeps to Apple", g.get("iphone_keeps_to_apple") or [], str,
        "The app keeps its other features; these jobs can't be done by any iPhone app.")
    lst("Called while running, not translated", g["called_missing"], lambda m: f"`{m['member']}` ({m['times']}x)",
        "The app really used these on the Linux test run; each one did nothing and returned an empty value.")
    lst("Filled in by AI and used", g["ai_filled_called"], lambda m: f"`{m['member']}` ({m['times']}x)")
    lst("Errors the runtime caught", g["errors_caught"], lambda e: f"{e['error']} ({e['times']}x)")
    if g["hung"]:
        M += ["## Hung on the test run", "", "```"] + g["hung"] + ["```", ""]
    lst("In the app's code but not reached on the test run", g["reached_not_called"],
        lambda m: f"`{m['member']}` from {', '.join(m['callers'][:2])}", "These are stand-ins too; they matter when a screen the test didn't open uses them.")
    lst("Android classes the runtime lacks", g["missing_classes"], str)
    lst("Java parts missing on iPhone", g["java_gaps"] + g["java_used_at_run_time"], str)
    if g["play_services"]:
        M += ["## Google Play services", "", "| Feature | On iPhone | Developer setup |", "|---|---|---|"] + g["play_services"] + [""]
    lst("Native libraries", g["native_libraries"], lambda s: f"`{s}`")
    if g["native_translation"]:
        M += ["```"] + g["native_translation"][:30] + ["```", ""]
    lst("Native methods the app hit", g["native_methods_hit"], str)
    lst("Bytecode problems", g["bytecode_problems"], str)
    i = g["ios"]
    if i is not None:
        M += ["## iPhone build", "", "IPA built." if i["ipa_built"] else "The IPA was not built.", ""]
        lst("Simulator build errors", i["simulator_build_errors"], lambda s: f"`{s}`")
        lst("IPA build errors", i["ipa_build_errors"], lambda s: f"`{s}`")
        lst("Called but missing in the Simulator", i["called_missing_on_simulator"], lambda m: f"`{m['member']}` ({m['times']}x)")
        if i["simulator_summary"]:
            M += ["Simulator:", ""] + ["    " + s for s in i["simulator_summary"]] + [""]
    M += ["## Send this back", "", "Copy everything in the box and send it to Claude to get these parts into the translator.", "",
          "```text", feedback(g), "```", ""]
    return "\n".join(M)


def main():
    out = sys.argv[1]
    name = os.environ.get("NAME", "") or os.path.basename(os.path.abspath(out))
    jf = os.path.join(out, "gaps.json")
    if "--add-ios" in sys.argv:
        try:
            g = json.load(open(jf))
        except (OSError, ValueError):
            g = linux(out, name)
        g = ios(out, g)
    else:
        g = linux(out, name)
    g["summary"] = summary(g)
    g["verdict"] = verdict(g)
    g["feedback"] = feedback(g)
    json.dump(g, open(jf, "w"), indent=1)
    open(os.path.join(out, "gaps.md"), "w").write(render(g))
    open(os.path.join(out, "gaps-feedback.txt"), "w").write(g["feedback"] + "\n")
    print("missing parts: " + g["summary"])


if __name__ == "__main__":
    main()
