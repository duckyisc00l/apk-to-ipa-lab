package android.hardware.usb;

/** An open USB device; never handed out on iPhone. */
public class UsbDeviceConnection {
    public void close() {}
    public int getFileDescriptor() { return -1; }
}
