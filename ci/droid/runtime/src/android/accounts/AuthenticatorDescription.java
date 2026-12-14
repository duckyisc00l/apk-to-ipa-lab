package android.accounts;
public class AuthenticatorDescription implements android.os.Parcelable {
    public final String type, packageName; public final int labelId, iconId, smallIconId, accountPreferencesId; public final boolean customTokens;
    public AuthenticatorDescription(String type, String pkg, int label, int icon, int small, int prefs, boolean custom) { this.type = type; packageName = pkg; labelId = label; iconId = icon; smallIconId = small; accountPreferencesId = prefs; customTokens = custom; }
    public AuthenticatorDescription(String type, String pkg, int label, int icon, int small, int prefs) { this(type, pkg, label, icon, small, prefs, false); }
    public static AuthenticatorDescription newKey(String type) { return new AuthenticatorDescription(type, null, 0, 0, 0, 0); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
