package android.location;

import android.os.Bundle;
import java.util.*;

public class Address implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Address> CREATOR = new android.os.Parcel.lab$Ref<Address>(Address.class);
    private final Locale mLocale;
    private final ArrayList<String> mLines = new ArrayList<String>();
    private String mFeature, mAdmin, mSubAdmin, mLocality, mSubLocality, mThoroughfare, mSubThoroughfare, mPremises, mPostal, mCountryCode, mCountry, mPhone, mUrl;
    private double mLat, mLon; private boolean mHasLat, mHasLon; private Bundle mExtras;
    public Address(Locale l) { mLocale = l; }
    public Locale getLocale() { return mLocale; }
    public int getMaxAddressLineIndex() { return mLines.size() - 1; }
    public String getAddressLine(int i) { return i >= 0 && i < mLines.size() ? mLines.get(i) : null; }
    public void setAddressLine(int i, String line) { while (mLines.size() <= i) mLines.add(null); mLines.set(i, line); }
    public String getFeatureName() { return mFeature; } public void setFeatureName(String s) { mFeature = s; }
    public String getAdminArea() { return mAdmin; } public void setAdminArea(String s) { mAdmin = s; }
    public String getSubAdminArea() { return mSubAdmin; } public void setSubAdminArea(String s) { mSubAdmin = s; }
    public String getLocality() { return mLocality; } public void setLocality(String s) { mLocality = s; }
    public String getSubLocality() { return mSubLocality; } public void setSubLocality(String s) { mSubLocality = s; }
    public String getThoroughfare() { return mThoroughfare; } public void setThoroughfare(String s) { mThoroughfare = s; }
    public String getSubThoroughfare() { return mSubThoroughfare; } public void setSubThoroughfare(String s) { mSubThoroughfare = s; }
    public String getPremises() { return mPremises; } public void setPremises(String s) { mPremises = s; }
    public String getPostalCode() { return mPostal; } public void setPostalCode(String s) { mPostal = s; }
    public String getCountryCode() { return mCountryCode; } public void setCountryCode(String s) { mCountryCode = s; }
    public String getCountryName() { return mCountry; } public void setCountryName(String s) { mCountry = s; }
    public boolean hasLatitude() { return mHasLat; } public double getLatitude() { if (!mHasLat) throw new IllegalStateException(); return mLat; }
    public void setLatitude(double v) { mLat = v; mHasLat = true; } public void clearLatitude() { mHasLat = false; }
    public boolean hasLongitude() { return mHasLon; } public double getLongitude() { if (!mHasLon) throw new IllegalStateException(); return mLon; }
    public void setLongitude(double v) { mLon = v; mHasLon = true; } public void clearLongitude() { mHasLon = false; }
    public String getPhone() { return mPhone; } public void setPhone(String s) { mPhone = s; }
    public String getUrl() { return mUrl; } public void setUrl(String s) { mUrl = s; }
    public Bundle getExtras() { return mExtras; } public void setExtras(Bundle b) { mExtras = b; }
    /** from the runtime's {lat, lon, line, locality, adminArea, countryCode, countryName, postalCode, thoroughfare, featureName} */
    static Address lab$of(String[] a, Locale l) {
        Address r = new Address(l);
        try { r.setLatitude(Double.parseDouble(a[0])); r.setLongitude(Double.parseDouble(a[1])); } catch (Throwable t) {}
        if (a.length > 2 && a[2] != null) { String[] lines = a[2].split("\n"); for (int i = 0; i < lines.length; i++) r.setAddressLine(i, lines[i]); }
        if (a.length > 3) r.setLocality(a[3]); if (a.length > 4) r.setAdminArea(a[4]); if (a.length > 5) r.setCountryCode(a[5]);
        if (a.length > 6) r.setCountryName(a[6]); if (a.length > 7) r.setPostalCode(a[7]); if (a.length > 8) r.setThoroughfare(a[8]); if (a.length > 9) r.setFeatureName(a[9]);
        return r;
    }
    @Override public String toString() { return "Address[addressLines=" + mLines + ",feature=" + mFeature + ",locality=" + mLocality + ",countryCode=" + mCountryCode + "]"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
