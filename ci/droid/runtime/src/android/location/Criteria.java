package android.location;

public class Criteria implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Criteria> CREATOR = new android.os.Parcel.lab$Ref<Criteria>(Criteria.class);
    public static final int NO_REQUIREMENT = 0, POWER_LOW = 1, POWER_MEDIUM = 2, POWER_HIGH = 3, ACCURACY_FINE = 1, ACCURACY_COARSE = 2,
            ACCURACY_LOW = 1, ACCURACY_MEDIUM = 2, ACCURACY_HIGH = 3;
    private int mAcc, mPower, mHAcc, mVAcc, mSpeedAcc, mBearingAcc; private boolean mAlt, mSpeed, mBearing, mCost;
    public Criteria() {}
    public Criteria(Criteria c) { mAcc = c.mAcc; mPower = c.mPower; mHAcc = c.mHAcc; mVAcc = c.mVAcc; mAlt = c.mAlt; mSpeed = c.mSpeed; mBearing = c.mBearing; mCost = c.mCost; }
    public void setAccuracy(int a) { mAcc = a; } public int getAccuracy() { return mAcc; }
    public void setPowerRequirement(int p) { mPower = p; } public int getPowerRequirement() { return mPower; }
    public void setHorizontalAccuracy(int a) { mHAcc = a; } public int getHorizontalAccuracy() { return mHAcc; }
    public void setVerticalAccuracy(int a) { mVAcc = a; } public int getVerticalAccuracy() { return mVAcc; }
    public void setSpeedAccuracy(int a) { mSpeedAcc = a; } public int getSpeedAccuracy() { return mSpeedAcc; }
    public void setBearingAccuracy(int a) { mBearingAcc = a; } public int getBearingAccuracy() { return mBearingAcc; }
    public void setAltitudeRequired(boolean b) { mAlt = b; } public boolean isAltitudeRequired() { return mAlt; }
    public void setSpeedRequired(boolean b) { mSpeed = b; } public boolean isSpeedRequired() { return mSpeed; }
    public void setBearingRequired(boolean b) { mBearing = b; } public boolean isBearingRequired() { return mBearing; }
    public void setCostAllowed(boolean b) { mCost = b; } public boolean isCostAllowed() { return mCost; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
