package android.telephony;

import java.util.Locale;

/**
 * TelephonyManager on iPhone: apps can't read the phone number, SIM serial or IMEI there, and Apple stopped giving out the
 * carrier name in iOS 16, so this answers like an Android 10+ phone that keeps those private. The country comes from the
 * iPhone's region setting.
 */
public class TelephonyManager {
    public static final int PHONE_TYPE_NONE = 0, PHONE_TYPE_GSM = 1, PHONE_TYPE_CDMA = 2, PHONE_TYPE_SIP = 3;
    public static final int SIM_STATE_UNKNOWN = 0, SIM_STATE_ABSENT = 1, SIM_STATE_READY = 5;
    public static final int NETWORK_TYPE_UNKNOWN = 0, NETWORK_TYPE_LTE = 13, NETWORK_TYPE_NR = 20;
    public static final int DATA_DISCONNECTED = 0, DATA_CONNECTED = 2, DATA_ACTIVITY_NONE = 0;
    public static final int CALL_STATE_IDLE = 0, CALL_STATE_RINGING = 1, CALL_STATE_OFFHOOK = 2;
    public static final String ACTION_PHONE_STATE_CHANGED = "android.intent.action.PHONE_STATE";
    public static final String EXTRA_STATE = "state", EXTRA_STATE_IDLE = "IDLE", EXTRA_STATE_RINGING = "RINGING", EXTRA_STATE_OFFHOOK = "OFFHOOK";

    static String country() { String c = Locale.getDefault().getCountry(); return c == null ? "" : c.toLowerCase(Locale.ROOT); }
    public String getNetworkCountryIso() { return country(); }
    public String getSimCountryIso() { return country(); }
    public String getNetworkOperatorName() { return ""; }
    public String getSimOperatorName() { return ""; }
    public String getNetworkOperator() { return ""; }
    public String getSimOperator() { return ""; }
    public int getPhoneType() { return PHONE_TYPE_GSM; }
    public int getSimState() { return SIM_STATE_READY; }
    public int getSimState(int slot) { return SIM_STATE_READY; }
    public int getNetworkType() { return NETWORK_TYPE_UNKNOWN; }
    public int getDataNetworkType() { return NETWORK_TYPE_UNKNOWN; }
    public int getVoiceNetworkType() { return NETWORK_TYPE_UNKNOWN; }
    public int getDataState() { return DATA_CONNECTED; }
    public int getDataActivity() { return DATA_ACTIVITY_NONE; }
    public int getCallState() { return CALL_STATE_IDLE; }
    public int getPhoneCount() { return 1; }
    public int getActiveModemCount() { return 1; }
    public boolean isNetworkRoaming() { return false; }
    public boolean isVoiceCapable() { return true; }
    public boolean isSmsCapable() { return true; }
    public boolean hasIccCard() { return true; }
    public boolean isDataEnabled() { return true; }
    public String getLine1Number() { return null; }
    public String getVoiceMailNumber() { return null; }
    public String getGroupIdLevel1() { return null; }
    public String getMmsUserAgent() { return null; }
    public String getMmsUAProfUrl() { return null; }
    public String getDeviceSoftwareVersion() { return null; }
    private static SecurityException hidden(String what) { return new SecurityException(what + ": iPhone doesn't give apps this identifier"); }
    public String getDeviceId() { throw hidden("getDeviceId"); }
    public String getDeviceId(int slot) { throw hidden("getDeviceId"); }
    public String getImei() { throw hidden("getImei"); }
    public String getImei(int slot) { throw hidden("getImei"); }
    public String getMeid() { throw hidden("getMeid"); }
    public String getSimSerialNumber() { throw hidden("getSimSerialNumber"); }
    public String getSubscriberId() { throw hidden("getSubscriberId"); }
    public TelephonyManager() {}
    public String getNetworkCountryIso(int slot) { return country(); }
    public CharSequence getSimCarrierIdName() { return null; }
    public int getSimCarrierId() { return -1; }
    public boolean hasCarrierPrivileges() { return false; }
    public TelephonyManager createForSubscriptionId(int id) { return this; }
    public int getSubscriptionId() { return 1; }
    public void listen(PhoneStateListener l, int events) {}
}
