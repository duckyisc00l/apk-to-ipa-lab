package android.view.inputmethod;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;

/** A keyboard: on iPhone only this app's own one is known (lab.droid.Ime), and only once it is added in Settings. */
public final class InputMethodInfo implements android.os.Parcelable {
    private final String mPkg, mCls; private final String mSettings;
    public InputMethodInfo(String packageName, String className, CharSequence label, String settingsActivity) { mPkg = packageName; mCls = className; mSettings = settingsActivity; }
    public String getId() { return new ComponentName(mPkg, mCls).flattenToShortString(); }
    public String getPackageName() { return mPkg; }
    public String getServiceName() { return mCls; }
    public ComponentName getComponent() { return new ComponentName(mPkg, mCls); }
    public ServiceInfo getServiceInfo() { ServiceInfo s = new ServiceInfo(); s.packageName = mPkg; s.name = mCls; return s; }
    public String getSettingsActivity() { return mSettings; }
    public CharSequence loadLabel(PackageManager pm) { try { return pm.getApplicationLabel(pm.getApplicationInfo(mPkg, 0)); } catch (Throwable t) { return mPkg; } }
    public Drawable loadIcon(PackageManager pm) { try { return pm.getApplicationIcon(mPkg); } catch (Throwable t) { return null; } }
    public int getIsDefaultResourceId() { return 0; }
    public int getSubtypeCount() { return 0; }
    public InputMethodSubtype getSubtypeAt(int index) { throw new IndexOutOfBoundsException(String.valueOf(index)); }
    public boolean supportsSwitchingToNextInputMethod() { return true; }
    public boolean shouldShowInInputMethodPicker() { return true; }
    public boolean isAuxiliaryIme() { return false; }
    @Override public boolean equals(Object o) { return o instanceof InputMethodInfo && ((InputMethodInfo) o).getId().equals(getId()); }
    @Override public int hashCode() { return getId().hashCode(); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel dest, int flags) {}
}
