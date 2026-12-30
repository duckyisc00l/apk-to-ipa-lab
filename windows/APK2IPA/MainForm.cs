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
    // progress: the clock smooths the converter's few marks into a bar that keeps moving, with time so far and left
    readonly ProgressClock clock = new();
    readonly System.Windows.Forms.Timer tick = new() { Interval = 400 };
    bool onlineRun; string stepWords;
    // when something stops: what went wrong in plain words, where its log is, and what Try again does
    Problems.Problem prob; string logFile, runUrl; Func<Task> again;

    // Main page
    readonly Btn cog = new(null, Btn.Kinds.Icon, "") { AccessibleName = "Settings" };
    readonly StatusOrb orb = new();
    readonly Info info = new() { Text = "Checking the converter…" };
    readonly Btn setup = new("Set up converter", Btn.Kinds.Secondary, "");
    readonly Btn wslOn = new("Turn on WSL", Btn.Kinds.Secondary, "");
    readonly Row setupRow;
    readonly StepBar bar = new();
    readonly ProblemBox problem = new();
    readonly Btn retry = new("Try again", Btn.Kinds.Secondary, "\uE72C");
    readonly Btn openLog = new("Open log", Btn.Kinds.Secondary, "\uE8A5");
    readonly Btn copyDetails = new("Copy details", Btn.Kinds.Secondary, "\uE8C8");
    readonly Row problemRow;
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
    readonly TextBox token = new() { UseSystemPasswordChar = true, PlaceholderText = "Fine-grained GitHub token, for your lab only" };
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
    readonly Toggle shareOn = new("Offer to share each report with the developer");   // off unless the person turns it on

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
        problemRow = new Row(retry, openLog, copyDetails);
        var statusCard = new Card("Current status")
            .Add(orb, true).Add(bar, true, 14).Add(new Divider(), true, 14).Add(info, true, 12)
            .Add(problem, true, 12).Add(problemRow, true, 10).Add(setupRow, true, 10);
        Card.Show(bar, false); Card.Show(problem, false); Card.Show(problemRow, false);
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
            .Add(Note("Use a fine-grained token that can only reach your copy of the lab. \"Make a token on GitHub\" opens the page with Actions and Contents set to Read and write: under Repository access, pick Only select repositories and choose your apk-to-ipa-lab. It is kept encrypted on this PC and only sent to GitHub."), true, 10);
        var aiCard = new Card("AI fill-in", "Optional: an AI fills in the parts the translator can't.")
            .Add(Cap("Provider"), false, 4).Add(aiProv, false, 4).Add(Cap("Model"), false, 10).Add(new Field(aiModel), true, 4)
            .Add(Cap("Address (Custom only)"), false, 10).Add(new Field(aiUrl), true, 4).Add(Cap("Your API key"), false, 10).Add(new Field(aiKey), true, 4)
            .Add(remember, true, 10).Add(new Row(keyToLab, keyFromLab), true, 10).Add(labKey, true, 4)
            .Add(Note("On this PC the key goes only to the AI step of the conversion. For online conversions it has to be in your lab: \"Save key to my lab\" locks it on this PC with your lab's own key, so GitHub only ever stores the locked value (as the AI_API_KEY secret). That button needs one more permission on your token: Secrets, Read and write."), true, 10);
        var pcCard = new Card("Converter on this PC", "Its own small Linux (WSL), set up once.")
            .Add(pcStatus, true, 4).Add(new Row(update, remove), true, 12)
            .Add(Note("Converting on this PC uses its own small Linux (WSL, Ubuntu 24.04, named APK2IPA) with the lab's translator and tools in it: about 1.3 GB. It doesn't touch any Linux you already have. Windows on Intel or AMD (x64) only."), true, 10);
        var outCard = new Card("Saving", "Where finished IPAs and their reports go.")
            .Add(new Row(new Field(outDir, 340), outPick), true, 4);
        var shareCard = new Card("Sharing reports", "Help the converter's developer fill in what's missing.")
            .Add(shareOn, true, 4)
            .Add(Note("Off unless you turn it on. When it's on, you see the report first, and sharing it opens a GitHub issue on " + ShareForm.Developer + " with it filled in, for you to submit or close. Only the report goes: no app, IPA, token, links or user names. Issues there are public."), true, 10);
        settings = new Page("Settings", null, back) { Visible = false };
        settings.AddLeft(gitCard, pcCard); settings.AddRight(aiCard, outCard, shareCard);
        settings.OneColumn(gitCard, aiCard, pcCard, outCard, shareCard);

        Controls.Add(settings); Controls.Add(main);

        aiProv.Items.AddRange(Provs);
        LoadAi();
        outDir.Text = st.ResolvedOutDir;
        quick.Checked = st.Quick; offline.Checked = st.Offline; shareOn.Checked = st.Share;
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
        setup.Click += async (_, _) => { ShowSettings(false); await SetUp(); };
        update.Click += async (_, _) =>
        {
            ShowSettings(false); again = null;
            await Busy("Updating", "setup", new[] { 20, 60, 100 }, async ct =>
            {
                Prog(20, "Getting the newest translator");
                if (await conv.UpdateAsync(ct) != 0 && !ct.IsCancellationRequested) Fail("setup");
                else Prog(100, "Translator up to date");
            });
        };
        retry.Click += async (_, _) => { if (cts == null && again != null) await again(); };
        openLog.Click += (_, _) => OpenLog();
        copyDetails.Click += (_, _) => CopyDetails();
        remove.Click += async (_, _) =>
        {
            if (MessageBox.Show(this, "Delete the converter's Linux (APK2IPA) and everything in it? Your IPAs stay where they are.", "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
                await Busy("Removing", "setup", Array.Empty<int>(), async _ => { await conv.RemoveAsync(); });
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
        conv.Steps += n => Ui(() => clock.Steps = n);
        tick.Tick += (_, _) => Tock();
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
        clock.Mark(p, s);
        if (!string.IsNullOrEmpty(s)) { info.Text = s; stepWords = s; }
        Tock();
    }

    /// <summary>A few times a second while something runs: the ring, the bar and the taskbar button move on.</summary>
    void Tock()
    {
        if (cts == null) return;
        double v = clock.Value; pct = (int)v;
        string step = clock.Steps > 0 ? $"Step {Math.Min(clock.Step, clock.Steps)} of {clock.Steps}" : clock.Step > 0 ? $"Step {clock.Step}" : "Starting";
        string time = ProgressClock.Span(clock.Elapsed) + " so far  ·  " + (onlineRun ? "online runs usually take 5 to 30 min" : clock.Left());
        bar.Show(v, step, time);
        orb.Show(StatusOrb.Looks.Busy, busyWords ?? "Working", pct);
        Taskbar.Set(IsHandleCreated ? Handle : IntPtr.Zero, Taskbar.Normal, v);
    }

    /// <summary>The big status light and its line, from what's going on now.</summary>
    void ShowStatus()
    {
        bool showProblem = failed && cts == null && prob != null;
        if (Card.Shown(problem) != showProblem) { Card.Show(problem, showProblem); Card.Show(problemRow, showProblem); }
        if (showProblem) { problem.Show(prob.Title, prob.Fix); retry.Enabled = again != null; }
        if (Card.Shown(bar) != (cts != null)) Card.Show(bar, cts != null);
        if (cts != null) { orb.Show(StatusOrb.Looks.Busy, busyWords ?? "Working", pct); return; }
        Taskbar.Set(IsHandleCreated ? Handle : IntPtr.Zero, failed ? Taskbar.Error : Taskbar.Off, 100);
        if (failed)
        {
            orb.Show(StatusOrb.Looks.Failed, "Didn't finish");
            info.Text = string.IsNullOrEmpty(stepWords) ? "Stopped before it got going" : "Stopped during: " + stepWords;
            return;
        }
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
        st.OutDir = outDir.Text; st.Quick = quick.Checked; st.Offline = offline.Checked; st.Share = shareOn.Checked; st.Online = Online;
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

    /// <summary>Runs one job with the buttons locked and the progress bar showing. kind (convert, setup or online)
    /// picks the plain-words explanation if it stops; marks are where its steps usually start, for the bar.</summary>
    async Task Busy(string words, string kind, int[] marks, Func<CancellationToken, Task> work)
    {
        cts = new CancellationTokenSource(); busyWords = words; pct = 0; failed = false; prob = null; stepWords = null;
        logFile = null; runUrl = null; conv.ClearRecent();
        clock.Start(marks); tick.Start(); Buttons(); ShowStatus(); Tock();
        try { await work(cts.Token); }
        catch (OperationCanceledException) { Log("Stopped."); stepWords = null; info.Text = "Stopped"; }
        catch (Exception e) { Log("Error: " + e.Message); Fail(kind, e.Message); }
        finally { tick.Stop(); clock.Stop(); cts = null; await RefreshState(); }
    }

    /// <summary>Marks the job as stopped by a problem, worked out from what it printed (and the error, if any).</summary>
    void Fail(string kind, string extra = null, Problems.Problem given = null)
    {
        failed = true;
        prob = given ?? Problems.Explain(log.Text + "\n" + conv.Recent + "\n" + (extra ?? ""), kind);
        ShowStatus();
    }

    async Task SetUp()
    {
        again = SetUp;
        await Busy("Setting up", "setup", new[] { 5, 25, 35, 50, 70, 80, 97, 100 }, async ct =>
        {
            if (!await conv.SetUpAsync(ct) && !ct.IsCancellationRequested) Fail("setup");
        });
    }

    void OpenLog()
    {
        try
        {
            if (runUrl != null) { Process.Start(new ProcessStartInfo(runUrl) { UseShellExecute = true }); return; }
            string f = logFile;
            if (f == null || !File.Exists(f))
            {   // no log file of its own (set up, or it stopped before the converter started): save what the Activity box shows
                Directory.CreateDirectory(Converter.DataDir);
                f = Path.Combine(Converter.DataDir, "last-activity.txt");
                File.WriteAllText(f, log.Text);
            }
            Process.Start(new ProcessStartInfo("notepad.exe", "\"" + f + "\"") { UseShellExecute = true });
        }
        catch (Exception e) { MessageBox.Show(this, "Couldn't open the log: " + e.Message, "APK to IPA"); }
    }

    void CopyDetails()
    {
        var lines = log.Lines.Where(l => l.Trim() != "").TakeLast(60);
        string text = $"APK to IPA (Windows) problem: {prob?.Title}\r\nWhat to do: {prob?.Fix}\r\n"
            + (stepWords != null ? $"Stopped during: {stepWords}\r\n" : "") + (runUrl != null ? $"Run: {runUrl}\r\n" : "")
            + "\r\nLast lines of the Activity box:\r\n" + string.Join("\r\n", lines);
        try { Clipboard.SetText(text); copyDetails.Text = "Copied"; }
        catch { copyDetails.Text = "Couldn't copy"; }
        var t = new System.Windows.Forms.Timer { Interval = 2000 };
        t.Tick += (_, _) => { copyDetails.Text = "Copy details"; t.Dispose(); };
        t.Start();
    }

    /// <summary>A GitHub problem as a message box: the plain words, then what GitHub said.</summary>
    void GitHubBox(Exception e)
    {
        var p = Problems.Explain(e.Message, "online");
        string body = p.Id == "unknown" ? e.Message : $"{p.Title}\n\nWhat to do: {p.Fix}\n\n(GitHub said: {e.Message})";
        MessageBox.Show(this, body, "APK to IPA");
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
            who.Text = $"Signed in as {gh.Login} · lab {gh.Repo}"
                + (GitHubLab.IsClassic(token.Text) ? " · this is a classic token, which reaches all your repositories: a fine-grained one (Make a token on GitHub) is safer" : "");
            var k = await gh.AiKeyUpdatedAsync();
            labKey.Text = k == null ? "No AI key in your lab" : $"AI key in your lab (set {k:yyyy-MM-dd})";
            Details(); ShowStatus();
            return gh;
        }
        catch (Exception e) { who.Text = "Not signed in"; if (!quiet) GitHubBox(e); else Log(e.Message); return null; }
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
        catch (Exception e) { GitHubBox(e); }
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
        log.Clear(); lastIpa = null; again = Convert;
        if (Online) { await ConvertOnline(spec); return; }
        var r = await ConvertHere(spec);
        if (r?.Online != null && shots == null)
        {
            if (MessageBox.Show(this, "This app can't be converted on this PC yet: " + r.Online + "\n\nSend it to your lab on GitHub to convert it online?", "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
            { where.Selected = 1; await ConvertOnline(spec); }
        }
    }

    /// <summary>Converts on this PC and shows how it went: the IPA, or what stopped it in plain words.</summary>
    async Task<Converter.Result> ConvertHere(string spec)
    {
        Converter.Result r = null;
        onlineRun = false;
        await Busy("Converting", "convert", new[] { 2, 6, 10, 35, 42, 46, 50, 95, 100 }, async ct =>
        {
            r = await conv.ConvertAsync(file, outDir.Text, name.Text.Trim(), spec, aiKey.Text.Trim(), quick.Checked, offline.Checked, ct);
        });
        if (r == null) return null;
        logFile = r.Log;
        if (r.ExitCode == 0 && r.Ipa != null) Finished(r.Ipa);
        else if (r.Online == null && r.ExitCode != -2)
            Fail("convert", null, r.Problem != null ? new Problems.Problem(r.Problem, r.Fix ?? "", "converter") : null);
        return r;
    }

    async Task ConvertOnline(string spec)
    {
        var gh = await SignIn();
        if (gh == null) return;
        if (spec != "off" && await gh.AiKeyUpdatedAsync() == null)
            Log($"Note: your lab {gh.Repo} has no AI key yet, so the AI fill-in will be skipped (Settings: Save key to my lab).");
        string ipa = null; onlineRun = true;
        await Busy("Converting online", "online", new[] { 5, 10, 90, 95, 100 }, async ct =>
        {
            Prog(5, "Sending " + Path.GetFileName(file) + " to " + gh.Repo);
            string sent = await gh.UploadAsync(file);
            Log($"Sent to {gh.Repo}'s inbox as {sent}");
            long id = await gh.StartAsync(sent, name.Text.Trim(), spec, offline.Checked);
            var s = await gh.StatusAsync(id);
            Log("Converting online: " + s.Url); runUrl = s.Url;
            var t0 = DateTime.Now; string lastJobs = null;
            while (!s.Done)
            {
                await Task.Delay(TimeSpan.FromSeconds(20), ct);
                s = await gh.StatusAsync(id);
                int mins = (int)(DateTime.Now - t0).TotalMinutes;
                Prog(Math.Min(90, 10 + mins * 3), "Converting online in " + gh.Repo);
                if (s.Jobs != lastJobs) { Log(s.Jobs); lastJobs = s.Jobs; }
            }
            if (!s.Ok) { Log("No IPA: " + s.Why + "\n" + s.Url); Fail("online", s.Why); return; }
            Prog(95, "Downloading the IPA");
            ipa = await gh.DownloadAsync(s.Tag, outDir.Text);
            Log("Saved " + ipa); Prog(100, "Saved");
        });
        onlineRun = false;
        if (ipa != null) Finished(ipa);
    }

    void Finished(string ipa)
    {
        lastIpa = ipa; failed = false; ShowStatus();
        if (shots != null) return;
        if (MessageBox.Show(this, Path.GetFileName(ipa) + " is ready (unsigned: install it with SideStore, AltStore, LiveContainer or TrollStore).\n\nOpen the folder?",
                "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
            Process.Start(new ProcessStartInfo("explorer.exe", "/select,\"" + ipa + "\"") { UseShellExecute = true });
        string rep = ShareForm.ReportFor(ipa);
        if (shareOn.Checked && rep != null) new ShareForm(File.ReadAllText(rep)).ShowDialog(this);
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
        if (state != Converter.State.Ready) await SetUp();
        await Task.Delay(800); Shot("3-converter-ready");
        Pick(app); name.Text = Path.GetFileNameWithoutExtension(app); await Task.Delay(800); Shot("4-app-chosen");
        log.Clear();
        var r = await ConvertHere("off");
        await Task.Delay(800); Shot("6-done");
        if (r?.Ipa != null && ShareForm.ReportFor(r.Ipa) is string rep)
        {   // the share window, as it shows with the switch on (nothing is opened or sent here)
            using var f = new ShareForm(File.ReadAllText(rep)) { StartPosition = FormStartPosition.Manual, Location = new Point(40, 40) };
            f.Show(this); await Task.Delay(800);
            try { using var b = new Bitmap(f.Width, f.Height); f.DrawToBitmap(b, new Rectangle(0, 0, f.Width, f.Height)); b.Save(Path.Combine(shots, "9-share.png"), System.Drawing.Imaging.ImageFormat.Png); }
            catch (Exception e) { Log("picture 9-share: " + e.Message); }
            Log($"(share check: {Path.GetFileName(rep)}, link {ShareForm.Link(File.ReadAllText(rep)).Length} characters)");
            f.Close();
        }
        // what a problem looks like: a file that isn't an Android app (a text file named .apk)
        string bad = Path.Combine(Path.GetTempPath(), "Holiday photos.apk");
        File.WriteAllText(bad, "This is a text file, not an app.");
        Pick(bad); name.Text = ""; log.Clear(); again = () => ConvertHere("off");
        var r2 = await ConvertHere("off");
        await Task.Delay(800); Shot("8-problem");
        Log($"(picture check: the made-up app {(r2?.ExitCode != 0 && prob?.Title?.Contains("isn't an Android app") == true ? "stopped with a plain explanation" : "did NOT stop as expected")}: {prob?.Title})");
        ShowSettings(true); await Task.Delay(800); Shot("7-settings");
        Environment.ExitCode = r?.ExitCode == 0 && r2?.ExitCode != 0 && prob != null && prob.Title.Contains("isn't an Android app") ? 0 : 1;
        Close();
    }
}

/// <summary>The report exactly as it would be shared with the developer (ci/report/share.py made it: line 1 the
/// title, the rest the body). Nothing goes anywhere unless they open GitHub and press Submit there themselves.</summary>
sealed class ShareForm : Form
{
    public const string Developer = "duckyisc00l/apk-to-ipa-lab";
    readonly string text;

    public static string ReportFor(string ipa)
    {
        string f = Path.Combine(Path.GetDirectoryName(ipa) ?? "", Path.GetFileNameWithoutExtension(ipa) + "-report-for-developer.txt");
        return File.Exists(f) ? f : null;
    }

    public static string Link(string text)
    {
        int nl = text.IndexOf('\n');
        string title = nl < 0 ? text : text[..nl], body = nl < 0 ? "" : text[(nl + 1)..].TrimStart();
        return $"https://github.com/{Developer}/issues/new?title={Uri.EscapeDataString(title.Trim())}&body={Uri.EscapeDataString(body)}";
    }

    public ShareForm(string text)
    {
        this.text = text;
        Text = "Share the report with the developer?"; Width = 760; Height = 600; BackColor = Theme.Bg; ForeColor = Theme.Text; Font = Theme.Body;
        StartPosition = FormStartPosition.CenterParent; MinimizeBox = false; ShowInTaskbar = false;
        var note = new Label { Dock = DockStyle.Top, Height = 64, Padding = new Padding(16, 14, 16, 0), ForeColor = Theme.Sub,
            Text = "This is all that would be shared. \"Open on GitHub\" fills in a new issue on " + Developer + " with it; read it there and press Submit, or close the page. Issues there are public and show your GitHub name." };
        var box = new TextBox { Multiline = true, ReadOnly = true, ScrollBars = ScrollBars.Both, WordWrap = false, Text = text.Replace("\r", "").Replace("\n", "\r\n") };
        var field = new Field(box, 700, 380) { Dock = DockStyle.Fill };
        var open = new Btn("Open on GitHub", Btn.Kinds.Primary); var later = new Btn("Not now", Btn.Kinds.Secondary);
        open.Click += (_, _) => { Process.Start(new ProcessStartInfo(Link(this.text)) { UseShellExecute = true }); Close(); };
        later.Click += (_, _) => Close();
        var row = new Row(open, later) { Dock = DockStyle.Bottom, Height = 76, Padding = new Padding(16, 12, 16, 8), BackColor = Theme.Bg };
        Shown += (_, _) => { box.SelectionLength = 0; open.Focus(); };   // a read-only box still selects all when it gets focus
        var mid = new Panel { Dock = DockStyle.Fill, Padding = new Padding(16, 8, 16, 0) }; mid.Controls.Add(field);
        Controls.Add(mid); Controls.Add(row); Controls.Add(note);
    }
}
