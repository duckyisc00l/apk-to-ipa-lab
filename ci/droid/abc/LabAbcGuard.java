package soot.jimple.toolkits.annotation.arraycheck;

/**
 * Added to MobiVM's compiler by AbcLimit: says which methods are too big for Soot's array-bounds analysis. Its running
 * time grows steeply with a method's statements and array-typed locals: Package Manager's java.time table (4,467
 * statements) ran for over 90 minutes, Jerboa's prettytime language tables (about 430 statements, 60 to 80 array
 * locals each, one per language) about 100 seconds each. Over 2,000 statements or 20 array locals, a method keeps all
 * its bounds checks. On the Linux bench (Dec 21) the slowest method left then took 1.4 s, across Package Manager,
 * Jerboa, AnkiDroid and ConnectBot. lab.abc.units and lab.abc.arrays (system properties) change the limits.
 */
public final class LabAbcGuard {
    static final int UNITS = Integer.getInteger("lab.abc.units", 2000), ARRAYS = Integer.getInteger("lab.abc.arrays", 20);

    public static boolean skip(soot.Body b) {
        if (b.getUnits().size() > UNITS) return true;
        int n = 0;
        for (Object l : b.getLocals())
            if (((soot.Local) l).getType() instanceof soot.ArrayType && ++n > ARRAYS) return true;
        return false;
    }
}
