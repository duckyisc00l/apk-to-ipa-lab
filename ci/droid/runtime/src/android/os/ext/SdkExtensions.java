package android.os.ext;

/** Android's updatable-module versions (e.g. the photo picker). None of those modules is here, so every extension reads 0. */
public class SdkExtensions {
    public static final int AD_SERVICES = 1000000;
    public static int getExtensionVersion(int extension) { return 0; }
    public static java.util.Map<Integer, Integer> getAllExtensionVersions() { return java.util.Collections.emptyMap(); }
}
