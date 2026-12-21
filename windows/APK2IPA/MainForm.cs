using System.Diagnostics;

namespace Apk2Ipa;

/// <summary>The window: drop an Android app in, press Convert, get the IPA in a folder. It converts on this PC (the
/// converter's own small Linux in WSL) or online in the person's own copy of the lab on GitHub. Two pages: the main
/// one (status, convert, details, activity) and Settings (GitHub, AI fill-in, the converter on this PC) behind the cog.</summary>
public sealed class MainForm : Form
{
    readonly Converter conv = new();
    readonly Settings st = Settings.Load();
    CancellationTokenSource cts;
    Converter.State state = (Converter.State)(-1);
    string file;
    string shots; readonly HashSet<string> shot = new();
    string busyWords; int pct; string lastIpa; bool failed;

    // Main page
    readonly Btn cog = new(null, Btn.Kinds.Icon, "") { AccessibleName = "Settings" };
    readonly StatusOrb orb = new();
    readonly Info info = new() { Text = "Checking the converter…" };
    readonly Btn setup = new("Set up converter", Btn.Kinds.Secondary, "");
    readonly Btn wslOn = new("Turn on WSL", Btn.Kinds.Secondary, "");
    readonly Row setupRow;
    readonly DropZone drop = new();
    readonly TextBox name = new() { PlaceholderText = "App name (optional: blank uses the file name)" };
    readonly Segmented where = new("On this PC", "Online, in my lab");
    readonly Toggle quick = new("Quick: skip the test run (faster, shorter missing-parts report)");
    // the app or game runs as a phone in airplane mode: no network, so ones with an offline mode use it
    readonly Toggle offline = new("Offline: the app runs with no internet, as in airplane mode");
    readonly Btn convert = new("Convert", Btn.Kinds.Primary);
    readonly Detail dOut = new("", "IPAs are saved in") { Clickable = true };
    readonly Detail dConv = new("", "Converter");
    readonly Detail dLab = new("", "GitHub lab") { Clickable = true };
    readonly Detail dAi = new("", "AI fill-in") { Clickable = true };
    readonly Btn openOut = new("Open IPA folder", Btn.Kinds.Secondary, "");
    readonly TextBox log = new() { Multiline = true, ReadOnly = true, ScrollBars = ScrollBars.Vertical, WordWrap = true };

    // Settings page
    readonly Btn back = new(null, Btn.Kinds.Icon, "") { AccessibleName = "Back" };
    readonly TextBox repo = new() { PlaceholderText = "owner/apk-to-ipa-lab (blank: your own copy, found when you sign in)" };
    readonly TextBox token = new() { UseSystemPasswordChar = true, PlaceholderText = "GitHub token (repo + workflow)" };
    readonly Btn makeToken = new("Make a token on GitHub", Btn.Kinds.Secondary, "");
    readonly Btn signIn = new("Sign in", Btn.Kinds.Secondary);
    readonly Btn signOut = new("Sign out", Btn.Kinds.Secondary);
    readonly Info who = new() { Glyph = "" };
    readonly ComboBox aiProv = new() { DropDownStyle = ComboBoxStyle.DropDownList, Width = 180, FlatStyle = FlatStyle.Flat };
    readonly TextBox aiModel = new();
    readonly TextBox aiUrl = new() { PlaceholderText = "https://…/v1 (Custom only)" };
    readonly TextBox aiKey = new() { UseSystemPasswordChar = true, PlaceholderText = "AI API key" };
    readonly Toggle remember = new("Remember the key on this PC (encrypted)");
    readonly Btn keyToLab = new("Save key to my lab", Btn.Kinds.Secondary, "");
    readonly Btn keyFromLab = new("Remove it from my lab", Btn.Kinds.Secondary);
    readonly Info labKey = new() { Glyph = "" };
    readonly Info pcStatus = new() { Glyph = "" };
    readonly Btn update = new("Update translator", Btn.Kinds.Secondary, "");
    readonly Btn remove = new("Remove converter", Btn.Kinds.Secondary, "");
    readonly TextBox outDir = new();
    readonly Btn outPick = new("Change…", Btn.Kinds.Secondary);

    readonly Page main, settings;
    static readonly string[] Provs = { "Off", "Claude", "OpenAI", "Gemini", "OpenRouter", "Custom" };
    bool Online => where.Selected == 1;

