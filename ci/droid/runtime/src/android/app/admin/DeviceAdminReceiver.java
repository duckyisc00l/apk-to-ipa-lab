package android.app.admin;

import android.content.*;

public class DeviceAdminReceiver extends BroadcastReceiver {
    public static final String ACTION_DEVICE_ADMIN_ENABLED = "android.app.action.DEVICE_ADMIN_ENABLED", ACTION_DEVICE_ADMIN_DISABLED = "android.app.action.DEVICE_ADMIN_DISABLED",
        DEVICE_ADMIN_META_DATA = "android.app.device_admin";
    public void onReceive(Context context, Intent intent) {
        String a = intent == null ? null : intent.getAction();
        if (ACTION_DEVICE_ADMIN_ENABLED.equals(a)) onEnabled(context, intent); else if (ACTION_DEVICE_ADMIN_DISABLED.equals(a)) onDisabled(context, intent);
    }
    public void onEnabled(Context context, Intent intent) {}
    public void onDisabled(Context context, Intent intent) {}
    public CharSequence onDisableRequested(Context context, Intent intent) { return null; }
    public void onPasswordChanged(Context context, Intent intent) {}
    public DevicePolicyManager getManager(Context context) { return (DevicePolicyManager) context.getSystemService("device_policy"); }
    public ComponentName getWho(Context context) { return new ComponentName(context, getClass()); }
}
