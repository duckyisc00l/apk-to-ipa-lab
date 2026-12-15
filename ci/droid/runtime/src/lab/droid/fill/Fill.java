package lab.droid.fill;

import java.lang.reflect.Constructor;

/**
 * Helpers for fill-ins: real bodies for Android members the runtime lacks, written by ci/droid/aifill.py (an AI model
 * the user chose, only when they turn it on) as classes F_<android class> in this package. AutoStub makes the stand-in
 * for a member call its fill-in when one exists. Fill-in code is AI-generated: the build report says so.
 */
public final class Fill {
    private Fill() {}

    /** a new instance of an Android class whose constructor isn't public (singletons such as NetworkSecurityPolicy) */
    @SuppressWarnings("unchecked")
    public static <T> T newInstance(Class<T> c, Object... args) {
        try {
            for (Constructor<?> k : c.getDeclaredConstructors()) {
                if (k.getParameterTypes().length != args.length) continue;
                k.setAccessible(true);
                return (T) k.newInstance(args);
            }
        } catch (Throwable t) {
            System.err.println("droid-fill: no instance of " + c.getName() + ": " + t);
        }
        return null;
    }

    /** logged once per fill-in member the app actually calls, so a run shows which AI-written code ran */
    private static final java.util.Set<String> seen = java.util.Collections.synchronizedSet(new java.util.HashSet<String>());
    public static void used(String member) {
        if (seen.add(member)) System.err.println("droid-fill: " + member);
    }
}
