# Tutorial: turn an Android app into an iPhone app with the lab

This walks you through it from nothing: your own copy of the lab, a conversion by hand, and then letting an AI
agent run conversions for you. No coding needed. It takes about 10 minutes to set up, then a few taps per app.

What you get is an **unsigned IPA**: you install it on your iPhone the same way as any sideloaded app (SideStore,
AltStore, LiveContainer, TrollStore and so on).

What converts today:

- **Native Android apps** (Java or Kotlin with normal Android screens) run their own code on the lab's
  Android-lite runtime. Simple apps work best; the run's report says which Android parts an app uses that the
  runtime doesn't have yet.
- **Web apps** (Cordova, Capacitor, HTML5) are put in an iPhone web-view shell.
- **Anything else** (Unity, Godot, GameMaker and so on) is detected, and the run tells you which of the lab's
  other routes handles it.

Package types: APK, XAPK, APKM, APKS and AAB all work, and so does a file with the wrong ending.

**Rather use an app?** [APPS-TUTORIAL.md](APPS-TUTORIAL.md) shows, with pictures, how to convert with the Windows app,
the Linux app and the APK Lab iPhone app.

---

## Part 1: Get your own copy of the lab

Your conversions run on your copy, on your own free GitHub Actions minutes.

1. Sign in to [github.com](https://github.com) (make a free account if you don't have one).
2. Open the lab: **github.com/duckyisc00l/apk-to-ipa-lab**.
3. Press **Fork** (top right), keep the name **apk-to-ipa-lab**, and press **Create fork**.
   Keep it **public**: on GitHub's free plan, public repos get Actions minutes and storage for free.
4. In your fork, open the **Actions** tab. GitHub pauses workflows on new forks, so press
   **I understand my workflows, go ahead and enable them**.

That's it. Your copy has everything it needs; its first conversion sets up its own `inbox` release.

---

## Part 2: Convert an app by hand

You can do this from a computer or from the GitHub app on your phone.

### Option A: from a link

1. In your copy, open **Actions**, then **apk-lab** in the list on the left.
2. Press **Run workflow**.
3. In **apk**, put one of these:
   - a direct download link to the app (it must download the file itself, not open a web page);
   - `fdroid:` and the app's package name, for an app on F-Droid, e.g. `fdroid:org.example.app`;
   - `gh:` and a GitHub project whose releases have an APK, e.g. `gh:owner/project`;
   - `testapp`, to convert the lab's own test app and check everything works.
4. Leave **name** empty (it uses the app's own name) and press the green **Run workflow** button.

### Option B: from a file you have

1. In your copy, open **Releases** (on the right of the main page), then the **inbox** release. If there isn't one
   yet, run Option A once with `testapp` and it will be made.
2. Press the pencil (**Edit**), drag your APK, XAPK, APKM, APKS or AAB into the box, wait for it to upload, and
   press **Update release**.
3. Run **apk-lab** as in Option A, but leave **apk** empty. It takes the newest file in the inbox.

### Getting the IPA

A conversion takes about 5 to 30 minutes. Open the run (Actions, then the top run). When it's finished:

- the top of the page says **✅ YourApp.ipa is ready** with a **Download** link;
- the IPA is also under **Artifacts** at the bottom, and on a release called `YourApp-ipa-<number>`;
- for native apps, the summary links to screenshots of the app running in an iPhone Simulator.

Then sideload it like any IPA.

### The missing-parts report

Every run also makes a **missing-parts report**: the Android parts the app used that the translator could not turn
into iPhone code yet, errors it caught, native code, Play services, and at the end a block of text to copy and send
back so those parts get added to the translator. It is under **Artifacts** as `YourApp-missing-parts` (and attached
to the release for native apps).

To get it by email too, add two repository secrets (Settings, Secrets and variables, Actions, New repository secret):

- `REPORT_GMAIL_ADDRESS`: a Gmail address that sends the reports to itself;
- `REPORT_GMAIL_APP_PASSWORD`: an [app password](https://myaccount.google.com/apppasswords) for that address
  (Google asks for 2-Step Verification first). Use a mailbox made just for this, as the password can read its mail.

Each email's subject is `APK2IPA missing parts: YourApp`. Without the secrets the report is only in the artifact.

### Optional: AI fill-in

The conversion itself uses no AI. If you want, a model of your choice can write the missing Android parts the app
called on the test run: set **ai** when you run apk-lab, and put your own API key in a repository secret named
`AI_API_KEY`. The key never goes in a log, a release or the repo, and the model gets only the list of missing parts,
Android's description of them and the app's own code that calls them.

| ai | Model | Key in `AI_API_KEY` |
|---|---|---|
| `off` | none (the default) | none |
| `claude` | Claude Opus 5.5 | an Anthropic API key |
| `claude:claude-sonnet-5-5` | any Claude model by its id | an Anthropic API key |
| `openai:<model>` | an OpenAI model | an OpenAI key |
| `gemini:<model>` | a Google Gemini model | a Gemini API key |
| `openrouter:<model>` | any model on OpenRouter | an OpenRouter key |
| `custom:<model>@<url>` | any OpenAI-style endpoint (Groq, Together, a server you run...) | that service's key |

Code the AI writes only goes into that build. It is compiled and checked (no processes, no reading the machine's
settings) before it is used, and the report marks it as AI-generated with its source in `ai-fill/`. Each run costs
whatever your provider charges for the calls; the report lists the tokens used.

### Apps with Google ads (AdMob)

An app that shows Google's ads on Android shows Google's ads on iPhone too: the converter swaps Google's Android ads
kit for Google's own iPhone ads kit. Banners, interstitials, rewarded ads, rewarded interstitials, app open ads and
Google's consent message all work. Native ads (ads drawn in the app's own layout) don't yet: they report "no ad".

Google ties every ad code to one app on one platform, so the iPhone app needs its own codes:

1. In [AdMob](https://admob.google.com), add an app, pick **iOS**, and copy its **app ID** (`ca-app-pub-...~...`).
2. Add an ad unit for each kind of ad the app shows (banner, interstitial, rewarded...) and copy each **ad unit ID**
   (`ca-app-pub-.../...`).
3. Put them in **ads** when you run apk-lab, separated by spaces:

```
app=ca-app-pub-1234567890123456~1111111111 banner=ca-app-pub-1234567890123456/2222222222 interstitial=ca-app-pub-1234567890123456/3333333333
```

To use the same codes for every run, save that line as a repository variable named `IOS_ADS` (Settings, Secrets and
variables, Actions, Variables). The kinds are `banner`, `interstitial`, `rewarded`, `rewardedinterstitial`, `appopen`
and `native`. If the app has two banners that need different codes, pair each Android unit with its iPhone unit:
`ca-app-pub-...(Android unit)=ca-app-pub-...(iPhone unit)`. Also optional: `att=ask` shows Apple's tracking prompt
before the first ad (ads earn more with it; iOS requires it to use the advertising ID), and `consent=off` skips
Google's consent message (it only shows if you set one up in AdMob, under Privacy and messaging).

With no codes, the app shows Google's test ads, which earn nothing, and the missing-parts report says so. The app's
Android codes are never used on iPhone. If the app was shrunk so that Google's ads classes lost their names, the
report says the ads can't be swapped; keeping `com.google.android.gms.ads.**` in the app's ProGuard rules fixes it.
Before you publish, check that the app's App Store privacy answers cover the ads (Google lists what its kit collects).

### Optional: offline

Turn on **offline** (the `offline` setting of apk-lab, the **Offline** switch in the Windows app and in APK Lab on
iPhone, `--offline` from a terminal) and the converted app runs as a phone in airplane mode: it sees no network, and
anything it tries to load from the internet fails the way it does on Android with no connection. Apps and games that
have an offline mode of their own then use it.

It doesn't get round anything. An app that needs its server, a sign-in, Google's licence check or Play Integrity
still won't get past that step, as on any phone with no connection.

What it covers: Android apps and games written in Java or Kotlin (their network status, connections, web pages and
Google's ads), web games (nothing from the internet loads, and the page reads as offline), and Godot and LÖVE games
(a small library added to the app stops host names resolving and connections leaving the phone). GameMaker games need
nothing: the runner they use has no network functions, so they never go online. An Android game's own native code
that opens its own connections is not covered yet.

---

## Part 3: Let an AI agent run conversions

The lab comes with two small tools in the `agent` folder:

- `apk2ipa.py`: a command you can run that starts a conversion, waits, and gives back the IPA link;
- `apk2ipa_mcp.py`: the same thing as an **MCP server**, which is how AI agents (Claude Code, Claude Desktop and
  other MCP apps) get new tools.

Both need Python 3.8 or newer and nothing else. They use **your** GitHub token, which you give them when you set
them up; they never save it anywhere.

### Step 1: make a GitHub token

1. On GitHub, open **Settings → Developer settings → Personal access tokens → Fine-grained tokens**, and press
   **Generate new token**.
2. Give it a name (like "apk2ipa") and an expiry date.
3. Under **Repository access**, choose **Only select repositories** and pick your **apk-to-ipa-lab**.
4. Under **Permissions → Repository permissions**, set:
   - **Actions:** Read and write (to start conversions);
   - **Contents:** Read and write (to upload APKs to the inbox and read the results);
   - **Checks:** Read-only (optional: adds the full report, like the package format and engine, to each result).
5. Press **Generate token** and copy it (it starts with `github_pat_`). Treat it like a password: don't post it or
   put it in a file you share.

### Step 2: get the tools

Download your copy of the lab to your computer (the green **Code** button, then **Download ZIP**, or
`git clone https://github.com/<you>/apk-to-ipa-lab`). The tools are in the `agent` folder.

### Step 3a: try it from a terminal

```
export GH_TOKEN=github_pat_...your token...
python3 agent/apk2ipa.py convert testapp --wait
```

It prints JSON. When it's done, `"ok": true` and `"ipa_url"` is the download link. Other commands:

```
python3 agent/apk2ipa.py convert fdroid:org.example.app   # start one and return straight away
python3 agent/apk2ipa.py convert ~/Downloads/game.xapk    # a file on your computer (uploaded to the inbox first)
python3 agent/apk2ipa.py status <run id>                  # where a run stands, or why it failed
python3 agent/apk2ipa.py list                             # recent conversions
```

It finds your lab by itself: it uses the account the token belongs to and looks for your `apk-to-ipa-lab`.
If you named your copy something else, add `--repo you/your-name`, or set `APK2IPA_REPO=you/your-name`.

### Step 3b: give it to an AI agent (MCP)

**Claude Code:** run this once (with your token and the real path to the file):

```
claude mcp add apk2ipa -e GH_TOKEN=github_pat_... -- python3 /full/path/to/apk-to-ipa-lab/agent/apk2ipa_mcp.py
```

**Claude Desktop and other MCP apps:** add this to the app's MCP settings file
(for Claude Desktop: Settings → Developer → Edit Config), then restart the app:

```json
{
  "mcpServers": {
    "apk2ipa": {
      "command": "python3",
      "args": ["/full/path/to/apk-to-ipa-lab/agent/apk2ipa_mcp.py"],
      "env": { "GH_TOKEN": "github_pat_..." }
    }
  }
}
```

Now just ask the agent, for example: *"Convert fdroid:org.example.app to an IPA and give me the link when it's
done."* It has four tools:

| Tool | What it does |
| --- | --- |
| `convert_apk` | starts a conversion (a link, `fdroid:`, `gh:`, an inbox file, `testapp`, or a local file); `wait: true` waits for the end |
| `get_conversion_status` | where a run stands; when done, `ipa_url` or the reason it failed |
| `wait_for_conversion` | waits for a run to finish |
| `list_conversions` | recent runs |

---

## Troubleshooting

**"Workflows aren't being run on this forked repository"**: open the Actions tab of your copy and enable them
(Part 1, step 4).

**The run fails at "Get the APK"**: the link didn't download the file. Use a direct download link, or upload the
file to the inbox (Option B). For `fdroid:`, check the package name on the app's F-Droid page.

**"the files inside are encrypted"**: an old APKMirror `.apkm` only opens in APKMirror's own installer. Get the
APK or XAPK, or a newer APKM.

**"No IPA for … yet"**: the app is built with an engine the one-tap converter doesn't build yet (the run says
which). The lab has separate routes for many of them.

**"droid / ios" failed**: the app uses Android parts the Android-lite runtime doesn't have yet. The run links its
reports (`r-droid-<App>` and `r-droid-<App>-ios` branches); the coverage list there shows what's missing.

**The IPA installs but closes at once**: open the Simulator screenshots in the run's summary to see how far it
got; that, and the report, show what to fix.

**The script says "no GitHub token"**: set `GH_TOKEN` (Part 3, step 1), or sign in with `gh auth login`.

**The script says 403 or 404**: the token can't reach your lab. Check it's for the right repository and has
Actions and Contents set to Read and write, and that it hasn't expired.

**The agent doesn't show the apk2ipa tools**: check the path to `apk2ipa_mcp.py` is the full path, that
`python3` runs in a terminal, and restart the app after changing its settings.

**"Artifact storage quota has been hit"**: this only happens on private repos. Keep your copy public, or delete
old artifacts under Actions.
