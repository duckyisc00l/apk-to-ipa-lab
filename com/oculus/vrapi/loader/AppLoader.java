package com.oculus.vrapi.loader;

/* JADX INFO: loaded from: classes.dex */
class AppLoader {
    private static final java.lang.String HOST_ACTIVITY_CLASS = "com.oculus.systemactivities.PlatformActivity";
    private static final java.lang.String HOST_LOADER_CLASS = "com.oculus.vrapi.loader.EntryPoint";
    private static final java.lang.String HOST_PACKAGE = "com.oculus.systemactivities";
    private static final java.lang.String TAG = "VrApiLoader";

    AppLoader() {
    }

    private static android.content.Context getHostContext(android.app.Application app) {
        try {
            android.content.pm.PackageManager pm = app.getPackageManager();
            android.content.pm.PackageInfo hostPackageInfo = pm.getPackageInfo(HOST_PACKAGE, 0);
            android.util.Log.i(TAG, "Loading " + hostPackageInfo.packageName + " version " + hostPackageInfo.versionName + " code " + hostPackageInfo.versionCode);
            return app.createPackageContext(HOST_PACKAGE, 3);
        } catch (android.content.pm.PackageManager.NameNotFoundException e) {
            throw new java.lang.RuntimeException("Couldn't load host package", e);
        }
    }

    private static java.lang.Class getLoaderClass(android.content.Context hostContext) {
        java.lang.ClassLoader classLoader = hostContext.getClassLoader();
        try {
            return java.lang.Class.forName(HOST_LOADER_CLASS, true, classLoader);
        } catch (java.lang.ClassNotFoundException e) {
            throw new java.lang.RuntimeException("Couldn't find target class", e);
        }
    }

    private static java.lang.reflect.Method getLoaderMethod(android.content.Context hostContext) {
        java.lang.Class loaderClass = getLoaderClass(hostContext);
        try {
            return loaderClass.getMethod("load32", android.content.Context.class, android.content.Context.class, java.lang.Integer.TYPE, java.lang.Integer.TYPE, java.lang.Integer.TYPE, java.lang.Integer.TYPE, java.lang.Integer.TYPE);
        } catch (java.lang.NoSuchMethodException e) {
            throw new java.lang.RuntimeException("Couldn't find target method", e);
        }
    }

    static void displayErrorAndExit(android.app.Activity activity, java.lang.String version, java.lang.String message, boolean requiresUpdate) {
        android.util.Log.e(TAG, message);
        android.content.Intent intent = new android.content.Intent();
        android.content.ComponentName cname = new android.content.ComponentName(HOST_PACKAGE, HOST_ACTIVITY_CLASS);
        intent.setComponent(cname);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("{\n  \"Command\":     \"failMenu\",\n  \"OVRVersion\":  \"");
        sb.append(version);
        sb.append("\",\n");
        sb.append("  \"extraData\": {\n");
        sb.append("    \"Reason\":  \"\",\n");
        sb.append("    \"Tag\":     \"");
        sb.append(TAG);
        sb.append("\",\n");
        sb.append("    \"Message\": \"");
        sb.append(message);
        sb.append("\",\n");
        sb.append("    \"RequiresUpdate\": \"");
        sb.append(requiresUpdate ? "true" : "false");
        sb.append("\"\n");
        sb.append("\t}\n");
        sb.append("}\n");
        java.lang.String jsonText = sb.toString();
        intent.putExtra(com.oculus.systemutils.SystemActivities.INTENT_KEY_CMD, jsonText);
        intent.putExtra(com.oculus.systemutils.SystemActivities.INTENT_KEY_FROM_PKG, activity.getApplicationContext().getPackageName());
        intent.addFlags(65536);
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
        java.lang.System.exit(0);
    }

    static long load32(android.content.Context context, int productVersion, int majorVersion, int minorVersion, int patchVersion, int driverVersion) {
        android.app.Application app = (android.app.Application) context.getApplicationContext();
        android.content.Context hostContext = getHostContext(app);
        java.lang.reflect.Method loadMethod = getLoaderMethod(hostContext);
        try {
            java.lang.Long ptr = (java.lang.Long) loadMethod.invoke(null, app, hostContext, java.lang.Integer.valueOf(productVersion), java.lang.Integer.valueOf(majorVersion), java.lang.Integer.valueOf(minorVersion), java.lang.Integer.valueOf(patchVersion), java.lang.Integer.valueOf(driverVersion));
            return ptr.longValue();
        } catch (java.lang.IllegalAccessException e) {
            throw new java.lang.RuntimeException("Couldn't invoke method", e);
        } catch (java.lang.reflect.InvocationTargetException e2) {
            throw new java.lang.RuntimeException("Couldn't invoke method", e2);
        }
    }
}
