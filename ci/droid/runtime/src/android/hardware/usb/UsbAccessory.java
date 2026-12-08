package android.hardware.usb;

public class UsbAccessory implements android.os.Parcelable {
    UsbAccessory() {}
    public String getManufacturer() { return ""; }
    public String getModel() { return ""; }
    public String getDescription() { return null; }
    public String getVersion() { return null; }
    public String getUri() { return null; }
    public String getSerial() { return null; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
