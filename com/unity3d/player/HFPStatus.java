package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class HFPStatus {
    private android.content.Context a;
    private android.media.AudioManager e;
    private android.content.BroadcastReceiver b = null;
    private android.content.Intent c = null;
    private boolean d = false;
    private boolean f = false;
    private int g = com.unity3d.player.HFPStatus.a.a;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class a {
        public static final int a = 1;
        public static final int b = 2;
        private static final /* synthetic */ int[] c = {1, 2};
    }

    public HFPStatus(android.content.Context context) {
        this.e = null;
        this.a = context;
        this.e = (android.media.AudioManager) context.getSystemService("audio");
        initHFPStatusJni();
    }

    private void b() {
        android.content.BroadcastReceiver broadcastReceiver = this.b;
        if (broadcastReceiver != null) {
            this.a.unregisterReceiver(broadcastReceiver);
            this.b = null;
            this.c = null;
        }
        this.g = com.unity3d.player.HFPStatus.a.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f) {
            this.f = false;
            this.e.stopBluetoothSco();
        }
    }

    private final native void deinitHFPStatusJni();

    private final native void initHFPStatusJni();

    public final void a() {
        clearHFPStat();
        deinitHFPStatusJni();
    }

    protected void clearHFPStat() {
        b();
        c();
    }

    protected boolean getHFPStat() {
        return this.g == com.unity3d.player.HFPStatus.a.b;
    }

    protected void requestHFPStat() {
        clearHFPStat();
        android.content.BroadcastReceiver broadcastReceiver = new android.content.BroadcastReceiver() { // from class: com.unity3d.player.HFPStatus.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context context, android.content.Intent intent) {
                if (intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1) != 1) {
                    return;
                }
                com.unity3d.player.HFPStatus.this.g = com.unity3d.player.HFPStatus.a.b;
                com.unity3d.player.HFPStatus.this.c();
                if (com.unity3d.player.HFPStatus.this.d) {
                    com.unity3d.player.HFPStatus.this.e.setMode(3);
                }
            }
        };
        this.b = broadcastReceiver;
        this.c = this.a.registerReceiver(broadcastReceiver, new android.content.IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
        try {
            this.f = true;
            this.e.startBluetoothSco();
        } catch (java.lang.NullPointerException unused) {
            com.unity3d.player.f.Log(5, "startBluetoothSco() failed. no bluetooth device connected.");
        }
    }

    protected void setHFPRecordingStat(boolean z) {
        this.d = z;
        if (z) {
            return;
        }
        this.e.setMode(0);
    }
}
