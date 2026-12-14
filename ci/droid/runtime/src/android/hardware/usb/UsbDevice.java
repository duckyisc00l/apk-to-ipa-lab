package android.hardware.usb;

/** A USB device; none are ever attached on iPhone. */
public class UsbDevice {
    public String getDeviceName() { return ""; }
    public int getDeviceId() { return 0; }
    public int getVendorId() { return 0; }
    public int getProductId() { return 0; }
    public int getDeviceClass() { return 0; }
    public String getManufacturerName() { return null; }
    public String getProductName() { return null; }
    public String getSerialNumber() { return null; }
    public int getInterfaceCount() { return 0; }
}
