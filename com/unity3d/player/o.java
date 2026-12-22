package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
final class o {
    private com.unity3d.player.UnityPlayer a;
    private com.unity3d.player.o.a c;
    private android.content.Context b = null;
    private final java.util.concurrent.Semaphore d = new java.util.concurrent.Semaphore(0);
    private final java.util.concurrent.locks.Lock e = new java.util.concurrent.locks.ReentrantLock();
    private com.unity3d.player.n f = null;
    private int g = 2;
    private boolean h = false;
    private boolean i = false;

    /* JADX INFO: renamed from: com.unity3d.player.o$1, reason: invalid class name */
    final class AnonymousClass1 implements java.lang.Runnable {
        final /* synthetic */ java.lang.String a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;
        final /* synthetic */ long f;
        final /* synthetic */ long g;

        AnonymousClass1(java.lang.String str, int i, int i2, int i3, boolean z, long j, long j2) {
            this.a = str;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = z;
            this.f = j;
            this.g = j2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (com.unity3d.player.o.this.f != null) {
                com.unity3d.player.f.Log(5, "Video already playing");
                com.unity3d.player.o.this.g = 2;
                com.unity3d.player.o.this.d.release();
            } else {
                com.unity3d.player.o.this.f = new com.unity3d.player.n(com.unity3d.player.o.this.b, this.a, this.b, this.c, this.d, this.e, this.f, this.g, new com.unity3d.player.n.a() { // from class: com.unity3d.player.o.1.1
                    @Override // com.unity3d.player.n.a
                    public final void a(int i) {
                        com.unity3d.player.o.this.e.lock();
                        com.unity3d.player.o.this.g = i;
                        if (i == 3 && com.unity3d.player.o.this.i) {
                            com.unity3d.player.o.this.runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.o.1.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.unity3d.player.o.this.d();
                                    com.unity3d.player.o.this.a.resume();
                                }
                            });
                        }
                        if (i != 0) {
                            com.unity3d.player.o.this.d.release();
                        }
                        com.unity3d.player.o.this.e.unlock();
                    }
                });
                if (com.unity3d.player.o.this.f != null) {
                    com.unity3d.player.o.this.a.addView(com.unity3d.player.o.this.f);
                }
            }
        }
    }

    public interface a {
        void a();
    }

    o(com.unity3d.player.UnityPlayer unityPlayer) {
        this.a = null;
        this.a = unityPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.unity3d.player.n nVar = this.f;
        if (nVar != null) {
            this.a.removeViewFromPlayer(nVar);
            this.i = false;
            this.f.destroyPlayer();
            this.f = null;
            com.unity3d.player.o.a aVar = this.c;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    static /* synthetic */ boolean h(com.unity3d.player.o oVar) {
        oVar.i = true;
        return true;
    }

    public final void a() {
        this.e.lock();
        com.unity3d.player.n nVar = this.f;
        if (nVar != null) {
            if (this.g == 0) {
                nVar.CancelOnPrepare();
            } else if (this.i) {
                boolean zA = nVar.a();
                this.h = zA;
                if (!zA) {
                    this.f.pause();
                }
            }
        }
        this.e.unlock();
    }

    public final boolean a(android.content.Context context, java.lang.String str, int i, int i2, int i3, boolean z, long j, long j2, com.unity3d.player.o.a aVar) {
        this.e.lock();
        this.c = aVar;
        this.b = context;
        this.d.drainPermits();
        this.g = 2;
        runOnUiThread(new com.unity3d.player.o.AnonymousClass1(str, i, i2, i3, z, j, j2));
        boolean z2 = false;
        try {
            this.e.unlock();
            this.d.acquire();
            this.e.lock();
            if (this.g != 2) {
                z2 = true;
            }
        } catch (java.lang.InterruptedException unused) {
        }
        runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.o.2
            @Override // java.lang.Runnable
            public final void run() {
                com.unity3d.player.o.this.a.pause();
            }
        });
        runOnUiThread((!z2 || this.g == 3) ? new java.lang.Runnable() { // from class: com.unity3d.player.o.4
            @Override // java.lang.Runnable
            public final void run() {
                com.unity3d.player.o.this.d();
                com.unity3d.player.o.this.a.resume();
            }
        } : new java.lang.Runnable() { // from class: com.unity3d.player.o.3
            @Override // java.lang.Runnable
            public final void run() {
                if (com.unity3d.player.o.this.f != null) {
                    com.unity3d.player.o.this.a.addViewToPlayer(com.unity3d.player.o.this.f, true);
                    com.unity3d.player.o.h(com.unity3d.player.o.this);
                    com.unity3d.player.o.this.f.requestFocus();
                }
            }
        });
        this.e.unlock();
        return z2;
    }

    public final void b() {
        this.e.lock();
        com.unity3d.player.n nVar = this.f;
        if (nVar != null && this.i && !this.h) {
            nVar.start();
        }
        this.e.unlock();
    }

    public final void c() {
        this.e.lock();
        com.unity3d.player.n nVar = this.f;
        if (nVar != null) {
            nVar.updateVideoLayout();
        }
        this.e.unlock();
    }

    protected final void runOnUiThread(java.lang.Runnable runnable) {
        android.content.Context context = this.b;
        if (context instanceof android.app.Activity) {
            ((android.app.Activity) context).runOnUiThread(runnable);
        } else {
            com.unity3d.player.f.Log(5, "Not running from an Activity; Ignoring execution request...");
        }
    }
}
