package lab.droid;

/**
 * Android permissions on iPhone. Plain ones (internet, vibrate, wake lock...) are granted. Ones iPhone asks the user
 * about (camera, microphone, location, photos, contacts) are granted here and iPhone shows its own prompt when the
 * feature is first used. Ones iPhone has no equivalent for (SMS, call log, overlays, installing apps...) are denied.
 */
public final class Permissions {
    public static boolean granted(String p) {
        if (p == null) return false;
        String n = p.substring(p.lastIndexOf('.') + 1);
        if (n.equals("SEND_SMS") || n.equals("READ_SMS") || n.equals("RECEIVE_SMS") || n.equals("READ_CALL_LOG") || n.equals("WRITE_CALL_LOG") || n.equals("CALL_PHONE") || n.equals("READ_PHONE_STATE")
                || n.equals("READ_PHONE_NUMBERS") || n.equals("SYSTEM_ALERT_WINDOW") || n.equals("REQUEST_INSTALL_PACKAGES") || n.equals("WRITE_SETTINGS") || n.equals("BIND_ACCESSIBILITY_SERVICE")
                || n.equals("QUERY_ALL_PACKAGES") || n.equals("PACKAGE_USAGE_STATS") || n.equals("MANAGE_EXTERNAL_STORAGE") && false || n.equals("READ_PRIVILEGED_PHONE_STATE")) return false;
        return true;
    }
}
