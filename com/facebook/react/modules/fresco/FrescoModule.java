package com.facebook.react.modules.fresco;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
@defpackage.vn0(name = com.facebook.react.modules.fresco.FrescoModule.NAME, needsEagerInit = true)
public class FrescoModule extends com.facebook.react.bridge.ReactContextBaseJavaModule implements com.facebook.react.bridge.LifecycleEventListener, com.facebook.react.turbomodule.core.interfaces.TurboModule {
    public static final defpackage.cv Companion = new defpackage.cv();
    public static final java.lang.String NAME = "FrescoModule";
    private static boolean hasBeenInitialized;
    private final boolean clearOnDestroy;
    private defpackage.u10 config;
    private defpackage.s10 pipeline;

    public FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, defpackage.s10 s10Var, boolean z, boolean z2) {
        this(reactApplicationContext, z, null, 4, null);
        this.pipeline = s10Var;
        if (z2) {
            hasBeenInitialized = true;
        }
    }

    public static final defpackage.t10 getDefaultConfigBuilder(com.facebook.react.bridge.ReactContext reactContext) {
        Companion.getClass();
        return defpackage.cv.a(reactContext);
    }

    private final defpackage.s10 getImagePipeline() {
        if (this.pipeline == null) {
            defpackage.v10 v10Var = defpackage.v10.p;
            defpackage.yn0.e("ImagePipelineFactory was not initialized!", v10Var);
            this.pipeline = v10Var.c();
        }
        return this.pipeline;
    }

    public static final boolean hasBeenInitialized() {
        Companion.getClass();
        return hasBeenInitialized;
    }

    public void clearSensitiveData() {
        defpackage.s10 imagePipeline = getImagePipeline();
        if (imagePipeline != null) {
            defpackage.x6 x6Var = new defpackage.x6(26);
            imagePipeline.f.k(x6Var);
            imagePipeline.g.k(x6Var);
            java.lang.Object obj = imagePipeline.c.get();
            obj.getClass();
            defpackage.ml mlVar = (defpackage.ml) obj;
            mlVar.b().a();
            mlVar.c().a();
            java.util.Iterator it = mlVar.a().entrySet().iterator();
            while (it.hasNext()) {
                ((defpackage.nb) ((java.util.Map.Entry) it.next()).getValue()).a();
            }
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public java.lang.String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        boolean z;
        super.initialize();
        com.facebook.react.bridge.ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        reactApplicationContext.addLifecycleEventListener(this);
        Companion.getClass();
        boolean z2 = hasBeenInitialized;
        defpackage.u10 u10Var = this.config;
        if (!z2) {
            if (u10Var == null) {
                u10Var = new defpackage.u10(defpackage.cv.a(reactApplicationContext));
            }
            defpackage.ji jiVar = new defpackage.ji();
            android.content.Context applicationContext = reactApplicationContext.getApplicationContext();
            defpackage.gw0 gw0Var = new defpackage.gw0(jiVar);
            defpackage.dv.w();
            if (defpackage.bv.b) {
                defpackage.cr.a.getClass();
                if (defpackage.ve0.p(5)) {
                    defpackage.ve0.s(defpackage.bv.class.getSimpleName(), "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!", 5);
                }
            } else {
                defpackage.bv.b = true;
            }
            synchronized (defpackage.nd0.class) {
                z = defpackage.nd0.a != null;
            }
            if (!z) {
                defpackage.dv.w();
                try {
                    try {
                        try {
                            try {
                                java.lang.Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", android.content.Context.class).invoke(null, applicationContext);
                            } catch (java.lang.reflect.InvocationTargetException unused) {
                                defpackage.nd0.q(new defpackage.se0());
                            }
                        } catch (java.lang.NoSuchMethodException unused2) {
                            defpackage.nd0.q(new defpackage.se0());
                        }
                    } catch (java.lang.ClassNotFoundException unused3) {
                        defpackage.nd0.q(new defpackage.se0());
                    } catch (java.lang.IllegalAccessException unused4) {
                        defpackage.nd0.q(new defpackage.se0());
                    }
                    defpackage.dv.w();
                } catch (java.lang.Throwable th) {
                    defpackage.dv.w();
                    throw th;
                }
            }
            android.content.Context applicationContext2 = applicationContext.getApplicationContext();
            synchronized (defpackage.v10.class) {
                try {
                    if (defpackage.v10.p != null) {
                        defpackage.cr.a.getClass();
                        if (defpackage.ve0.p(6)) {
                            defpackage.ve0.s(defpackage.v10.class.getSimpleName(), "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.", 6);
                        }
                    }
                    defpackage.v10.p = new defpackage.v10(u10Var);
                } catch (java.lang.Throwable th2) {
                    throw th2;
                }
            }
            defpackage.dv.w();
            defpackage.bv.a = new defpackage.yg0(applicationContext2, gw0Var);
            int i = defpackage.rw0.k;
            defpackage.dv.w();
            defpackage.dv.w();
            hasBeenInitialized = true;
        } else if (u10Var != null) {
            defpackage.cr.r("ReactNative", "Fresco has already been initialized with a different config. The new Fresco configuration will be ignored!");
        }
        this.config = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        defpackage.s10 imagePipeline;
        Companion.getClass();
        if (hasBeenInitialized && this.clearOnDestroy && (imagePipeline = getImagePipeline()) != null) {
            defpackage.x6 x6Var = new defpackage.x6(26);
            imagePipeline.f.k(x6Var);
            imagePipeline.g.k(x6Var);
        }
    }

    public FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, defpackage.s10 s10Var) {
        this(reactApplicationContext, s10Var, false, false, 12, null);
    }

    public FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, defpackage.s10 s10Var, boolean z) {
        this(reactApplicationContext, s10Var, z, false, 8, null);
    }

    public FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, boolean z) {
        this(reactApplicationContext, z, null, 4, null);
    }

    public /* synthetic */ FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, boolean z, defpackage.u10 u10Var, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : u10Var);
    }

    public FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, boolean z, defpackage.u10 u10Var) {
        super(reactApplicationContext);
        this.clearOnDestroy = z;
        this.config = u10Var;
    }

    public /* synthetic */ FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, defpackage.s10 s10Var, boolean z, boolean z2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, s10Var, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    public FrescoModule(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, false, null, 6, null);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
