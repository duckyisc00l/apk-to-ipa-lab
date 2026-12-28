package B2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(boolean z7) {
        if (!z7) {
            throw new java.lang.AssertionError();
        }
    }

    public static void b(boolean z7, java.lang.String str) {
        if (!z7) {
            throw new java.lang.AssertionError(str);
        }
    }

    public static java.lang.Object c(java.lang.Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.AssertionError();
    }

    public static java.lang.Object d(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.AssertionError(str);
    }

    public static java.lang.Object e(java.lang.Object obj) {
        return obj;
    }
}
