package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class AudioVolumeHandler implements com.unity3d.player.b.InterfaceC0003b {
    private com.unity3d.player.b a;

    AudioVolumeHandler(android.content.Context context) {
        com.unity3d.player.b bVar = new com.unity3d.player.b(context);
        this.a = bVar;
        bVar.a(this);
    }

    public final void a() {
        this.a.a();
        this.a = null;
    }

    @Override // com.unity3d.player.b.InterfaceC0003b
    public final native void onAudioVolumeChanged(int i);
}
