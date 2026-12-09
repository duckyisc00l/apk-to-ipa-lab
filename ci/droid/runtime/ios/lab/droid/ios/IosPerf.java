package lab.droid.ios;

import java.util.concurrent.TimeUnit;
import lab.droid.Droid;
import lab.droid.Frames;
import org.robovm.apple.dispatch.DispatchQueue;

/**
 * Smoothness probe, only when the app is started with DROID_PERF=1 (the lab's Simulator runs do this; a normal launch
 * costs one boolean check). It does not trust the display link (a Simulator with no window on screen slows it to about
 * 1 Hz): a heartbeat on the main queue every 4 ms finds every stall of the main thread, which is what a person feels
 * as a dropped frame. Once a second while the app draws, it logs the frames the runtime drew, stalls past one 60 Hz
 * frame (16.7 ms) and past three, the longest, and the runtime's own work per frame (animations, scrolling, layout).
 * It also logs launch to first frame (DROID_LAUNCH_MS is the launch time the lab passes in) and each tap's time to the
 * next drawn frame. A watchdog thread logs the main thread's Java stack while it has been busy for over 0.7 s (a few
 * samples per stall), so a freeze names the code it sits in.
 */
final class IosPerf {
    static final boolean ON = "1".equals(System.getenv("DROID_PERF"));
    static final long MAIN_MS = System.currentTimeMillis();
    private static boolean started, first;
    private static long last, windowStart, framesSeen, longest, longestAll;
    private static int stalls, bigStalls, stallsAll, bigAll, seconds;
    private static long workNs, workMax, workMaxAll; private static int work;
    private static long tapAt, tapFrame;
    // phase totals at the last beat: a stall is split into what ran inside it
    private static long frameNs, pFrame, pPosted, pInflate, pLayout, pDraw; private static int pDraws, pInflates, bigLogged;
    private static final Runnable BEAT = new Runnable() { public void run() { beat(); } };

    static void start() {
        if (!ON || started) return;
        started = true; Droid.perf = true;
        DispatchQueue.getMainQueue().async(BEAT);
        final Thread main = Thread.currentThread();
        Thread w = new Thread(new Runnable() { public void run() { watch(main); } }, "droid-perf-watchdog");
        w.setDaemon(true); w.start();
    }

    private static volatile long beatAt;
    /** samples the main thread's stack while a stall runs past 0.7 s: at most 6 samples a stall and 60 in all */
    private static void watch(Thread main) {
        long stall = 0, lastSample = 0; int inStall = 0, all = 0;
        while (all < 60) {
            try { Thread.sleep(100); } catch (InterruptedException e) { return; }
            long b = beatAt, t = System.nanoTime();
            if (b == 0 || t - b < 700000000L) continue;
            if (b != stall) { stall = b; inStall = 0; lastSample = 0; }
            if (inStall >= 6 || t - lastSample < 700000000L) continue;
            lastSample = t; inStall++; all++;
            StringBuilder sb = new StringBuilder("perf: main thread busy ").append((t - b) / 1000000).append(" ms, at: ");
            try {
                StackTraceElement[] st = main.getStackTrace();
                if (st == null || st.length == 0) sb.append("(no stack)");
                int n = 0;
                for (int i = 0; st != null && i < st.length && n < 28; i++) {
                    String c = st[i].getClassName();
                    if (c.startsWith("java.lang.Thread") || c.startsWith("dalvik.system.VMStack")) continue;
                    if (n++ > 0) sb.append(" < ");
                    sb.append(c.substring(c.lastIndexOf('.') + 1)).append('.').append(st[i].getMethodName());
                    if (st[i].getLineNumber() > 0) sb.append(':').append(st[i].getLineNumber());
                }
            } catch (Throwable e) { sb.append("(stack unavailable: ").append(e).append(')'); }
            Droid.log(sb.toString());
        }
    }

    /** the runtime's work in one frame (called by the backend around Frames' pass) */
    static void work(long ns) { frameNs += ns; workNs += ns; work++; if (ns > workMax) workMax = ns; }
    /** a tap ended: time it to the next frame the runtime draws */
    static void tap(String what) { tapAt = System.nanoTime(); tapFrame = Frames.count; tapWhat = what; }
    private static String tapWhat;
    private static long selfReset;
    /** what a tap hit, for the log: its description or text, else the first text inside it, else its id */
    static String label(android.view.View v) {
        if (v == null) return "?";
        for (android.view.View x = v; x != null; x = x.getParent() instanceof android.view.View ? (android.view.View) x.getParent() : null) {
            CharSequence d = x.getContentDescription();
            if (d != null && d.length() > 0) return d.toString();
            String t = text(x, 3);
            if (t != null) return t;
        }
        return "#" + Integer.toHexString(v.getId());
    }
    private static String text(android.view.View v, int depth) {
        if (v instanceof android.widget.TextView) { CharSequence t = ((android.widget.TextView) v).getText(); if (t != null && t.length() > 0) return t.toString(); }
        if (depth > 0 && v instanceof android.view.ViewGroup) {
            android.view.ViewGroup g = (android.view.ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) { String t = text(g.getChildAt(i), depth - 1); if (t != null) return t; }
        }
        return null;
    }

