package android.speech.tts;

import java.util.Collections;
import java.util.Locale;
import java.util.Set;

public class Voice implements android.os.Parcelable {
    public static final int QUALITY_VERY_LOW = 100, QUALITY_LOW = 200, QUALITY_NORMAL = 300, QUALITY_HIGH = 400, QUALITY_VERY_HIGH = 500;
    public static final int LATENCY_VERY_LOW = 100, LATENCY_LOW = 200, LATENCY_NORMAL = 300, LATENCY_HIGH = 400, LATENCY_VERY_HIGH = 500;
    private final String mName; private final Locale mLocale; private final int mQuality, mLatency; private final boolean mNet; private final Set<String> mFeatures;
    public Voice(String name, Locale locale, int quality, int latency, boolean requiresNetworkConnection, Set<String> features) {
        mName = name; mLocale = locale; mQuality = quality; mLatency = latency; mNet = requiresNetworkConnection; mFeatures = features == null ? Collections.<String>emptySet() : features;
    }
    public String getName() { return mName; }
    public Locale getLocale() { return mLocale; }
    public int getQuality() { return mQuality; }
    public int getLatency() { return mLatency; }
    public boolean isNetworkConnectionRequired() { return mNet; }
    public Set<String> getFeatures() { return mFeatures; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) {}
    @Override public String toString() { return "Voice[Name: " + mName + ", locale: " + mLocale + "]"; }
    @Override public boolean equals(Object o) { return o instanceof Voice && ((Voice) o).mName.equals(mName); }
    @Override public int hashCode() { return mName.hashCode(); }
}
