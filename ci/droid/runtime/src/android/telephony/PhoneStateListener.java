package android.telephony;

/** Call and signal changes: iPhone tells apps none of these, so a listener is never called. */
public class PhoneStateListener {
    public static final int LISTEN_NONE = 0, LISTEN_SERVICE_STATE = 1, LISTEN_SIGNAL_STRENGTH = 2, LISTEN_CALL_STATE = 32, LISTEN_DATA_CONNECTION_STATE = 64, LISTEN_SIGNAL_STRENGTHS = 256;
    public PhoneStateListener() {}
    public void onCallStateChanged(int state, String number) {}
    public void onDataConnectionStateChanged(int state) {}
    public void onDataConnectionStateChanged(int state, int networkType) {}
}
