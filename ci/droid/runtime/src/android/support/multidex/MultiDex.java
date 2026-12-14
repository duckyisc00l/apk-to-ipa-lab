package android.support.multidex;

import android.content.Context;

/** Apps with many classes load their extra dex files with this on old Android. Here every class the app has is already
 *  in one translated program, so there is nothing to load. */
public final class MultiDex {
    private MultiDex() {}
    /** read by shrunk apps that inlined install(): true, as on Android 5 and later, so they skip loading extra dex files */
    public static boolean IS_VM_MULTIDEX_CAPABLE = true;
    public static final java.util.HashSet<java.io.File> installedApk = new java.util.HashSet<java.io.File>();
    public static void install(Context context) { }
    public static void installInstrumentation(Context instrumentationContext, Context targetContext) { }
}
