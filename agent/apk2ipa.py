#!/usr/bin/env python3
"""apk2ipa: run the lab's APK to IPA converter (the apk-lab workflow) from a terminal, a script or an AI agent.

Everything it prints is JSON. It uses YOUR GitHub token, read from GH_TOKEN or GITHUB_TOKEN, or from `gh auth token`;
nothing is stored. The token needs Actions (write) and Contents (write) on the lab repo, which is what running a
workflow and uploading an APK to the inbox release take.

  apk2ipa.py convert <apk> [--name N] [--ai SPEC] [--offline] [--wait] [--timeout SECONDS]
      <apk> is a link to an APK/XAPK/APKM/APKS/AAB, gh:owner/repo, fdroid:package.id, tag/file, a file already in
      the inbox release, testapp, or a LOCAL file path (it is uploaded to the inbox release first).
      --ai turns on the optional AI fill-in for parts the translator lacks (native apps): off (default), claude,
      claude:<model>, openai:<model>, gemini:<model>, openrouter:<model> or custom:<model>@<url>. The key is the lab
      repo's secret AI_API_KEY; it is never passed here.
  apk2ipa.py status <run id>        where a run stands; once it is done, the IPA link and the build report
  apk2ipa.py report <run id>        the missing-parts report: what didn't translate, and the block to send back
  apk2ipa.py wait <run id> [--timeout SECONDS]
  apk2ipa.py list [--limit N]       recent conversions

Which lab: --repo owner/name, else APK2IPA_REPO, else your own copy named apk-to-ipa-lab (a fork or a copy made from
it), else the original duckyisc00l/apk-to-ipa-lab, which only its owner's token can run. Python 3.8+, standard library only.
"""
import argparse, calendar, io, json, os, re, subprocess, sys, time, urllib.error, urllib.parse, urllib.request, zipfile

API = "https://api.github.com"
WORKFLOW = "apk-lab.yml"
UPSTREAM = "duckyisc00l/apk-to-ipa-lab"
DEFAULT_REPO = None  # worked out on first use: see default_repo()


class Apk2IpaError(Exception):
    pass


def token():
    t = os.environ.get("GH_TOKEN") or os.environ.get("GITHUB_TOKEN")
    if not t:
        try:
            t = subprocess.run(["gh", "auth", "token"], capture_output=True, text=True, timeout=20).stdout.strip()
        except (OSError, subprocess.SubprocessError):
            t = ""
    if not t:
        raise Apk2IpaError("no GitHub token: set GH_TOKEN (or GITHUB_TOKEN), or sign in with `gh auth login`")
    return t


def call(method, url, body=None, data=None, ctype=None, ok=(200, 201, 202, 204)):
    if not url.startswith("http"):
        url = API + url
    headers = {"Authorization": f"Bearer {token()}", "Accept": "application/vnd.github+json",
               "X-GitHub-Api-Version": "2022-11-28", "User-Agent": "apk2ipa"}
    if body is not None:
        data = json.dumps(body).encode()
        ctype = "application/json"
    if ctype:
        headers["Content-Type"] = ctype
    req = urllib.request.Request(url, data=data, method=method, headers=headers)
    try:
        with urllib.request.urlopen(req, timeout=300) as r:
            raw = r.read()
            return json.loads(raw) if raw.strip() else {}
    except urllib.error.HTTPError as e:
        if e.code in ok:
            return {}
        msg = e.read().decode("utf-8", "replace")[:500]
        raise Apk2IpaError(f"GitHub said {e.code} for {method} {url.split('?')[0]}: {msg}")


def upload(repo, path):
    """Put a local package in the inbox release; returns the asset name to convert."""
    name = re.sub(r"[^A-Za-z0-9._-]", "_", os.path.basename(path))
    try:
        rel = call("GET", f"/repos/{repo}/releases/tags/inbox")
    except Apk2IpaError:
        rel = call("POST", f"/repos/{repo}/releases", {"tag_name": "inbox", "name": "inbox", "prerelease": True,
                                                       "body": "APKs sent to the lab"})
    for a in rel.get("assets", []):
        if a["name"] == name:
            call("DELETE", f"/repos/{repo}/releases/assets/{a['id']}")
    up = rel["upload_url"].split("{")[0] + "?" + urllib.parse.urlencode({"name": name})
    with open(path, "rb") as f:
        call("POST", up, data=f.read(), ctype="application/octet-stream")
    return name


def default_repo():
    """Which lab to use: APK2IPA_REPO if set; else the token owner's own copy (a fork or a copy from the template,
    named apk-to-ipa-lab); else the original lab (which only its owner's token can run)."""
    global DEFAULT_REPO
    if DEFAULT_REPO:
        return DEFAULT_REPO
    env = os.environ.get("APK2IPA_REPO", "").strip()
    if env:
        DEFAULT_REPO = env
        return env
    try:
        me = call("GET", "/user")["login"]
        call("GET", f"/repos/{me}/apk-to-ipa-lab/actions/workflows/{WORKFLOW}")
        DEFAULT_REPO = f"{me}/apk-to-ipa-lab"
    except (Apk2IpaError, KeyError):
        DEFAULT_REPO = UPSTREAM
    return DEFAULT_REPO


