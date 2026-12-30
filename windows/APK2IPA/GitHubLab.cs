using System.Net.Http.Headers;
using System.Text;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.RegularExpressions;

namespace Apk2Ipa;

/// <summary>
/// The person's own copy of the lab on GitHub, the same calls the iPhone app and agent/apk2ipa.py make: sign in with
/// a fine-grained token for that one copy (Actions and Contents read and write), send a package to the inbox release, start the apk-lab workflow, follow it and download
/// the IPA, and save an AI key as the lab's AI_API_KEY Actions secret (sealed on this PC with the repo's public key,
/// so GitHub only ever gets the locked value). The token only goes to api.github.com, in the Authorization header.
/// </summary>
public sealed class GitHubLab
{
    public const string Upstream = "duckyisc00l/apk-to-ipa-lab";
    public const string Workflow = "apk-lab.yml";
    public const string AiSecret = "AI_API_KEY";
    /// <summary>GitHub's page for a new fine-grained token with Actions and Contents (read and write) filled in. GitHub
    /// can't pre-pick the repository, so the person picks their apk-to-ipa-lab under "Only select repositories".</summary>
    public const string TokenPage = "https://github.com/settings/personal-access-tokens/new?name=APK%20to%20IPA%20for%20Windows"
        + "&description=Converts%20apps%20in%20your%20own%20apk-to-ipa-lab&expires_in=90&actions=write&contents=write";
    /// <summary>A classic token (ghp_) reaches every repository of the account; a fine-grained one only the lab.</summary>
    public static bool IsClassic(string token) => (token ?? "").Trim().StartsWith("ghp_");

    readonly HttpClient http;
    public string Repo { get; private set; }
    public string Login { get; private set; }

    public GitHubLab(string token, string repo = null)
    {
        http = new HttpClient { BaseAddress = new Uri("https://api.github.com"), Timeout = TimeSpan.FromMinutes(30) };
        http.DefaultRequestHeaders.Authorization = new AuthenticationHeaderValue("Bearer", token);
        http.DefaultRequestHeaders.Accept.ParseAdd("application/vnd.github+json");
        http.DefaultRequestHeaders.Add("X-GitHub-Api-Version", "2022-11-28");
        http.DefaultRequestHeaders.UserAgent.ParseAdd("APK2IPA-Windows/1.0");
        Repo = string.IsNullOrWhiteSpace(repo) ? null : repo.Trim();
    }

    public sealed class GitHubException(string m) : Exception(m) { }

    async Task<JsonNode> Call(HttpMethod method, string path, object body = null, string what = "that", HttpContent content = null)
    {
        using var req = new HttpRequestMessage(method, path);
        if (body != null) req.Content = new StringContent(JsonSerializer.Serialize(body), Encoding.UTF8, "application/json");
        if (content != null) req.Content = content;
        using var resp = await http.SendAsync(req);
        string text = await resp.Content.ReadAsStringAsync();
        if (!resp.IsSuccessStatusCode)
        {
            string msg = "";
            try { msg = JsonNode.Parse(text)?["message"]?.GetValue<string>() ?? ""; } catch { }
            int code = (int)resp.StatusCode;
            throw new GitHubException(code switch
            {
                401 => "GitHub didn't accept the token. Sign in again with a fresh one.",
                403 when msg.Contains("rate limit", StringComparison.OrdinalIgnoreCase) => "GitHub's rate limit is up for now. Try again in a few minutes.",
                403 or 404 when path.Contains("/secrets") => $"GitHub said no to {what} ({code}). Saving the AI key in your lab needs the token's Secrets permission set to Read and write on {Repo}.",
                403 or 404 => $"GitHub said no to {what} ({code}). The token needs access to {Repo}, with Actions and Contents set to Read and write.",
                _ => $"GitHub said {code} to {what}" + (msg == "" ? "." : ": " + msg),
            });
        }
        return string.IsNullOrWhiteSpace(text) ? new JsonObject() : JsonNode.Parse(text);
    }

