package android.bluetooth;

/** See BluetoothManager: no adapter, as on an Android phone without Bluetooth. */
public final class BluetoothAdapter {
    public static final String ACTION_STATE_CHANGED = "android.bluetooth.adapter.action.STATE_CHANGED", ACTION_REQUEST_ENABLE = "android.bluetooth.adapter.action.REQUEST_ENABLE",
        ACTION_CONNECTION_STATE_CHANGED = "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED", EXTRA_STATE = "android.bluetooth.adapter.extra.STATE",
        EXTRA_PREVIOUS_STATE = "android.bluetooth.adapter.extra.PREVIOUS_STATE";
    public static final int STATE_OFF = 10, STATE_TURNING_ON = 11, STATE_ON = 12, STATE_TURNING_OFF = 13, ERROR = Integer.MIN_VALUE;
    private BluetoothAdapter() {}
    public static BluetoothAdapter getDefaultAdapter() { return null; }
    public static boolean checkBluetoothAddress(String a) {
        if (a == null || a.length() != 17) return false;
        for (int i = 0; i < 17; i++) { char c = a.charAt(i); if (i % 3 == 2 ? c != ':' : Character.digit(c, 16) < 0 || Character.isLowerCase(c)) return false; }
        return true;
    }
}
