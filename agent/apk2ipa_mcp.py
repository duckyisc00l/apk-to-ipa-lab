#!/usr/bin/env python3
"""MCP server for the lab's APK to IPA converter, so an AI agent can run it as tools.

Speaks MCP over stdio (newline-delimited JSON-RPC 2.0), standard library only, and wraps agent/apk2ipa.py.
It uses the token of whoever starts it (GH_TOKEN, GITHUB_TOKEN or `gh auth token`); it stores nothing.

Add it to an MCP client, for example Claude Code:
  claude mcp add apk2ipa -e GH_TOKEN=<your token> -- python3 /path/to/apk-to-ipa-lab/agent/apk2ipa_mcp.py
or in a JSON config:
  {"mcpServers": {"apk2ipa": {"command": "python3", "args": ["/path/to/agent/apk2ipa_mcp.py"],
                               "env": {"GH_TOKEN": "<your token>"}}}}

Tools: convert_apk, get_conversion_status, wait_for_conversion, list_conversions.
"""
import json, os, sys, traceback

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import apk2ipa  # noqa: E402

PROTOCOL = "2025-06-18"
REPO_PROP = {"type": "string", "description": "owner/name of the lab to run on (default: APK2IPA_REPO, else the token owner's own apk-to-ipa-lab, else the original lab)"}
TOOLS = [
    {
        "name": "convert_apk",
        "description": ("Convert an Android app to an unsigned iPhone IPA on the lab's GitHub Actions. Takes an APK, XAPK, "
                        "APKM, APKS or AAB. Native Java/Kotlin apps run their own code on the lab's Android-lite runtime; "
                        "web apps (Cordova, Capacitor, HTML5) go in a web-view shell; other engines are detected and named. "
                        "Returns the run id at once; a build takes about 5 to 30 minutes. Pass wait=true to block until "
                        "it is done, or poll get_conversion_status."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "apk": {"type": "string", "description": "A link to the package, gh:owner/repo (newest release APK), "
                        "fdroid:package.id, tag/file in the lab repo's releases, a file name in the inbox release, "
                        "'testapp', or a local file path (uploaded to the inbox release). Empty = newest inbox file."},
                "name": {"type": "string", "description": "Short name for the IPA, letters and digits. Empty = the app's own name."},
                "detect_only": {"type": "boolean", "description": "Only report what the app is built with; build nothing.", "default": False},
                "ai": {"type": "string", "default": "off", "description": "Optional AI fill-in for Android parts the translator "
                       "lacks (native apps): off, claude, claude:<model>, openai:<model>, gemini:<model>, openrouter:<model>, "
                       "custom:<model>@<url>. Uses the lab repo's secret AI_API_KEY. The code it adds is marked AI-generated."},
                "offline": {"type": "boolean", "default": False, "description": "The converted app runs with no internet, as a phone in "
                            "airplane mode, so apps and games with an offline mode use it. Licence and sign-in checks still fail."},
                "wait": {"type": "boolean", "description": "Block until the run finishes.", "default": False},
                "timeout": {"type": "integer", "description": "Seconds to wait at most when wait=true.", "default": 3600},
                "repo": REPO_PROP,
            },
        },
    },
    {
        "name": "get_conversion_status",
        "description": "Where a conversion run stands. When done: ok, ipa_url (direct download of the unsigned IPA), "
                       "release_url, and the report (package format, engine, route), or why it failed.",
        "inputSchema": {"type": "object", "properties": {"run_id": {"type": "integer"}, "repo": REPO_PROP}, "required": ["run_id"]},
    },
    {
        "name": "wait_for_conversion",
        "description": "Block until a conversion run finishes (or the timeout passes), then return its status.",
        "inputSchema": {"type": "object", "properties": {"run_id": {"type": "integer"},
                        "timeout": {"type": "integer", "default": 3600}, "repo": REPO_PROP}, "required": ["run_id"]},
    },
    {
        "name": "get_missing_parts",
        "description": "A finished conversion's missing-parts report: what the translator could not turn into iPhone "
                       "code, what the AI fill-in did if it was on, and a feedback block to send back to Claude.",
        "inputSchema": {"type": "object", "properties": {"run_id": {"type": "integer"}, "repo": REPO_PROP}, "required": ["run_id"]},
    },
    {
        "name": "list_conversions",
        "description": "Recent conversion runs, newest first.",
        "inputSchema": {"type": "object", "properties": {"limit": {"type": "integer", "default": 10}, "repo": REPO_PROP}},
    },
]


def run_tool(name, a):
    repo = a.get("repo") or apk2ipa.default_repo()
    if name == "convert_apk":
        out = apk2ipa.convert(a.get("apk", ""), a.get("name", ""), repo, go=not a.get("detect_only", False), ai=a.get("ai", "off"),
                              offline=bool(a.get("offline", False)))
        if a.get("wait"):
            out = {**out, **apk2ipa.wait(out["run_id"], repo, int(a.get("timeout", 3600)))}
        return out
    if name == "get_conversion_status":
        return apk2ipa.status(int(a["run_id"]), repo)
    if name == "wait_for_conversion":
        return apk2ipa.wait(int(a["run_id"]), repo, int(a.get("timeout", 3600)))
    if name == "get_missing_parts":
        return apk2ipa.report(int(a["run_id"]), repo)
    if name == "list_conversions":
        return apk2ipa.recent(repo, int(a.get("limit", 10)))
    raise apk2ipa.Apk2IpaError(f"unknown tool {name}")


def handle(msg):
    mid, method, params = msg.get("id"), msg.get("method"), msg.get("params") or {}
    if method == "initialize":
        return {"protocolVersion": params.get("protocolVersion") or PROTOCOL,
                "capabilities": {"tools": {"listChanged": False}},
                "serverInfo": {"name": "apk2ipa", "version": "1.0.0"},
                "instructions": "Converts Android apps (APK/XAPK/APKM/APKS/AAB) to unsigned iPhone IPAs on GitHub Actions. "
                                "Start with convert_apk, then get_conversion_status until done; ipa_url is the result."}
    if method == "ping":
        return {}
    if method == "tools/list":
        return {"tools": TOOLS}
    if method == "tools/call":
        try:
            out = run_tool(params.get("name"), params.get("arguments") or {})
            return {"content": [{"type": "text", "text": json.dumps(out, indent=1)}], "isError": False}
        except (apk2ipa.Apk2IpaError, KeyError, ValueError) as e:
            return {"content": [{"type": "text", "text": f"Error: {e}"}], "isError": True}
    if mid is None:  # notifications (initialized, cancelled...) need no answer
        return None
    raise LookupError(method)


def main():
    for line in sys.stdin:
        line = line.strip()
        if not line:
            continue
        try:
            msg = json.loads(line)
        except ValueError:
            continue
        try:
            res = handle(msg)
            if msg.get("id") is None:
                continue
            reply = {"jsonrpc": "2.0", "id": msg["id"], "result": res}
        except LookupError as e:
            reply = {"jsonrpc": "2.0", "id": msg.get("id"), "error": {"code": -32601, "message": f"method not found: {e}"}}
        except Exception as e:  # keep serving after a bad call
            traceback.print_exc(file=sys.stderr)
            reply = {"jsonrpc": "2.0", "id": msg.get("id"), "error": {"code": -32603, "message": str(e)}}
        sys.stdout.write(json.dumps(reply) + "\n")
        sys.stdout.flush()


if __name__ == "__main__":
    main()
