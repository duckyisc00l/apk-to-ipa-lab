using System.Diagnostics;
using System.Security.Cryptography;
using System.Text;

namespace Apk2Ipa;

/// <summary>
/// Everything the app does, without any window: it keeps its own small Linux (a WSL distro named APK2IPA, Ubuntu
/// 24.04) with the lab's translator in it, and runs ci/local/convert.sh there. Nothing touches the user's own
/// Linux distros. Used by the window (MainForm) and by the command line (Program, for scripts and the test run).
/// </summary>
public sealed class Converter
{
    public const string Distro = "APK2IPA";
    public const string LabRepo = "https://github.com/duckyisc00l/apk-to-ipa-lab";
    // ci/local/ is on main once it is merged; until then the app takes it from this branch
    public const string FallbackBranch = "nomac-build";
    const string LabDir = "/opt/apk2ipa/lab";
    // APK2IPA_LAB_REF=<branch or commit>: use that version of the translator (the app's own tests use it to try a
    // branch before it is merged); normally the newest main
    static string LabRef => Environment.GetEnvironmentVariable("APK2IPA_LAB_REF") is { Length: > 0 } r && r.All(c => char.IsAsciiLetterOrDigit(c) || c is '-' or '_' or '.' or '/') ? r : null;
    const string RootfsBase = "https://cloud-images.ubuntu.com/wsl/releases/24.04/current/";
    const string RootfsName = "ubuntu-noble-wsl-amd64-wsl.rootfs.tar.gz";

