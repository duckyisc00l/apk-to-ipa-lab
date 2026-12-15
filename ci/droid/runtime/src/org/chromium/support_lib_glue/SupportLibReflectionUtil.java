package org.chromium.support_lib_glue;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/** The hook AndroidX WebKit (androidx.webkit) looks up by name in the web view's code to reach features newer than the
 *  framework's own API. Real Android's WebView answers with its whole feature list; here the runtime's WebView answers
 *  for the features it keeps (only those are listed, so apps that check first never call the rest). Apps that set
 *  algorithmic darkening on Android 13+ go through this hook alone. */
public final class SupportLibReflectionUtil {
    private SupportLibReflectionUtil() {}
    static final String[] FEATURES = { "ALGORITHMIC_DARKENING" };

    public static InvocationHandler createWebViewProviderFactory() {
        return new Glue() {
            Object call(String m, Object[] a) {
                if (m.equals("getSupportedFeatures")) return FEATURES.clone();
                if (m.equals("getWebkitToCompatConverter")) return CONVERTER;
                return NONE;
            }
        };
    }

    static final Glue CONVERTER = new Glue() {
        Object call(String m, Object[] a) {
            if (m.equals("convertSettings") && a != null && a.length == 1 && a[0] instanceof android.webkit.WebSettings) {
                final android.webkit.WebSettings s = (android.webkit.WebSettings) a[0];
                return new Glue() {
                    Object call(String n, Object[] b) {
                        if (n.equals("setAlgorithmicDarkeningAllowed") && b != null && b.length == 1 && b[0] instanceof Boolean) { s.setAlgorithmicDarkeningAllowed((Boolean) b[0]); return null; }
                        if (n.equals("isAlgorithmicDarkeningAllowed") || n.equals("getAlgorithmicDarkeningAllowed")) return s.isAlgorithmicDarkeningAllowed();
                        return NONE;
                    }
                };
            }
            return NONE;
        }
    };

    static final Object NONE = new Object();

    /** answers a call made through an androidx.webkit boundary interface; anything it doesn't know gets the empty answer */
    abstract static class Glue implements InvocationHandler {
        abstract Object call(String method, Object[] args);
        public final Object invoke(Object proxy, Method m, Object[] args) {
            String n = m.getName();
            if (n.equals("hashCode") && (args == null || args.length == 0)) return System.identityHashCode(proxy);
            if (n.equals("equals") && args != null && args.length == 1) return proxy == args[0];
            if (n.equals("toString") && (args == null || args.length == 0)) return "WebView support glue";
            Object r = call(n, args);
            if (r != NONE) return r;
            Class<?> t = m.getReturnType();
            if (t == boolean.class) return Boolean.FALSE;
            if (t == int.class) return 0;
            if (t == long.class) return 0L;
            if (t == float.class) return 0f;
            if (t == double.class) return 0d;
            if (t == short.class) return (short) 0;
            if (t == byte.class) return (byte) 0;
            if (t == char.class) return (char) 0;
            if (t == String[].class) return new String[0];
            return null;
        }
    }
}
