package com.facebook.react.runtime;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
public final class ReactHostImpl implements defpackage.mm0 {
    public static final java.util.concurrent.atomic.AtomicInteger v = new java.util.concurrent.atomic.AtomicInteger(0);
    public final android.content.Context a;
    public final com.facebook.react.defaults.DefaultReactHostDelegate b;
    public final com.facebook.react.fabric.ComponentFactory c;
    public final java.util.concurrent.ExecutorService d;
    public final defpackage.a3 e;
    public final defpackage.jk f;
    public final defpackage.ua0 g;
    public final java.util.HashSet h;
    public final defpackage.ua i;
    public com.facebook.react.runtime.ReactInstance j;
    public final defpackage.ua k;
    public final java.util.concurrent.atomic.AtomicReference l;
    public final java.util.concurrent.atomic.AtomicReference m;
    public final defpackage.b00 n;
    public final defpackage.sa0 o;
    public com.scariflabs.horus.MainActivity p;
    public final java.util.concurrent.CopyOnWriteArrayList q;
    public final java.util.concurrent.CopyOnWriteArrayList r;
    public com.facebook.react.runtime.ReactHostInspectorTarget s;
    public com.facebook.react.devsupport.inspector.FrameTimingsObserver t;
    public defpackage.f01 u;

    public ReactHostImpl(android.content.Context context, com.facebook.react.defaults.DefaultReactHostDelegate defaultReactHostDelegate, com.facebook.react.fabric.ComponentFactory componentFactory) {
        java.util.concurrent.ExecutorService executorServiceNewSingleThreadExecutor = java.util.concurrent.Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        defpackage.f01 f01Var = defpackage.f01.g;
        defpackage.a3 a3Var = defpackage.th.e;
        this.a = context;
        this.b = defaultReactHostDelegate;
        this.c = componentFactory;
        this.d = executorServiceNewSingleThreadExecutor;
        this.e = a3Var;
        new defpackage.bn0(this);
        context.getApplicationContext().getClass();
        this.f = new defpackage.es0();
        this.g = new defpackage.ua0(context);
        this.h = new java.util.HashSet();
        defpackage.f01 f01Var2 = defpackage.f01.g;
        this.i = new defpackage.ua(defpackage.te0.t(null));
        this.k = new defpackage.ua(null);
        int andIncrement = v.getAndIncrement();
        this.l = new java.util.concurrent.atomic.AtomicReference();
        this.m = new java.util.concurrent.atomic.AtomicReference(new java.lang.ref.WeakReference(null));
        defpackage.b00 b00Var = new defpackage.b00(andIncrement, 9);
        this.n = b00Var;
        defpackage.sa0 sa0Var = new defpackage.sa0();
        sa0Var.d = b00Var;
        sa0Var.e = com.facebook.react.common.LifecycleState.d;
        this.o = sa0Var;
        this.q = new java.util.concurrent.CopyOnWriteArrayList();
        this.r = new java.util.concurrent.CopyOnWriteArrayList();
    }

