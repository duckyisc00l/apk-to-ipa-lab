package android.hardware.usb;

/** A USB accessory; none are ever attached on iPhone. */
public class UsbAccessory {
    public String getManufacturer() { return ""; }
    public String getModel() { return ""; }
    public String getDescription() { return null; }
    public String getVersion() { return null; }
    public String getUri() { return null; }
    public String getSerial() { return null; }
}