    /// <summary>Checks the token and picks the lab: the one given, else the person's own apk-to-ipa-lab, else the original.</summary>
    public async Task<string> SignInAsync()
    {
        try
        {
            var me = await Call(HttpMethod.Get, "/user", what: "the sign-in");
            Login = me?["login"]?.GetValue<string>() ?? "GitHub token";
        }
        // a token made only for one repository (a GitHub App's or Actions' own) can't read /user: fine when the lab is named
        catch (GitHubException e) when (Repo != null && !e.Message.Contains("didn't accept")) { Login = "GitHub token"; }
        if (Repo == null)
        {
            try { await Call(HttpMethod.Get, $"/repos/{Login}/apk-to-ipa-lab/actions/workflows/{Workflow}"); Repo = $"{Login}/apk-to-ipa-lab"; }
            catch (GitHubException) { Repo = Upstream; }
        }
        var r = await Call(HttpMethod.Get, $"/repos/{Repo}", what: "the lab " + Repo);
        // an app's or Actions' own token answers push: false even where it may run workflows; only a person's is checked
        bool push = Login == "GitHub token" || (r?["permissions"]?["push"]?.GetValue<bool>() ?? true);
        if (!push) throw new GitHubException($"{Login} can't start runs on {Repo}. Fork the lab on GitHub (it then becomes your lab here), or type your own copy in Lab.");
        return Login;
    }

    static string SafeName(string f) => Regex.Replace(Path.GetFileName(f), "[^A-Za-z0-9._-]", "_");

    /// <summary>Puts a local package in the inbox release (replacing one of the same name); returns its name there.</summary>
    public async Task<string> UploadAsync(string file)
    {
        string name = SafeName(file);
        JsonNode rel;
        try { rel = await Call(HttpMethod.Get, $"/repos/{Repo}/releases/tags/inbox", what: "the inbox release"); }
        catch (GitHubException)
        {
            rel = await Call(HttpMethod.Post, $"/repos/{Repo}/releases",
                new { tag_name = "inbox", name = "inbox", prerelease = true, body = "APKs sent to the lab" }, "making the inbox release");
        }
        foreach (var a in rel["assets"]?.AsArray() ?? new JsonArray())
            if (a?["name"]?.GetValue<string>() == name)
                await Call(HttpMethod.Delete, $"/repos/{Repo}/releases/assets/{a["id"]}", what: "replacing the old " + name);
        string up = rel["upload_url"]!.GetValue<string>().Split('{')[0] + "?name=" + Uri.EscapeDataString(name);
        var content = new StreamContent(File.OpenRead(file));
        content.Headers.ContentType = new MediaTypeHeaderValue("application/octet-stream");
        await Call(HttpMethod.Post, up, content: content, what: "uploading " + name);
        return name;
    }

    /// <summary>Starts apk-lab for an inbox file (or a link, gh:owner/repo, fdroid:id); returns the run id.</summary>
    public async Task<long> StartAsync(string apk, string name, string ai, bool offline = false)
    {
        var inputs = new Dictionary<string, string> { ["apk"] = apk ?? "", ["name"] = name ?? "", ["go"] = "true" };
        if (!string.IsNullOrEmpty(ai) && ai != "off") inputs["ai"] = ai;
        if (offline) inputs["offline"] = "true";   // no network on the phone, as in airplane mode
        var t0 = DateTime.UtcNow;
        var r = await Call(HttpMethod.Post, $"/repos/{Repo}/actions/workflows/{Workflow}/dispatches",
            new Dictionary<string, object> { ["ref"] = "main", ["inputs"] = inputs, ["return_run_details"] = true }, "starting the converter");
        long id = r?["workflow_run_id"]?.GetValue<long>() ?? 0;
        if (id != 0) return id;
        string title = "APK to IPA: " + (string.IsNullOrEmpty(name) ? (string.IsNullOrEmpty(apk) ? "newest inbox file" : apk) : name);
        for (int i = 0; i < 20; i++)   // older API: find the run just started
        {
            await Task.Delay(3000);
            var runs = await Call(HttpMethod.Get, $"/repos/{Repo}/actions/workflows/{Workflow}/runs?event=workflow_dispatch&per_page=10");
            foreach (var x in runs["workflow_runs"]!.AsArray())
                if (x?["display_title"]?.GetValue<string>() == title && x["created_at"]!.GetValue<DateTime>() >= t0.AddSeconds(-30))
                    return x["id"]!.GetValue<long>();
        }
        throw new GitHubException("The run was started but GitHub hasn't listed it yet. Look in the lab's Actions tab.");
    }

    public sealed class RunState { public bool Done, Ok; public string Status, Url, Why, Tag, Jobs; public int Number; }

