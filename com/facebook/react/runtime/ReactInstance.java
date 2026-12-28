package com.facebook.react.runtime;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
public final class ReactInstance {
    public static final /* synthetic */ int h = 0;
    public final defpackage.ya a;
    public final com.facebook.react.internal.turbomodule.core.TurboModuleManager b;
    public final com.facebook.react.modules.core.JavaTimerManager c;
    public final defpackage.wi d;
    public final com.facebook.react.bridge.queue.ReactQueueConfigurationImpl e;
    public final com.facebook.react.fabric.FabricUIManager f;
    public final com.facebook.react.bridge.JavaScriptContextHolder g;
    private final com.facebook.jni.HybridData mHybridData;

    static {
        com.facebook.soloader.SoLoader.k("rninstance");
    }

    public ReactInstance(defpackage.ya yaVar, com.facebook.react.defaults.DefaultReactHostDelegate defaultReactHostDelegate, com.facebook.react.fabric.ComponentFactory componentFactory, defpackage.jk jkVar, defpackage.nm0 nm0Var, com.facebook.react.runtime.ReactHostInspectorTarget reactHostInspectorTarget) {
        defaultReactHostDelegate.getClass();
        componentFactory.getClass();
        jkVar.getClass();
        this.a = yaVar;
        android.os.Trace.beginSection("ReactInstance.initialize");
        com.facebook.react.bridge.queue.MessageQueueThreadSpec.Companion companion = com.facebook.react.bridge.queue.MessageQueueThreadSpec.Companion;
        com.facebook.react.bridge.queue.ReactQueueConfigurationImpl reactQueueConfigurationImplCreate = com.facebook.react.bridge.queue.ReactQueueConfigurationImpl.Companion.create(new com.facebook.react.bridge.queue.ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("v_native"), companion.newBackgroundThreadSpec("v_js")), nm0Var);
        this.e = reactQueueConfigurationImplCreate;
        defpackage.cr.a("ReactInstance", "Calling initializeMessageQueueThreads()");
        yaVar.initializeMessageQueueThreads(reactQueueConfigurationImplCreate);
        com.facebook.react.bridge.queue.MessageQueueThread jSQueueThread = reactQueueConfigurationImplCreate.getJSQueueThread();
        com.facebook.react.bridge.queue.MessageQueueThread nativeModulesQueueThread = reactQueueConfigurationImplCreate.getNativeModulesQueueThread();
        if (defpackage.gl0.f == null) {
            defpackage.gl0.f = new defpackage.gl0();
        }
        com.facebook.react.runtime.JSTimerExecutor jSTimerExecutor = new com.facebook.react.runtime.JSTimerExecutor();
        defpackage.gl0 gl0Var = defpackage.gl0.f;
        if (gl0Var == null) {
            defpackage.nr0.g("ReactChoreographer needs to be initialized.");
            throw null;
        }
        com.facebook.react.modules.core.JavaTimerManager javaTimerManager = new com.facebook.react.modules.core.JavaTimerManager(yaVar, jSTimerExecutor, gl0Var, jkVar);
        this.c = javaTimerManager;
        this.mHybridData = initHybrid(defaultReactHostDelegate.c, jSQueueThread, nativeModulesQueueThread, javaTimerManager, jSTimerExecutor, new defpackage.ln0(this, nm0Var), null, com.facebook.react.devsupport.InspectorFlags.getIsProfilingBuild(), reactHostInspectorTarget);
        this.g = new com.facebook.react.bridge.JavaScriptContextHolder(getJavaScriptContext());
        android.os.Trace.beginSection("ReactInstance.initialize#initTurboModules");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        com.facebook.react.runtime.ReactHostImpl reactHostImpl = yaVar.a;
        int i = 0;
        arrayList.add(new defpackage.jg(reactHostImpl.f, new defpackage.nm0(reactHostImpl, i)));
        arrayList.addAll(defaultReactHostDelegate.b);
        defpackage.k7 k7Var = defaultReactHostDelegate.e;
        java.util.List listQ0 = defpackage.td.q0(arrayList);
        k7Var.e = listQ0;
        java.util.ArrayList arrayList2 = (java.util.ArrayList) k7Var.f;
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        int size = arrayList2.size();
        while (i < size) {
            java.lang.Object obj = arrayList2.get(i);
            i++;
            defpackage.zd.V((java.lang.Iterable) ((kotlin.jvm.functions.Function1) obj).c(yaVar), arrayList3);
        }
        com.facebook.react.defaults.DefaultTurboModuleManagerDelegate defaultTurboModuleManagerDelegate = new com.facebook.react.defaults.DefaultTurboModuleManagerDelegate(yaVar, listQ0, arrayList3, null);
        com.facebook.react.bridge.RuntimeExecutor unbufferedRuntimeExecutor = getUnbufferedRuntimeExecutor();
        this.b = new com.facebook.react.internal.turbomodule.core.TurboModuleManager(unbufferedRuntimeExecutor, defaultTurboModuleManagerDelegate, getJSCallInvokerHolder(), getNativeMethodCallInvokerHolder());
        android.os.Trace.endSection();
        android.os.Trace.beginSection("ReactInstance.initialize#initFabric");
        defpackage.ya yaVar2 = this.a;
        defpackage.wi wiVar = new defpackage.wi();
        wiVar.d = arrayList;
        wiVar.e = yaVar2;
        wiVar.f = new java.util.HashMap();
        this.d = wiVar;
        com.facebook.react.uimanager.ComponentNameResolverBinding.install(unbufferedRuntimeExecutor, new defpackage.kn0(this));
        if (defpackage.th.g.useNativeViewConfigsInBridgelessMode()) {
            java.util.HashMap map = new java.util.HashMap();
            com.facebook.react.uimanager.UIConstantsProviderBinding.install(unbufferedRuntimeExecutor, new defpackage.a70(25), new defpackage.jn0(this, map), new defpackage.jn0(this, map));
        }
        com.facebook.react.fabric.events.EventBeatManager eventBeatManager = new com.facebook.react.fabric.events.EventBeatManager();
        com.facebook.react.fabric.FabricUIManager fabricUIManager = new com.facebook.react.fabric.FabricUIManager(this.a, new defpackage.va1(wiVar), eventBeatManager);
        this.f = fabricUIManager;
        defpackage.dv.u(this.a);
        new com.facebook.react.fabric.FabricUIManagerBinding().register(getBufferedRuntimeExecutor(), getRuntimeScheduler(), fabricUIManager, eventBeatManager, componentFactory);
        fabricUIManager.initialize();
        android.os.Trace.endSection();
        android.os.Trace.endSection();
    }

    private final native long getJavaScriptContext();

    private final native com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private final native com.facebook.react.bridge.RuntimeScheduler getRuntimeScheduler();

    private final native com.facebook.react.bridge.RuntimeExecutor getUnbufferedRuntimeExecutor();

    private final native void handleMemoryPressureJs(int i);

    private final native com.facebook.jni.HybridData initHybrid(com.facebook.react.runtime.JSRuntimeFactory jSRuntimeFactory, com.facebook.react.bridge.queue.MessageQueueThread messageQueueThread, com.facebook.react.bridge.queue.MessageQueueThread messageQueueThread2, com.facebook.react.modules.core.JavaTimerManager javaTimerManager, com.facebook.react.runtime.JSTimerExecutor jSTimerExecutor, com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler reactJsExceptionHandler, com.facebook.react.runtime.BindingsInstaller bindingsInstaller, boolean z, com.facebook.react.runtime.ReactHostInspectorTarget reactHostInspectorTarget);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromAssets(android.content.res.AssetManager assetManager, java.lang.String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromFile(java.lang.String str, java.lang.String str2);

    private final native void registerSegmentNative(int i, java.lang.String str);

    public final void c() {
        defpackage.cr.a("ReactInstance", "ReactInstance.destroy() is called.");
        this.e.destroy();
        this.b.invalidate();
        this.f.invalidate();
        com.facebook.react.modules.core.JavaTimerManager javaTimerManager = this.c;
        javaTimerManager.getClass();
        java.util.WeakHashMap weakHashMap = defpackage.ky.e;
        com.facebook.react.bridge.ReactApplicationContext reactApplicationContext = javaTimerManager.d;
        defpackage.w30.t(reactApplicationContext).a.remove(javaTimerManager);
        reactApplicationContext.removeLifecycleEventListener(javaTimerManager);
        javaTimerManager.a();
        if (javaTimerManager.q) {
            javaTimerManager.f.d(defpackage.fl0.h, javaTimerManager.n);
            javaTimerManager.q = false;
        }
        this.mHybridData.resetNative();
        this.g.clear();
    }

    public final native void callFunctionOnModule(java.lang.String str, java.lang.String str2, com.facebook.react.bridge.NativeArray nativeArray);

    public final com.facebook.react.bridge.NativeModule d(java.lang.String str) {
        com.facebook.react.bridge.NativeModule module;
        str.getClass();
        synchronized (this.b) {
            module = this.b.getModule(str);
        }
        return module;
    }

    public final void e(int i) {
        try {
            handleMemoryPressureJs(i);
        } catch (java.lang.NullPointerException unused) {
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException("ReactInstance", new com.facebook.react.bridge.ReactNoCrashSoftException("Native method handleMemoryPressureJs is called earlier than librninstance.so got ready."));
        }
    }

    public final void f(int i, java.lang.String str) {
        registerSegmentNative(i, str);
    }

    public final void g(defpackage.pp0 pp0Var) {
        pp0Var.getClass();
        com.facebook.react.fabric.SurfaceHandlerBinding surfaceHandlerBinding = pp0Var.a;
        defpackage.cr.a("ReactInstance", "stopSurface() is called with surface: " + surfaceHandlerBinding.d());
        this.f.stopSurface(surfaceHandlerBinding);
    }

    public final native com.facebook.react.bridge.RuntimeExecutor getBufferedRuntimeExecutor();

    public final native com.facebook.react.turbomodule.core.CallInvokerHolderImpl getJSCallInvokerHolder();

    public final native void unregisterFromInspector();
}
