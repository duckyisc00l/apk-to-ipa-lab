package lab.droid.headless;

import java.io.*;
import java.util.*;
import lab.droid.Droid;

/**
 * Run a converted app headless and follow a steps file:
 *   java -cp runtime-headless.jar:app.jar lab.droid.headless.Main <bundle dir> <out dir> [steps file]
 * Steps (one per line): tap <sel> | long <sel> | type <sel> <text> | back | wait <ms> | shot <name> | dump <name>
 *   | expect <sel> | expectnot <sel> | rotate portrait|landscape | explore <n>    sel = text:Hello | id:button_ok | class:EditText
 * explore n: tap up to n things on the screen in turn (named buttons, rows, tabs; never ones that pay, send, delete or
 * sign in), going back after each one that opened something, and report what each opened and any error it caused.
 * Errors after the first explore step are reported on their own and leave the launch's PASS/FAIL as it was.
 * Writes <out>/headless.md (SUMMARY line, log, notes), screenshots and view-tree dumps.
 */
public final class Main {
    /** Android and MobiVM have Bouncy Castle installed as the "BC" provider (PBE with AES, PKCS12 and others the JDK
     *  lacks). The bench loads it in a class loader of its own, so an app that bundles its own Bouncy Castle keeps its
     *  classes; an app that adds its own "BC" provider finds one there already, as on Android. */
    static void bouncyCastle() {
        String jar = System.getProperty("lab.bcprov");
        if (jar == null || jar.isEmpty() || !new File(jar).isFile()) return;
        try {
            ClassLoader l = new java.net.URLClassLoader(new java.net.URL[] { new File(jar).toURI().toURL() }, ClassLoader.getSystemClassLoader().getParent());
            java.security.Provider p = (java.security.Provider) l.loadClass("org.bouncycastle.jce.provider.BouncyCastleProvider").getConstructor().newInstance();
            // ahead of the JDK's own ciphers (SunJCE), as Android has Bouncy Castle ahead of anything like them: Android's
            // PBEWithMD5AndDES takes any salt, the JDK's only 8 bytes (Pocket Casts, Dec 29)
            java.security.Provider[] all = java.security.Security.getProviders(); int at = all.length + 1;
            for (int i = 0; i < all.length; i++) if ("SunJCE".equals(all[i].getName())) { at = i + 1; break; }
            java.security.Security.insertProviderAt(p, at);
        } catch (Throwable t) { System.err.println("bench: Bouncy Castle not loaded: " + t); }
    }

