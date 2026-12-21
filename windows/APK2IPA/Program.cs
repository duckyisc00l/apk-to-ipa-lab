using System.Runtime.InteropServices;

namespace Apk2Ipa;

static class Program
{
    [DllImport("kernel32.dll")] static extern bool AttachConsole(int pid);

    /// <summary>
    /// With no arguments: the window. From a terminal or a script:
    ///   APK2IPA.exe --setup                     make the converter's Linux and install its tools
    ///   APK2IPA.exe --update                    get the newest translator
    ///   APK2IPA.exe --status                    Ready, NotSetUp, NoDistro or NoWsl
    ///   APK2IPA.exe --convert app.apk [--out folder] [--name Name] [--quick] [--offline] [--ai spec]
    ///   APK2IPA.exe --remove                    delete the converter's Linux
    ///   add --log file to also write everything to a file
    /// The AI key for --ai comes from APK2IPA_AI_KEY, else the one saved in the window.
    /// APK2IPA_DEMO=<app file> (and APK2IPA_SHOTS=<folder>) opens the window and goes through it on its own, saving pictures.
    /// </summary>
    [STAThread]
    static int Main(string[] args)
    {
        if (args.Length == 0)
        {
            ApplicationConfiguration.Initialize();
            Application.Run(new MainForm());
            return Environment.ExitCode;
        }
        AttachConsole(-1);
        return Cli(args).GetAwaiter().GetResult();
    }

    static string Arg(string[] a, string name) { int i = Array.IndexOf(a, name); return i >= 0 && i + 1 < a.Length ? a[i + 1] : null; }

    static async Task<int> Cli(string[] a)
    {
        string log = Arg(a, "--log");
        StreamWriter lw = log == null ? null : new StreamWriter(log, true) { AutoFlush = true };
        void W(string s) { Console.WriteLine(s); lw?.WriteLine(s); }
        var c = new Converter();
        c.Line += W;
        c.Progress += (p, s) => W($"[{p,3}%] {s}");
        var st = Settings.Load();
        try
        {
            if (a.Contains("--status")) { var s = await c.CheckAsync(); W(s.ToString()); return s == Converter.State.Ready ? 0 : 1; }
            if (a.Contains("--setup")) return await c.SetUpAsync() ? 0 : 1;
            if (a.Contains("--update")) return await c.UpdateAsync();
            if (a.Contains("--remove")) return await c.RemoveAsync() ? 0 : 1;
            string file = Arg(a, "--convert");
            if (file != null)
            {
                string key = Environment.GetEnvironmentVariable("APK2IPA_AI_KEY");
                if (string.IsNullOrEmpty(key)) key = st.GetKey();
                var r = await c.ConvertAsync(file, Arg(a, "--out") ?? st.ResolvedOutDir, Arg(a, "--name") ?? "", Arg(a, "--ai") ?? "off", key, a.Contains("--quick"), a.Contains("--offline"));
                W(r.ExitCode == 0 ? "IPA: " + r.Ipa : r.Online != null ? "Needs the online converter: " + r.Online : "Failed, exit " + r.ExitCode);
                return r.ExitCode;
            }
            W("usage: APK2IPA.exe [--setup | --update | --status | --remove | --convert <app file> [--out folder] [--name Name] [--quick] [--offline] [--ai spec]] [--log file]");
            return 2;
        }
        finally { lw?.Dispose(); }
    }
}
