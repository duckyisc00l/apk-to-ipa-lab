#!/usr/bin/env python3
"""The missing-parts report, cut down to what a person may choose to share with the converter's developer.

  share.py <report dir> [out file]   writes the text (default <dir>/report-for-developer.txt)
  share.py --url <text file>         prints the GitHub "new issue" link for it
  share.py --test                    self-check

The text is gaps-feedback.txt (the block made to be sent back) with links, emails and home folders taken out, so the
run's address (it names the person's GitHub account) and their user name on the PC don't go with it, and cut to fit
a GitHub issue link. Line 1 is the issue's title, the rest its body: exactly what the apps show before anything is
sent. Nothing is sent from here: the person opens the link and presses Submit on GitHub themselves, under their own
account, so no secret or token of the developer's is needed anywhere.
"""
import os, re, sys
from urllib.parse import quote

DEVELOPER = "duckyisc00l/apk-to-ipa-lab"   # where shared reports go, also from people's own copies of the lab
CAP, PER_SECTION, URL_CAP = 3000, 15, 7500  # GitHub refuses very long links (about 8 KB)
NOTE = "Shared from APK2IPA by the person who converted this app."
MARK = "  ... (cut to fit; the full report stays with the person who converted the app)"
SCRUB = [(re.compile(r"https?://\S+"), "(link removed)"),
         (re.compile(r"[\w.+-]+@[\w-]+\.[\w.-]+"), "(email removed)"),
         (re.compile(r"(/home/|/Users/|/mnt/[a-z]/Users/)[^/\s]+", re.I), "~"),
         (re.compile(r"[A-Z]:\\Users\\[^\\\s]+", re.I), "~")]


def scrub(s):
    for rx, to in SCRUB:
        s = rx.sub(to, s)
    return s


def shorten(lines, per=PER_SECTION):
    """keep the first `per` items of each section ("name:" then indented items)"""
    out, n, extra = [], 0, 0
    def flush():
        if extra:
            out.append(f"  ... and {extra} more")
    for ln in lines:
        if ln.startswith("  "):
            m = re.match(r"  \.\.\. and (\d+) more$", ln)
            if m:
                extra += int(m.group(1))
            elif n < per:
                out.append(ln); n += 1
            else:
                extra += 1
            continue
        flush(); n, extra = 0, 0
        out.append(ln)
    flush()
    return out


def make(feedback, name=""):
    lines = [scrub(x.rstrip()) for x in feedback.strip().splitlines()]
    lines = [x for x in lines if x and x != "end"]
    m = next((re.match(r"app: ([^|]+)", x) for x in lines if x.startswith("app: ")), None)
    title = f"Missing parts: {(m.group(1).strip() if m else '') or name or 'app'}"
    body, cut = shorten(lines), False
    def text():
        return "\n".join([title, "", NOTE, "", "```text", *body, *([MARK] if cut else []), "end", "```", ""])
    while len(text()) > CAP or len(url_for(text())) > URL_CAP:
        body.pop(); cut = True
    return text()


def url_for(text):
    title, _, body = text.partition("\n")
    return f"https://github.com/{DEVELOPER}/issues/new?title={quote(title, safe='')}&body={quote(body.lstrip(), safe='')}"


def from_dir(d):
    fb = os.path.join(d, "gaps-feedback.txt")
    if os.path.exists(fb):
        return open(fb, errors="replace").read()
    md = open(os.path.join(d, "gaps.md"), errors="replace").read()   # older reports: the block in the markdown
    m = re.search(r"(APK2IPA missing-parts feedback v1.*?\nend)", md, re.S)
    return m.group(1) if m else ""


def test():
    fb = ("APK2IPA missing-parts feedback v1\napp: Demo | package org.demo | version 1 | sdk 21-34\n"
          "converter: abc | 2026-12-30 | https://github.com/alice/apk-to-ipa-lab/actions/runs/1\n"
          "summary: 3 parts\nerrors:\n  java.io.IOException at /home/alice/x and C:\\Users\\Bob\\y mail bob@x.org x1\n"
          "reached-not-called:\n" + "".join(f"  android.Foo.m{i}()\n" for i in range(400)) + "  ... and 9 more\nend\n")
    t = make(fb)
    assert t.startswith("Missing parts: Demo\n"), t[:40]
    for bad in ("alice", "Bob", "bob@", "https://github.com/alice"):
        assert bad not in t, bad
    assert "android.Foo.m14()" in t and "android.Foo.m15()" not in t and "... and 394 more" in t, t
    assert len(url_for(t)) <= URL_CAP and url_for(t).startswith("https://github.com/duckyisc00l/apk-to-ipa-lab/issues/new?title=Missing%20parts%3A%20Demo&body=")
    big = fb.replace("reached-not-called:", "".join(f"s{i}:\n" + "".join(f"  x.Y{i}.z{j}()\n" for j in range(20)) for i in range(60)))
    tb = make(big)
    assert len(url_for(tb)) <= URL_CAP and "cut to fit" in tb and tb.rstrip().endswith("end\n```"), tb[-200:]
    print("share.py: ok")


if __name__ == "__main__":
    a = sys.argv[1:]
    if a[:1] == ["--test"]:
        test()
    elif a[:1] == ["--url"]:
        print(url_for(open(a[1]).read()))
    elif a:
        text = from_dir(a[0])
        if not text.strip():
            sys.exit("no report to share")
        out = a[1] if len(a) > 1 else os.path.join(a[0], "report-for-developer.txt")
        open(out, "w").write(make(text, os.environ.get("N", "")))
        print(out)
    else:
        sys.exit(__doc__)
