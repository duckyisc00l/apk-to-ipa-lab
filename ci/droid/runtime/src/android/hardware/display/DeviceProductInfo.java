package android.hardware.display;

/** Product details of a plugged-in screen (name, maker, year). The iPhone's own screen reports none. */
public final class DeviceProductInfo {
    public static final int CONNECTION_TO_SINK_UNKNOWN = 0, CONNECTION_TO_SINK_BUILT_IN = 1, CONNECTION_TO_SINK_DIRECT = 2, CONNECTION_TO_SINK_TRANSITIVE = 3;
    public String getName() { return null; }
    public String getManufacturerPnpId() { return null; }
    public String getProductId() { return null; }
    public int getModelYear() { return -1; }
    public int getManufactureYear() { return -1; }
    public int getManufactureWeek() { return -1; }
    public int getConnectionToSinkType() { return CONNECTION_TO_SINK_BUILT_IN; }
}
