using System.Diagnostics;

namespace Apk2Ipa;

/// <summary>The window: drop an Android app in, press Convert, get the IPA in a folder. It converts on this PC (the
/// converter's own small Linux in WSL) or online in the person's own copy of the lab on GitHub.</summary>
public sealed class MainForm : Form
{
    readonly Converter conv = new();
    readonly Settings st = Settings.Load();
    CancellationTokenSource cts;
    Converter.State state;
    string file;
    readonly TabControl tabs = new() { Dock = DockStyle.Fill };
    string shots; readonly HashSet<string> shot = new();

    // Convert tab
    readonly Label drop = new()
    {
        Text = "Drop an Android app here\n(APK, XAPK, APKM, APKS or AAB)", TextAlign = ContentAlignment.MiddleCenter,
        Dock = DockStyle.Fill, BorderStyle = BorderStyle.FixedSingle, Font = new Font("Segoe UI", 11f), AllowDrop = true,
    };
    readonly Button browse = new() { Text = "Choose file…", AutoSize = true };
    readonly TextBox name = new() { PlaceholderText = "App name (optional: blank uses the file name)", Width = 300 };
    readonly RadioButton onPc = new() { Text = "On this PC", AutoSize = true, Checked = true };
    readonly RadioButton online = new() { Text = "Online, in my lab on GitHub", AutoSize = true };
    readonly TextBox outDir = new() { Width = 330 };
    readonly Button outPick = new() { Text = "Change…", AutoSize = true };
    readonly CheckBox quick = new() { Text = "Quick: skip the test run (faster, shorter missing-parts report)", AutoSize = true };
    readonly ComboBox aiProv = new() { DropDownStyle = ComboBoxStyle.DropDownList, Width = 110 };
    readonly TextBox aiModel = new() { Width = 220 };
    readonly TextBox aiUrl = new() { PlaceholderText = "https://…/v1 (Custom only)", Width = 200 };
    readonly Button convert = new() { Text = "Convert", AutoSize = true, Font = new Font("Segoe UI", 10f, FontStyle.Bold) };
    readonly Button stop = new() { Text = "Stop", AutoSize = true, Enabled = false };
    readonly Button openOut = new() { Text = "Open IPA folder", AutoSize = true };
    readonly ProgressBar bar = new() { Dock = DockStyle.Fill };
    readonly Label step = new() { AutoSize = true, Padding = new Padding(0, 6, 0, 0) };
    readonly TextBox log = new() { Multiline = true, ReadOnly = true, ScrollBars = ScrollBars.Both, Dock = DockStyle.Fill, Font = new Font("Consolas", 9f), WordWrap = false };

    // Keys and GitHub tab
    readonly TextBox repo = new() { PlaceholderText = "owner/apk-to-ipa-lab (blank: your own copy, found when you sign in)", Width = 380 };
    readonly TextBox token = new() { UseSystemPasswordChar = true, PlaceholderText = "GitHub token (repo + workflow)", Width = 380 };
    readonly Button makeToken = new() { Text = "Make a token on GitHub", AutoSize = true };
    readonly Button signIn = new() { Text = "Sign in", AutoSize = true };
    readonly Button signOut = new() { Text = "Sign out", AutoSize = true };
    readonly Label who = new() { AutoSize = true, Padding = new Padding(0, 6, 0, 0) };
    readonly TextBox aiKey = new() { UseSystemPasswordChar = true, PlaceholderText = "AI API key", Width = 380 };
    readonly CheckBox remember = new() { Text = "Remember it on this PC (encrypted for your Windows account) for converting here", AutoSize = true };
    readonly Button keyToLab = new() { Text = "Save key to my lab on GitHub", AutoSize = true };
    readonly Button keyFromLab = new() { Text = "Remove it from my lab", AutoSize = true };
    readonly Label labKey = new() { AutoSize = true, Padding = new Padding(0, 6, 0, 0) };

    // This PC tab
    readonly Label status = new() { AutoSize = true, Font = new Font("Segoe UI", 10f, FontStyle.Bold), Padding = new Padding(0, 6, 0, 0) };
    readonly Button setup = new() { Text = "Set up converter", AutoSize = true };
    readonly Button wslOn = new() { Text = "Turn on WSL", AutoSize = true };
    readonly Button update = new() { Text = "Update translator", AutoSize = true };
    readonly Button remove = new() { Text = "Remove converter", AutoSize = true };

    static readonly string[] Provs = { "Off", "Claude", "OpenAI", "Gemini", "OpenRouter", "Custom" };