    public static string DataDir => Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "APK2IPA");

    public event Action<string> Line = _ => { };
    public event Action<int, string> Progress = (_, _) => { };
    /// <summary>How many steps the job has (for "Step 3 of 6"), when it is known.</summary>
    public event Action<int> Steps = _ => { };
    void Say(string s) => Emit(s);

    // the last lines shown, for Problems.Explain when something stops
    readonly Queue<string> recent = new();
    void Emit(string s)
    {
        lock (recent) { recent.Enqueue(s); while (recent.Count > 400) recent.Dequeue(); }
        Line(s);
    }
    public string Recent { get { lock (recent) return string.Join("\n", recent); } }
    public void ClearRecent() { lock (recent) recent.Clear(); }

    public enum State { NoWsl, NoDistro, NotSetUp, Ready }

    public async Task<State> CheckAsync()
    {
        string wsl = WslExe();
        if (wsl == null) return State.NoWsl;
        var (rc, _) = await RunAsync(wsl, new[] { "-d", Distro, "-u", "root", "--", "true" }, quiet: true, timeoutSec: 180);
        if (rc != 0) return State.NoDistro;   // set-up makes it; if WSL itself is off, set-up says so and offers to turn it on
        var (rc2, _) = await RunAsync(wsl, new[] { "-d", Distro, "-u", "root", "--", "test", "-x", LabDir + "/ci/local/convert.sh", "-a", "-d", "/root/.apk2ipa/xcode/bin" }, quiet: true, timeoutSec: 60);
        return rc2 == 0 ? State.Ready : State.NotSetUp;
    }

    /// <summary>True when the last wsl --import failed because the WSL feature itself is off.</summary>
    public bool WslOff { get; private set; }

    public static string WslExe()
    {
        // a 32-bit process would see SysWOW64; this app is 64-bit, but Sysnative covers it if that ever changes
        string win = Environment.GetFolderPath(Environment.SpecialFolder.Windows);
        foreach (var p in new[] { Path.Combine(win, "System32", "wsl.exe"), Path.Combine(win, "Sysnative", "wsl.exe") })
            if (File.Exists(p)) return p;
        return null;
    }

    /// <summary>Turns on WSL (Windows asks for an administrator's OK). Windows usually needs a restart after.</summary>
    public static bool TurnOnWsl()
    {
        try
        {
            var p = Process.Start(new ProcessStartInfo("wsl.exe", "--install --no-distribution") { UseShellExecute = true, Verb = "runas" });
            p?.WaitForExit();
            return p != null && p.ExitCode == 0;
        }
        catch { return false; }   // the user said no to the administrator prompt
    }

    /// <summary>Makes the APK2IPA distro (if needed), puts the translator in it and installs its tools.</summary>
    public async Task<bool> SetUpAsync(CancellationToken ct = default)
    {
        string wsl = WslExe() ?? throw new InvalidOperationException("WSL is not installed");
        Directory.CreateDirectory(DataDir);
        var (has, _) = await RunAsync(wsl, new[] { "-d", Distro, "-u", "root", "--", "true" }, quiet: true, timeoutSec: 120);
        if (has != 0)
        {
            Steps(7);
            Progress(5, "Downloading Ubuntu: about 340 MB, once");
            string tar = Path.Combine(DataDir, RootfsName);
            if (!await DownloadVerifiedAsync(RootfsBase + RootfsName, RootfsBase + "SHA256SUMS", RootfsName, tar, ct)) return false;
            Progress(25, "Setting up the converter's own Linux");
            string dir = Path.Combine(DataDir, "wsl");
            Directory.CreateDirectory(dir);
            var (rc, _) = await RunAsync(wsl, new[] { "--import", Distro, dir, tar, "--version", "2" }, ct: ct, timeoutSec: 1800);
            if (rc != 0)
            {
                Say("WSL 2 could not import it; trying WSL 1 (slower, but works where WSL 2 can't run)");
                (rc, _) = await RunAsync(wsl, new[] { "--import", Distro, dir, tar, "--version", "1" }, ct: ct, timeoutSec: 1800);
            }
            if (rc != 0)
            {
                WslOff = true;
                Say("Could not make the converter's Linux (wsl --import failed). If WSL is turned off, turn it on and restart Windows.");
                return false;
            }
            File.Delete(tar);
        }
        else Steps(5);
        Progress(35, "Getting the translator");
        string get = "set -e; export DEBIAN_FRONTEND=noninteractive; "
            + "command -v git >/dev/null || { apt-get update -qq && apt-get install -y -qq git ca-certificates >/dev/null; }; "
            + $"if [ -d {LabDir}/.git ]; then git -C {LabDir} pull -q --ff-only; "
            + $"else mkdir -p /opt/apk2ipa && git clone -q --depth 1 {LabRepo} {LabDir}; fi; "
            + $"[ -f {LabDir}/ci/local/convert.sh ] || {{ git -C {LabDir} fetch -q --depth 1 origin {FallbackBranch} && git -C {LabDir} checkout -q -B {FallbackBranch} FETCH_HEAD; }}; "
            + (LabRef == null ? "" : $"git -C {LabDir} fetch -q --depth 1 origin {LabRef} && git -C {LabDir} checkout -q FETCH_HEAD; ")
            + $"git -C {LabDir} log -1 --format='translator: %h %s'";
        if ((await BashAsync(get, ct, 1800)) != 0) { Say("Could not get the translator from GitHub."); return false; }
        Progress(50, "Installing Java, LLVM and Python (about 600 MB, once)");
        // setup.sh says which part it is on; each part moves the bar on
        var parts = new (string key, int pct, string words)[]
        {
            ("Python packages", 70, "Installing the Python extras"),
            ("stand-in Xcode", 80, "Getting the iPhone SDK and Apple's build tools (about 400 MB, once)"),
            ("ready.", 97, "Nearly ready"),
        };
        int r = await BashAsync($"bash {LabDir}/ci/local/setup.sh", ct, 3600, filter: l =>
        {
            foreach (var (key, pc, words) in parts) if (l.StartsWith("[setup]") && l.Contains(key)) Progress(pc, words);
            return true;
        });
        if (r != 0) { Say("Setting up the tools failed (see above)."); return false; }
        Progress(100, "Converter ready");
        return true;
    }

    /// <summary>Gets the newest translator from GitHub.</summary>
    public Task<int> UpdateAsync(CancellationToken ct = default) =>
        BashAsync($"git -C {LabDir} pull -q --ff-only && git -C {LabDir} log -1 --format='translator: %h %s' && bash {LabDir}/ci/local/setup.sh --user", ct, 1800);

    public sealed class Result { public int ExitCode; public string Ipa; public string Online; public string OutDir, Log, Problem, Fix; }

    /// <summary>Converts one app. aiSpec "" or "off" = no AI; the key only goes into the conversion's environment.</summary>
    public async Task<Result> ConvertAsync(string file, string outDir, string name, string aiSpec, string aiKey, bool quick, bool offline, CancellationToken ct = default)
    {
        Directory.CreateDirectory(outDir);
        string src = await WslPathAsync(file), dst = await WslPathAsync(outDir);
        if (src == null || dst == null) return new Result { ExitCode = 1 };
        var env = new Dictionary<string, string>();
        var share = new List<string>();
        if (!string.IsNullOrWhiteSpace(aiSpec) && aiSpec != "off")
        {
            env["AI_SPEC"] = aiSpec.Trim(); share.Add("AI_SPEC/u");
            if (!string.IsNullOrEmpty(aiKey)) { env["AI_API_KEY"] = aiKey; share.Add("AI_API_KEY/u"); }
        }
        if (quick) { env["QUICK"] = "1"; share.Add("QUICK/u"); }
        if (offline) { env["OFFLINE"] = "1"; share.Add("OFFLINE/u"); }   // the app runs with no network (airplane mode)
        if (share.Count > 0) env["WSLENV"] = string.Join(":", share);
        var res = new Result { OutDir = outDir, Log = Path.Combine(outDir, LogStem(file, name) + "-log.txt") };
        string cmd = $"bash {LabDir}/ci/local/convert.sh {Q(src)} {Q(dst)} {Q(name ?? "")}";
        res.ExitCode = await BashAsync(cmd, ct, 7200, env, line =>
        {
            if (line.StartsWith("STEPS ") && int.TryParse(line[6..], out int n)) { Steps(n); return false; }
            if (line.StartsWith("PROBLEM ")) { res.Problem = line[8..]; return false; }
            if (line.StartsWith("FIX ")) { res.Fix = line[4..]; return false; }
            if (line.StartsWith("PROGRESS "))
            {
                var parts = line.Split(' ', 3);
                if (int.TryParse(parts[1], out int pc)) Progress(pc, parts.Length > 2 ? parts[2] : "");
                return false;
            }
            if (line.StartsWith("DONE ")) res.Ipa = line;
            if (line.StartsWith("ONLINE ")) res.Online = line.Substring(7);
            return true;
        });
        if (res.ExitCode == 0)
        {
            string stem = string.IsNullOrEmpty(name) ? null : new string(name.Where(char.IsAsciiLetterOrDigit).Take(24).ToArray());
            res.Ipa = Directory.GetFiles(outDir, "*.ipa").Where(f => stem == null || Path.GetFileNameWithoutExtension(f) == stem)
                .OrderByDescending(File.GetLastWriteTimeUtc).FirstOrDefault();
        }
        return res;
    }

    /// <summary>The name convert.sh gives its files: the app name (or the file's), letters and digits only, 24 at most.</summary>
    public static string LogStem(string file, string name)
    {
        static string Clean(string x) => new string((x ?? "").Where(char.IsAsciiLetterOrDigit).Take(24).ToArray());
        string n = Clean(name);
        if (n == "") n = Clean(Path.GetFileNameWithoutExtension(file));
        return n == "" ? "App" : n;
    }

    public async Task<string> WslPathAsync(string winPath)
    {
        string full = Path.GetFullPath(winPath);
        var (rc, outp) = await RunAsync(WslExe(), new[] { "-d", Distro, "-u", "root", "--", "wslpath", "-a", full }, quiet: true, timeoutSec: 60);
        string p = rc == 0 ? outp.Trim().Split('\n').LastOrDefault()?.Trim() : null;
        if (string.IsNullOrEmpty(p) && full.Length > 2 && full[1] == ':')   // the usual mount: C:\x\y is /mnt/c/x/y
            p = "/mnt/" + char.ToLowerInvariant(full[0]) + full[2..].Replace('\\', '/');
        var (ok, why) = await RunAsync(WslExe(), new[] { "-d", Distro, "-u", "root", "--", "test", "-e", p ?? "/nonexistent" }, quiet: true, timeoutSec: 60);
        if (ok != 0)
        {
            Say($"Could not find {full} from inside the converter (tried {p}). wslpath said: {outp.Trim()} {why.Trim()}");
            return null;
        }
        return p;
    }

    public static string Q(string s) => "'" + s.Replace("'", "'\\''") + "'";

    Task<int> BashAsync(string script, CancellationToken ct, int timeoutSec, Dictionary<string, string> env = null, Func<string, bool> filter = null) =>
        RunAsync(WslExe(), new[] { "-d", Distro, "-u", "root", "--", "bash", "-lc", "cd /root; " + script }, ct: ct, timeoutSec: timeoutSec, env: env, filter: filter)
            .ContinueWith(t => t.Result.Item1);

    /// <summary>Runs a program, passing each output line to Line (unless quiet, or the filter returns false).</summary>
    async Task<(int, string)> RunAsync(string exe, string[] args, bool quiet = false, CancellationToken ct = default, int timeoutSec = 600,
        Dictionary<string, string> env = null, Func<string, bool> filter = null)
    {
        var psi = new ProcessStartInfo(exe)
        {
            RedirectStandardOutput = true, RedirectStandardError = true, UseShellExecute = false, CreateNoWindow = true,
            StandardOutputEncoding = Encoding.UTF8, StandardErrorEncoding = Encoding.UTF8,
        };
        foreach (var a in args) psi.ArgumentList.Add(a);
        psi.Environment["WSL_UTF8"] = "1";   // wsl.exe's own messages in UTF-8, not UTF-16
        if (env != null) foreach (var kv in env) psi.Environment[kv.Key] = kv.Value;
        var all = new StringBuilder();
        using var p = new Process { StartInfo = psi };
        void On(string d)
        {
            if (d == null) return;
            d = d.Replace("\0", "").TrimEnd('\r');
            lock (all) all.AppendLine(d);
            if (!quiet && (filter == null || filter(d))) Emit(d);
        }
        p.OutputDataReceived += (_, e) => On(e.Data);
        p.ErrorDataReceived += (_, e) => On(e.Data);
        try { p.Start(); }
        catch (Exception e) { if (!quiet) Say(exe + ": " + e.Message); return (-1, e.Message); }
        p.BeginOutputReadLine(); p.BeginErrorReadLine();
        using var cts = CancellationTokenSource.CreateLinkedTokenSource(ct);
        cts.CancelAfter(TimeSpan.FromSeconds(timeoutSec));
        try { await p.WaitForExitAsync(cts.Token); }
        catch (OperationCanceledException)
        {
            try { p.Kill(true); } catch { }
            if (!quiet) Say(ct.IsCancellationRequested ? "Stopped." : "Took too long; stopped.");
            return (-2, all.ToString());
        }
        p.WaitForExit();
        return (p.ExitCode, all.ToString());
    }

    async Task<bool> DownloadVerifiedAsync(string url, string sumsUrl, string name, string dest, CancellationToken ct)
    {
        using var http = new HttpClient { Timeout = TimeSpan.FromHours(2) };
        http.DefaultRequestHeaders.UserAgent.ParseAdd("APK2IPA/1.0");
        string want;
        try
        {
            string sums = await http.GetStringAsync(sumsUrl, ct);
            want = sums.Split('\n').Select(l => l.Trim().Split(new[] { ' ', '*' }, StringSplitOptions.RemoveEmptyEntries))
                .Where(f => f.Length == 2 && f[1] == name).Select(f => f[0].ToLowerInvariant()).FirstOrDefault();
            if (want == null) { Say("Ubuntu's checksum list has no " + name); return false; }
        }
        catch (Exception e) { Say("Could not reach Ubuntu's download site: " + e.Message); return false; }
        if (File.Exists(dest) && await HashAsync(dest) == want) return true;
        try
        {
            using var resp = await http.GetAsync(url, HttpCompletionOption.ResponseHeadersRead, ct);
            resp.EnsureSuccessStatusCode();
            long total = resp.Content.Headers.ContentLength ?? 0, got = 0; int last = -1;
            await using (var s = await resp.Content.ReadAsStreamAsync(ct))
            await using (var f = File.Create(dest + ".part"))
            {
                var buf = new byte[1 << 20]; int n;
                while ((n = await s.ReadAsync(buf, ct)) > 0)
                {
                    await f.WriteAsync(buf.AsMemory(0, n), ct); got += n;
                    int pc = total > 0 ? (int)(got * 100 / total) : 0;
                    if (pc != last && pc % 5 == 0) { last = pc; Progress(5 + pc / 5, $"Downloading Ubuntu: {pc}% of {total >> 20} MB"); }
                }
            }
            File.Move(dest + ".part", dest, true);
        }
        catch (Exception e) { Say("Download failed: " + e.Message); return false; }
        if (await HashAsync(dest) != want) { Say("The Ubuntu download didn't match its checksum; deleted it."); File.Delete(dest); return false; }
        return true;
    }

    static async Task<string> HashAsync(string f)
    {
        await using var s = File.OpenRead(f);
        return Convert.ToHexString(await SHA256.HashDataAsync(s)).ToLowerInvariant();
    }

    /// <summary>Deletes the converter's Linux and everything in it (the app's own distro only).</summary>
    public async Task<bool> RemoveAsync()
    {
        var (rc, _) = await RunAsync(WslExe(), new[] { "--unregister", Distro }, timeoutSec: 300);
        return rc == 0;
    }
}

