package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
class PlayAssetDeliveryUnityWrapper {
    private static com.unity3d.player.PlayAssetDeliveryUnityWrapper a;
    private com.unity3d.player.d b;

    private PlayAssetDeliveryUnityWrapper(android.content.Context context) {
        if (a != null) {
            throw new java.lang.RuntimeException("PlayAssetDeliveryUnityWrapper should be created only once. Use getInstance() instead.");
        }
        try {
            java.lang.Class.forName("com.google.android.play.core.assetpacks.AssetPackManager");
            this.b = a(context);
        } catch (java.lang.ClassNotFoundException unused) {
            this.b = null;
        }
    }

    private static com.unity3d.player.d a(android.content.Context context) {
        return com.unity3d.player.a.a(context);
    }

    private void a() {
        if (playCoreApiMissing()) {
            throw new java.lang.RuntimeException("AssetPackManager API is not available! Make sure your gradle project includes \"com.google.android.play:core\" dependency.");
        }
    }

    public static synchronized com.unity3d.player.PlayAssetDeliveryUnityWrapper getInstance() {
        while (a == null) {
            try {
                com.unity3d.player.PlayAssetDeliveryUnityWrapper.class.wait(3000L);
            } catch (java.lang.InterruptedException e) {
                com.unity3d.player.f.Log(6, e.getMessage());
            }
        }
        if (a == null) {
            throw new java.lang.RuntimeException("PlayAssetDeliveryUnityWrapper is not yet initialised.");
        }
        return a;
    }

    public static synchronized com.unity3d.player.PlayAssetDeliveryUnityWrapper init(android.content.Context context) {
        if (a != null) {
            throw new java.lang.RuntimeException("PlayAssetDeliveryUnityWrapper.init() should be called only once. Use getInstance() instead.");
        }
        a = new com.unity3d.player.PlayAssetDeliveryUnityWrapper(context);
        com.unity3d.player.PlayAssetDeliveryUnityWrapper.class.notifyAll();
        return a;
    }

    public void cancelAssetPackDownload(java.lang.String str) {
        cancelAssetPackDownloads(new java.lang.String[]{str});
    }

    public void cancelAssetPackDownloads(java.lang.String[] strArr) {
        a();
        this.b.a(strArr);
    }

    public void downloadAssetPack(java.lang.String str, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        downloadAssetPacks(new java.lang.String[]{str}, iAssetPackManagerDownloadStatusCallback);
    }

    public void downloadAssetPacks(java.lang.String[] strArr, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        a();
        this.b.a(strArr, iAssetPackManagerDownloadStatusCallback);
    }

    public java.lang.String getAssetPackPath(java.lang.String str) {
        a();
        return this.b.a(str);
    }

    public void getAssetPackState(java.lang.String str, com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        getAssetPackStates(new java.lang.String[]{str}, iAssetPackManagerStatusQueryCallback);
    }

    public void getAssetPackStates(java.lang.String[] strArr, com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        a();
        this.b.a(strArr, iAssetPackManagerStatusQueryCallback);
    }

    public boolean playCoreApiMissing() {
        return this.b == null;
    }

    public java.lang.Object registerDownloadStatusListener(com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        a();
        return this.b.a(iAssetPackManagerDownloadStatusCallback);
    }

    public void removeAssetPack(java.lang.String str) {
        a();
        this.b.b(str);
    }

    public void requestToUseMobileData(android.app.Activity activity, com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback) {
        a();
        this.b.a(activity, iAssetPackManagerMobileDataConfirmationCallback);
    }

    public void unregisterDownloadStatusListener(java.lang.Object obj) {
        a();
        this.b.a(obj);
    }
}