def run_info(repo, run):
    return {"run_id": run["id"], "run_number": run["run_number"], "title": run.get("display_title", ""),
            "status": run["status"], "conclusion": run.get("conclusion"), "run_url": run["html_url"],
            "started": run.get("created_at")}


def convert(apk, name="", repo=None, go=True, ai="off", offline=False):
    """Start a conversion. Returns the run's id and link straight away (the build takes about 5 to 30 minutes)."""
    repo = repo or default_repo()
    uploaded = None
    if apk and os.path.isfile(os.path.expanduser(apk)):
        uploaded = upload(repo, os.path.expanduser(apk))
        apk = uploaded
    t0 = time.time()
    inputs = {"apk": apk or "", "name": name or "", "go": "true" if go else "false"}
    if ai and ai != "off":   # older copies of the lab have no ai input, so it is only sent when used
        inputs["ai"] = ai
    if offline:   # the app runs with no internet, as a phone in airplane mode (only sent when on, as with ai)
        inputs["offline"] = "true"
    r = call("POST", f"/repos/{repo}/actions/workflows/{WORKFLOW}/dispatches",
             {"ref": "main", "inputs": inputs, "return_run_details": True})
    if r.get("workflow_run_id"):
        for i in range(10):  # a brand-new run can take a few seconds to show up
            try:
                run = call("GET", f"/repos/{repo}/actions/runs/{r['workflow_run_id']}")
                break
            except Apk2IpaError:
                if i == 9:
                    return {"run_id": r["workflow_run_id"], "run_url": r.get("html_url", ""), "status": "queued"}
                time.sleep(3)
    else:  # older API: find the run we just started
        title = f"APK to IPA: {name or apk or 'newest inbox file'}"
        run = None
        for _ in range(20):
            time.sleep(3)
            runs = call("GET", f"/repos/{repo}/actions/workflows/{WORKFLOW}/runs?event=workflow_dispatch&per_page=10")["workflow_runs"]
            for x in runs:
                ts = calendar.timegm(time.strptime(x["created_at"], "%Y-%m-%dT%H:%M:%SZ"))
                if x.get("display_title") == title and ts >= t0 - 30:
                    run = x
                    break
            if run:
                break
        if not run:
            raise Apk2IpaError("the run was started but could not be found yet; try `list` in a minute")
    out = run_info(repo, run)
    if uploaded:
        out["uploaded_as"] = uploaded
    return out


def result_of(repo, jobs):
    """The deliver job's JSON line (a check-run annotation titled apk2ipa-result), or None."""
    for j in jobs:
        if j["name"] == "deliver" and j.get("conclusion"):
            try:  # needs Checks: read on a fine-grained token; without it the release lookup below still finds the IPA
                notes = call("GET", f"/repos/{repo}/check-runs/{j['id']}/annotations?per_page=50")
            except Apk2IpaError:
                return None
            for a in notes:
                if a.get("title") == "apk2ipa-result":
                    try:
                        return json.loads(a["message"])
                    except ValueError:
                        pass
    return None


def status(run_id, repo=None):
    repo = repo or default_repo()
    run = call("GET", f"/repos/{repo}/actions/runs/{int(run_id)}")
    out = run_info(repo, run)
    jobs = call("GET", f"/repos/{repo}/actions/runs/{int(run_id)}/jobs?per_page=50")["jobs"]
    out["jobs"] = [{"name": j["name"].split(" (")[0], "status": j["status"], "conclusion": j.get("conclusion"),
                    "failed_step": next((s["name"] for s in j.get("steps", []) if s.get("conclusion") == "failure"), None)}
                   for j in jobs]
    done = run["status"] == "completed"
    res = result_of(repo, jobs) if done or any(j["name"] == "deliver" and j.get("conclusion") for j in jobs) else None
    if res:
        out["result"] = res
        out["ipa_url"] = res.get("ipa_url") or None
    elif done:  # older runs: look for the release by its run number
        rels = call("GET", f"/repos/{repo}/releases?per_page=50")
        for rel in rels:
            if re.search(rf"-ipa-{run['run_number']}(-a\d+)?$", rel["tag_name"]):
                ipa = next((a["browser_download_url"] for a in rel["assets"] if a["name"].endswith(".ipa")), None)
                out["ipa_url"] = ipa
                out["result"] = {"ok": bool(ipa), "tag": rel["tag_name"], "ipa_url": ipa, "release_url": rel["html_url"]}
                break
    out["done"] = done
    out["ok"] = bool(out.get("ipa_url"))
    if done and not out["ok"]:
        failed = [j for j in out["jobs"] if j["conclusion"] == "failure"]
        if failed:
            out["why"] = "; ".join(f"{j['name']} failed at '{j['failed_step']}'" for j in failed)
        elif res and res.get("route") == "none":
            out["why"] = f"built with '{res.get('engine')}', which has no automatic route yet"
        else:
            out["why"] = "no IPA was made; open run_url for the logs"
    return out