    public async Task<RunState> StatusAsync(long id)
    {
        var run = await Call(HttpMethod.Get, $"/repos/{Repo}/actions/runs/{id}", what: "the run");
        var jobs = (await Call(HttpMethod.Get, $"/repos/{Repo}/actions/runs/{id}/jobs?per_page=50"))["jobs"]!.AsArray();
        var s = new RunState
        {
            Status = run["status"]!.GetValue<string>(), Url = run["html_url"]!.GetValue<string>(), Number = run["run_number"]!.GetValue<int>(),
            Jobs = string.Join(", ", jobs.Select(j => j!["name"]!.GetValue<string>().Split(" (")[0] + ": " + (j["conclusion"]?.GetValue<string>() ?? j["status"]!.GetValue<string>()))),
        };
        s.Done = s.Status == "completed";
        if (s.Done)
        {
            foreach (var rel in (await Call(HttpMethod.Get, $"/repos/{Repo}/releases?per_page=50")).AsArray())
            {
                string tag = rel!["tag_name"]!.GetValue<string>();
                if (Regex.IsMatch(tag, $"-ipa-{s.Number}(-a\\d+)?$") && rel["assets"]!.AsArray().Any(a => a!["name"]!.GetValue<string>().EndsWith(".ipa")))
                { s.Tag = tag; s.Ok = true; break; }
            }
            if (!s.Ok)
            {
                var failed = jobs.Where(j => j!["conclusion"]?.GetValue<string>() == "failure").Select(j =>
                    j!["name"]!.GetValue<string>().Split(" (")[0] + " failed at '" +
                    (j["steps"]?.AsArray().FirstOrDefault(x => x?["conclusion"]?.GetValue<string>() == "failure")?["name"]?.GetValue<string>() ?? "?") + "'");
                s.Why = string.Join("; ", failed);
                if (s.Why == "") s.Why = "no IPA was made (the app may be built with something that has no automatic route yet)";
            }
        }
        return s;
    }

    /// <summary>Downloads the run's IPA and missing-parts report from its release into outDir; returns the IPA path.</summary>
    public async Task<string> DownloadAsync(string tag, string outDir)
    {
        var rel = await Call(HttpMethod.Get, $"/repos/{Repo}/releases/tags/{Uri.EscapeDataString(tag)}", what: "the IPA's release");
        string ipa = null;
        Directory.CreateDirectory(outDir);
        foreach (var a in rel["assets"]!.AsArray())
        {
            string n = a!["name"]!.GetValue<string>();
            if (!n.EndsWith(".ipa") && !n.EndsWith("-missing-parts.md") && !n.EndsWith("-report-for-developer.txt")) continue;
            using var req = new HttpRequestMessage(HttpMethod.Get, $"/repos/{Repo}/releases/assets/{a["id"]}");
            req.Headers.Accept.Clear(); req.Headers.Accept.ParseAdd("application/octet-stream");
            using var resp = await http.SendAsync(req, HttpCompletionOption.ResponseHeadersRead);
            resp.EnsureSuccessStatusCode();
            string dest = Path.Combine(outDir, Path.GetFileName(n));
            await using (var s = await resp.Content.ReadAsStreamAsync())
            await using (var f = File.Create(dest)) await s.CopyToAsync(f);
            if (n.EndsWith(".ipa")) ipa = dest;
        }
        return ipa;
    }

    // ---- the AI key as an Actions secret in the person's own lab (GitHub's rule: seal it with the repo's public key)

    public async Task SaveAiKeyAsync(string key)
    {
        key = (key ?? "").Trim();
        if (key == "") throw new GitHubException("Type the key first.");
        var pk = await Call(HttpMethod.Get, $"/repos/{Repo}/actions/secrets/public-key", what: "the lab's lock for secrets");
        byte[] pub = Convert.FromBase64String(pk["key"]!.GetValue<string>());
        if (pub.Length != 32) throw new GitHubException($"GitHub's lock for {Repo} didn't look right, so nothing was sent.");
        byte[] locked = Sodium.SealedPublicKeyBox.Create(Encoding.UTF8.GetBytes(key), pub);
        await Call(HttpMethod.Put, $"/repos/{Repo}/actions/secrets/{AiSecret}",
            new { encrypted_value = Convert.ToBase64String(locked), key_id = pk["key_id"]!.GetValue<string>() }, "saving the AI key");
    }

    /// <summary>When the lab's AI key secret was last set, or null if there is none.</summary>
    public async Task<DateTime?> AiKeyUpdatedAsync()
    {
        try
        {
            var s = await Call(HttpMethod.Get, $"/repos/{Repo}/actions/secrets/{AiSecret}", what: "the lab's AI key");
            return (s["updated_at"] ?? s["created_at"])?.GetValue<DateTime>();
        }
        catch (GitHubException e) when (e.Message.Contains("(404)")) { return null; }
    }

    public Task DeleteAiKeyAsync() => Call(HttpMethod.Delete, $"/repos/{Repo}/actions/secrets/{AiSecret}", what: "removing the AI key");
}
