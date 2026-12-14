package lab.droid.headless;

import java.io.*;
import java.util.*;
import lab.droid.Droid;

/**
 * Run a converted app headless and follow a steps file:
 *   java -cp runtime-headless.jar:app.jar lab.droid.headless.Main <bundle dir> <out dir> [steps file]
 * Steps (one per line): tap <sel> | long <sel> | type <sel> <text> | back | wait <ms> | shot <name> | dump <name>
 *   | expect <sel> | expectnot <sel> | rotate portrait|landscape          sel = text:Hello | id:button_ok | class:EditText
 * Writes <out>/headless.md (SUMMARY line, log, notes), screenshots and view-tree dumps.
 */
public final class Main {
    /** LAB_PERF=1: time each tap and name the view classes that took longest (local profiling) */
    static final boolean PERF = System.getenv("LAB_PERF") != null;
    public static void main(String[] a) throws Exception {
        if (PERF) Droid.perf = true;
        File bundle = new File(a[0]), out = new File(a[1]); out.mkdirs();
        watchdog(new File(out.getParentFile(), "threads-stuck.txt"));
        List<String> steps = new ArrayList<String>();
        if (a.length > 2) { BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(a[2]), "UTF-8")); String l; while ((l = r.readLine()) != null) if (!l.trim().isEmpty() && !l.trim().startsWith("#")) steps.add(l.trim()); r.close(); }
        else { steps.add("wait 1500"); steps.add("shot start"); steps.add("dump start"); }
        HeadlessBackend be = new HeadlessBackend(bundle, new File(out, "data"), 390, 844 - 47 - 34, 3);
        StringBuilder md = new StringBuilder();
        boolean ok = true;
        try { Droid.start(be); be.run(300); }
        catch (Throwable t) { StringWriter sw = new StringWriter(); t.printStackTrace(new PrintWriter(sw)); md.append("## start failed\n```\n").append(sw).append("```\n"); ok = false; }
        for (String s : steps) {
            if (!ok && !s.startsWith("shot") && !s.startsWith("dump")) break;
            String[] p = s.split(" ", 3); String cmd = p[0];
            String res;
            try {
                if (cmd.equals("wait")) { be.run(Long.parseLong(p[1])); res = "ok"; }
                else if (cmd.equals("waitfor")) { long lim = System.currentTimeMillis() + Long.parseLong(p[1]); String sel = s.substring(s.indexOf(' ', 8) + 1); while (be.find(sel) == null && System.currentTimeMillis() < lim) be.run(100); res = be.find(sel) != null ? "ok" : "gave up after " + p[1] + " ms"; }   // up to that many real ms
                else if (PERF && cmd.equals("tap")) { long b0 = be.busyNs, t0 = System.nanoTime(); Droid.perfSelfTop(0); HNode n = be.find(s.substring(4)); boolean done = n != null && be.tapAt(n); long tap = System.nanoTime() - t0; be.run(400); res = (done ? "ok" : "FAIL") + " (tap " + tap / 1000000 + " ms, then " + (be.busyNs - b0) / 1000000 + " ms of main-thread work; " + Droid.perfSelfTop(6) + ")"; if (!done) ok = false; }
                else if (cmd.equals("tap") || cmd.equals("long")) { String sel = s.substring(cmd.length() + 1); HNode n = be.find(sel); if (n == null) { res = "FAIL (not found)"; ok = false; } else { HNode ln = n; while (ln != null && ln.onLong == null) ln = ln.up(); boolean done = cmd.equals("long") ? (ln != null && run(ln.onLong)) : be.tapAt(n); res = done ? "ok" : "FAIL (nothing handles a tap there)"; if (!done) ok = false; } be.run(400); }
                else if (cmd.equals("type")) { HNode n = be.find(p[1]); res = n != null && be.type(n, p.length > 2 ? p[2] : "") ? "ok" : "FAIL"; if (!res.equals("ok")) ok = false; be.run(200); }
                else if (cmd.equals("back")) { be.back(); be.run(400); res = "ok"; }
                else if (cmd.equals("rotate")) { be.setOrientation(p[1]); Droid.requestLayout(); be.run(200); res = "ok"; }
                else if (cmd.equals("shot")) { be.run(50); be.screenshot(new File(out, p[1] + ".png")); res = "saved " + p[1] + ".png"; }
                else if (cmd.equals("dump")) { be.run(50); write(new File(out, p[1] + ".tree.txt"), be.dump()); res = "saved " + p[1] + ".tree.txt"; }
                else if (cmd.equals("expect")) { String sel = s.substring(7); res = be.find(sel) != null ? "PASS" : "FAIL"; if (res.equals("FAIL")) ok = false; }
                else if (cmd.equals("expectnot")) { String sel = s.substring(10); res = be.find(sel) == null ? "PASS" : "FAIL"; if (res.equals("FAIL")) ok = false; }
                else res = "unknown step";
            } catch (Throwable t) { res = "FAIL " + t; ok = false; t.printStackTrace(); }
            md.append("- `").append(s).append("` -> ").append(res).append('\n');
        }
        boolean crashed = false;
        for (String l : be.log) if (l.startsWith("droid-crash")) crashed = true;
        if (crashed) ok = false;
        StringBuilder head = new StringBuilder("SUMMARY: ").append(ok ? "PASS" : "FAIL").append(crashed ? " (app errors logged)" : "").append("\n\n## Steps\n").append(md);
        head.append("\n## Missing Android features hit\n");
        for (String l : be.log) if (l.startsWith("droid-missing")) head.append("- ").append(l.substring(15)).append('\n');
        head.append("\n## Notes (system actions)\n"); for (String n : be.notes) head.append("- ").append(n).append('\n');
        head.append("\n## Log (last 200 lines)\n```\n");
        for (String l : be.log.subList(Math.max(0, be.log.size() - 200), be.log.size())) head.append(l).append('\n');
        head.append("```\n");
        write(new File(out, "headless.md"), head.toString());
        System.out.println(head.substring(0, Math.min(head.length(), 4000)));
        System.exit(0);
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
