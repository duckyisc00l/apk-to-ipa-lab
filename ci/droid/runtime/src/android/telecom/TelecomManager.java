package android.telecom;

import java.util.ArrayList;
import java.util.List;

/**
 * TelecomManager on iPhone: there's no phone account list or default dialler to read, and no call is in progress that
 * the app can see, so it answers like a phone that has no calls on it. Members the app reaches that aren't written here
 * (registering a phone account, placing or adding a call) are added at prep as stand-ins that log what was asked.
 */
public class TelecomManager {
    public static final String ACTION_CHANGE_DEFAULT_DIALER = "android.telecom.action.CHANGE_DEFAULT_DIALER",
        ACTION_SHOW_CALL_SETTINGS = "android.telecom.action.SHOW_CALL_SETTINGS", EXTRA_CHANGE_DEFAULT_DIALER_PACKAGE_NAME = "android.telecom.extra.CHANGE_DEFAULT_DIALER_PACKAGE_NAME",
        EXTRA_PHONE_ACCOUNT_HANDLE = "android.telecom.extra.PHONE_ACCOUNT_HANDLE", EXTRA_START_CALL_WITH_SPEAKERPHONE = "android.telecom.extra.START_CALL_WITH_SPEAKERPHONE",
        EXTRA_START_CALL_WITH_VIDEO_STATE = "android.telecom.extra.START_CALL_WITH_VIDEO_STATE", EXTRA_INCOMING_CALL_EXTRAS = "android.telecom.extra.INCOMING_CALL_EXTRAS",
        EXTRA_OUTGOING_CALL_EXTRAS = "android.telecom.extra.OUTGOING_CALL_EXTRAS", EXTRA_INCOMING_CALL_ADDRESS = "android.telecom.extra.INCOMING_CALL_ADDRESS";
    public TelecomManager() {}
    public boolean isInCall() { return false; }
    public boolean isInManagedCall() { return false; }
    public boolean isRinging() { return false; }
    public boolean isTtySupported() { return false; }
    public boolean endCall() { return false; }
    public void silenceRinger() {}
    public void showInCallScreen(boolean showDialpad) {}
    public void acceptRingingCall() {}
    public String getDefaultDialerPackage() { return null; }
    public String getSystemDialerPackage() { return null; }
    public List<Object> getCallCapablePhoneAccounts() { return new ArrayList<Object>(); }
    public List<Object> getSelfManagedPhoneAccounts() { return new ArrayList<Object>(); }
    public List<Object> getOwnSelfManagedPhoneAccounts() { return new ArrayList<Object>(); }
    public List<Object> getAllPhoneAccountHandles() { return new ArrayList<Object>(); }
}
