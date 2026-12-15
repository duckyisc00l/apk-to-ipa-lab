# Tutorial: convert an app with the APK to IPA apps (Windows, Linux, iPhone)

There are three apps that do the converting for you, so you never have to touch GitHub's pages or a terminal
(apart from one line on Linux):

| App | Converts | Where the converting happens |
|---|---|---|
| **APK2IPA.exe** for Windows | ordinary Android apps and web apps right on your PC; games go online | your PC (inside its own small Linux), or your lab on GitHub |
| **APK to IPA** for Linux | the same as the Windows app | your PC, or your lab on GitHub |
| **APK Lab** for iPhone | everything the online converter does | your lab on GitHub (nothing is converted on the phone) |

Each one gives you an **unsigned IPA**. You install it the same way as any sideloaded app: SideStore, AltStore,
LiveContainer or TrollStore.

**What converts:** Android apps written in Java or Kotlin with normal Android screens, and web apps (Cordova,
Capacitor, HTML5). Godot, GameMaker and LÖVE games are converted online. Apps that need Google's anti-cheat or
copy protection (Play Integrity, DRM) can't work. Every conversion comes with a **missing-parts report** that says
what (if anything) didn't translate.

Jump to: [Windows](#windows) · [Linux](#linux) · [iPhone](#iphone) · [Your own lab on GitHub](#your-own-lab-on-github) · [AI fill-in](#optional-the-ai-fill-in)

---

## Windows

You need Windows 10 or 11 on an Intel or AMD PC (not an ARM laptop), and about 2 GB of free space.

### 1. Download the app

Download **APK2IPA.exe** from the [windows-app release](https://github.com/duckyisc00l/apk-to-ipa-lab/releases/tag/windows-app)
and double-click it. Nothing needs installing: it's one file.

If Windows shows *"Windows protected your PC"*, press **More info**, then **Run anyway** (the app isn't signed with
a paid certificate).

### 2. Set up the converter (once)

The app has one main screen. The **Current status** card at the top left says what it needs. The first time it says
**Set up needed**, with a **Set up converter** button under it. Press it.

![First launch: press Set up converter](docs/pictures/windows/1-first-launch.png)

It downloads a small Ubuntu Linux (about 1.3 GB) and the translator's tools into it. This takes a few minutes, and
the ring fills to show how far it has got.

![Setting up: the ring fills as the tools install](docs/pictures/windows/2-setting-up.png)

- If the button says **Turn on WSL** instead, press it, say yes to the administrator prompt, restart Windows, then
  open the app again and press **Set up converter**.
- A **"Welcome to Windows Subsystem for Linux"** window may pop up the first time. That's Windows itself; just close it.

![The WSL welcome window: close it](docs/pictures/windows/wsl-welcome-window.png)

When the light turns green and says **Ready to convert**, you're set. You never need to do this again.

![Converter ready](docs/pictures/windows/3-converter-ready.png)

### 3. Choose your app

In the **Convert** card, drag your APK (or XAPK, APKM, APKS, AAB) onto the big box, or click the box to choose it.
The name box under it is optional: it's the name the app gets on your iPhone.

![App chosen](docs/pictures/windows/4-app-chosen.png)

Leave **On this PC** picked. Your IPAs are saved in **Documents\APK2IPA** (the **Details** card shows where; click
that line to change it). Switch on **Quick** if you want it faster (it skips the test run, so the missing-parts
report is shorter).

### 4. Press Convert

Press the orange **Convert** button. The ring shows how far it has got, the line under it says the step, and the
**Activity** card shows every line: reading the app, translating its code, a test run, building for iPhone and
packing the IPA. The button turns into a red **Stop** while it works. A simple app takes about 3 to 5 minutes; the
first one takes longest.

![Converting](docs/pictures/windows/5-converting.png)

### 5. Get your IPA

When the light says **Done**, press **Open IPA folder** in the Details card. Next to the IPA is
**YourApp-missing-parts.md**, the report of anything that didn't translate.

![Done](docs/pictures/windows/6-done.png)

The app follows your PC's light or dark mode (Settings, Personalisation, Colours, "Choose your app mode"):

![Dark mode](docs/pictures/windows/6-done-dark.png)

Send the IPA to your iPhone (AirDrop from a Mac, a cloud drive, a cable, or email it to yourself), then install it
with SideStore, AltStore, LiveContainer or TrollStore.

**If the app says it can't convert this one on the PC** (a Godot, GameMaker or LÖVE game, for example), it offers to
send it to your lab on GitHub instead. Say yes, after signing in once (see [Your own lab](#your-own-lab-on-github)).

---

## Linux

You need Ubuntu, Debian, Linux Mint, Pop!_OS or another apt-based Linux on an Intel or AMD PC, and about 2 GB of
free space.

### 1. Install it with one line

Open a **Terminal**, paste this line and press Enter. It asks for your password once, for the system packages
(Java, LLVM and Python's window toolkit).

```
curl -fsSL https://raw.githubusercontent.com/duckyisc00l/apk-to-ipa-lab/main/linux/install.sh | bash
```

When it prints **done**, open **APK to IPA** from your apps menu (or type `apk2ipa` in the terminal).

To remove it later: `bash ~/.apk2ipa/lab/linux/install.sh --remove`.

### 2. Check the converter is ready

The installer already set the converter up, so the **Current status** card shows a green light and **Ready to
convert**. If it ever says **Set up needed**, press **Set up converter** under it and type your password when asked.

![First launch, before setup](docs/pictures/linux/1-first-launch.png)

![Setting up](docs/pictures/linux/2-setting-up.png)

![Converter ready](docs/pictures/linux/3-converter-ready.png)

### 3. Choose your app

In the **Convert** card, click the big box and pick your APK (or XAPK, APKM, APKS, AAB). The name is optional.
IPAs are saved in the **APK2IPA** folder in your home folder (click that line in the **Details** card to change it).

![App chosen](docs/pictures/linux/4-app-chosen.png)

### 4. Press Convert

Press the orange **Convert** button; the ring fills as it works.

![Converting](docs/pictures/linux/5-converting.png)

### 5. Get your IPA

When the light says **Done**, press **Open IPA folder**. The missing-parts report is next to it.

![Done](docs/pictures/linux/6-done.png)

It follows your desktop's light or dark style (on GNOME: Settings, Appearance, Dark):

![Dark mode](docs/pictures/linux/6-done-dark.png)

From a terminal, the same thing is: `apk2ipa --convert MyApp.apk` (add `--quick` to skip the test run).

---

## iPhone

The APK Lab app doesn't convert on the phone: it sends the app to **your own lab on GitHub**, which converts it and
sends the IPA back. So first do [Your own lab on GitHub](#your-own-lab-on-github) (about 5 minutes, once).

### 1. Install APK Lab

Download the IPA from the newest **phoneapp-build** release on the lab's
[Releases page](https://github.com/duckyisc00l/apk-to-ipa-lab/releases) and install it with SideStore or
LiveContainer.

### 2. Sign in to GitHub (once)

Tap **Make a token on GitHub**. On the page that opens, keep **repo** and **workflow** ticked, scroll down, tap
**Generate token**, and copy it. Back in APK Lab, paste it and tap **Sign in**. The token stays in your iPhone's
Keychain.

![Sign in once](docs/pictures/iphone/1-sign-in.png)

If your lab isn't called apk-to-ipa-lab, tap **Which lab** and type `yourname/your-lab`.

### 3. Choose your app

Tap **Choose an Android app** and pick the file (from Files, or use **Open in APK Lab** from Safari's downloads or
the share sheet). You can also paste a link to an APK.

![Choose an Android app](docs/pictures/iphone/2-choose-app.png)

![App chosen](docs/pictures/iphone/3-app-chosen.png)

### 4. Tap Convert to iPhone app

The app shows each step while GitHub's computers do the work. It usually takes 5 to 30 minutes. You can leave the
app; it carries on and picks up where it was when you come back.

![Converting](docs/pictures/iphone/4-converting.png)

### 5. Install your IPA

When it says **Ready to install**, tap **Install with SideStore** or **Open in LiveContainer**, or **Share or save the
IPA**. It's also saved in Files > On My iPhone > APK Lab > IPAs. **What didn't translate** shows the missing-parts
report.

![Ready to install](docs/pictures/iphone/5-done.png)

---

## Your own lab on GitHub

Online converting (the iPhone app, and games from the Windows and Linux apps) runs on **your own copy** of the lab,
on your own free GitHub Actions minutes.

1. Sign in to [github.com](https://github.com) (a free account is fine).
2. Open **github.com/duckyisc00l/apk-to-ipa-lab** and press **Fork**, keep the name **apk-to-ipa-lab**, and press
   **Create fork**. Keep it public (public repos get free Actions minutes).
3. In your fork, open the **Actions** tab and press **I understand my workflows, go ahead and enable them**.
4. Make a token: in the Windows or Linux app, press the cog at the top right to open **Settings**, and press
   **Make a token on GitHub**
   (on iPhone, the sign-in screen has the same button). Keep **repo** and **workflow** ticked, press
   **Generate token**, copy it, paste it into **Token** and press **Sign in**.

![Settings](docs/pictures/windows/7-settings.png)

Leave **Lab** blank and the app finds your copy by itself. Then pick **Online, in my lab** in the Convert card
whenever you want to convert online.

---

## Optional: the AI fill-in

The converter doesn't use AI. If you want, it can ask an AI to write the few Android parts the translator doesn't
have yet for an app. It's **off** unless you add your own API key, and you pay your AI provider for what it uses.

1. In **Settings** (the cog), paste your API key into **Your API key** in the **AI fill-in** card.
   - For converting on your PC, switch on **Remember the key on this PC**. On Windows it's kept encrypted for your Windows
     account; on Linux it goes in your keyring. It's only ever handed to the AI step.
   - For converting online (and the iPhone app), press **Save key to my lab**. It's locked with your lab's
     own key before it leaves your PC, and GitHub keeps it as the **AI_API_KEY** secret.
2. In the same card, set **Provider** to Claude, OpenAI, Gemini, OpenRouter or Custom, and type the model name
   (Claude can be left blank for its default).

The missing-parts report then says what the AI filled in.

---

## When something goes wrong

- **Every conversion writes a log**: `YourApp-log.txt` next to the IPA. The last lines say where it stopped.
- **Windows: "WSL isn't on"**: press **Turn on WSL**, restart Windows, then **Set up converter**.
- **The app installs but closes straight away on the iPhone**: open the missing-parts report; it lists the Android
  parts the app needed that the translator doesn't have yet.
- **Get the newest translator**: **Settings** (the cog), **Converter on this PC**, **Update translator**.
