package lab.droid.ios;

import lab.droid.Droid;
import lab.droid.Frames;
import org.robovm.apple.coreanimation.CADisplayLink;
import org.robovm.apple.foundation.NSRunLoop;
import org.robovm.apple.foundation.NSRunLoopMode;

/**
 * Smoothness probe, only when the app is started with DROID_PERF=1 (the lab's Simulator runs do this; a normal launch
 * costs one boolean check). A second display link watches every refresh and logs, once a second while anything moves:
 * the frame rate, refreshes missed (the main thread was busy past a refresh), the longest gap, and the most time the
 * runtime spent in one frame's work (animations, scrolling, layout). It also logs launch to first frame (DROID_LAUNCH_MS
 * is the launch time the lab passes in) and each tap's time to the next drawn frame.
 */
final class IosPerf {
    static final boolean ON = "1".equals(System.getenv("DROID_PERF"));
    static final long MAIN_MS = System.currentTimeMillis();
    private static CADisplayLink link;
    private static double last, windowStart; private static int frames, missed, missedAll, framesAll; private static double worst, worstAll;
    private static long workNs, workMax, workMaxAll, framesSeen; private static int work;
    private static long tapAt, tapFrame; private static boolean first;

    static void start() {
        if (!ON || link != null) return;
        try {
            link = new CADisplayLink(new CADisplayLink.OnUpdateListener() { public void onUpdate(CADisplayLink l) { tick(l); } });
            link.setPreferredFramesPerSecond(0);
            link.addToRunLoop(NSRunLoop.getMain(), NSRunLoopMode.Common);
        } catch (Throwable t) { Droid.log("perf: no display link: " + t); }
    }

    /** the runtime's work in one frame (called by the backend around Frames' pass) */
    static void work(long ns) { workNs += ns; work++; if (ns > workMax) workMax = ns; }
    /** a tap ended: time it to the next frame the runtime draws */
    static void tap() { tapAt = System.nanoTime(); tapFrame = Frames.count; }

    private static void tick(CADisplayLink l) {
        double t = l.getTimestamp(), dur = l.getDuration();
        if (!first && Droid.layouts > 0) {
            first = true;
            String launch = System.getenv("DROID_LAUNCH_MS");
            long now = System.currentTimeMillis();
            Droid.log("perf: first frame " + (launch != null ? (now - Long.parseLong(launch.trim())) + " ms after launch, " : "") + (now - MAIN_MS) + " ms after main()");
        }
        if (tapAt != 0 && (Frames.count > tapFrame || System.nanoTime() - tapAt > 300000000L)) {
            Droid.log("perf: tap to frame " + (System.nanoTime() - tapAt) / 100000 / 10.0 + " ms");
            tapAt = 0;
        }
        if (last == 0) { last = windowStart = t; framesSeen = Frames.count; return; }
        double gap = t - last; last = t;
        frames++; framesAll++;
        if (dur > 0 && gap > dur * 1.5) { int m = (int) Math.round(gap / dur) - 1; missed += m; missedAll += m; }
        if (gap > worst) worst = gap;
        if (t - windowStart >= 1.0) {
            boolean moving = Frames.count != framesSeen;   // only seconds in which the app drew something
            if (moving) {
                if (worst > worstAll) worstAll = worst;
                if (workMax > workMaxAll) workMaxAll = workMax;
                int hz = dur > 0 ? (int) Math.round(1 / dur) : 0;
                Droid.log("perf: " + Math.round(frames / (t - windowStart)) + " fps of " + hz + " Hz, " + missed + " missed, longest gap " + ms(worst)
                    + " ms, runtime work " + (work == 0 ? 0 : workNs / work / 1000) + " us avg, " + workMax / 1000 + " us max, " + (Frames.count - framesSeen) + " frames"
                    + " | so far " + missedAll + " missed of " + framesAll + ", longest " + ms(worstAll) + " ms, work max " + workMaxAll / 1000 + " us");
            }
            windowStart = t; frames = 0; missed = 0; worst = 0; workNs = 0; work = 0; workMax = 0; framesSeen = Frames.count;
        }
    }
    private static double ms(double s) { return Math.round(s * 10000) / 10.0; }
}
