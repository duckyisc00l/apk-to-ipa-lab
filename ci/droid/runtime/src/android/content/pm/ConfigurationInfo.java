package android.content.pm;

/** What the device offers apps that ask (games check the OpenGL ES version before picking a renderer).
 *  The runtime's GL is OpenGL ES 3.0, so that's what it reports, with a touch screen and no keyboard or D-pad. */
public class ConfigurationInfo implements android.os.Parcelable {
    public static final int GL_ES_VERSION_UNDEFINED = 0, INPUT_FEATURE_HARD_KEYBOARD = 1, INPUT_FEATURE_FIVE_WAY_NAV = 2;
    public int reqTouchScreen = android.content.res.Configuration.TOUCHSCREEN_FINGER, reqKeyboardType = android.content.res.Configuration.KEYBOARD_NOKEYS,
        reqNavigation = android.content.res.Configuration.NAVIGATION_NONAV, reqInputFeatures, reqGlEsVersion = 0x30000;
    public ConfigurationInfo() {}
    public ConfigurationInfo(ConfigurationInfo o) { reqTouchScreen = o.reqTouchScreen; reqKeyboardType = o.reqKeyboardType; reqNavigation = o.reqNavigation; reqInputFeatures = o.reqInputFeatures; reqGlEsVersion = o.reqGlEsVersion; }
    public String getGlEsVersion() { return ((reqGlEsVersion & 0xffff0000) >> 16) + "." + (reqGlEsVersion & 0xffff); }
    public String toString() { return "ConfigurationInfo{" + Integer.toHexString(System.identityHashCode(this)) + " touchscreen = " + reqTouchScreen + " inputMethod = " + reqKeyboardType + " navigation = " + reqNavigation + " reqInputFeatures = " + reqInputFeatures + " reqGlEsVersion = 0x" + Integer.toHexString(reqGlEsVersion) + "}"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public static final Creator<ConfigurationInfo> CREATOR = new android.os.Parcel.lab$Ref<ConfigurationInfo>(ConfigurationInfo.class);
}
