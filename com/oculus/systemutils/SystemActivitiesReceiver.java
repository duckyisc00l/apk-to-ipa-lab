package com.oculus.systemutils;

/* JADX INFO: loaded from: classes.dex */
public class SystemActivitiesReceiver extends android.content.BroadcastReceiver {
    private static final java.lang.String TAG = "ProximityReceiver";
    private static android.app.Activity activityObject;
    private static java.lang.String SYSTEM_ACTIVITY_INTENT = "com.oculus.system_activity";
    private static com.oculus.systemutils.SystemActivitiesReceiver Receiver = new com.oculus.systemutils.SystemActivitiesReceiver();
    private static boolean RegisteredReceiver = false;

    public static native boolean nativeSystemActivityIntent(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3);

    public static void startReceiver(android.app.Activity act) {
        if (!RegisteredReceiver) {
            android.util.Log.d(TAG, "Registering Oculus System Activity receiver");
            android.content.IntentFilter filter = new android.content.IntentFilter();
            filter.addAction(SYSTEM_ACTIVITY_INTENT);
            act.registerReceiver(Receiver, filter);
            RegisteredReceiver = true;
            activityObject = act;
            return;
        }
        android.util.Log.d(TAG, "Already registered Oculus System Activty receiver!");
    }

    public static void stopReceiver(android.app.Activity act) {
        if (RegisteredReceiver) {
            android.util.Log.d(TAG, "Unregistering Oculus System Activity receiver");
            act.unregisterReceiver(Receiver);
            RegisteredReceiver = false;
            activityObject = null;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        android.app.Activity activity;
        android.util.Log.d(TAG, "SystemActivityReceiver.onReceive intent:" + intent);
        if (intent.getAction().equals(SYSTEM_ACTIVITY_INTENT)) {
            java.lang.String fromPackageName = com.oculus.systemutils.SystemActivities.getPackageStringFromIntent(intent);
            java.lang.String command = com.oculus.systemutils.SystemActivities.getCommandStringFromIntent(intent);
            java.lang.String uri = com.oculus.systemutils.SystemActivities.getUriStringFromIntent(intent);
            android.util.Log.d(TAG, "fromPackageName: '" + fromPackageName + "'");
            android.util.Log.d(TAG, "command: '" + command + "'");
            android.util.Log.d(TAG, "uri: '" + uri + "'");
            if (nativeSystemActivityIntent(context, fromPackageName, command, uri) && (activity = activityObject) != null) {
                activity.finish();
                activityObject.overridePendingTransition(0, 0);
            }
        }
    }
}