    public MainForm()
    {
        Text = "APK to IPA";
        try { Icon = Icon.ExtractAssociatedIcon(Environment.ProcessPath); } catch { }
        Width = 1040; Height = 790; MinimumSize = new Size(620, 600); Font = Theme.Body;
        BackColor = Theme.Bg; ForeColor = Theme.Text;

        // ---- main page ----
        setupRow = new Row(setup, wslOn);
        var statusCard = new Card("Current status")
            .Add(orb, true).Add(new Divider(), true, 12).Add(info, true, 12).Add(setupRow, true, 10);
        var convertCard = new Card("Convert", "Turn an Android app into an iPhone app.")
            .Add(drop, true).Add(new Field(name), true, 12).Add(where, true, 12).Add(quick, true, 10).Add(offline, true, 4).Add(convert, true, 16);
        var detailsCard = new Card("Details", "Where things go and what's switched on.")
            .Add(new Divider(), true, 0).Add(dOut, true, 8).Add(dConv, true, 0).Add(dLab, true, 0).Add(dAi, true, 0).Add(new Row(openOut), true, 10);
        var logField = new Field(log, 300, 90) { Padding = new Padding(12, 10, 6, 10) };
        var activityCard = new Card("Activity", "What the converter is doing, line by line.") { Fill = true }.Add(logField, true, 12);
        activityCard.Grow = logField;
        main = new Page("APK to IPA", cog);
        main.AddLeft(statusCard, detailsCard); main.AddRight(convertCard, activityCard);
        main.OneColumn(statusCard, convertCard, detailsCard, activityCard);

        // ---- settings page ----
        aiProv.BackColor = Theme.Field; aiProv.ForeColor = Theme.Text; aiProv.Font = Theme.Body;
        var gitCard = new Card("GitHub", "Your own copy of the lab, for converting online.")
            .Add(Cap("Lab"), false, 4).Add(new Field(repo), true, 4).Add(Cap("Token"), false, 10).Add(new Field(token), true, 4)
            .Add(new Row(makeToken, signIn, signOut), true, 12).Add(who, true, 4)
            .Add(Note("The token needs the repo and workflow permissions; \"Make a token on GitHub\" opens the page with both ticked. It is kept encrypted on this PC and only sent to GitHub."), true, 10);
        var aiCard = new Card("AI fill-in", "Optional: an AI fills in the parts the translator can't.")
            .Add(Cap("Provider"), false, 4).Add(aiProv, false, 4).Add(Cap("Model"), false, 10).Add(new Field(aiModel), true, 4)
            .Add(Cap("Address (Custom only)"), false, 10).Add(new Field(aiUrl), true, 4).Add(Cap("Your API key"), false, 10).Add(new Field(aiKey), true, 4)
            .Add(remember, true, 10).Add(new Row(keyToLab, keyFromLab), true, 10).Add(labKey, true, 4)
            .Add(Note("On this PC the key goes only to the AI step of the conversion. For online conversions it has to be in your lab: \"Save key to my lab\" locks it on this PC with your lab's own key, so GitHub only ever stores the locked value (as the AI_API_KEY secret)."), true, 10);
        var pcCard = new Card("Converter on this PC", "Its own small Linux (WSL), set up once.")
            .Add(pcStatus, true, 4).Add(new Row(update, remove), true, 12)
            .Add(Note("Converting on this PC uses its own small Linux (WSL, Ubuntu 24.04, named APK2IPA) with the lab's translator and tools in it: about 1.3 GB. It doesn't touch any Linux you already have. Windows on Intel or AMD (x64) only."), true, 10);
        var outCard = new Card("Saving", "Where finished IPAs and their reports go.")
            .Add(new Row(new Field(outDir, 340), outPick), true, 4);
        settings = new Page("Settings", null, back) { Visible = false };
        settings.AddLeft(gitCard, pcCard); settings.AddRight(aiCard, outCard);
        settings.OneColumn(gitCard, aiCard, pcCard, outCard);

        Controls.Add(settings); Controls.Add(main);

        aiProv.Items.AddRange(Provs);
        LoadAi();
        outDir.Text = st.ResolvedOutDir;
        quick.Checked = st.Quick; offline.Checked = st.Offline;
        where.Selected = st.Online ? 1 : 0;
        remember.Checked = !string.IsNullOrEmpty(st.AiKeyProtected);
        aiKey.Text = st.GetKey();
        repo.Text = st.Repo ?? "";
        token.Text = st.GetToken();
        who.Text = string.IsNullOrEmpty(st.Login) ? "Not signed in" : $"Signed in as {st.Login} · lab {st.Repo}";
        aiProv.SelectedIndexChanged += (_, _) => { AiFields(); Details(); };
        aiModel.TextChanged += (_, _) => Details();
        where.Changed += (_, _) => { Buttons(); ShowStatus(); };
        outDir.TextChanged += (_, _) => Details();
        AiFields();

        drop.DragEnter += (_, e) => { bool ok = e.Data.GetDataPresent(DataFormats.FileDrop); e.Effect = ok ? DragDropEffects.Copy : DragDropEffects.None; drop.Hover(ok); };
        drop.DragLeave += (_, _) => drop.Hover(false);
        drop.DragDrop += (_, e) => { drop.Hover(false); if (e.Data.GetData(DataFormats.FileDrop) is string[] f && f.Length > 0) Pick(f[0]); };
        drop.Click += (_, _) => { if (cts == null) Browse(); };
        cog.Click += (_, _) => ShowSettings(true);
        back.Click += (_, _) => ShowSettings(false);
        dLab.Click += (_, _) => ShowSettings(true);
        dAi.Click += (_, _) => ShowSettings(true);
        dOut.Click += (_, _) => PickFolder();
        outPick.Click += (_, _) => PickFolder();
        openOut.Click += (_, _) =>
        {
            Directory.CreateDirectory(outDir.Text);
            if (lastIpa != null && File.Exists(lastIpa)) Process.Start(new ProcessStartInfo("explorer.exe", "/select,\"" + lastIpa + "\"") { UseShellExecute = true });
            else Process.Start(new ProcessStartInfo("explorer.exe", outDir.Text) { UseShellExecute = true });
        };
        setup.Click += async (_, _) => { ShowSettings(false); await Busy("Setting up", async ct => { await conv.SetUpAsync(ct); }); };
        update.Click += async (_, _) => { ShowSettings(false); await Busy("Updating", async ct => { await conv.UpdateAsync(ct); }); };
        remove.Click += async (_, _) =>
        {
            if (MessageBox.Show(this, "Delete the converter's Linux (APK2IPA) and everything in it? Your IPAs stay where they are.", "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
                await Busy("Removing", async _ => { await conv.RemoveAsync(); });
        };
        wslOn.Click += (_, _) =>
        {
            if (Converter.TurnOnWsl())
                MessageBox.Show(this, "WSL is being turned on. Restart Windows, then open this app again and press Set up converter.", "APK to IPA");
            else
                MessageBox.Show(this, "WSL wasn't turned on (the administrator prompt was declined, or Windows refused). You can also run \"wsl --install\" in an administrator terminal.", "APK to IPA");
        };
        makeToken.Click += (_, _) => Process.Start(new ProcessStartInfo(GitHubLab.TokenPage) { UseShellExecute = true });
        signIn.Click += async (_, _) => await SignIn();
        signOut.Click += (_, _) => { st.SetToken(null); st.Login = null; token.Text = ""; who.Text = "Not signed in"; labKey.Text = ""; SaveSettings(); Details(); ShowStatus(); };
        keyToLab.Click += async (_, _) => await LabKey(save: true);
        keyFromLab.Click += async (_, _) => await LabKey(save: false);
        convert.Click += async (_, _) => { if (cts != null) cts.Cancel(); else await Convert(); };
        FormClosing += (_, _) => SaveSettings();

        conv.Line += Log;
        conv.Progress += (p, s) => Ui(() => Prog(p, s));
        Details(); Buttons(); ShowStatus();
        Shown += async (_, _) =>
        {
            await RefreshState();
            string demo = Environment.GetEnvironmentVariable("APK2IPA_DEMO");
            if (!string.IsNullOrEmpty(demo)) await Demo(demo, Environment.GetEnvironmentVariable("APK2IPA_SHOTS") ?? "shots");
        };
    }

    protected override void OnHandleCreated(EventArgs e) { base.OnHandleCreated(e); Theme.TitleBar(Handle); }

    static Label Cap(string t) => new() { Text = t, AutoSize = true, Font = Theme.Small, ForeColor = Theme.Sub };
    static Label Note(string t) => new() { Text = t, AutoSize = true, Font = Theme.Small, ForeColor = Theme.Sub };
    void Ui(Action a) { if (IsDisposed) return; if (InvokeRequired) BeginInvoke(a); else a(); }
    void Log(string s) => Ui(() => log.AppendText(s + Environment.NewLine));

    void ShowSettings(bool on)
    {
        settings.Visible = on; main.Visible = !on;
        (on ? settings : main).Relayout();
    }

    void PickFolder()
    {
        using var d = new FolderBrowserDialog { SelectedPath = outDir.Text };
        if (d.ShowDialog(this) == DialogResult.OK) outDir.Text = d.SelectedPath;
    }

    /// <summary>Progress from the converter or the online run: the ring fills and the line under it says the step.</summary>
    void Prog(int p, string s)
    {
        pct = Math.Clamp(p, 0, 100);
        if (!string.IsNullOrEmpty(s)) info.Text = s;
        ShowStatus();
    }

    /// <summary>The big status light and its line, from what's going on now.</summary>
    void ShowStatus()
    {
        if (cts != null) { orb.Show(StatusOrb.Looks.Busy, busyWords ?? "Working", pct); return; }
        if (failed) { orb.Show(StatusOrb.Looks.Failed, "Didn't finish"); return; }
        if (lastIpa != null) { orb.Show(StatusOrb.Looks.Done, "Done"); info.Text = "Saved " + Path.GetFileName(lastIpa) + " (unsigned: install it with SideStore, AltStore, LiveContainer or TrollStore)"; return; }
        if (Online)
        {
            bool signed = !string.IsNullOrEmpty(st.Login);
            orb.Show(signed ? StatusOrb.Looks.Ready : StatusOrb.Looks.Needs, signed ? "Ready to convert" : "Sign in to GitHub");
            info.Text = signed ? $"Converts online in {st.Repo}" : "Converting online needs your lab: open Settings (the cog) and sign in";
            return;
        }
        switch (state)
        {
            case Converter.State.Ready: orb.Show(StatusOrb.Looks.Ready, "Ready to convert"); info.Text = "Converter ready on this PC"; break;
            case Converter.State.NotSetUp: orb.Show(StatusOrb.Looks.Needs, "Set up needed"); info.Text = "The converter needs finishing: press Set up converter"; break;
            case Converter.State.NoDistro: orb.Show(StatusOrb.Looks.Needs, "Set up needed"); info.Text = "First time: press Set up converter (downloads about 1.3 GB, once)"; break;
            case Converter.State.NoWsl: orb.Show(StatusOrb.Looks.Needs, "WSL is off"); info.Text = "Press Turn on WSL, restart Windows, then Set up converter"; break;
            default: orb.Show(StatusOrb.Looks.Checking, "Checking…"); info.Text = "Checking the converter…"; break;
        }
    }

    void Details()
    {
        dOut.Set(outDir.Text);
        dConv.Set(state switch
        {
            Converter.State.Ready => "Ready on this PC",
            Converter.State.NotSetUp or Converter.State.NoDistro => "Not set up yet",
            Converter.State.NoWsl => "Needs WSL turned on",
            _ => "Checking…",
        });
        dLab.Set(string.IsNullOrEmpty(st.Login) ? "Not signed in" : st.Repo);
        string m = aiModel.Text.Trim();
        dAi.Set(aiProv.SelectedIndex <= 0 ? "Off" : Provs[aiProv.SelectedIndex] + (m == "" ? "" : " · " + m));
    }

    void LoadAi()
    {
        string s = st.AiSpec ?? "off"; int i = 0; string model = "", url = "";
        string prov = s.Split(':')[0].ToLowerInvariant(), rest = s.Contains(':') ? s[(s.IndexOf(':') + 1)..] : "";
        switch (prov)
        {
            case "claude": case "on": i = 1; model = rest; break;
            case "openai": i = 2; model = rest; break;
            case "gemini": i = 3; model = rest; break;
            case "openrouter": i = 4; model = rest; break;
            case "custom": i = 5; int at = rest.IndexOf('@'); model = at >= 0 ? rest[..at] : rest; url = at >= 0 ? rest[(at + 1)..] : ""; break;
        }
        aiProv.SelectedIndex = i; aiModel.Text = model; aiUrl.Text = url;
    }

    void AiFields()
    {
        int i = aiProv.SelectedIndex;
        aiModel.Enabled = i > 0; aiUrl.Enabled = i == 5;
        aiModel.PlaceholderText = i == 1 ? "model (blank = Claude's default)" : "model name, from the provider's list";
    }

    /// <summary>The AI setting in the translator's own words, or null with a reason when something is missing.</summary>
    string AiSpec(out string problem)
    {
        problem = null; string m = aiModel.Text.Trim();
        switch (aiProv.SelectedIndex)
        {
            case 0: return "off";
            case 1: return m == "" ? "claude" : "claude:" + m;
            case 5:
                if (m == "" || aiUrl.Text.Trim() == "") { problem = "Custom needs a model name and the endpoint's address."; return null; }
                return $"custom:{m}@{aiUrl.Text.Trim()}";
            default:
                if (m == "") { problem = $"{Provs[aiProv.SelectedIndex]} needs a model name."; return null; }
                return Provs[aiProv.SelectedIndex].ToLowerInvariant() + ":" + m;
        }
    }

    void SaveSettings()
    {
        st.OutDir = outDir.Text; st.Quick = quick.Checked; st.Offline = offline.Checked; st.Online = Online;
        string spec = AiSpec(out _); if (spec != null) st.AiSpec = spec;
        st.SetKey(remember.Checked ? aiKey.Text.Trim() : null);
        try { st.Save(); } catch { }
    }

    void Browse()
    {
        using var d = new OpenFileDialog { Filter = "Android apps|*.apk;*.xapk;*.apkm;*.apks;*.aab|All files|*.*", Title = "Choose an Android app" };
        if (d.ShowDialog(this) == DialogResult.OK) Pick(d.FileName);
    }

    void Pick(string f)
    {
        file = f; lastIpa = null; failed = false;
        long size = 0; try { size = new FileInfo(f).Length; } catch { }
        drop.Show(Path.GetFileName(f), (size >= 1048576 ? $"{size / 1048576.0:0.0} MB  ·  " : size > 0 ? $"{Math.Max(1, size / 1024)} KB  ·  " : "") + "drop another or click to change", true);
        name.PlaceholderText = "App name (blank: " + Path.GetFileNameWithoutExtension(f) + ")";
        Buttons(); ShowStatus();
    }

    async Task RefreshState()
    {
        pcStatus.Text = "Checking the converter…";
        state = await conv.CheckAsync();
        pcStatus.Text = state switch
        {
            Converter.State.Ready => "Converter ready on this PC",
            Converter.State.NotSetUp => "Converter needs finishing: press Set up converter on the main page",
            Converter.State.NoDistro => "Not set up yet: press Set up converter on the main page",
            _ => "WSL isn't on: press Turn on WSL on the main page",
        };
        Buttons(); Details(); ShowStatus();
    }

    void Buttons()
    {
        bool idle = cts == null;
        bool needSetup = state is Converter.State.NoDistro or Converter.State.NotSetUp || conv.WslOff;
        bool needWsl = state == Converter.State.NoWsl || conv.WslOff;
        Card.Show(setup, needSetup); Card.Show(wslOn, needWsl);
        Card.Show(setupRow, (needSetup || needWsl) && idle);
        Card.Show(update, state == Converter.State.Ready);
        Card.Show(remove, state is Converter.State.Ready or Converter.State.NotSetUp);
        setup.Enabled = update.Enabled = wslOn.Enabled = remove.Enabled = signIn.Enabled = keyToLab.Enabled = keyFromLab.Enabled = idle;
        quick.Enabled = !Online && idle; offline.Enabled = idle; where.Enabled = idle; drop.Enabled = idle;
        if (idle) { convert.Kind = Btn.Kinds.Primary; convert.Text = "Convert"; convert.Enabled = file != null && (Online || state == Converter.State.Ready); }
        else { convert.Kind = Btn.Kinds.Danger; convert.Text = "Stop"; convert.Enabled = true; }
        main.Relayout(); settings.Relayout();
    }

    async Task Busy(string words, Func<CancellationToken, Task> work)
    {
        cts = new CancellationTokenSource(); busyWords = words; pct = 0; failed = false; Buttons(); ShowStatus();
        try { await work(cts.Token); }
        catch (OperationCanceledException) { Log("Stopped."); info.Text = "Stopped"; }
        catch (Exception e) { Log("Error: " + e.Message); info.Text = "Error: " + e.Message; failed = true; }
        finally { cts = null; await RefreshState(); }
    }

    GitHubLab Lab() => string.IsNullOrWhiteSpace(token.Text) ? null : new GitHubLab(token.Text.Trim(), string.IsNullOrWhiteSpace(repo.Text) ? null : repo.Text.Trim());

    async Task<GitHubLab> SignIn(bool quiet = false)
    {
        var gh = Lab();
        if (gh == null) { if (!quiet) MessageBox.Show(this, "Paste a GitHub token first (\"Make a token on GitHub\" makes one).", "APK to IPA"); return null; }
        try
        {
            who.Text = "Checking…";
            await gh.SignInAsync();
            st.SetToken(token.Text.Trim()); st.Login = gh.Login; st.Repo = gh.Repo; repo.Text = gh.Repo; SaveSettings();
            who.Text = $"Signed in as {gh.Login} · lab {gh.Repo}";
            var k = await gh.AiKeyUpdatedAsync();
            labKey.Text = k == null ? "No AI key in your lab" : $"AI key in your lab (set {k:yyyy-MM-dd})";
            Details(); ShowStatus();
            return gh;
        }
        catch (Exception e) { who.Text = "Not signed in"; if (!quiet) MessageBox.Show(this, e.Message, "APK to IPA"); else Log(e.Message); return null; }
    }

    async Task LabKey(bool save)
    {
        var gh = await SignIn();
        if (gh == null) return;
        try
        {
            if (save) { await gh.SaveAiKeyAsync(aiKey.Text); labKey.Text = $"AI key saved in {gh.Repo}"; }
            else { await gh.DeleteAiKeyAsync(); labKey.Text = $"AI key removed from {gh.Repo}"; }
        }
        catch (Exception e) { MessageBox.Show(this, e.Message, "APK to IPA"); }
    }

    async Task Convert()
    {
        string spec = AiSpec(out string problem);
        if (spec == null) { MessageBox.Show(this, problem, "APK to IPA"); return; }
        if (!Online && spec != "off" && !spec.StartsWith("custom:") && aiKey.Text.Trim() == "")
        {
            MessageBox.Show(this, "The AI fill-in needs your API key for " + Provs[aiProv.SelectedIndex] + " (Settings, the cog at the top), or set it to Off.", "APK to IPA"); return;
        }
        SaveSettings();
        log.Clear(); lastIpa = null;
        if (Online) { await ConvertOnline(spec); return; }
        Converter.Result r = null;
        await Busy("Converting", async ct => { r = await conv.ConvertAsync(file, outDir.Text, name.Text.Trim(), spec, aiKey.Text.Trim(), quick.Checked, offline.Checked, ct); });
        if (r == null) return;
        if (r.ExitCode == 0 && r.Ipa != null) Finished(r.Ipa);
        else if (r.Online != null)
        {
            if (MessageBox.Show(this, "This app can't be converted on this PC yet: " + r.Online + "\n\nSend it to your lab on GitHub to convert it online?", "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
            { where.Selected = 1; await ConvertOnline(spec); }
        }
        else if (r.ExitCode != -2)
        {
            failed = true; ShowStatus();
            info.Text = "The conversion didn't finish: the Activity box and the -log.txt file in the IPA folder say where it stopped";
        }
    }

    async Task ConvertOnline(string spec)
    {
        var gh = await SignIn();
        if (gh == null) return;
        if (spec != "off" && await gh.AiKeyUpdatedAsync() == null)
            Log($"Note: your lab {gh.Repo} has no AI key yet, so the AI fill-in will be skipped (Settings: Save key to my lab).");
        string ipa = null;
        await Busy("Converting online", async ct =>
        {
            Prog(5, "Sending " + Path.GetFileName(file) + " to " + gh.Repo);
            string sent = await gh.UploadAsync(file);
            Log($"Sent to {gh.Repo}'s inbox as {sent}");
            long id = await gh.StartAsync(sent, name.Text.Trim(), spec, offline.Checked);
            var s = await gh.StatusAsync(id);
            Log("Converting online: " + s.Url);
            var t0 = DateTime.Now; string lastJobs = null;
            while (!s.Done)
            {
                await Task.Delay(TimeSpan.FromSeconds(20), ct);
                s = await gh.StatusAsync(id);
                int mins = (int)(DateTime.Now - t0).TotalMinutes;
                Prog(Math.Min(90, 10 + mins * 3), $"Converting online ({mins} min so far; usually 5 to 30)");
                if (s.Jobs != lastJobs) { Log(s.Jobs); lastJobs = s.Jobs; }
            }
            if (!s.Ok) { Log("No IPA: " + s.Why + "\n" + s.Url); info.Text = "No IPA: " + s.Why; failed = true; return; }
            Prog(95, "Downloading the IPA");
            ipa = await gh.DownloadAsync(s.Tag, outDir.Text);
            Log("Saved " + ipa); Prog(100, "Saved");
        });
        if (ipa != null) Finished(ipa);
    }

    void Finished(string ipa)
    {
        lastIpa = ipa; failed = false; ShowStatus();
        if (shots != null) return;
        if (MessageBox.Show(this, Path.GetFileName(ipa) + " is ready (unsigned: install it with SideStore, AltStore, LiveContainer or TrollStore).\n\nOpen the folder?",
                "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
            Process.Start(new ProcessStartInfo("explorer.exe", "/select,\"" + ipa + "\"") { UseShellExecute = true });
    }

    // ---- Pictures of the window, for the README and for checking it on a Windows machine with nobody at it ----
    // APK2IPA_DEMO=<app file> APK2IPA_SHOTS=<folder>: goes through first launch, setup, choosing the app, converting
    // and done, saving a picture of the window at each, then closes. Nothing here runs unless APK2IPA_DEMO is set.
    void Shot(string n)
    {
        if (shots == null || !shot.Add(n)) return;
        Ui(() =>
        {
            Application.DoEvents(); Refresh();
            Directory.CreateDirectory(shots);
            try
            {
                using var b = new Bitmap(Width, Height);
                DrawToBitmap(b, new Rectangle(0, 0, Width, Height));
                b.Save(Path.Combine(shots, n + ".png"), System.Drawing.Imaging.ImageFormat.Png);
            }
            catch (Exception e) { Log("picture " + n + ": " + e.Message); }
            try
            {   // the real screen too, title bar and all, where this machine has one
                using var b = new Bitmap(Width, Height);
                using (var g = Graphics.FromImage(b)) g.CopyFromScreen(Location, Point.Empty, Size);
                b.Save(Path.Combine(shots, n + "-screen.png"), System.Drawing.Imaging.ImageFormat.Png);
            }
            catch (Exception e) { Log("screen picture " + n + ": " + e.Message); }
        });
    }

    async Task Demo(string app, string dir)
    {
        shots = dir; StartPosition = FormStartPosition.Manual; Location = new Point(10, 10); Activate();
        await Task.Delay(1500);
        Shot("1-first-launch");
        conv.Progress += (p, s) => Ui(() =>
        {
            if (!main.Visible) return;
            if (cts != null && file == null && p >= 50) Shot("2-setting-up");
            if (cts != null && file != null && p >= 35) Shot("5-converting");
        });
        if (state != Converter.State.Ready)
            await Busy("Setting up", async ct => { await conv.SetUpAsync(ct); });
        await Task.Delay(800); Shot("3-converter-ready");
        Pick(app); name.Text = Path.GetFileNameWithoutExtension(app); await Task.Delay(800); Shot("4-app-chosen");
        Converter.Result r = null;
        log.Clear();
        await Busy("Converting", async ct => { r = await conv.ConvertAsync(file, outDir.Text, name.Text.Trim(), "off", "", quick.Checked, offline.Checked, ct); });
        if (r?.Ipa != null) Finished(r.Ipa);
        await Task.Delay(800); Shot("6-done");
        ShowSettings(true); await Task.Delay(800); Shot("7-settings");
        Environment.ExitCode = r?.ExitCode ?? 1;
        Close();
    }
}
