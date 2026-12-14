package android.content.pm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import java.util.*;

/** An app shortcut. On iPhone, dynamic and pinned shortcuts become the app icon's quick actions (press and hold). */
public final class ShortcutInfo implements Parcelable {
    public static final int RANK_NOT_SET = Integer.MAX_VALUE, SURFACE_LAUNCHER = 1;
    int mExcluded;
    public int getExcludedFromSurfaces() { return mExcluded; }
    public boolean isExcludedFromSurfaces(int s) { return (mExcluded & s) != 0; }
    public static final String SHORTCUT_CATEGORY_CONVERSATION = "android.shortcut.conversation";
    public static final int DISABLED_REASON_NOT_DISABLED = 0, DISABLED_REASON_BY_APP = 1, DISABLED_REASON_APP_CHANGED = 2, DISABLED_REASON_UNKNOWN = 3;
    String mId, mShort, mLong, mDisabledMsg; Icon mIcon; Intent[] mIntents; ComponentName mActivity; Set<String> mCategories;
    int mRank; PersistableBundle mExtras; boolean mLongLived, mEnabled = true, mDynamic, mPinned, mManifest;
    Context mContext;

    ShortcutInfo() {}
    public String getId() { return mId; }
    public String getPackage() { return mContext != null ? mContext.getPackageName() : null; }
    public CharSequence getShortLabel() { return mShort; }
    public CharSequence getLongLabel() { return mLong; }
    public CharSequence getDisabledMessage() { return mDisabledMsg; }
    public Intent getIntent() { return mIntents == null || mIntents.length == 0 ? null : mIntents[mIntents.length - 1]; }
    public Intent[] getIntents() { return mIntents == null ? new Intent[0] : mIntents.clone(); }
    public ComponentName getActivity() { return mActivity; }
    public Set<String> getCategories() { return mCategories; }
    public int getRank() { return mRank; }
    public PersistableBundle getExtras() { return mExtras; }
    public boolean isEnabled() { return mEnabled; }
    public boolean isDynamic() { return mDynamic; }
    public boolean isPinned() { return mPinned; }
    public boolean isDeclaredInManifest() { return mManifest; }
    public boolean isImmutable() { return mManifest; }
    public boolean isCached() { return false; }
    public boolean isLongLived() { return mLongLived; }
    public boolean hasKeyFieldsOnly() { return false; }
    public long getLastChangedTimestamp() { return 0; }
    public int getDisabledReason() { return mEnabled ? DISABLED_REASON_NOT_DISABLED : DISABLED_REASON_BY_APP; }
    public android.os.UserHandle getUserHandle() { return android.os.Process.myUserHandle(); }
    public android.content.LocusId getLocusId() { return null; }
    public Icon lab$icon() { return mIcon; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) {}
    public String toString() { return "ShortcutInfo{" + mId + " " + mShort + "}"; }
    public static final Parcelable.Creator<ShortcutInfo> CREATOR = new Parcelable.Creator<ShortcutInfo>() {
        public ShortcutInfo createFromParcel(Parcel p) { return new ShortcutInfo(); }
        public ShortcutInfo[] newArray(int n) { return new ShortcutInfo[n]; }
    };

    public static class Builder {
        private final ShortcutInfo s = new ShortcutInfo();
        public Builder(Context c, String id) { s.mContext = c; s.mId = id; }
        public Builder setShortLabel(CharSequence l) { s.mShort = l == null ? null : l.toString(); return this; }
        public Builder setLongLabel(CharSequence l) { s.mLong = l == null ? null : l.toString(); return this; }
        public Builder setDisabledMessage(CharSequence l) { s.mDisabledMsg = l == null ? null : l.toString(); return this; }
        public Builder setIcon(Icon i) { s.mIcon = i; return this; }
        public Builder setIntent(Intent i) { s.mIntents = new Intent[] { i }; return this; }
        public Builder setIntents(Intent[] i) { s.mIntents = i == null ? null : i.clone(); return this; }
        public Builder setActivity(ComponentName a) { s.mActivity = a; return this; }
        public Builder setCategories(Set<String> c) { s.mCategories = c; return this; }
        public Builder setRank(int r) { s.mRank = r; return this; }
        public Builder setExtras(PersistableBundle b) { s.mExtras = b; return this; }
        public Builder setLongLived(boolean b) { s.mLongLived = b; return this; }
        public Builder setLocusId(android.content.LocusId l) { return this; }
        public Builder setPerson(android.app.Person p) { return this; }
        public Builder setPersons(android.app.Person[] p) { return this; }
        public Builder setStartingTheme(int t) { return this; }
        public Builder setExcludedFromSurfaces(int surfaces) { s.mExcluded = surfaces; return this; }
        public Builder setCapabilityBinding(String c) { return this; }
        public Builder setCapabilityBinding(String c, String p, List<String> v) { return this; }
        public ShortcutInfo build() {
            if (s.mId == null || s.mId.isEmpty()) throw new IllegalArgumentException("Shortcut ID must be provided");
            ShortcutInfo r = new ShortcutInfo();
            r.mContext = s.mContext; r.mId = s.mId; r.mShort = s.mShort; r.mLong = s.mLong; r.mDisabledMsg = s.mDisabledMsg; r.mIcon = s.mIcon;
            r.mIntents = s.mIntents; r.mActivity = s.mActivity; r.mCategories = s.mCategories; r.mRank = s.mRank; r.mExcluded = s.mExcluded; r.mExtras = s.mExtras; r.mLongLived = s.mLongLived;
            return r;
        }
    }
}