    private final java.lang.String captureScreenshot(java.lang.String str, int i) {
        android.view.Window window;
        android.graphics.Bitmap.CompressFormat compressFormat;
        android.app.Activity activityB = b();
        if (activityB == null || (window = activityB.getWindow()) == null) {
            return null;
        }
        android.view.View rootView = window.getDecorView().getRootView();
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(width, height, android.graphics.Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        rootView.draw(new android.graphics.Canvas(bitmapCreateBitmap));
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        if (defpackage.w30.g(str, "jpeg")) {
            compressFormat = android.graphics.Bitmap.CompressFormat.JPEG;
        } else if (defpackage.w30.g(str, "webp")) {
            compressFormat = android.os.Build.VERSION.SDK_INT >= 30 ? android.graphics.Bitmap.CompressFormat.WEBP_LOSSY : android.graphics.Bitmap.CompressFormat.WEBP;
        } else {
            compressFormat = android.graphics.Bitmap.CompressFormat.PNG;
        }
        if (i < 0 || i >= 101) {
            i = 80;
        }
        bitmapCreateBitmap.compress(compressFormat, i, byteArrayOutputStream);
        bitmapCreateBitmap.recycle();
        return android.util.Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    private final java.util.Map<java.lang.String, java.lang.String> getHostMetadata() {
        return defpackage.ji.m(this.a);
    }

    private final void loadNetworkResource(java.lang.String str, com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        str.getClass();
        inspectorNetworkRequestListener.getClass();
        try {
            defpackage.rj rjVar = new defpackage.rj(6);
            rjVar.j(str);
            defpackage.r4 r4VarA = rjVar.a();
            defpackage.jf0 jf0Var = defpackage.ik.a;
            jf0Var.getClass();
            new defpackage.hr0(jf0Var, r4VarA, false).e(new defpackage.gw0(21, inspectorNetworkRequestListener));
        } catch (java.lang.IllegalArgumentException unused) {
            inspectorNetworkRequestListener.onError("Not a valid URL: ".concat(str));
        }
    }

    private final void setEmulatedMedia(java.lang.String str) {
        com.facebook.react.bridge.UiThreadUtil.runOnUiThread(new defpackage.r6(str, 1));
    }

    private final void setPausedInDebuggerMessage(java.lang.String str) {
        defpackage.jk jkVar = this.f;
        if (str == null) {
            jkVar.getClass();
        } else {
            jkVar.getClass();
        }
    }

    public final void a(java.lang.String str, java.lang.String str2, com.facebook.react.bridge.NativeArray nativeArray) {
        str.getClass();
        java.lang.String str3 = "callFunctionOnModule(\"" + str + "\", \"" + str2 + "\")";
        int i = 1;
        defpackage.lw lwVar = new defpackage.lw(str, str2, nativeArray, i);
        defpackage.f01 f01Var = defpackage.f01.g;
        ((defpackage.f01) this.i.a()).g(new defpackage.pm0(this, str3, lwVar, i), defpackage.th.f);
    }

    public final android.app.Activity b() {
        return (android.app.Activity) this.l.get();
    }

    public final com.facebook.react.bridge.ReactContext c() {
        return (com.facebook.react.bridge.ReactContext) this.k.b();
    }

    public final com.facebook.react.bridge.NativeModule d(java.lang.Class cls) {
        defpackage.vn0 vn0Var;
        if (cls.equals(com.facebook.react.uimanager.UIManagerModule.class)) {
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new com.facebook.react.bridge.ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        com.facebook.react.runtime.ReactInstance reactInstance = this.j;
        if (reactInstance == null || (vn0Var = (defpackage.vn0) cls.getAnnotation(defpackage.vn0.class)) == null) {
            return null;
        }
        return reactInstance.d(vn0Var.name());
    }

    public final defpackage.f01 e(java.lang.String str) {
        java.lang.Object objA;
        java.util.concurrent.ExecutorService executorService = this.d;
        defpackage.a3 a3Var = this.e;
        java.lang.String str2 = "getOrCreateDestroyTask()";
        defpackage.b00 b00Var = this.n;
        b00Var.h("getOrCreateDestroyTask()", null);
        defpackage.f01 f01Var = this.u;
        if (f01Var != null) {
            return f01Var;
        }
        final defpackage.um0 um0Var = new defpackage.um0(this, "Destroy", str, str2);
        b00Var.h("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        defpackage.ua uaVar = this.i;
        synchronized (uaVar) {
            objA = uaVar.a();
            uaVar.d();
        }
        final int i = 0;
        defpackage.f01 f01VarB = ((defpackage.f01) objA).b(new defpackage.sm0(this, um0Var, str), a3Var).b(new defpackage.ag() { // from class: tm0
            @Override // defpackage.ag
            public final java.lang.Object a(defpackage.f01 f01Var2) {
                switch (i) {
                    case com.facebook.imageutils.JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        defpackage.um0 um0Var2 = um0Var;
                        com.facebook.react.runtime.ReactHostImpl reactHostImpl = this;
                        java.util.concurrent.atomic.AtomicInteger atomicInteger = com.facebook.react.runtime.ReactHostImpl.v;
                        com.facebook.react.runtime.ReactInstance reactInstance = (com.facebook.react.runtime.ReactInstance) um0Var2.e(f01Var2, "2: Stopping surfaces");
                        if (reactInstance == null) {
                            reactHostImpl.g("getOrCreateDestroyTask()", "Skipping surface shutdown: ReactInstance null", null);
                        } else {
                            reactHostImpl.n.h("getOrCreateDestroyTask()", "Stopping all React Native surfaces");
                            synchronized (reactHostImpl.h) {
                                for (defpackage.pp0 pp0Var : reactHostImpl.h) {
                                    reactInstance.g(pp0Var);
                                    com.facebook.react.bridge.UiThreadUtil.runOnUiThread(new defpackage.x1(22, pp0Var));
                                }
                            }
                            synchronized (reactHostImpl.h) {
                                reactHostImpl.h.clear();
                            }
                        }
                        return f01Var2;
                    default:
                        defpackage.um0 um0Var3 = um0Var;
                        com.facebook.react.runtime.ReactHostImpl reactHostImpl2 = this;
                        defpackage.b00 b00Var2 = reactHostImpl2.n;
                        java.util.concurrent.atomic.AtomicInteger atomicInteger2 = com.facebook.react.runtime.ReactHostImpl.v;
                        com.facebook.react.runtime.ReactInstance reactInstance2 = (com.facebook.react.runtime.ReactInstance) um0Var3.e(f01Var2, "4: Destroying ReactInstance");
                        if (reactInstance2 == null) {
                            reactHostImpl2.g("getOrCreateDestroyTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                        } else {
                            b00Var2.h("getOrCreateDestroyTask()", "Resetting ReactInstance ptr");
                            reactHostImpl2.j = null;
                            b00Var2.h("getOrCreateDestroyTask()", "Destroying ReactInstance");
                            reactInstance2.c();
                        }
                        b00Var2.h("getOrCreateDestroyTask()", "Resetting start/destroy task ref");
                        reactHostImpl2.u = null;
                        return f01Var2;
                }
            }
        }, executorService).b(new defpackage.sm0(um0Var, this, str), a3Var);
        final int i2 = 1;
        defpackage.f01 f01VarA = f01VarB.b(new defpackage.ag() { // from class: tm0
            @Override // defpackage.ag
            public final java.lang.Object a(defpackage.f01 f01Var2) {
                switch (i2) {
                    case com.facebook.imageutils.JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        defpackage.um0 um0Var2 = um0Var;
                        com.facebook.react.runtime.ReactHostImpl reactHostImpl = this;
                        java.util.concurrent.atomic.AtomicInteger atomicInteger = com.facebook.react.runtime.ReactHostImpl.v;
                        com.facebook.react.runtime.ReactInstance reactInstance = (com.facebook.react.runtime.ReactInstance) um0Var2.e(f01Var2, "2: Stopping surfaces");
                        if (reactInstance == null) {
                            reactHostImpl.g("getOrCreateDestroyTask()", "Skipping surface shutdown: ReactInstance null", null);
                        } else {
                            reactHostImpl.n.h("getOrCreateDestroyTask()", "Stopping all React Native surfaces");
                            synchronized (reactHostImpl.h) {
                                for (defpackage.pp0 pp0Var : reactHostImpl.h) {
                                    reactInstance.g(pp0Var);
                                    com.facebook.react.bridge.UiThreadUtil.runOnUiThread(new defpackage.x1(22, pp0Var));
                                }
                            }
                            synchronized (reactHostImpl.h) {
                                reactHostImpl.h.clear();
                            }
                        }
                        return f01Var2;
                    default:
                        defpackage.um0 um0Var3 = um0Var;
                        com.facebook.react.runtime.ReactHostImpl reactHostImpl2 = this;
                        defpackage.b00 b00Var2 = reactHostImpl2.n;
                        java.util.concurrent.atomic.AtomicInteger atomicInteger2 = com.facebook.react.runtime.ReactHostImpl.v;
                        com.facebook.react.runtime.ReactInstance reactInstance2 = (com.facebook.react.runtime.ReactInstance) um0Var3.e(f01Var2, "4: Destroying ReactInstance");
                        if (reactInstance2 == null) {
                            reactHostImpl2.g("getOrCreateDestroyTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                        } else {
                            b00Var2.h("getOrCreateDestroyTask()", "Resetting ReactInstance ptr");
                            reactHostImpl2.j = null;
                            b00Var2.h("getOrCreateDestroyTask()", "Destroying ReactInstance");
                            reactInstance2.c();
                        }
                        b00Var2.h("getOrCreateDestroyTask()", "Resetting start/destroy task ref");
                        reactHostImpl2.u = null;
                        return f01Var2;
                }
            }
        }, executorService).a(new defpackage.qm0(this, str), defpackage.th.f);
        this.u = f01VarA;
        return f01VarA;
    }

    public final void f(java.lang.Exception exc) {
        java.lang.String strJ = defpackage.px0.j("handleHostException(message = \"", exc.getMessage(), "\")");
        this.n.h(strJ, null);
        com.facebook.react.defaults.DefaultReactHostDelegate defaultReactHostDelegate = this.b;
        defaultReactHostDelegate.getClass();
        defaultReactHostDelegate.d.c(exc);
        defpackage.f01 f01Var = defpackage.f01.g;
        defpackage.te0.o(new defpackage.jb(this, strJ, exc, 1), this.d);
    }

    public final void g(java.lang.String str, java.lang.String str2, java.lang.Exception exc) {
        java.lang.String strJ = defpackage.px0.j("raiseSoftException(", str, ")");
        this.n.h(strJ, str2);
        com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException("ReactHost", new com.facebook.react.bridge.ReactNoCrashSoftException(strJ + ": " + str2, exc));
    }

    public final void h(com.scariflabs.horus.MainActivity mainActivity) {
        this.l.set(mainActivity);
        if (mainActivity != null) {
            this.m.set(new java.lang.ref.WeakReference(mainActivity));
        }
    }

    public final defpackage.f01 i(final int i) {
        defpackage.f01 f01Var = this.u;
        defpackage.b00 b00Var = this.n;
        if (f01Var != null) {
            if (i < 4) {
                b00Var.h("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + i + ").");
                defpackage.ag agVar = new defpackage.ag() { // from class: rm0
                    @Override // defpackage.ag
                    public final java.lang.Object a(defpackage.f01 f01Var2) {
                        java.util.concurrent.atomic.AtomicInteger atomicInteger = com.facebook.react.runtime.ReactHostImpl.v;
                        return this.a.i(i + 1);
                    }
                };
                java.util.concurrent.ExecutorService executorService = this.d;
                executorService.getClass();
                return f01Var.b(new defpackage.b01(1, agVar), executorService);
            }
            g("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null);
        }
        b00Var.h("getOrCreateReactInstanceTask()", null);
        return (defpackage.f01) this.i.c(new defpackage.nm0(this, 2));
    }
}
