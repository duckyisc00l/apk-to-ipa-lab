package android.content.pm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import java.util.*;

public final class ShortcutInfo {
    public static final String SHORTCUT_CATEGORY_CONVERSATION = "android.shortcut.conversation";
    public static final int RANK_NOT_SET = Integer.MAX_VALUE;
    private String mId; private CharSequence mShort, mLong, mDisabled; private Icon mIcon; private Intent[] mIntents; private int mRank = RANK_NOT_SET;
    private PersistableBundle mExtras; private Set<String> mCategories; private ComponentName mActivity; private boolean mLongLived; private String mPackage; private int mExcluded;
    ShortcutInfo() {}
    public String getId() { return mId; }
    public String getPackage() { return mPackage; }
    public CharSequence getShortLabel() { return mShort; }
    public CharSequence getLongLabel() { return mLong; }
    public CharSequence getDisabledMessage() { return mDisabled; }
    public Intent getIntent() { return mIntents == null || mIntents.length == 0 ? null : mIntents[mIntents.length - 1]; }
    public Intent[] getIntents() { return mIntents == null ? new Intent[0] : mIntents.clone(); }
    public int getRank() { return mRank; }
    public PersistableBundle getExtras() { return mExtras; }
    public Set<String> getCategories() { return mCategories; }
    public ComponentName getActivity() { return mActivity; }
    public static final int SURFACE_LAUNCHER = 1;
    public int getExcludedFromSurfaces() { return mExcluded; }
    public boolean isExcludedFromSurfaces(int s) { return (mExcluded & s) != 0; }
    public boolean isDynamic() { return true; }
    public boolean isPinned() { return false; }
    public boolean isEnabled() { return true; }
    public boolean isImmutable() { return false; }
    public boolean isDeclaredInManifest() { return false; }
    public long getLastChangedTimestamp() { return 0; }
    @Override public String toString() { return "ShortcutInfo{id=" + mId + "}"; }

    public static class Builder {
        private final ShortcutInfo s = new ShortcutInfo();
        public Builder(Context c, String id) { s.mId = id; s.mPackage = c == null ? null : c.getPackageName(); }
        public Builder setShortLabel(CharSequence l) { s.mShort = l; return this; }
        public Builder setLongLabel(CharSequence l) { s.mLong = l; return this; }
        public Builder setDisabledMessage(CharSequence m) { s.mDisabled = m; return this; }
        public Builder setExcludedFromSurfaces(int surfaces) { s.mExcluded = surfaces; return this; }
        public Builder setIcon(Icon i) { s.mIcon = i; return this; }
        public Builder setIntent(Intent i) { s.mIntents = new Intent[] { i }; return this; }
        public Builder setIntents(Intent[] i) { s.mIntents = i == null ? null : i.clone(); return this; }
        public Builder setRank(int r) { s.mRank = r; return this; }
        public Builder setExtras(PersistableBundle b) { s.mExtras = b; return this; }
        public Builder setCategories(Set<String> c) { s.mCategories = c; return this; }
        public Builder setActivity(ComponentName a) { s.mActivity = a; return this; }
        public Builder setLongLived(boolean l) { s.mLongLived = l; return this; }
        public ShortcutInfo build() { if (s.mId == null) throw new IllegalArgumentException("Shortcut ID must be provided"); return s; }
    }
}
