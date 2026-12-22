package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
final class b {
    private final android.content.Context a;
    private final android.media.AudioManager b;
    private com.unity3d.player.b.a c;

    private class a extends android.database.ContentObserver {
        private final com.unity3d.player.b.InterfaceC0003b b;
        private final android.media.AudioManager c;
        private final int d;
        private int e;

        public a(android.os.Handler handler, android.media.AudioManager audioManager, int i, com.unity3d.player.b.InterfaceC0003b interfaceC0003b) {
            super(handler);
            this.c = audioManager;
            this.d = 3;
            this.b = interfaceC0003b;
            this.e = audioManager.getStreamVolume(3);
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return super.deliverSelfNotifications();
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, android.net.Uri uri) {
            int streamVolume;
            android.media.AudioManager audioManager = this.c;
            if (audioManager == null || this.b == null || (streamVolume = audioManager.getStreamVolume(this.d)) == this.e) {
                return;
            }
            this.e = streamVolume;
            this.b.onAudioVolumeChanged(streamVolume);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.player.b$b, reason: collision with other inner class name */
    public interface InterfaceC0003b {
        void onAudioVolumeChanged(int i);
    }

    public b(android.content.Context context) {
        this.a = context;
        this.b = (android.media.AudioManager) context.getSystemService("audio");
    }

    public final void a() {
        if (this.c != null) {
            this.a.getContentResolver().unregisterContentObserver(this.c);
            this.c = null;
        }
    }

    public final void a(com.unity3d.player.b.InterfaceC0003b interfaceC0003b) {
        this.c = new com.unity3d.player.b.a(new android.os.Handler(), this.b, 3, interfaceC0003b);
        this.a.getContentResolver().registerContentObserver(android.provider.Settings.System.CONTENT_URI, true, this.c);
    }
}
