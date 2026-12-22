package soot.jimple.toolkits.typing;

/**
 * Added to MobiVM's compiler by TypeLimit: a big method whose typing would run for ages is typed with Soot's older
 * type assigner. The newer one (the default) tries every combination of equally good types for the locals of a
 * method, and in a big method where many locals each get several kinds of object (R8 reuses registers across the
 * arms of a big switch) the combinations run into the billions: Amethyst's z7c.a0 (a message reader) ran for over 20
 * minutes and its mkg.f for 23 s, so the build's read check and the iPhone build never finished (Dec 22). The older
 * assigner types both in about a second.
 *
 * Only methods over lab.types.units statements (default 300) and lab.types.locals locals (default 80) are looked at.
 * For those the newer assigner is first run on a copy with a time limit (lab.types.ms, default 4000 ms); every method
 * that finishes in time is then typed by the newer assigner exactly as before, so ordinary apps keep the same typing.
 * Only a method that runs over the limit, and that the older assigner can type, gets the older one.
 */
public final class LabTypeGuard {
    static final int UNITS = Integer.getInteger("lab.types.units", 300), LOCALS = Integer.getInteger("lab.types.locals", 80);
    static final long MS = Long.getLong("lab.types.ms", 4000);
    public static int used, timed;

    public static boolean older(boolean asked, soot.Body b) {
        if (asked) return true;
        if (b.getUnits().size() <= UNITS || b.getLocalCount() <= LOCALS || !(b instanceof soot.jimple.JimpleBody)) return false;
        try {
            timed++;
            final soot.jimple.JimpleBody fast = (soot.jimple.JimpleBody) b.clone();
            final Throwable[] err = new Throwable[1];
            Thread t = new Thread(() -> {
                try { new soot.jimple.toolkits.typing.fast.TypeResolver(fast).inferTypes(); } catch (Throwable e) { err[0] = e; }
            }, "lab-type-limit");
            t.setDaemon(true);
            t.start();
            t.join(MS);
            if (!t.isAlive()) return false; // finished (or failed) in time: the newer assigner runs as before
            stop(t);
            soot.jimple.JimpleBody copy = (soot.jimple.JimpleBody) b.clone();
            TypeResolver.resolve(copy, soot.Scene.v());
            for (Object o : copy.getLocals()) if (((soot.Local) o).getType() == null || ((soot.Local) o).getType() instanceof soot.UnknownType) return false;
            used++;
            System.err.println("lab: older type assigner for " + b.getMethod().getSignature() + " (" + b.getUnits().size() + " statements, " + b.getLocalCount() + " locals; newer one ran over " + MS + " ms)");
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    @SuppressWarnings({"deprecation", "removal"})
    static void stop(Thread t) {
        try { t.stop(); } catch (Throwable e) { t.setPriority(Thread.MIN_PRIORITY); } // Java 20+ can't stop it; it is left to finish in the background
    }
}
