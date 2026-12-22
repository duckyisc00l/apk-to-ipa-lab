package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
final class h implements android.app.Application.ActivityLifecycleCallbacks {
    android.app.Activity b;
    java.lang.ref.WeakReference a = new java.lang.ref.WeakReference(null);
    com.unity3d.player.h.a c = null;

    class a extends android.view.View implements android.view.PixelCopy.OnPixelCopyFinishedListener {
        android.graphics.Bitmap a;

        a(android.content.Context context) {
            super(context);
        }

        public final void a(android.view.SurfaceView surfaceView) {
            android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
            this.a = bitmapCreateBitmap;
            android.view.PixelCopy.request(surfaceView, bitmapCreateBitmap, this, new android.os.Handler(android.os.Looper.getMainLooper()));
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public final void onPixelCopyFinished(int i) {
            if (i == 0) {
                setBackground(new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{new android.graphics.drawable.ColorDrawable(-16777216), new android.graphics.drawable.BitmapDrawable(getResources(), this.a)}));
            }
        }
    }

    h(android.content.Context context) {
        if (context instanceof android.app.Activity) {
            android.app.Activity activity = (android.app.Activity) context;
            this.b = activity;
            activity.getApplication().registerActivityLifecycleCallbacks(this);
        }
    }

    public final void a() {
        android.app.Activity activity = this.b;
        if (activity != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    public final void a(android.view.SurfaceView surfaceView) {
        if (com.unity3d.player.PlatformSupport.NOUGAT_SUPPORT && this.c == null) {
            com.unity3d.player.h.a aVar = new com.unity3d.player.h.a(this.b);
            this.c = aVar;
            aVar.a(surfaceView);
        }
    }

    public final void a(android.view.ViewGroup viewGroup) {
        com.unity3d.player.h.a aVar = this.c;
        if (aVar == null || aVar.getParent() != null) {
            return;
        }
        viewGroup.addView(this.c);
        viewGroup.bringChildToFront(this.c);
    }

    public final void b(android.view.ViewGroup viewGroup) {
        com.unity3d.player.h.a aVar = this.c;
        if (aVar == null || aVar.getParent() == null) {
            return;
        }
        viewGroup.removeView(this.c);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity activity) {
        this.a = new java.lang.ref.WeakReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity activity) {
    }
}