    private static void beat() {
        long t = System.nanoTime(); beatAt = t;
        try { check(t); } catch (Throwable e) { Droid.log("perf: probe error " + e); }
        DispatchQueue.getMainQueue().after(4, TimeUnit.MILLISECONDS, BEAT);
    }
    private static void check(long t) {
        if (!first && Droid.layouts > 0) {
            first = true;
            String launch = System.getenv("DROID_LAUNCH_MS");
            long now = System.currentTimeMillis(), at = -1;
            try { if (launch != null) at = Long.parseLong(launch.trim()); } catch (NumberFormatException ignored) {}
            Droid.log("perf: first frame " + (at > 0 ? (now - at) + " ms after launch, " : "") + (now - MAIN_MS) + " ms after main()");
        }
        if (tapAt != 0 && (Frames.count > tapFrame || t - tapAt > 300000000L)) {
            if (Frames.count > tapFrame) Droid.log("perf: tap to frame " + (t - tapAt) / 100000 / 10.0 + " ms (" + tapWhat + ")");
            else Droid.log("perf: tap redrew nothing in the runtime within 300 ms (" + tapWhat + ": a native control, or nothing to change)");
            tapAt = 0;
        }
        if (last == 0) { last = windowStart = t; framesSeen = Frames.count; return; }
        long gap = t - last; last = t;
        if (gap > 50000000L && bigLogged < 60) {   // where a stall went: the runtime's own phases, the rest is UIKit and the system
            bigLogged++;
            long fr = frameNs - pFrame, po = Droid.perfPosted - pPosted, in = Droid.perfInflate - pInflate, la = Droid.perfLayout - pLayout, dr = Droid.perfDraw - pDraw;
            long other = gap - fr - po - dr;
            Droid.log("perf: stall " + gap / 1000000 + " ms = app code (taps, posts) " + po / 1000000 + " ms (inflating " + in / 1000000 + " ms, " + (Droid.perfInflates - pInflates)
                + " layouts), frame pass " + fr / 1000000 + " ms (measure+layout " + la / 1000000 + " ms), drawing " + dr / 1000000 + " ms (" + (Droid.perfDraws - pDraws)
                + " views), other " + Math.max(0, other) / 1000000 + " ms");
            if (la > 30000000L || in > 30000000L) Droid.log("perf:   by view class (own ms x calls): " + Droid.perfSelfTop(8));
        }
        if (gap > 50000000L || t - selfReset > 2000000000L) { if (gap <= 50000000L) Droid.perfSelfTop(0); selfReset = t; }
        pFrame = frameNs; pPosted = Droid.perfPosted; pInflate = Droid.perfInflate; pLayout = Droid.perfLayout; pDraw = Droid.perfDraw;
        pDraws = Droid.perfDraws; pInflates = Droid.perfInflates;
        if (gap > 16700000L) { stalls++; stallsAll++; }
        if (gap > 50000000L) { bigStalls++; bigAll++; }
        if (gap > longest) longest = gap;
        if (t - windowStart >= 1000000000L) {
            long drawn = Frames.count - framesSeen;
            if (drawn > 0) {   // only seconds in which the app drew something
                seconds++;
                if (longest > longestAll) longestAll = longest;
                if (workMax > workMaxAll) workMaxAll = workMax;
                Droid.log("perf: " + drawn + " frames, main thread stalls " + stalls + " over 16.7 ms, " + bigStalls + " over 50 ms, longest "
                    + longest / 100000 / 10.0 + " ms, runtime work " + (work == 0 ? 0 : workNs / work / 1000) + " us avg, " + workMax / 1000 + " us max"
                    + " | so far " + seconds + " s drawing, " + stallsAll + " stalls, " + bigAll + " over 50 ms, longest " + longestAll / 100000 / 10.0
                    + " ms, work max " + workMaxAll / 1000 + " us");
            }
            windowStart = t; stalls = 0; bigStalls = 0; longest = 0; workNs = 0; work = 0; workMax = 0; framesSeen = Frames.count;
        }
    }
}
