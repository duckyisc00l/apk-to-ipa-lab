package android.hardware.usb;

public class UsbDeviceConnection {
    UsbDeviceConnection() {}
    public void close() {}
    public int getFileDescriptor() { return -1; }
    public boolean claimInterface(UsbInterface i, boolean force) { return false; }
    public boolean releaseInterface(UsbInterface i) { return false; }
    public int bulkTransfer(UsbEndpoint e, byte[] b, int len, int timeout) { return -1; }
    public int bulkTransfer(UsbEndpoint e, byte[] b, int off, int len, int timeout) { return -1; }
    public int controlTransfer(int t, int r, int v, int i, byte[] b, int len, int timeout) { return -1; }
    public int controlTransfer(int t, int r, int v, int i, byte[] b, int off, int len, int timeout) { return -1; }
    public String getSerial() { return null; }
}