/// <summary>The app's settings, in %APPDATA%\APK2IPA. The AI key and the GitHub token are encrypted with Windows' own
/// per-user protection (DPAPI): only this Windows account on this PC can read them back. The AI key only goes to the
/// AI step (or, when asked, sealed into the person's own lab as a secret); the token only to api.github.com.</summary>
public sealed class Settings
{
    public string OutDir { get; set; }
    public string AiSpec { get; set; } = "off";
    public string AiKeyProtected { get; set; }
    public bool Quick { get; set; }
    public bool Offline { get; set; }
    public bool Share { get; set; }   // offer to share each report with the developer: off unless turned on

    static string FilePath => Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData), "APK2IPA", "settings.json");

    public static Settings Load()
    {
        try { return System.Text.Json.JsonSerializer.Deserialize<Settings>(File.ReadAllText(FilePath)) ?? new Settings(); }
        catch { return new Settings(); }
    }

    public void Save()
    {
        Directory.CreateDirectory(Path.GetDirectoryName(FilePath));
        File.WriteAllText(FilePath, System.Text.Json.JsonSerializer.Serialize(this, new System.Text.Json.JsonSerializerOptions { WriteIndented = true }));
    }

    public string GitHubTokenProtected { get; set; }
    public string Repo { get; set; }
    public string Login { get; set; }
    public bool Online { get; set; }

    public string GetKey() => Open(AiKeyProtected, "APK2IPA AI key v1");
    public void SetKey(string key) => AiKeyProtected = Lock(key, "APK2IPA AI key v1");
    public string GetToken() => Open(GitHubTokenProtected, "APK2IPA GitHub token v1");
    public void SetToken(string t) => GitHubTokenProtected = Lock(t, "APK2IPA GitHub token v1");

    static string Open(string locked, string purpose)
    {
        if (string.IsNullOrEmpty(locked)) return "";
        try { return Encoding.UTF8.GetString(ProtectedData.Unprotect(Convert.FromBase64String(locked), Encoding.UTF8.GetBytes(purpose), DataProtectionScope.CurrentUser)); }
        catch { return ""; }
    }

    static string Lock(string value, string purpose) =>
        string.IsNullOrEmpty(value) ? null
            : Convert.ToBase64String(ProtectedData.Protect(Encoding.UTF8.GetBytes(value), Encoding.UTF8.GetBytes(purpose), DataProtectionScope.CurrentUser));

    public string ResolvedOutDir => string.IsNullOrEmpty(OutDir)
        ? Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyDocuments), "APK2IPA") : OutDir;
}
