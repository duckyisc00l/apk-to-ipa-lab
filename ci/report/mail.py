#!/usr/bin/env python3
"""Email one conversion's missing-parts report (apk-lab.yml's deliver job).

  mail.py <report dir>     the dir holds gaps.md, gaps.json and gaps-feedback.txt

Gmail with an app password: MAIL_ADDR is the mailbox (sender and recipient), MAIL_PASS its app password, both from
repository secrets. Without them it says so and stops cleanly; the report stays in the run's artifact either way.
Subject: "APK2IPA missing parts: <app>", fixed so the mailbox can be searched for it. The password is never printed.
"""
import json, os, smtplib, ssl, sys
from email.message import EmailMessage

d = sys.argv[1]; e = os.environ
addr, pw = e.get("MAIL_ADDR", "").strip(), e.get("MAIL_PASS", "").replace(" ", "").strip()
if not pw or not addr:
    miss = " and ".join(x for x, v in (("REPORT_GMAIL_ADDRESS", addr), ("REPORT_GMAIL_APP_PASSWORD", pw)) if not v)
    print(f"::notice title=missing-parts email::not sent: add the repository secret{'s' if ' and ' in miss else ''} {miss} to email reports")
    sys.exit(0)
def rd(f):
    try:
        return open(os.path.join(d, f), errors="replace").read()
    except OSError:
        return ""
try:
    g = json.loads(rd("gaps.json") or "{}")
except ValueError:
    g = {}
name = e.get("N") or (g.get("app") or {}).get("name") or "app"
ipa = e.get("IPA_URL", ""); run = e.get("RUN_URL", "")
m = EmailMessage()
m["Subject"] = f"APK2IPA missing parts: {name}"
m["From"] = addr; m["To"] = addr
m["X-APK2IPA-App"] = name
head = [f"{name}: {g.get('summary', '')}", "",
        f"IPA: {ipa}" if ipa else "No IPA was made in this run.", f"Run: {run}" if run else "", "",
        "To get these parts into the translator, send the block between the lines to Claude.", "",
        "-" * 40, rd("gaps-feedback.txt").rstrip(), "-" * 40, "", "Full report:", "", rd("gaps.md")]
m.set_content("\n".join(head))
for f, sub in (("gaps.md", "markdown"), ("gaps.json", "json"), ("gaps-feedback.txt", "plain")):
    b = rd(f)
    if b:
        mt = "application" if sub == "json" else "text"
        m.add_attachment(b.encode(), maintype=mt, subtype=sub, filename=f"{name}-{f}")
try:
    with smtplib.SMTP_SSL("smtp.gmail.com", 465, context=ssl.create_default_context(), timeout=60) as s:
        s.login(addr, pw)
        s.send_message(m)
except smtplib.SMTPAuthenticationError:
    print("::warning title=missing-parts email::Gmail refused the sign-in: check REPORT_GMAIL_APP_PASSWORD is an app password for that address"); sys.exit(0)
except (smtplib.SMTPException, OSError) as x:
    print(f"::warning title=missing-parts email::not sent ({type(x).__name__}); the report is in the run's artifacts"); sys.exit(0)
print(f"::notice title=missing-parts email::sent: APK2IPA missing parts: {name}")
