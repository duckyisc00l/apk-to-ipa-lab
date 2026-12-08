package android.content.pm;
public class FeatureInfo {
    public static final int FLAG_REQUIRED = 1, GL_ES_VERSION_UNDEFINED = 0;
    public String name; public int reqGlEsVersion, version, flags;
    public FeatureInfo() {}
    public String getGlEsVersion() { return (reqGlEsVersion >> 16) + "." + (reqGlEsVersion & 0xffff); }
}
