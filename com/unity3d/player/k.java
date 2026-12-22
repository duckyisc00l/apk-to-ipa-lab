package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
final class k {
    private android.content.Context a;
    private com.unity3d.player.k.b b;

    public interface a {
        void b();
    }

    private class b extends android.database.ContentObserver {
        private com.unity3d.player.k.a b;

        public b(android.os.Handler handler, com.unity3d.player.k.a aVar) {
            super(handler);
            this.b = aVar;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return super.deliverSelfNotifications();
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            com.unity3d.player.k.a aVar = this.b;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    public k(android.content.Context context) {
        this.a = context;
    }

    public final void a() {
        if (this.b != null) {
            this.a.getContentResolver().unregisterContentObserver(this.b);
            this.b = null;
        }
    }

    public final void a(com.unity3d.player.k.a aVar, java.lang.String str) {
        this.b = new com.unity3d.player.k.b(new android.os.Handler(android.os.Looper.getMainLooper()), aVar);
        this.a.getContentResolver().registerContentObserver(android.provider.Settings.System.getUriFor(str), true, this.b);
    }
}
