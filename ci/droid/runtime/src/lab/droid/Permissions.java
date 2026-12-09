package lab.droid;

/**
 * Android permissions on iPhone. Plain ones (internet, vibrate, wake lock...) are granted. Ones iPhone asks the user
 * about (camera, microphone, location, photos, contacts) are granted here and iPhone shows its own prompt when the
 * feature is first used. Ones iPhone has no equivalent for (SMS, call log, overlays, installing apps...) are denied.
 */
public final class Permissions {
    static boolean isLocation(String n) { return n.equals("ACCESS_FINE_LOCATION") || n.equals("ACCESS_COARSE_LOCATION") || n.equals("ACCESS_BACKGROUND_LOCATION"); }
    public static boolean granted(String p) {
        if (p == null) return false;
        String n = p.substring(p.lastIndexOf('.') + 1);
        Extras x = Extras.Holder.extras;
        if (isLocation(n) && x != null && x.locationPermission() < 0) return false;   // the person said no in iPhone's prompt
        if (n.equals("SEND_SMS") || n.equals("READ_SMS") || n.equals("RECEIVE_SMS") || n.equals("READ_CALL_LOG") || n.equals("WRITE_CALL_LOG") || n.equals("CALL_PHONE") || n.equals("READ_PHONE_STATE")
                || n.equals("READ_PHONE_NUMBERS") || n.equals("SYSTEM_ALERT_WINDOW") || n.equals("REQUEST_INSTALL_PACKAGES") || n.equals("WRITE_SETTINGS") || n.equals("BIND_ACCESSIBILITY_SERVICE")
                || n.equals("QUERY_ALL_PACKAGES") || n.equals("PACKAGE_USAGE_STATS") || n.equals("MANAGE_EXTERNAL_STORAGE") && false || n.equals("READ_PRIVILEGED_PHONE_STATE")) return false;
        return true;
    }

    public interface Result { void done(int[] grants); }
    /**
     * Activity.requestPermissions: location shows iPhone's own prompt now (so the app hears the real answer); the rest
     * answer straight away as granted() says. Results come on the main thread.
     */
    public static void request(final String[] perms, final Result result) {
        final Extras x = Extras.Holder.extras;
        boolean ask = false;
        for (String p : perms) if (p != null && isLocation(p.substring(p.lastIndexOf('.') + 1))) ask = true;
        final Runnable answer = new Runnable() { public void run() {
            int[] r = new int[perms.length];
            for (int i = 0; i < perms.length; i++) r[i] = granted(perms[i]) ? 0 : -1;
            result.done(r);
        }};
        if (ask && x != null && x.locationPermission() == 0) {
            x.requestLocationPermission(new Extras.Done<Boolean>() { public void done(Boolean ok) { Droid.be.post(answer, 0); } });
        } else Droid.be.post(answer, 0);
    }
}
