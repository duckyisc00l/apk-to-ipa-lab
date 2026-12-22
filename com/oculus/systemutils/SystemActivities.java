package com.oculus.systemutils;

/* JADX INFO: loaded from: classes.dex */
public class SystemActivities {
    public static final java.lang.String INTENT_KEY_CMD = "intent_cmd";
    public static final java.lang.String INTENT_KEY_FROM_PKG = "intent_pkg";
    private static final java.lang.String TAG = "SystemUtils";

    public static java.lang.String getCommandStringFromIntent(android.content.Intent intent) {
        java.lang.String commandStr;
        if (intent == null || (commandStr = intent.getStringExtra(INTENT_KEY_CMD)) == null) {
            return "";
        }
        return commandStr;
    }

    public static java.lang.String getPackageStringFromIntent(android.content.Intent intent) {
        java.lang.String packageStr;
        if (intent == null || (packageStr = intent.getStringExtra(INTENT_KEY_FROM_PKG)) == null) {
            return "";
        }
        return packageStr;
    }

    public static java.lang.String getUriStringFromIntent(android.content.Intent intent) {
        android.net.Uri uri;
        java.lang.String uriString;
        if (intent == null || (uri = intent.getData()) == null || (uriString = uri.toString()) == null) {
            return "";
        }
        return uriString;
    }

    public static boolean packageIsInstalled(android.app.Activity act, java.lang.String packageName) {
        android.content.pm.PackageManager pm = act.getPackageManager();
        try {
            pm.getPackageInfo(packageName, 128);
            android.util.Log.d(TAG, "Package " + packageName + " exists on device");
            return true;
        } catch (android.content.pm.PackageManager.NameNotFoundException e) {
            android.util.Log.d(TAG, "Package " + packageName + " does NOT exist on device");
            return false;
        }
    }

    public static void sendIntent(android.app.Activity activity, android.content.Intent intent) {
        try {
            android.util.Log.d(TAG, "startActivity " + intent);
            intent.addFlags(65536);
            activity.startActivity(intent);
            activity.overridePendingTransition(0, 0);
        } catch (android.content.ActivityNotFoundException e) {
            android.util.Log.d(TAG, "startActivity " + intent + " not found!");
        } catch (java.lang.Exception e2) {
            android.util.Log.e(TAG, "sendIntentFromNative threw exception " + e2);
        }
    }

    public static void sendIntentFromNative(android.app.Activity activity, java.lang.String actionName, java.lang.String toPackageName, java.lang.String toClassName, java.lang.String commandStr, java.lang.String uriStr) {
        android.util.Log.d(TAG, "SendIntentFromNative: action: '" + actionName + "' toPackage: '" + toPackageName + "/" + toClassName + "' command: '" + commandStr + "' uri: '" + uriStr + "'");
        android.content.Intent intent = new android.content.Intent(actionName);
        if (toPackageName != null && !toPackageName.isEmpty()) {
            intent.setPackage(toPackageName);
        }
        if (toPackageName != null && !toPackageName.isEmpty() && toClassName != null && !toClassName.isEmpty()) {
            android.content.ComponentName cname = new android.content.ComponentName(toPackageName, toClassName);
            intent.setComponent(cname);
            android.util.Log.d(TAG, "Sending explicit intent: " + cname.flattenToString());
        }
        if (uriStr.length() > 0) {
            intent.setData(android.net.Uri.parse(uriStr));
        }
        intent.putExtra(INTENT_KEY_CMD, commandStr);
        intent.putExtra(INTENT_KEY_FROM_PKG, activity.getApplicationContext().getPackageName());
        sendIntent(activity, intent);
    }

    public static void broadcastIntent(android.app.Activity activity, java.lang.String actionName, java.lang.String toPackageName, java.lang.String toClassName, java.lang.String commandStr, java.lang.String uriStr) {
        android.util.Log.d(TAG, "broadcastIntent: action: '" + actionName + "' toPackage: '" + toPackageName + "/" + toClassName + "' command: '" + commandStr + "' uri: '" + uriStr + "'");
        android.content.Intent intent = new android.content.Intent(actionName);
        if (toPackageName != null && !toPackageName.isEmpty()) {
            if (toClassName != null && !toClassName.isEmpty()) {
                android.content.ComponentName cname = new android.content.ComponentName(toPackageName, toClassName);
                intent.setComponent(cname);
                android.util.Log.d(TAG, "Sending explicit broadcast to component: " + cname.flattenToString());
            } else {
                intent.setPackage(toPackageName);
                android.util.Log.d(TAG, "Sending explicit broadcast to package: " + toPackageName);
            }
        }
        if (uriStr.length() > 0) {
            intent.setData(android.net.Uri.parse(uriStr));
        }
        intent.putExtra(INTENT_KEY_CMD, commandStr);
        intent.putExtra(INTENT_KEY_FROM_PKG, activity.getApplicationContext().getPackageName());
        activity.sendBroadcast(intent);
    }

    public static void sendLaunchIntent(android.app.Activity activity, java.lang.String packageName, java.lang.String commandStr, java.lang.String uriStr, java.lang.String actionString) {
        android.util.Log.d(TAG, "sendLaunchIntent: '" + packageName + "' command: '" + commandStr + "' uri: '" + uriStr + "'action: '" + actionString + "'");
        android.content.Intent launchIntent = activity.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntent == null) {
            android.util.Log.d(TAG, "sendLaunchIntent: null destination activity");
            return;
        }
        if (actionString != null && !actionString.isEmpty()) {
            launchIntent.setAction(actionString);
        }
        launchIntent.putExtra(INTENT_KEY_CMD, commandStr);
        launchIntent.putExtra(INTENT_KEY_FROM_PKG, activity.getApplicationContext().getPackageName());
        if (uriStr.length() > 0) {
            launchIntent.setData(android.net.Uri.parse(uriStr));
        }
        try {
            android.util.Log.d(TAG, "startActivity " + launchIntent);
            launchIntent.addFlags(65536);
            activity.startActivity(launchIntent);
            activity.overridePendingTransition(0, 0);
        } catch (android.content.ActivityNotFoundException e) {
            android.util.Log.d(TAG, "startActivity " + launchIntent + " not found!");
        } catch (java.lang.Exception e2) {
            android.util.Log.e(TAG, "sendLaunchIntent threw exception " + e2);
        }
    }

    public static void finishAffinityOnUiThread(final android.app.Activity activity) {
        activity.runOnUiThread(new java.lang.Runnable() { // from class: com.oculus.systemutils.SystemActivities.1
            @Override // java.lang.Runnable
            public void run() {
                android.util.Log.d(com.oculus.systemutils.SystemActivities.TAG, "finishAffinityOnUiThread calling finish()");
                activity.finishAffinity();
                activity.overridePendingTransition(0, 0);
            }
        });
    }
}
