package android.support.multidex;

import android.content.Context;

/** Apps with many classes load their extra dex files with this on old Android. Here every class the app has is already
 *  in one translated program, so there is nothing to load. */
public final class MultiDex {
    private MultiDex() {}
    public static void install(Context context) { }
    public static void installInstrumentation(Context instrumentationContext, Context targetContext) { }
}