    public MainForm()
    {
        Text = "APK to IPA";
        try { Icon = Icon.ExtractAssociatedIcon(Environment.ProcessPath); } catch { }
        Width = 800; Height = 780; MinimumSize = new Size(680, 620); Font = new Font("Segoe UI", 9f);

        Controls.Add(tabs);

        var t1 = Tab(tabs, "Convert");
        Row(t1, drop, 96);
        Row(t1, Flow(browse, Lbl("Name:"), name));
        Row(t1, Flow(Lbl("Convert:"), onPc, online));
        Row(t1, Flow(Lbl("Save IPAs in:"), outDir, outPick));
        Row(t1, Flow(quick));
        Row(t1, Flow(Lbl("AI fill-in:"), aiProv, aiModel, aiUrl));
        Row(t1, Flow(convert, stop, openOut, step));
        Row(t1, bar, 22);
        t1.Controls.Add(log); t1.RowStyles.Add(new RowStyle(SizeType.Percent, 100));

        var t2 = Tab(tabs, "Keys and GitHub");
        Row(t2, Head("GitHub: your own copy of the lab, for converting online and keeping your AI key there"));
        Row(t2, Flow(Lbl("Lab:"), repo));
        Row(t2, Flow(Lbl("Token:"), token));
        Row(t2, Flow(makeToken, signIn, signOut, who));
        Row(t2, Note("The token needs the repo and workflow permissions; \"Make a token on GitHub\" opens the page with both ticked. It is kept encrypted on this PC and only sent to GitHub."));
        Row(t2, Head("Your AI key (for the optional AI fill-in)"));
        Row(t2, Flow(Lbl("Key:"), aiKey));
        Row(t2, Flow(remember));
        Row(t2, Flow(keyToLab, keyFromLab, labKey));
        Row(t2, Note("On this PC the key goes only to the AI step of the conversion. For online conversions it has to be in your lab: \"Save key to my lab\" locks it on this PC with your lab's own key, so GitHub only ever stores the locked value (as the AI_API_KEY secret)."));
        t2.RowStyles.Add(new RowStyle(SizeType.Percent, 100));

        var t3 = Tab(tabs, "Converter on this PC");
        Row(t3, Flow(status));
        Row(t3, Flow(setup, wslOn, update, remove));
        Row(t3, Note("Converting on this PC uses its own small Linux (WSL, Ubuntu 24.04, named APK2IPA) with the lab's translator and tools in it: about 1.3 GB, set up once. It doesn't touch any Linux you already have. Windows on Intel or AMD (x64) only."));
        t3.RowStyles.Add(new RowStyle(SizeType.Percent, 100));

        aiProv.Items.AddRange(Provs);
        LoadAi();
        outDir.Text = st.ResolvedOutDir;
        quick.Checked = st.Quick;
        online.Checked = st.Online; onPc.Checked = !st.Online;
        remember.Checked = !string.IsNullOrEmpty(st.AiKeyProtected);
        aiKey.Text = st.GetKey();
        repo.Text = st.Repo ?? "";
        token.Text = st.GetToken();
        who.Text = string.IsNullOrEmpty(st.Login) ? "Not signed in" : $"Signed in as {st.Login} · lab {st.Repo}";
        aiProv.SelectedIndexChanged += (_, _) => AiFields();
        onPc.CheckedChanged += (_, _) => Buttons();
        AiFields();

        drop.DragEnter += (_, e) => e.Effect = e.Data.GetDataPresent(DataFormats.FileDrop) ? DragDropEffects.Copy : DragDropEffects.None;
        drop.DragDrop += (_, e) => { if (e.Data.GetData(DataFormats.FileDrop) is string[] f && f.Length > 0) Pick(f[0]); };
        drop.Click += (_, _) => Browse();
        browse.Click += (_, _) => Browse();
        outPick.Click += (_, _) => { using var d = new FolderBrowserDialog { SelectedPath = outDir.Text }; if (d.ShowDialog(this) == DialogResult.OK) outDir.Text = d.SelectedPath; };
        openOut.Click += (_, _) => { Directory.CreateDirectory(outDir.Text); Process.Start(new ProcessStartInfo("explorer.exe", outDir.Text) { UseShellExecute = true }); };
        setup.Click += async (_, _) => { tabs.SelectedIndex = 0; await Busy(async ct => { await conv.SetUpAsync(ct); }); };
        update.Click += async (_, _) => { tabs.SelectedIndex = 0; await Busy(async ct => { await conv.UpdateAsync(ct); }); };
        remove.Click += async (_, _) =>
        {
            if (MessageBox.Show(this, "Delete the converter's Linux (APK2IPA) and everything in it? Your IPAs stay where they are.", "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
                await Busy(async _ => { await conv.RemoveAsync(); });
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
        signOut.Click += (_, _) => { st.SetToken(null); st.Login = null; token.Text = ""; who.Text = "Not signed in"; labKey.Text = ""; SaveSettings(); };
        keyToLab.Click += async (_, _) => await LabKey(save: true);
        keyFromLab.Click += async (_, _) => await LabKey(save: false);
        convert.Click += async (_, _) => await Convert();
        stop.Click += (_, _) => cts?.Cancel();
        FormClosing += (_, _) => SaveSettings();

        conv.Line += Log;
        conv.Progress += (p, s) => Ui(() => { bar.Value = Math.Clamp(p, 0, 100); step.Text = s; });
        Shown += async (_, _) =>
        {
            await RefreshState(); if (state != Converter.State.Ready && !st.Online) tabs.SelectedIndex = 2;
            string demo = Environment.GetEnvironmentVariable("APK2IPA_DEMO");
            if (!string.IsNullOrEmpty(demo)) await Demo(demo, Environment.GetEnvironmentVariable("APK2IPA_SHOTS") ?? "shots");
        };
    }

    static TableLayoutPanel Tab(TabControl tabs, string title)
    {
        var page = new TabPage(title);
        var t = new TableLayoutPanel { Dock = DockStyle.Fill, ColumnCount = 1, Padding = new Padding(8) };
        page.Controls.Add(t); tabs.TabPages.Add(page); return t;
    }
    static Label Lbl(string t) => new() { Text = t, AutoSize = true, Padding = new Padding(0, 6, 0, 0) };
    static Label Head(string t) => new() { Text = t, AutoSize = true, Font = new Font("Segoe UI", 9.5f, FontStyle.Bold), Padding = new Padding(0, 10, 0, 2) };
    static Label Note(string t) => new() { Text = t, AutoSize = true, MaximumSize = new Size(720, 0), ForeColor = SystemColors.GrayText, Padding = new Padding(0, 2, 0, 4) };
    static FlowLayoutPanel Flow(params Control[] c)
    {
        var f = new FlowLayoutPanel { Dock = DockStyle.Fill, AutoSize = true, WrapContents = true, FlowDirection = FlowDirection.LeftToRight };
        f.Controls.AddRange(c); return f;
    }
    static void Row(TableLayoutPanel t, Control c, int height = 0)
    {
        t.Controls.Add(c);
        t.RowStyles.Add(height > 0 ? new RowStyle(SizeType.Absolute, height) : new RowStyle(SizeType.AutoSize));
    }
    void Ui(Action a) { if (IsDisposed) return; if (InvokeRequired) BeginInvoke(a); else a(); }
    void Log(string s) => Ui(() => log.AppendText(s + Environment.NewLine));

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
        st.OutDir = outDir.Text; st.Quick = quick.Checked; st.Online = online.Checked;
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
        file = f; drop.Text = Path.GetFileName(f) + "\n(drop another to change)";
        name.PlaceholderText = "App name (blank: " + Path.GetFileNameWithoutExtension(f) + ")";
        Buttons();
    }

    async Task RefreshState()
    {
        status.Text = "Checking the converter…"; setup.Visible = wslOn.Visible = update.Visible = remove.Visible = false;
        state = await conv.CheckAsync();
        status.Text = state switch
        {
            Converter.State.Ready => "Converter ready on this PC",
            Converter.State.NotSetUp => "Converter needs finishing: press Set up converter",
            Converter.State.NoDistro => "First time: press Set up converter (downloads about 1.3 GB, once)",
            _ => "WSL isn't on: press Turn on WSL, restart Windows, then Set up converter",
        };
        Buttons();
    }

    void Buttons()
    {
        bool idle = cts == null;
        setup.Visible = state is Converter.State.NoDistro or Converter.State.NotSetUp || conv.WslOff;
        wslOn.Visible = state == Converter.State.NoWsl || conv.WslOff;
        update.Visible = state == Converter.State.Ready;
        remove.Visible = state is Converter.State.Ready or Converter.State.NotSetUp;
        setup.Enabled = update.Enabled = wslOn.Enabled = remove.Enabled = signIn.Enabled = keyToLab.Enabled = keyFromLab.Enabled = idle;
        quick.Enabled = onPc.Checked;
        convert.Enabled = idle && file != null && (online.Checked || state == Converter.State.Ready);
        stop.Enabled = !idle;
    }

    async Task Busy(Func<CancellationToken, Task> work)
    {
        cts = new CancellationTokenSource(); Buttons(); bar.Value = 0;
        try { await work(cts.Token); }
        catch (OperationCanceledException) { Log("Stopped."); }
        catch (Exception e) { Log("Error: " + e.Message); }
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
        if (onPc.Checked && spec != "off" && !spec.StartsWith("custom:") && aiKey.Text.Trim() == "")
        {
            MessageBox.Show(this, "The AI fill-in needs your API key for " + Provs[aiProv.SelectedIndex] + " (Keys and GitHub tab), or set it to Off.", "APK to IPA"); return;
        }
        SaveSettings();
        log.Clear();
        if (online.Checked) { await ConvertOnline(spec); return; }
        Converter.Result r = null;
        await Busy(async ct => { r = await conv.ConvertAsync(file, outDir.Text, name.Text.Trim(), spec, aiKey.Text.Trim(), quick.Checked, ct); });
        if (r == null) return;
        if (r.ExitCode == 0 && r.Ipa != null) Finished(r.Ipa);
        else if (r.Online != null)
        {
            if (MessageBox.Show(this, "This app can't be converted on this PC yet: " + r.Online + "\n\nSend it to your lab on GitHub to convert it online?", "APK to IPA", MessageBoxButtons.YesNo) == DialogResult.Yes)
            { online.Checked = true; await ConvertOnline(spec); }
        }
        else if (r.ExitCode != -2)
            MessageBox.Show(this, "The conversion didn't finish. The log below, and the -log.txt file in the IPA folder, say where it stopped.", "APK to IPA");
    }

    async Task ConvertOnline(string spec)
    {
        var gh = await SignIn();
        if (gh == null) return;
        if (spec != "off" && await gh.AiKeyUpdatedAsync() == null)
            Log($"Note: your lab {gh.Repo} has no AI key yet, so the AI fill-in will be skipped (Keys and GitHub: Save key to my lab).");
        string ipa = null;
        await Busy(async ct =>
        {
            step.Text = "Sending " + Path.GetFileName(file) + " to " + gh.Repo; bar.Value = 5;
            string sent = await gh.UploadAsync(file);
            Log($"Sent to {gh.Repo}'s inbox as {sent}");
            long id = await gh.StartAsync(sent, name.Text.Trim(), spec);
            var s = await gh.StatusAsync(id);
            Log("Converting online: " + s.Url);
            var t0 = DateTime.Now; string lastJobs = null;
            while (!s.Done)
            {
                await Task.Delay(TimeSpan.FromSeconds(20), ct);
                s = await gh.StatusAsync(id);
                int mins = (int)(DateTime.Now - t0).TotalMinutes;
                step.Text = $"Converting online ({mins} min so far; usually 5 to 30)";
                bar.Value = Math.Min(90, 10 + mins * 3);
                if (s.Jobs != lastJobs) { Log(s.Jobs); lastJobs = s.Jobs; }
            }
            if (!s.Ok) { Log("No IPA: " + s.Why + "\n" + s.Url); step.Text = "No IPA"; return; }
            step.Text = "Downloading the IPA"; bar.Value = 95;
            ipa = await gh.DownloadAsync(s.Tag, outDir.Text);
            Log("Saved " + ipa); bar.Value = 100;
        });
        if (ipa != null) Finished(ipa);
    }

    void Finished(string ipa)
    {
        step.Text = "Done: " + Path.GetFileName(ipa);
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
        shots = dir; StartPosition = FormStartPosition.Manual; Location = new Point(40, 40); Activate();
        await Task.Delay(1500);
        Shot("1-first-launch");
        conv.Progress += (p, s) =>
        {
            if (tabs.SelectedIndex != 0) return;
            if (cts != null && file == null && p >= 50) Shot("2-setting-up");
            if (cts != null && file != null && p >= 35) Shot("5-converting");
        };
        if (state != Converter.State.Ready)
        {
            tabs.SelectedIndex = 0;
            await Busy(async ct => { await conv.SetUpAsync(ct); });
        }
        tabs.SelectedIndex = 2; await Task.Delay(800); Shot("3-converter-ready");
        tabs.SelectedIndex = 0; Pick(app); name.Text = Path.GetFileNameWithoutExtension(app); await Task.Delay(800); Shot("4-app-chosen");
        Converter.Result r = null;
        log.Clear();
        await Busy(async ct => { r = await conv.ConvertAsync(file, outDir.Text, name.Text.Trim(), "off", "", quick.Checked, ct); });
        if (r?.Ipa != null) Finished(r.Ipa);
        await Task.Delay(800); Shot("6-done");
        tabs.SelectedIndex = 1; await Task.Delay(800); Shot("7-keys-and-github");
        Environment.ExitCode = r?.ExitCode ?? 1;
        Close();
    }
}