    /** a step's X or Y: pixels, or a percentage of the screen */
    static float at(String s, int full) { return s.endsWith("%") ? Float.parseFloat(s.substring(0, s.length() - 1)) * full / 100f : Float.parseFloat(s); }
    /** the middle of a text drawn on screen (keys drawn on a canvas have no views to name) */
    static float[] drawnAt(HeadlessBackend be, String want) {
        AwtCanvas.trace = new StringBuilder(); AwtCanvas.traced = 0;
        try { File tmp = File.createTempFile("trace", ".png"); be.screenshot(tmp); tmp.delete(); } catch (Throwable t) { /* no trace */ }
        String d = AwtCanvas.trace.toString(); AwtCanvas.trace = null;
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?m)^text '(.*)' \\[(-?\\d+),(-?\\d+) (\\d+)x(\\d+)\\]$").matcher(d);
        float[] best = null;
        float[] loose = null;   // a key may show its letter in the other case (shift on or off)
        while (m.find()) {
            float[] at = { Integer.parseInt(m.group(2)) + Integer.parseInt(m.group(4)) / 2f, Integer.parseInt(m.group(3)) + Integer.parseInt(m.group(5)) / 2f };
            if (m.group(1).equals(want)) best = at; else if (m.group(1).equalsIgnoreCase(want)) loose = at;
        }
        return best != null ? best : loose;
    }
    /** LAB_PERF=1: time each tap and name the view classes that took longest (local profiling) */
    static final boolean PERF = System.getenv("LAB_PERF") != null;
    public static void main(String[] a) throws Exception {
        if (PERF) Droid.perf = true;
        File bundle = new File(a[0]), out = new File(a[1]); out.mkdirs();
        watchdog(new File(out.getParentFile(), "threads-stuck.txt"));
        List<String> steps = new ArrayList<String>();
        if (a.length > 2) { BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(a[2]), "UTF-8")); String l; while ((l = r.readLine()) != null) if (!l.trim().isEmpty() && !l.trim().startsWith("#")) steps.add(l.trim()); r.close(); }
        else { steps.add("wait 1500"); steps.add("shot start"); steps.add("dump start"); }
        watch(Thread.currentThread());
        bouncyCastle();
        HeadlessBackend be = new HeadlessBackend(bundle, new File(out, "data"), 390, 844 - 47 - 34, 3);
        StringBuilder md = new StringBuilder();
        boolean ok = true;
        try { NativeBench.start(be); } catch (Throwable t) { System.out.println("bench: native libraries not started: " + t); t.printStackTrace(); }
        lab.droid.Widgets.renderer = new lab.droid.Widgets.Renderer() { public boolean render(android.view.View root, int w, int h, File png) { return be.renderView(root, w, h, png); } };
        // a keyboard app's test starts with "ime": its keyboard over a text field instead of its launcher screen
        boolean ime = !steps.isEmpty() && steps.get(0).equals("ime");
        if (ime) steps.remove(0);
        try { if (ime) BenchIme.start(be); else Droid.start(be); be.run(300); if (ime) System.out.println("keyboard views:" + lab.droid.DrawCount.tree(Droid.screen, 0)); }
        catch (Throwable t) { StringWriter sw = new StringWriter(); t.printStackTrace(new PrintWriter(sw)); md.append("## start failed\n```\n").append(sw).append("```\n"); ok = false; }
        for (String s : steps) {
            if (!ok && !s.startsWith("shot") && !s.startsWith("dump")) break;
            step = s; stepAt = System.currentTimeMillis();
            String[] p = s.split(" ", 3); String cmd = p[0];
            String res;
            try {
                if (cmd.equals("wait")) { be.run(Long.parseLong(p[1])); res = "ok"; }
                else if (cmd.equals("waitfor")) { long lim = System.currentTimeMillis() + Long.parseLong(p[1]); String sel = s.substring(s.indexOf(' ', 8) + 1); while (be.find(sel) == null && System.currentTimeMillis() < lim) be.run(100); res = be.find(sel) != null ? "ok" : "gave up after " + p[1] + " ms"; }   // up to that many real ms
                else if (PERF && cmd.equals("tap")) { long b0 = be.busyNs, t0 = System.nanoTime(); Droid.perfSelfTop(0); HNode n = be.find(s.substring(4)); boolean done = n != null && be.tapAt(n); long tap = System.nanoTime() - t0; be.run(400); res = (done ? "ok" : "FAIL") + " (tap " + tap / 1000000 + " ms, then " + (be.busyNs - b0) / 1000000 + " ms of main-thread work; " + Droid.perfSelfTop(6) + ")"; if (!done) ok = false; }
                else if (cmd.equals("trytap")) { HNode n = be.find(s.substring(7)); res = n != null && be.tapAt(n) ? "ok" : "not there (fine)"; be.run(400); }   // a dialog that may or may not show
                else if (cmd.equals("tap") || cmd.equals("long")) { String sel = s.substring(cmd.length() + 1); HNode n = be.find(sel); if (n == null) { res = "FAIL (not found)"; ok = false; } else { HNode ln = n; while (ln != null && ln.onLong == null) ln = ln.up(); boolean done = cmd.equals("long") ? (ln != null && run(ln.onLong)) : be.tapAt(n); res = done ? "ok" : "FAIL (nothing handles a tap there)"; if (!done) ok = false; } be.run(400); }
                else if (cmd.equals("tapxy")) { boolean done = be.tapXY(at(p[1], be.screenWidth()), at(p[2], be.screenHeight())); res = done ? "ok" : "FAIL (nothing handles a tap there)"; if (!done) ok = false; be.run(400); }
                else if (cmd.equals("two")) { String[] q = s.split(" "); boolean done = be.twoXY(at(q[1], be.screenWidth()), at(q[2], be.screenHeight()), at(q[3], be.screenWidth()), at(q[4], be.screenHeight()), q.length > 5 ? Long.parseLong(q[5]) : 1500); res = done ? "ok" : "FAIL (nothing handles a touch there)"; if (!done) ok = false; be.run(300); }
                else if (cmd.equals("swipe")) { String[] q = s.split(" "); boolean done = be.swipeXY(at(q[1], be.screenWidth()), at(q[2], be.screenHeight()), at(q[3], be.screenWidth()), at(q[4], be.screenHeight()), q.length > 5 ? Long.parseLong(q[5]) : 250); res = done ? "ok" : "FAIL (nothing handles a touch there)"; if (!done) ok = false; be.run(300); }
                else if (cmd.equals("type")) { HNode n = be.find(p[1]); res = n != null && be.type(n, p.length > 2 ? p[2] : "") ? "ok" : "FAIL"; if (!res.equals("ok")) ok = false; be.run(200); }
                else if (cmd.equals("keys")) { res = keys(be, s.length() > 5 ? s.substring(5) : ""); if (!res.startsWith("ok")) ok = false; be.run(300); }
                else if (cmd.equals("notifytap") || cmd.equals("notifyswipe")) { res = HeadlessNotes.tap(s.substring(cmd.length() + 1), cmd.equals("notifyswipe")); if (!res.equals("ok")) ok = false; be.run(600); }
                else if (cmd.equals("sms")) {   // "sms FROM | BODY": a text from an unknown sender, as Messages asks the app's spam filter
                    String[] fb = s.substring(4).split("\\|", 2); final String[] v = { "no answer" };
                    lab.droid.SmsFilter.verdict(fb[0].trim(), fb.length > 1 ? fb[1].trim() : "", new lab.droid.Features.Done<Integer>() { public void done(Integer r) { v[0] = r == lab.droid.SmsFilter.JUNK ? "junk" : "allowed"; } });
                    be.run(1500); res = v[0]; lab.droid.Droid.log("headless: spam filter: " + v[0] + " for " + fb[0].trim());
                }
                else if (cmd.equals("pad")) {   // "pad connect", "pad A" (press and let go), "pad stick X Y": a game controller
                    if (p[1].equals("connect")) lab.droid.Gamepads.connected(10, "Xbox Wireless Controller", 1, true);
                    else if (p[1].equals("stick")) { String[] q = s.trim().split("\\s+"); float[] ax = new float[48]; ax[0] = Float.parseFloat(q[2]); ax[1] = Float.parseFloat(q[3]); lab.droid.Gamepads.axes(10, ax); }
                    else { int code = p[1].equals("A") ? 96 : p[1].equals("B") ? 97 : p[1].equals("X") ? 99 : 100; lab.droid.Gamepads.button(10, code, true); be.run(80); lab.droid.Gamepads.button(10, code, false); }
                    be.run(300); res = "ok";
                }
                else if (cmd.equals("tile")) { res = lab.droid.Tiles.link("lab://lab-tile?n=" + p[1]) ? "ok" : "FAIL"; be.run(800); }   // a Control Center control tapped
                else if (cmd.equals("push")) { res = HeadlessExtras.testPush(s.substring(5)) ? "ok" : "FAIL (the app never registered for push)"; if (!res.equals("ok")) ok = false; be.run(400); }
                else if (cmd.equals("back")) { be.back(); be.run(400); res = "ok"; }
                else if (cmd.equals("jsbridge")) {   // "jsbridge OBJECT METHOD [args as JSON]": what a page's call to a JavaScript interface does (no web engine here)
                    String[] q = s.split(" ", 4); String[] out1 = new String[1]; final String o1 = q[1], m1 = q[2], a1 = q.length > 3 ? q[3] : "[]";
                    be.post(new Runnable() { public void run() { out1[0] = android.webkit.WebView.lab$bridgeNewest(o1, m1, a1); } }, 0);   // on the main thread, as a page's call is
                    be.run(1500); res = "ok -> " + out1[0];
                }
                else if (cmd.equals("threads")) {   // how many threads the app has now, Java ones by name and all of the process's (a thread-leak hunt)
                    java.util.Map<String, Integer> by = new java.util.TreeMap<String, Integer>();
                    for (Thread t : Thread.getAllStackTraces().keySet()) { String k = t.getName().replaceAll("[0-9]+", "#"); Integer c = by.get(k); by.put(k, c == null ? 1 : c + 1); }
                    String[] tasks = new File("/proc/self/task").list();
                    res = "java " + Thread.activeCount() + ", process " + (tasks == null ? "?" : String.valueOf(tasks.length)) + " " + by;
                }
                else if (cmd.equals("histo")) { res = histo(new File(out, "histo-" + p[1] + ".txt")); }   // what holds memory (a long run's leak hunt)
                else if (cmd.equals("rotate")) { be.setOrientation(p[1]); Droid.requestLayout(); be.run(200); res = "ok"; }
                else if (cmd.equals("shot")) { be.run(50); be.screenshot(new File(out, p[1] + ".png")); res = "saved " + p[1] + ".png"; NativeBench.stuck(); }
                else if (cmd.equals("dump")) {
                    be.run(50);
                    AwtCanvas.trace = new StringBuilder(); AwtCanvas.traced = 0;
                    try { File tmp = File.createTempFile("trace", ".png"); be.screenshot(tmp); tmp.delete(); } catch (Throwable t) { AwtCanvas.trace.append("trace failed: ").append(t).append('\n'); }
                    String drawn = AwtCanvas.trace.toString(); AwtCanvas.trace = null;
                    write(new File(out, p[1] + ".tree.txt"), be.dump() + (drawn.isEmpty() ? "" : "\n# drawn (screen position and size)\n" + drawn));
                    res = "saved " + p[1] + ".tree.txt"; }
                else if (cmd.equals("explore")) { if (exploreMark < 0) { smoothFirst = smoothness(be); exploreMark = be.log.size(); System.out.println(EXPLORE_MARK); System.out.flush(); } res = explore(be, Integer.parseInt(p[1])); }
                else if (cmd.equals("tapdrawn")) { float[] at = drawnAt(be, s.substring(9)); boolean done = at != null && be.tapXY(at[0], at[1]); res = at == null ? "FAIL (no such text drawn)" : done ? "ok" : "FAIL (nothing handles a tap there)"; if (!res.equals("ok")) ok = false; be.run(150); }
                else if (cmd.equals("field")) { String want = s.length() > 6 ? s.substring(6) : ""; String got = BenchIme.text.toString(); res = got.equals(want) ? "PASS" : "FAIL (the field has '" + got + "')"; if (!res.equals("PASS")) ok = false; }
                else if (cmd.equals("newfield")) { BenchIme.field(Integer.parseInt(p[1]), p.length > 2 ? Integer.parseInt(p[2]) : 0); be.run(300); res = "ok (keyboard " + BenchIme.keyboardHeight + " px tall)"; }
                else if (cmd.equals("widgets")) { be.run(2500); File[] fs = lab.droid.Widgets.folder().listFiles(); int n = 0; if (fs != null) for (File f : fs) if (f.getName().endsWith(".png")) { java.nio.file.Files.copy(f.toPath(), new File(out, p[1] + "-" + f.getName()).toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING); n++; } res = n > 0 ? "ok (" + n + " widget pictures)" : "FAIL (no widget drawn)"; if (n == 0) ok = false; }
                else if (cmd.equals("tapwidget")) { lab.droid.Widgets.click(Integer.parseInt(p[1]), p.length > 2 ? Integer.parseInt(p[2]) : -1); be.run(600); res = "ok"; }
                else if (cmd.equals("expect")) { String sel = s.substring(7); res = be.find(sel) != null ? "PASS" : "FAIL"; if (res.equals("FAIL")) ok = false; }
                else if (cmd.equals("expectnot")) { String sel = s.substring(10); res = be.find(sel) == null ? "PASS" : "FAIL"; if (res.equals("FAIL")) ok = false; }
                else res = "unknown step";
            } catch (Throwable t) { res = "FAIL " + t; ok = false; t.printStackTrace(); }
            md.append("- `").append(s).append("` -> ").append(res).append('\n');
        }
        step = "smoothness probe"; stepAt = System.currentTimeMillis();
        // measured on the first screen, before any exploring taps, so rounds stay comparable
        String smooth = smoothFirst != null ? smoothFirst : ok || be.root != null ? smoothness(be) : "";
        boolean crashed = false;
        // a crash the runtime caught, or one Compose caught in composition (the screen then stays empty)
        int launchEnd = exploreMark < 0 ? be.log.size() : Math.min(exploreMark, be.log.size());
        for (String l : be.log.subList(0, launchEnd)) if (isError(l)) crashed = true;
        if (crashed) ok = false;
        StringBuilder head = new StringBuilder("SUMMARY: ").append(ok ? "PASS" : "FAIL").append(crashed ? " (app errors logged)" : "").append("\n\n## Steps\n").append(md);
        String nat = NativeBench.report(); if (nat != null) { head.append("\n## The app's native code\n").append(nat); System.out.print(nat); }
        head.append("\n## Missing Android features hit\n");
        for (String l : be.log) if (l.startsWith("droid-missing")) head.append("- ").append(l.substring(15)).append('\n');
        // every error's first line, even when it scrolled out of the log tail below (DuckDuckGo's did)
        if (crashed) {
            head.append("\n## App errors (first line of each)\n");
            java.util.LinkedHashSet<String> seen = new java.util.LinkedHashSet<String>();
            for (String l : be.log.subList(0, launchEnd)) if (isError(l)) { String f = l.split("\n", 2)[0]; if (f.length() > 300) f = f.substring(0, 300); seen.add(f); }
            int n = 0; for (String f : seen) { if (++n > 30) { head.append("- …and ").append(seen.size() - 30).append(" more\n"); break; } head.append("- ").append(f).append('\n'); }
        }
        if (exploreMark >= 0) {
            head.append("\n## Exploring (taps on the app's screens)\n").append(exploreLog);
            java.util.LinkedHashSet<String> seen = new java.util.LinkedHashSet<String>();
            for (String l : be.log.subList(launchEnd, be.log.size())) if (isError(l)) { String f = l.split("\n", 2)[0]; if (f.length() > 300) f = f.substring(0, 300); seen.add(f); }
            head.append("- errors after taps: ").append(seen.size()).append('\n');
            if (!seen.isEmpty()) { head.append("\n## Errors after taps (first line of each)\n"); int n = 0; for (String f : seen) { if (++n > 20) break; head.append("- ").append(f).append('\n'); } }
        }
        head.append(smooth).append(speed());
        head.append("\n## Notes (system actions)\n"); for (String n : be.notes) head.append("- ").append(n).append('\n');
        head.append("\n## Log (last 200 lines)\n```\n");
        for (String l : be.log.subList(Math.max(0, be.log.size() - 200), be.log.size())) head.append(l).append('\n');
        head.append("```\n");
        write(new File(out, "headless.md"), head.toString());
        System.out.println(head.substring(0, Math.min(head.length(), 4000)));
        System.exit(0);
    }
    /** after two full collections, the classes with the most live objects (jcmd GC.class_histogram), for leak hunts */
    static String histo(File f) {
        try {
            for (int i = 0; i < 2; i++) { System.gc(); Thread.sleep(200); }
            String pid = String.valueOf(ProcessHandle.current().pid());
            Process pr = new ProcessBuilder("jcmd", pid, "GC.class_histogram").redirectErrorStream(true).redirectOutput(f).start();
            pr.waitFor(); Runtime rt = Runtime.getRuntime();
            int acts = 0; java.util.List<String> lines = java.nio.file.Files.readAllLines(f.toPath());
            StringBuilder top = new StringBuilder();
            for (String l : lines) if (l.contains("lab.lifecheck") || l.contains("android.app.Activity ")) top.append(l.trim().replaceAll("\\s+", " ")).append("; ");
            return "saved " + f.getName() + ", heap " + (rt.totalMemory() - rt.freeMemory()) / 1048576 + " MB in use" + (top.length() > 0 ? "; " + top : "");
        } catch (Throwable t) { return "FAIL " + t; }
    }
    static boolean isError(String l) { return l.startsWith("droid-crash") || l.startsWith("E/ComposeInternal: Error was captured"); }
    static int exploreMark = -1;
    static String smoothFirst;
    /** in the console: what follows came from the exploring taps, not the launch (the survey ranker cuts there) */
    static final String EXPLORE_MARK = "== bench: exploring past the first screen ==";
    static final StringBuilder exploreLog = new StringBuilder();
    static final java.util.List<Double> tapMs = new java.util.ArrayList<Double>(); static long tapDropped;
    /** tap response and frame rate over the exploring taps (the bench's JVM, not an iPhone: for comparing rounds) */
    static String speed() {
        if (tapMs.isEmpty()) return "";
        java.util.List<Double> s = new java.util.ArrayList<Double>(tapMs); java.util.Collections.sort(s);
        double frames = 90.0 * s.size(), fps = 60.0 * Math.max(0, frames - tapDropped) / frames;
        return String.format(java.util.Locale.ROOT, "%n## Speed on the bench (taps)%n- tap response: median %.1f ms, worst %.1f ms over %d taps%n- frame rate after taps: %.1f fps (%d of %.0f frames dropped)%n",
            s.get(s.size() / 2), s.get(s.size() - 1), s.size(), fps, tapDropped, frames);
    }
    /** words on things a tap must never press in a survey: paying, sending, deleting, signing in or up, reporting,
     *  calling, installing, leaving; and going back or closing, which the explorer does itself */
    static final java.util.regex.Pattern RISKY = java.util.regex.Pattern.compile(
        "(?i)\\b(buy|pay|purchas|price|subscri|donat|delet|remov|clear|eras|wipe|reset|format|send|post\\b|share|report|call\\b|dial|sms|e-?mail|sign|log ?in|log ?out|regist|account|accept|agree|allow|grant|permission|install|updat|upgrad|premium|pro\\b|order\\b|book\\b|submit|confirm|block|rate\\b|review|feedback|contact|exit|quit|close|back\\b|navigate up|cancel|dismiss|not now|skip|deny|connect|pair|scan|camera|record|wallet|bank|cards?\\b|vpn|start|stop|download|upload|import|export|backup|restore|sync|privacy|terms|licen|website|github|http|www\\.|\\w+\\.(com|org|net)\\b)");
    static String label(HNode n) {
        String t = n.text;
        if ((t == null || t.trim().isEmpty()) && n.owner != null && n.owner.getContentDescription() != null) t = n.owner.getContentDescription().toString();
        if (t == null) return null;
        t = t.trim().replace('\n', ' ');
        return t.length() < 2 || t.length() > 40 ? null : t;
    }
    /** things on the screen a tap can press: a named widget whose tap reaches a handler, or (a screen drawn on a canvas,
     *  as Compose draws) a drawn word with a touch-handling view under it. {label, x, y} with x/y < 0 for a widget */
    static List<Object[]> targets(HeadlessBackend be) {
        List<Object[]> out = new ArrayList<Object[]>(); Set<String> seen = new HashSet<String>();
        if (be.root == null) return out;
        List<HNode> all = new ArrayList<HNode>(); be.root.collect(all, 0, 0, true);
        for (HNode n : all) {
            if (n.kind.equals("edit") || !n.enabled) continue;
            String l = label(n); if (l == null || RISKY.matcher(l).find() || !seen.add(l.toLowerCase())) continue;
            boolean handled = false;
            for (HNode u = n; u != null && !handled; u = u.up()) handled = u.isToggle() || u.onTap != null || u.sink != null;
            if (handled) out.add(new Object[] { l, -1f, -1f });
        }
        AwtCanvas.trace = new StringBuilder(); AwtCanvas.traced = 0;
        try { File tmp = File.createTempFile("trace", ".png"); be.screenshot(tmp); tmp.delete(); } catch (Throwable t) { }
        String drawn = AwtCanvas.trace.toString(); AwtCanvas.trace = null;
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?m)^text '(.*)' \\[(-?\\d+),(-?\\d+) (\\d+)x(\\d+)\\]$").matcher(drawn);
        int W = be.screenWidth(), H = be.screenHeight();
        while (m.find()) {
            String l = m.group(1).trim(); if (l.length() < 2 || l.length() > 30 || RISKY.matcher(l).find() || !seen.add(l.toLowerCase())) continue;
            float x = Integer.parseInt(m.group(2)) + Integer.parseInt(m.group(4)) / 2f, y = Integer.parseInt(m.group(3)) + Integer.parseInt(m.group(5)) / 2f;
            if (x < 0 || y < 0 || x >= W || y >= H) continue;
            out.add(new Object[] { l, x, y });
        }
        return out;
    }
    static int overlays() { return Droid.screen == null ? 0 : Droid.screen.getChildCount(); }
    /** types on the keyboard that the app brought up for its own text field: \n is the return key, \b delete */
    static String keys(HeadlessBackend be, String text) {
        lab.droid.TextInput k = be.keyboard;
        if (k == null || !k.active()) return "FAIL (no keyboard is up for a text field the app draws itself)";
        String t = text.replace("\\n", "\n").replace("\\b", "\b");
        for (int i = 0; i < t.length(); ) {   // one key at a time, as a person types
            int cp = t.codePointAt(i); i += Character.charCount(cp);
            if (cp == '\b') k.deleteBackward(); else k.insert(new String(Character.toChars(cp)));
            be.run(20);
        }
        return "ok (typed into " + k.view.getClass().getSimpleName() + ")";
    }
    static String explore(HeadlessBackend be, int max) {
        int taps = 0, opened = 0, errors = 0;
        android.app.Activity home = Droid.top(); int homeDepth = Droid.stack.size();
        Set<String> done = new HashSet<String>();
        while (taps < max) {
            if (Droid.top() != home) break;
            Object[] t = null;
            for (Object[] c : targets(be)) if (!done.contains(((String) c[0]).toLowerCase())) { t = c; break; }
            if (t == null) break;
            String l = (String) t[0]; done.add(l.toLowerCase());
            step = "explore: tap '" + l + "'"; stepAt = System.currentTimeMillis();
            int mark = be.log.size(), depth = Droid.stack.size(), ov = overlays(), shows = be.keyboardShows; String before = be.dump();
            boolean hit; HNode tn = null;
            if ((Float) t[1] < 0) { tn = be.find("text:" + l); if (tn == null) for (HNode h : all(be)) if (l.equals(label(h))) { tn = h; break; } }
            long tap0 = System.nanoTime(), idle0 = be.runWallNs;
            if ((Float) t[1] < 0) hit = tn != null && be.tapAt(tn);
            else hit = be.tapXY((Float) t[1], (Float) t[2]);
            long tapNs = System.nanoTime() - tap0 - (be.runWallNs - idle0);   // the hold between finger down and up isn't work
            if (!hit) continue;
            taps++;
            // tap response: the tap's own handling plus the main-thread work up to the end of the first frame after it
            // (when the screen shows the result), at most 100 ms on; frame rate: 60 Hz frames lost over the 1.5 s after
            // the tap. (Up to round 28 this counted all main-thread work in the 100 ms: with the app's native code
            // running, time is real and that window holds every frame of the tap's animation, Dec 29.)
            long b0 = be.busyNs, d0 = be.droppedFrames, f0 = lab.droid.Frames.count; int waited = 0;
            while (waited < 100 && lab.droid.Frames.count <= f0) { be.run(4); waited += 4; }
            tapMs.add((tapNs + be.busyNs - b0) / 1e6);
            be.run(Math.max(0, 1500 - waited));
            tapDropped += be.droppedFrames - d0;
            String err = null;
            for (String x : be.log.subList(mark, be.log.size())) if (isError(x)) { err = x.split("\n", 2)[0]; if (err.length() > 200) err = err.substring(0, 200); break; }
            // a tap that brought up the keyboard for a text box the app draws itself (Compose): type a few keys and
            // a delete, as a person would, and see that the app takes them
            String kb = "";
            if (be.keyboardShows > shows && be.keyboard != null && be.keyboard.active() && Droid.top() == home) {
                int km = be.log.size(); String b4 = be.dump() + drawn(be);
                keys(be, "ab\\b"); be.run(500);
                String kerr = null;
                for (String x : be.log.subList(km, be.log.size())) if (isError(x)) { kerr = x.split("\n", 2)[0]; if (kerr.length() > 200) kerr = kerr.substring(0, 200); break; }
                String after = be.dump() + drawn(be);
                kb = kerr != null ? "; keyboard came up, typing hit an error" : !after.equals(b4) ? "; keyboard came up, typed text showed" : "; keyboard came up, typed text didn't show";
                if (err == null && kerr != null) err = kerr;
                lab.droid.TextInput.hide(); be.hideKeyboard();
            }
            if (err != null) errors++;
            dismissErrorBoxes(be);
            String what;
            android.app.Activity now = Droid.top();
            boolean dialog = now == home && android.app.Dialog.lab$showing(home);
            if (now != home && now != null && Droid.stack.size() > depth) { what = "opened " + now.getClass().getSimpleName(); opened++; }
            else if (now == null || Droid.stack.size() < homeDepth) what = "the app closed its screen";
            else if (dialog) { what = "opened a dialog"; opened++; }
            else if (overlays() > ov) { what = "opened a menu or pop-up"; opened++; }
            else what = be.dump().equals(before) ? "nothing changed" : "the screen changed";
            exploreLog.append("- tap '").append(l).append("' -> ").append(what).append(kb).append(err == null ? "" : "; error: " + err).append('\n');
            // back to the first screen: close what the tap opened, and nothing else (a back press on the first screen
            // would close the app)
            for (int i = 0; i < 4 && Droid.stack.size() > homeDepth; i++) { be.back(); be.run(800); dismissErrorBoxes(be); }
            if (Droid.top() == home && android.app.Dialog.lab$showing(home)) { be.back(); be.run(600); dismissErrorBoxes(be); }
            while (Droid.top() == home && overlays() > ov) Droid.removeOverlay(Droid.screen.getChildAt(Droid.screen.getChildCount() - 1));
            be.run(200);
            if (Droid.top() != home) { exploreLog.append("- (couldn't get back to the first screen; stopped exploring)\n"); break; }
        }
        return taps + " taps, " + opened + " opened a screen, dialog or menu, " + errors + " with an error";
    }
    /** the words drawn on screen (canvas-drawn apps like Compose), to see typed text appear */
    static String drawn(HeadlessBackend be) {
        AwtCanvas.trace = new StringBuilder(); AwtCanvas.traced = 0;
        try { File tmp = File.createTempFile("trace", ".png"); be.screenshot(tmp); tmp.delete(); } catch (Throwable t) { /* no picture: compare the tree alone */ }
        String d = AwtCanvas.trace.toString(); AwtCanvas.trace = null;
        return d;
    }
    /** the bench's own "The app hit an error" boxes: closed as a tap would close them */
    static void dismissErrorBoxes(HeadlessBackend be) {
        if (Droid.screen == null) return;
        for (int i = Droid.screen.getChildCount() - 1; i >= 0; i--) {
            android.view.View v = Droid.screen.getChildAt(i);
            if (v instanceof android.widget.TextView && String.valueOf(((android.widget.TextView) v).getText()).startsWith("The app hit an error")) v.performClick();
        }
        be.run(100);
    }
    static List<HNode> all(HeadlessBackend be) { List<HNode> a = new ArrayList<HNode>(); if (be.root != null) be.root.collect(a, 0, 0, true); return a; }
    static volatile String step = "start";
    static volatile long stepAt = System.currentTimeMillis();
    /** a step stuck for 30 s or more: print where the main thread is and how full the heap is, every 30 s, so a hang
     *  shows its cause in the console even if the JVM can't be made to dump its threads later */
    static volatile boolean heapShown;
    /** once, when the heap is three-quarters full during a stuck step: what fills it (the JDK's class histogram) and where
     *  every other running thread is, since the allocating thread is often not the main one */
    static void heapReport(StringBuilder b) {
        try {
            String pid = java.lang.management.ManagementFactory.getRuntimeMXBean().getName().split("@")[0];
            Process p = new ProcessBuilder(System.getProperty("java.home") + "/bin/jcmd", pid, "GC.class_histogram").redirectErrorStream(true).start();
            BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream(), "UTF-8")); String l; int n = 0;
            b.append("droid-watch: heap by class (top 20)\n");
            while ((l = r.readLine()) != null) { if (n++ < 23) b.append('\t').append(l).append('\n'); }
            p.waitFor();
        } catch (Throwable t) { b.append("droid-watch: no class histogram: ").append(t).append('\n'); }
        for (Map.Entry<Thread, StackTraceElement[]> e : Thread.getAllStackTraces().entrySet()) {
            Thread t = e.getKey();
            if (t.getState() != Thread.State.RUNNABLE || t.getName().equals("droid-watch") || e.getValue().length == 0) continue;
            b.append("droid-watch: thread ").append(t.getName()).append('\n');
            StackTraceElement[] st = e.getValue();
            for (int i = 0; i < Math.min(st.length, 12); i++) b.append("\tat ").append(st[i]).append('\n');
        }
    }
    private static void watch(final Thread main) {
        Thread w = new Thread(new Runnable() { public void run() {
            while (true) {
                try { Thread.sleep(30000); } catch (InterruptedException e) { return; }
                long stuck = System.currentTimeMillis() - stepAt;
                if (stuck < 30000) continue;
                Runtime rt = Runtime.getRuntime();
                StringBuilder b = new StringBuilder("droid-watch: step '").append(step).append("' running ").append(stuck / 1000).append(" s, heap ")
                    .append((rt.totalMemory() - rt.freeMemory()) >> 20).append(" of ").append(rt.maxMemory() >> 20).append(" MB; main thread ").append(main.getState()).append('\n');
                StackTraceElement[] st = main.getStackTrace();
                for (int i = 0; i < Math.min(st.length, 40); i++) b.append("\tat ").append(st[i]).append('\n');
                long used = rt.totalMemory() - rt.freeMemory();
                if (!heapShown && used > rt.maxMemory() / 4 * 3) { heapShown = true; heapReport(b); }
                System.err.print(b); System.err.flush();
            }
        }}, "droid-watch");
        w.setDaemon(true); w.start();
    }
    /**
     * Smoothness probe, after the steps. Idle second: a still screen should need no layout and no slow main-thread work
     * (a layout every frame means something requests layout from drawing or layout callbacks). Full relayout: the time
     * to measure and lay out the whole screen once JIT-warm, the cost of any requestLayout in this runtime.
     */
    static String smoothness(HeadlessBackend be) {
        StringBuilder r = new StringBuilder("\n## Smoothness\n");
        try {
            be.run(500);
            Droid.layoutPasses = 0; Droid.measures = 0; be.maxTaskNs = 0; be.slowTasks = 0; be.tasks = 0;
            Droid.layoutTrace = new java.util.HashMap<String, Integer>();
            be.run(1000);
            java.util.Map<String, Integer> trace = Droid.layoutTrace; Droid.layoutTrace = null;
            int idleLayouts = Droid.layoutPasses, idleMeasures = Droid.measures, idleSlow = be.slowTasks; long idleMax = be.maxTaskNs;
            // full relayout: every view asks for layout (a rotation, or a change at the root); one-view relayout: a leaf deep
            // in the tree asks (a text or image change), which the measure cache keeps to the path from it to the root
            long[] t = new long[9], u = new long[9]; int perPass = 0, perLeaf = 0;
            android.view.View leaf = deepest(Droid.screen);
            for (int i = 0; i < t.length; i++) {
                forceAll(Droid.screen);
                Droid.measures = 0; long t0 = System.nanoTime(); Droid.layoutNow(); t[i] = System.nanoTime() - t0; perPass = Droid.measures;
                leaf.forceLayout(); for (android.view.ViewParent p = leaf.getParent(); p instanceof android.view.View; p = p.getParent()) ((android.view.View) p).forceLayout();
                Droid.measures = 0; t0 = System.nanoTime(); Droid.layoutNow(); u[i] = System.nanoTime() - t0; perLeaf = Droid.measures;
            }
            long[] warm = java.util.Arrays.copyOfRange(t, 4, t.length); java.util.Arrays.sort(warm);
            long[] warmLeaf = java.util.Arrays.copyOfRange(u, 4, u.length); java.util.Arrays.sort(warmLeaf);
            r.append("- idle layouts: ").append(idleLayouts).append(" in 1 s (").append(idleMeasures).append(" views measured)\n");
            r.append("- idle main thread: longest task ").append(idleMax / 1000000).append(" ms, ").append(idleSlow).append(" over 16 ms\n");
            r.append(String.format(java.util.Locale.ROOT, "- full relayout: %.1f ms, %d views measured%n", warm[warm.length / 2] / 1e6, perPass));
            r.append(String.format(java.util.Locale.ROOT, "- one-view relayout: %.2f ms, %d views measured%n", warmLeaf[warmLeaf.length / 2] / 1e6, perLeaf));
            if (idleLayouts > 3) {
                java.util.List<java.util.Map.Entry<String, Integer>> es = new java.util.ArrayList<java.util.Map.Entry<String, Integer>>(trace.entrySet());
                java.util.Collections.sort(es, new java.util.Comparator<java.util.Map.Entry<String, Integer>>() { public int compare(java.util.Map.Entry<String, Integer> a, java.util.Map.Entry<String, Integer> b) { return b.getValue() - a.getValue(); } });
                for (int i = 0; i < Math.min(3, es.size()); i++) r.append("- idle layout requested by (").append(es.get(i).getValue()).append("x): ").append(es.get(i).getKey()).append('\n');
            }
        } catch (Throwable e) { r.append("- probe failed: ").append(e).append('\n'); }
        return r.toString();
    }
    static void forceAll(android.view.View v) {
        v.forceLayout();
        if (v instanceof android.view.ViewGroup) { android.view.ViewGroup g = (android.view.ViewGroup) v; for (int i = 0; i < g.getChildCount(); i++) forceAll(g.getChildAt(i)); }
    }
    static android.view.View deepest(android.view.View v) {
        android.view.View best = v; int bestD = -1;
        java.util.ArrayDeque<Object[]> q = new java.util.ArrayDeque<Object[]>(); q.add(new Object[]{v, 0});
        while (!q.isEmpty()) { Object[] e = q.poll(); android.view.View x = (android.view.View) e[0]; int d = (Integer) e[1];
            if (d > bestD && x.getVisibility() == android.view.View.VISIBLE) { best = x; bestD = d; }
            if (x instanceof android.view.ViewGroup) { android.view.ViewGroup g = (android.view.ViewGroup) x; for (int i = 0; i < g.getChildCount(); i++) q.add(new Object[]{g.getChildAt(i), d + 1}); } }
        return best;
    }
    static boolean run(Runnable r) { r.run(); return true; }
    static void write(File f, String s) throws IOException { Writer w = new OutputStreamWriter(new FileOutputStream(f), "UTF-8"); w.write(s); w.close(); }

    /** If the run is still going at 150 s and 240 s, write every thread's stack (a hang report that needs no signals). */
    static void watchdog(final File f) {
        Thread w = new Thread(new Runnable() { public void run() {
            long[] at = { 150000, 240000 }; long t0 = System.currentTimeMillis();
            for (long t : at) {
                try { Thread.sleep(Math.max(0, t0 + t - System.currentTimeMillis())); } catch (InterruptedException e) { return; }
                StringBuilder b = new StringBuilder("== threads at " + (t / 1000) + " s\n");
                for (Map.Entry<Thread, StackTraceElement[]> e : Thread.getAllStackTraces().entrySet()) {
                    Thread th = e.getKey(); if (th == Thread.currentThread()) continue;
                    b.append('"').append(th.getName()).append("\" ").append(th.getState()).append('\n');
                    for (StackTraceElement el : e.getValue()) b.append("\tat ").append(el).append('\n');
                    b.append('\n');
                }
                try (Writer o = new OutputStreamWriter(new FileOutputStream(f, true), "UTF-8")) { o.write(b.toString()); } catch (IOException e) { }
            }
        } }, "lab-watchdog");
        w.setDaemon(true); w.start();
    }
}
