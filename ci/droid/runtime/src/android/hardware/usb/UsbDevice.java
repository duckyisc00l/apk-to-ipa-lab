package android.hardware.usb;

public class UsbDevice implements android.os.Parcelable {
    UsbDevice() {}
    public String getDeviceName() { return ""; }
    public int getDeviceId() { return 0; }
    public int getVendorId() { return 0; }
    public int getProductId() { return 0; }
    public int getDeviceClass() { return 0; }
    public int getDeviceSubclass() { return 0; }
    public int getDeviceProtocol() { return 0; }
    public String getManufacturerName() { return null; }
    public String getProductName() { return null; }
    public String getSerialNumber() { return null; }
    public String getVersion() { return ""; }
    public int getInterfaceCount() { return 0; }
    public UsbInterface getInterface(int i) { throw new ArrayIndexOutOfBoundsException(i); }
    public int getConfigurationCount() { return 0; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