def wait(run_id, repo=None, timeout=5400, every=30):
    repo = repo or default_repo()
    end = time.time() + timeout
    while True:
        s = status(run_id, repo)
        if s["done"] or time.time() > end:
            s["timed_out"] = not s["done"]
            return s
        time.sleep(every)


def report(run_id, repo=None):
    """The run's missing-parts report (artifact NAME-missing-parts): summary, AI result, the feedback block, the full text."""
    repo = repo or default_repo()
    arts = call("GET", f"/repos/{repo}/actions/runs/{int(run_id)}/artifacts?per_page=100").get("artifacts", [])
    art = next((x for x in arts if x["name"].endswith("-missing-parts") and not x.get("expired")), None) \
        or next((x for x in arts if x["name"] == "missing-parts" and not x.get("expired")), None)
    if not art:
        raise Apk2IpaError("no missing-parts report on this run yet (it is made at the end of the run)")
    req = urllib.request.Request(art["archive_download_url"], headers={"Authorization": f"Bearer {token()}", "User-Agent": "apk2ipa",
                                                                      "Accept": "application/vnd.github+json"})
    try:
        with urllib.request.urlopen(req, timeout=300) as r:
            z = zipfile.ZipFile(io.BytesIO(r.read()))
    except urllib.error.HTTPError as e:
        raise Apk2IpaError(f"GitHub said {e.code} when downloading the report")
    def txt(n):
        return z.read(n).decode("utf-8", "replace") if n in z.namelist() else ""
    try:
        g = json.loads(txt("gaps.json") or "{}")
    except ValueError:
        g = {}
    return {"run_id": int(run_id), "summary": g.get("summary", ""), "ai": g.get("ai", {}),
            "called_missing": g.get("called_missing", []), "feedback": txt("gaps-feedback.txt") or g.get("feedback", ""),
            "report_markdown": txt("gaps.md")}


def recent(repo=None, limit=10):
    repo = repo or default_repo()
    runs = call("GET", f"/repos/{repo}/actions/workflows/{WORKFLOW}/runs?per_page={int(limit)}")["workflow_runs"]
    return [run_info(repo, r) for r in runs]


def main(argv=None):
    p = argparse.ArgumentParser(prog="apk2ipa", description=__doc__.split("\n")[0])
    p.add_argument("--repo", default=None, help="owner/name of the lab (default: APK2IPA_REPO, else your own apk-to-ipa-lab, else the original)")
    sub = p.add_subparsers(dest="cmd", required=True)
    c = sub.add_parser("convert"); c.add_argument("apk", nargs="?", default=""); c.add_argument("--name", default="")
    c.add_argument("--detect-only", action="store_true"); c.add_argument("--wait", action="store_true")
    c.add_argument("--ai", default="off", help="AI fill-in: off, claude, claude:<model>, openai:<model>, gemini:<model>, openrouter:<model>, custom:<model>@<url>")
    c.add_argument("--offline", action="store_true", help="the app runs with no internet, as a phone in airplane mode")
    c.add_argument("--timeout", type=int, default=5400)
    s = sub.add_parser("status"); s.add_argument("run_id")
    r = sub.add_parser("report"); r.add_argument("run_id")
    w = sub.add_parser("wait"); w.add_argument("run_id"); w.add_argument("--timeout", type=int, default=5400)
    l = sub.add_parser("list"); l.add_argument("--limit", type=int, default=10)
    a = p.parse_args(argv)
    try:
        if a.cmd == "convert":
            out = convert(a.apk, a.name, a.repo, go=not a.detect_only, ai=a.ai, offline=a.offline)
            if a.wait:
                out = {**out, **wait(out["run_id"], a.repo, a.timeout)}
        elif a.cmd == "status":
            out = status(a.run_id, a.repo)
        elif a.cmd == "report":
            out = report(a.run_id, a.repo)
        elif a.cmd == "wait":
            out = wait(a.run_id, a.repo, a.timeout)
        else:
            out = recent(a.repo, a.limit)
    except Apk2IpaError as e:
        print(json.dumps({"error": str(e)}))
        return 1
    print(json.dumps(out, indent=1))
    return 0 if not isinstance(out, dict) or not out.get("done") or out.get("ok") else 2


if __name__ == "__main__":
    sys.exit(main())
