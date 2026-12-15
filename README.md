# apk-to-ipa-lab
Test lab for the apk-to-ipa skill. Workflows download open-source games, run the skill's checks
and conversions on GitHub Actions, and publish only summaries to `r-*` branches.
Game files are never committed to this repo.

## APK to IPA in one tap

New here? Start with the step-by-step **[TUTORIAL.md](TUTORIAL.md)**. To convert with an app instead (Windows,
Linux or iPhone), see **[APPS-TUTORIAL.md](APPS-TUTORIAL.md)**, with pictures of each step.

**Actions → apk-lab → Run workflow.** Give it an app and it hands back an unsigned IPA from that same run: the
download link sits at the top of the run's summary page, the IPA is under **Artifacts**, and it is released as
`<App>-ipa-<run>`.

- **apk:** a link to an APK, XAPK, APKM, APKS or AAB; `gh:owner/repo` (newest release APK); `fdroid:package.id`;
  `tag/file` from this repo's releases; a file in the `inbox` release; `testapp` (the Lab Check app, a known-good
  check); or blank for the newest file in the `inbox` release (upload there from any browser, then run).
- **name:** blank uses the app's own name.

The format is read from the file, not its name. Split packages are merged into one APK (`ci/bundle/bundle.py`:
base, feature splits, every density and language, arm64 native code); an AAB becomes bundletool's universal APK;
an XAPK's OBB game data goes inside the app (`Payload/<App>.app/obb`). Native Java/Kotlin apps then run their own
code on the Android-lite runtime (`route-droid`); Cordova, Capacitor and HTML5 apps go in a web-view shell
(`route-web-fast`); other engines are detected and the run says which route handles them. No AI is involved in the
conversion. `bundle-check` proves the package handling on real split sets.

### Your own copy

Each person runs conversions on their own copy and their own Actions minutes. Fork this repo (or copy it), keep the
name `apk-to-ipa-lab`, open its **Actions** tab once and allow workflows, and it works as is: every workflow uses
its own repo's releases, and the web route borrows this lab's prebuilt shell until the copy builds its own
(`fast-shell`). Your IPAs, inbox and reports stay in your copy.

### From a script or an AI agent

`agent/apk2ipa.py` starts a conversion, waits, and prints JSON (standard-library Python, nothing to install). It
uses **your own** GitHub token from `GH_TOKEN`, `GITHUB_TOKEN` or `gh auth token`; nothing is stored. The token
needs Actions and Contents write access on the lab it runs.

Which lab it runs on: `--repo owner/name` (MCP: the `repo` argument), else `APK2IPA_REPO`, else **your own**
`apk-to-ipa-lab` (found from the token's account), else this original lab, which only its owner's token can run.
So an agent with your token uses your copy without being told.

```
python3 agent/apk2ipa.py convert fdroid:org.example.app --wait
python3 agent/apk2ipa.py convert ./MyGame.xapk          # a local file is uploaded to the inbox release first
python3 agent/apk2ipa.py status <run id>                # ok, ipa_url, release_url, format, engine, or why it failed
python3 agent/apk2ipa.py list
```

`agent/apk2ipa_mcp.py` is the same as an MCP server (stdio), with the tools `convert_apk`,
`get_conversion_status`, `wait_for_conversion` and `list_conversions`:

```
claude mcp add apk2ipa -e GH_TOKEN=<your token> -- python3 /path/to/apk-to-ipa-lab/agent/apk2ipa_mcp.py
# a lab under another name: add  -e APK2IPA_REPO=you/your-lab
```

Any MCP client works the same way: command `python3`, argument the script's path, `GH_TOKEN` in its environment.
An agent calls `convert_apk`, then `get_conversion_status` until `done` is true; `ipa_url` is the IPA. Each run's
`deliver` job also leaves one JSON line (a check-run annotation titled `apk2ipa-result`) for other tools to read.

## Licence

The lab is under the [MIT licence](LICENSE). A few files come from other projects and keep their own licences; they're listed in [THIRD_PARTY.md](THIRD_PARTY.md), along with what that means for the apps you convert.
