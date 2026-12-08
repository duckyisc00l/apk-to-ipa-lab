package android.telephony;

import java.util.Locale;

/** Phone and SIM details. iOS gives apps no SIM, carrier or device identity, so this answers like a phone
 *  with no SIM in it: no phone radio, no operator, no identifiers; the country comes from the region setting. */
public class TelephonyManager {
    public static final int PHONE_TYPE_NONE = 0, PHONE_TYPE_GSM = 1, PHONE_TYPE_CDMA = 2, PHONE_TYPE_SIP = 3;
    public static final int SIM_STATE_UNKNOWN = 0, SIM_STATE_ABSENT = 1, SIM_STATE_READY = 5;
    public static final int NETWORK_TYPE_UNKNOWN = 0, NETWORK_TYPE_LTE = 13, NETWORK_TYPE_NR = 20;
    public static final int DATA_DISCONNECTED = 0, DATA_CONNECTED = 2, DATA_ACTIVITY_NONE = 0;
    public static final int CALL_STATE_IDLE = 0, CALL_STATE_RINGING = 1, CALL_STATE_OFFHOOK = 2;
    public static final String ACTION_PHONE_STATE_CHANGED = "android.intent.action.PHONE_STATE";
    public static final String EXTRA_STATE = "state", EXTRA_STATE_IDLE = "IDLE", EXTRA_STATE_RINGING = "RINGING", EXTRA_STATE_OFFHOOK = "OFFHOOK";
    public TelephonyManager() {}
    private static String country() { String c = Locale.getDefault().getCountry(); return c == null ? "" : c.toLowerCase(Locale.ROOT); }
    public String getNetworkCountryIso() { return country(); }
    public String getNetworkCountryIso(int slot) { return country(); }
    public String getSimCountryIso() { return country(); }
    public String getNetworkOperator() { return ""; }
    public String getNetworkOperatorName() { return ""; }
    public String getSimOperator() { return ""; }
    public String getSimOperatorName() { return ""; }
    public CharSequence getSimCarrierIdName() { return null; }
    public int getSimCarrierId() { return -1; }
    public int getSimState() { return SIM_STATE_ABSENT; }
    public int getSimState(int slot) { return SIM_STATE_ABSENT; }
    public int getPhoneType() { return PHONE_TYPE_NONE; }
    public int getNetworkType() { return NETWORK_TYPE_UNKNOWN; }
    public int getDataNetworkType() { return NETWORK_TYPE_UNKNOWN; }
    public int getVoiceNetworkType() { return NETWORK_TYPE_UNKNOWN; }
    public int getDataState() { return DATA_DISCONNECTED; }
    public int getDataActivity() { return DATA_ACTIVITY_NONE; }
    public int getCallState() { return CALL_STATE_IDLE; }
    public int getPhoneCount() { return 0; }
    public int getActiveModemCount() { return 0; }
    public boolean isNetworkRoaming() { return false; }
    public boolean isVoiceCapable() { return false; }
    public boolean isSmsCapable() { return false; }
    public boolean hasIccCard() { return false; }
    public boolean isDataEnabled() { return false; }
    public boolean hasCarrierPrivileges() { return false; }
    @Deprecated public String getDeviceId() { return null; }
    @Deprecated public String getDeviceId(int slot) { return null; }
    public String getImei() { return null; }
    public String getImei(int slot) { return null; }
    public String getMeid() { return null; }
    public String getSubscriberId() { return null; }
    public String getSimSerialNumber() { return null; }
    public String getLine1Number() { return null; }
    public String getVoiceMailNumber() { return null; }
    public String getGroupIdLevel1() { return null; }
    public String getMmsUserAgent() { return null; }
    public String getMmsUAProfUrl() { return null; }
    public TelephonyManager createForSubscriptionId(int subId) { return this; }
    @Deprecated public void listen(Object listener, int events) {}
}
