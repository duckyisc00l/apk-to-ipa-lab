package android.hardware.usb;

import android.app.PendingIntent;
import java.util.HashMap;

/** An iPhone has no USB host port that apps can open, so the device list is always empty and permission is never granted. */
public class UsbManager {
    public static final String ACTION_USB_DEVICE_ATTACHED = "android.hardware.usb.action.USB_DEVICE_ATTACHED",
            ACTION_USB_DEVICE_DETACHED = "android.hardware.usb.action.USB_DEVICE_DETACHED",
            ACTION_USB_ACCESSORY_ATTACHED = "android.hardware.usb.action.USB_ACCESSORY_ATTACHED",
            ACTION_USB_ACCESSORY_DETACHED = "android.hardware.usb.action.USB_ACCESSORY_DETACHED",
            EXTRA_DEVICE = "device", EXTRA_ACCESSORY = "accessory", EXTRA_PERMISSION_GRANTED = "permission";
    public HashMap<String, UsbDevice> getDeviceList() { return new HashMap<String, UsbDevice>(); }
    public UsbAccessory[] getAccessoryList() { return null; }
    public boolean hasPermission(UsbDevice d) { return false; }
    public boolean hasPermission(UsbAccessory a) { return false; }
    public void requestPermission(UsbDevice d, PendingIntent pi) {}
    public void requestPermission(UsbAccessory a, PendingIntent pi) {}
    public UsbDeviceConnection openDevice(UsbDevice d) { return null; }
    public android.os.ParcelFileDescriptor openAccessory(UsbAccessory a) { return null; }
}
