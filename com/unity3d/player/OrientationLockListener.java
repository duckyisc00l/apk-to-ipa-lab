package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class OrientationLockListener implements com.unity3d.player.k.a {
    private com.unity3d.player.k a;
    private android.content.Context b;

    OrientationLockListener(android.content.Context context) {
        this.b = context;
        this.a = new com.unity3d.player.k(context);
        nativeUpdateOrientationLockState(android.provider.Settings.System.getInt(this.b.getContentResolver(), "accelerometer_rotation", 0));
        this.a.a(this, "accelerometer_rotation");
    }

    public final void a() {
        this.a.a();
        this.a = null;
    }

    @Override // com.unity3d.player.k.a
    public final void b() {
        nativeUpdateOrientationLockState(android.provider.Settings.System.getInt(this.b.getContentResolver(), "accelerometer_rotation", 0));
    }

    public final native void nativeUpdateOrientationLockState(int i);
}
