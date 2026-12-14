package android.bluetooth;

/** Android's Bluetooth: apps reach iPhone's Bluetooth only through Apple's own framework, so here, as on an Android phone without Bluetooth, there is no adapter. */
public final class BluetoothManager {
    public BluetoothAdapter getAdapter() { return null; }
    public java.util.List<?> getConnectedDevices(int profile) { return new java.util.ArrayList<Object>(); }
}
