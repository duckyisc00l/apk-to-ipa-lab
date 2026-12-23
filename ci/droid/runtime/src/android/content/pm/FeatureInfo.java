package android.content.pm;
public class FeatureInfo {
    public static final int FLAG_REQUIRED = 1, GL_ES_VERSION_UNDEFINED = 0;
    public String name; public int reqGlEsVersion, version, flags;
    public FeatureInfo() {}
    public FeatureInfo(FeatureInfo o) { name = o.name; reqGlEsVersion = o.reqGlEsVersion; version = o.version; flags = o.flags; }
    public String getGlEsVersion() { return (reqGlEsVersion >> 16) + "." + (reqGlEsVersion & 0xffff); }
    /** Android's own wording: Unreal reads the Vulkan version out of this text ("v=4202496"), and without it says there is no Vulkan driver */
    @Override public String toString() {
        String id = Integer.toHexString(System.identityHashCode(this)), fl = " fl=0x" + Integer.toHexString(flags) + "}";
        return name != null ? "FeatureInfo{" + id + " " + name + " v=" + version + fl : "FeatureInfo{" + id + " glEsVers=" + getGlEsVersion() + fl;
    }
}
