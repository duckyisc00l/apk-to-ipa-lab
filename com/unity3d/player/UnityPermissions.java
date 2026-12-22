package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class UnityPermissions {
    private static final java.lang.String SKIP_DIALOG_METADATA_NAME = "unityplayer.SkipPermissionsDialog";

    public static class ModalWaitForPermissionResponse implements com.unity3d.player.IPermissionRequestCallbacks {
        private boolean haveResponse = false;

        @Override // com.unity3d.player.IPermissionRequestCallbacks
        public synchronized void onPermissionDenied(java.lang.String str) {
            this.haveResponse = true;
            notify();
        }

        @Override // com.unity3d.player.IPermissionRequestCallbacks
        public synchronized void onPermissionDeniedAndDontAskAgain(java.lang.String str) {
            this.haveResponse = true;
            notify();
        }

        @Override // com.unity3d.player.IPermissionRequestCallbacks
        public synchronized void onPermissionGranted(java.lang.String str) {
            this.haveResponse = true;
            notify();
        }

        public synchronized void waitForResponse() {
            try {
                if (this.haveResponse) {
                    return;
                }
                wait();
            } catch (java.lang.InterruptedException unused) {
            }
        }
    }

    private static boolean checkInfoForMetadata(android.content.pm.PackageItemInfo packageItemInfo) {
        try {
            return packageItemInfo.metaData.getBoolean(SKIP_DIALOG_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    public static boolean hasUserAuthorizedPermission(android.app.Activity activity, java.lang.String str) {
        return activity.checkCallingOrSelfPermission(str) == 0;
    }

    public static void requestUserPermissions(android.app.Activity activity, java.lang.String[] strArr, com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks) {
        if (!com.unity3d.player.PlatformSupport.MARSHMALLOW_SUPPORT || activity == null || strArr == null) {
            return;
        }
        android.app.FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("96489") == null) {
            com.unity3d.player.g gVar = new com.unity3d.player.g(activity, iPermissionRequestCallbacks);
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putStringArray("PermissionNames", strArr);
            gVar.setArguments(bundle);
            android.app.FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(0, gVar, "96489");
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static boolean skipPermissionsDialog(android.app.Activity activity) {
        if (!com.unity3d.player.PlatformSupport.MARSHMALLOW_SUPPORT) {
            return false;
        }
        try {
            android.content.pm.PackageManager packageManager = activity.getPackageManager();
            return checkInfoForMetadata(packageManager.getActivityInfo(activity.getComponentName(), 128)) || checkInfoForMetadata(packageManager.getApplicationInfo(activity.getPackageName(), 128));
        } catch (java.lang.Exception unused) {
        }
    }
}
