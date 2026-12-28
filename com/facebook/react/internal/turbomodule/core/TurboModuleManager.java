package com.facebook.react.internal.turbomodule.core;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
public final class TurboModuleManager implements com.facebook.react.internal.turbomodule.core.interfaces.TurboModuleRegistry {
    public static final com.facebook.react.internal.turbomodule.core.TurboModuleManager.Companion Companion = new com.facebook.react.internal.turbomodule.core.TurboModuleManager.Companion(null);
    private static final java.lang.String TAG = "TurboModuleManager";
    private final com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate delegate;
    private final java.util.List<java.lang.String> eagerInitModuleNames;
    private final com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider legacyModuleProvider;
    private final com.facebook.jni.HybridData mHybridData;
    private final java.lang.Object moduleCleanupLock;
    private boolean moduleCleanupStarted;
    private final java.util.Map<java.lang.String, com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder> moduleHolders;
    private final com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider turboModuleProvider;

    /* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
    public interface ModuleProvider {
        com.facebook.react.bridge.NativeModule getModule(java.lang.String str);
    }

    static {
        com.facebook.soloader.SoLoader.k("turbomodulejsijni");
    }

    public TurboModuleManager(com.facebook.react.bridge.RuntimeExecutor runtimeExecutor, com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate turboModuleManagerDelegate, com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder callInvokerHolder, com.facebook.react.turbomodule.core.interfaces.NativeMethodCallInvokerHolder nativeMethodCallInvokerHolder) {
        com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider moduleProvider;
        java.util.List<java.lang.String> eagerInitModuleNames;
        runtimeExecutor.getClass();
        callInvokerHolder.getClass();
        nativeMethodCallInvokerHolder.getClass();
        this.delegate = turboModuleManagerDelegate;
        this.moduleCleanupLock = new java.lang.Object();
        this.moduleHolders = new java.util.LinkedHashMap();
        this.mHybridData = initHybrid((com.facebook.react.turbomodule.core.CallInvokerHolderImpl) callInvokerHolder, (com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl) nativeMethodCallInvokerHolder, turboModuleManagerDelegate);
        dispatchJSBindingInstall(runtimeExecutor);
        this.eagerInitModuleNames = (turboModuleManagerDelegate == null || (eagerInitModuleNames = turboModuleManagerDelegate.getEagerInitModuleNames()) == null) ? defpackage.xp.d : eagerInitModuleNames;
        com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider aVar = new com.facebook.react.internal.turbomodule.core.a();
        if (turboModuleManagerDelegate == null) {
            moduleProvider = aVar;
        } else {
            final int i = 0;
            moduleProvider = new com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider(this) { // from class: com.facebook.react.internal.turbomodule.core.b
                public final /* synthetic */ com.facebook.react.internal.turbomodule.core.TurboModuleManager b;

                {
                    this.b = this;
                }

                @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider
                public final com.facebook.react.bridge.NativeModule getModule(java.lang.String str) {
                    int i2 = i;
                    com.facebook.react.internal.turbomodule.core.TurboModuleManager turboModuleManager = this.b;
                    switch (i2) {
                        case com.facebook.imageutils.JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                            return com.facebook.react.internal.turbomodule.core.TurboModuleManager._init_$lambda$1(turboModuleManager, str);
                        default:
                            return com.facebook.react.internal.turbomodule.core.TurboModuleManager._init_$lambda$3(turboModuleManager, str);
                    }
                }
            };
        }
        this.turboModuleProvider = moduleProvider;
        if (turboModuleManagerDelegate != null) {
            final int i2 = 1;
            aVar = new com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider(this) { // from class: com.facebook.react.internal.turbomodule.core.b
                public final /* synthetic */ com.facebook.react.internal.turbomodule.core.TurboModuleManager b;

                {
                    this.b = this;
                }

                @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleProvider
                public final com.facebook.react.bridge.NativeModule getModule(java.lang.String str) {
                    int i3 = i2;
                    com.facebook.react.internal.turbomodule.core.TurboModuleManager turboModuleManager = this.b;
                    switch (i3) {
                        case com.facebook.imageutils.JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                            return com.facebook.react.internal.turbomodule.core.TurboModuleManager._init_$lambda$1(turboModuleManager, str);
                        default:
                            return com.facebook.react.internal.turbomodule.core.TurboModuleManager._init_$lambda$3(turboModuleManager, str);
                    }
                }
            };
        }
        this.legacyModuleProvider = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.facebook.react.bridge.NativeModule _init_$lambda$0(java.lang.String str) {
        str.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.facebook.react.bridge.NativeModule _init_$lambda$1(com.facebook.react.internal.turbomodule.core.TurboModuleManager turboModuleManager, java.lang.String str) {
        str.getClass();
        return (com.facebook.react.bridge.NativeModule) turboModuleManager.delegate.getModule(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.facebook.react.bridge.NativeModule _init_$lambda$3(com.facebook.react.internal.turbomodule.core.TurboModuleManager turboModuleManager, java.lang.String str) {
        str.getClass();
        com.facebook.react.bridge.NativeModule legacyModule = turboModuleManager.delegate.getLegacyModule(str);
        if (legacyModule != null) {
            if (!(legacyModule instanceof com.facebook.react.turbomodule.core.interfaces.TurboModule)) {
                return legacyModule;
            }
            defpackage.x6.c(defpackage.px0.j("NativeModule \"", str, "\" is a TurboModule"));
        }
        return null;
    }

    private final native void dispatchJSBindingInstall(com.facebook.react.bridge.RuntimeExecutor runtimeExecutor);

    private final com.facebook.react.bridge.NativeModule getLegacyJavaModule(java.lang.String str) {
        if (!isLegacyModule(str)) {
            return null;
        }
        com.facebook.react.bridge.NativeModule module = getModule(str);
        if (module instanceof com.facebook.react.turbomodule.core.interfaces.TurboModule) {
            return null;
        }
        return module;
    }

    private static final java.util.List<com.facebook.react.internal.turbomodule.core.TurboModuleInteropUtils.MethodDescriptor> getMethodDescriptorsFromModule(com.facebook.react.bridge.NativeModule nativeModule) {
        return Companion.getMethodDescriptorsFromModule(nativeModule);
    }

    private final com.facebook.react.bridge.NativeModule getOrCreateModule(java.lang.String str, com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder moduleHolder, boolean z) {
        boolean z2;
        com.facebook.react.bridge.NativeModule module;
        synchronized (moduleHolder) {
            try {
                if (moduleHolder.isDoneCreatingModule()) {
                    if (z) {
                        com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateCacheHit(str, moduleHolder.getModuleId());
                    }
                    return moduleHolder.getModule();
                }
                boolean z3 = false;
                if (moduleHolder.isCreatingModule()) {
                    z2 = false;
                } else {
                    moduleHolder.startCreatingModule();
                    z2 = true;
                }
                if (!z2) {
                    synchronized (moduleHolder) {
                        while (moduleHolder.isCreatingModule()) {
                            try {
                                moduleHolder.wait();
                            } catch (java.lang.InterruptedException unused) {
                                z3 = true;
                            }
                        }
                        if (z3) {
                            java.lang.Thread.currentThread().interrupt();
                        }
                        module = moduleHolder.getModule();
                    }
                    return module;
                }
                com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateConstructStart(str, moduleHolder.getModuleId());
                com.facebook.react.bridge.NativeModule module2 = this.turboModuleProvider.getModule(str);
                if (module2 == null) {
                    module2 = this.legacyModuleProvider.getModule(str);
                }
                com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateConstructEnd(str, moduleHolder.getModuleId());
                com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateSetUpStart(str, moduleHolder.getModuleId());
                if (module2 != null) {
                    synchronized (moduleHolder) {
                        moduleHolder.setModule(module2);
                    }
                    module2.initialize();
                } else {
                    defpackage.cr.h(TAG, "getOrCreateModule(): Unable to create module \"%s\" (legacy: %b, turbo: %b)", str, java.lang.Boolean.valueOf(isLegacyModule(str)), java.lang.Boolean.valueOf(isTurboModule(str)));
                }
                com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateSetUpEnd(str, moduleHolder.getModuleId());
                synchronized (moduleHolder) {
                    moduleHolder.endCreatingModule();
                    moduleHolder.notifyAll();
                }
                return module2;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private final com.facebook.react.turbomodule.core.interfaces.TurboModule getTurboJavaModule(java.lang.String str) {
        if (!isTurboModule(str)) {
            return null;
        }
        com.facebook.react.bridge.NativeModule module = getModule(str);
        if (module instanceof com.facebook.react.turbomodule.core.interfaces.TurboModule) {
            return (com.facebook.react.turbomodule.core.interfaces.TurboModule) module;
        }
        return null;
    }

    private final native com.facebook.jni.HybridData initHybrid(com.facebook.react.turbomodule.core.CallInvokerHolderImpl callInvokerHolderImpl, com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl nativeMethodCallInvokerHolderImpl, com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate turboModuleManagerDelegate);

    private final boolean isLegacyModule(java.lang.String str) {
        com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate turboModuleManagerDelegate = this.delegate;
        return turboModuleManagerDelegate != null && turboModuleManagerDelegate.unstable_isLegacyModuleRegistered(str);
    }

    private final boolean isTurboModule(java.lang.String str) {
        com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate turboModuleManagerDelegate = this.delegate;
        return turboModuleManagerDelegate != null && turboModuleManagerDelegate.unstable_isModuleRegistered(str);
    }

    @Override // com.facebook.react.internal.turbomodule.core.interfaces.TurboModuleRegistry
    public java.util.List<java.lang.String> getEagerInitModuleNames() {
        return this.eagerInitModuleNames;
    }

    @Override // com.facebook.react.internal.turbomodule.core.interfaces.TurboModuleRegistry
    public com.facebook.react.bridge.NativeModule getModule(java.lang.String str) {
        str.getClass();
        synchronized (this.moduleCleanupLock) {
            if (this.moduleCleanupStarted) {
                defpackage.cr.h(TAG, "getModule(): Tried to get module \"%s\", but TurboModuleManager was tearing down (legacy: %b, turbo: %b)", str, java.lang.Boolean.valueOf(isLegacyModule(str)), java.lang.Boolean.valueOf(isTurboModule(str)));
                return null;
            }
            if (!this.moduleHolders.containsKey(str)) {
                this.moduleHolders.put(str, new com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder());
            }
            com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder moduleHolder = this.moduleHolders.get(str);
            if (moduleHolder == null) {
                defpackage.cr.h(TAG, "getModule(): Tried to get module \"%s\", but moduleHolder was null", str);
                return null;
            }
            com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder moduleHolder2 = moduleHolder;
            com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateStart(str, moduleHolder2.getModuleId());
            com.facebook.react.bridge.NativeModule orCreateModule = getOrCreateModule(str, moduleHolder2, true);
            if (orCreateModule != null) {
                com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateEnd(str, moduleHolder2.getModuleId());
                return orCreateModule;
            }
            com.facebook.react.internal.turbomodule.core.TurboModulePerfLogger.moduleCreateFail(str, moduleHolder2.getModuleId());
            return orCreateModule;
        }
    }

    @Override // com.facebook.react.internal.turbomodule.core.interfaces.TurboModuleRegistry
    public java.util.Collection<com.facebook.react.bridge.NativeModule> getModules() {
        java.util.List<com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder> listQ0;
        com.facebook.react.bridge.NativeModule module;
        synchronized (this.moduleCleanupLock) {
            listQ0 = defpackage.td.q0(this.moduleHolders.values());
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder moduleHolder : listQ0) {
            synchronized (listQ0) {
                module = moduleHolder.getModule();
            }
            if (module != null) {
                arrayList.add(module);
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.internal.turbomodule.core.interfaces.TurboModuleRegistry
    public boolean hasModule(java.lang.String str) {
        com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder moduleHolder;
        boolean z;
        str.getClass();
        synchronized (this.moduleCleanupLock) {
            moduleHolder = this.moduleHolders.get(str);
        }
        if (moduleHolder == null) {
            return false;
        }
        synchronized (moduleHolder) {
            z = moduleHolder.getModule() != null;
        }
        return z;
    }

    @Override // com.facebook.react.internal.turbomodule.core.interfaces.TurboModuleRegistry
    public void invalidate() {
        synchronized (this.moduleCleanupLock) {
            this.moduleCleanupStarted = true;
        }
        for (java.util.Map.Entry<java.lang.String, com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder> entry : this.moduleHolders.entrySet()) {
            com.facebook.react.bridge.NativeModule orCreateModule = getOrCreateModule(entry.getKey(), entry.getValue(), false);
            if (orCreateModule != null) {
                orCreateModule.invalidate();
            }
        }
        this.moduleHolders.clear();
        this.mHybridData.resetNative();
    }

    /* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
    public static final class ModuleHolder {
        public static final com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder.Companion Companion = new com.facebook.react.internal.turbomodule.core.TurboModuleManager.ModuleHolder.Companion(null);
        private static volatile int holderCount;
        private volatile boolean isCreatingModule;
        private volatile boolean isDoneCreatingModule;
        private volatile com.facebook.react.bridge.NativeModule module;
        private volatile int moduleId = holderCount;

        public ModuleHolder() {
            holderCount++;
        }

        public final void endCreatingModule() {
            this.isCreatingModule = false;
            this.isDoneCreatingModule = true;
        }

        public final com.facebook.react.bridge.NativeModule getModule() {
            return this.module;
        }

        public final int getModuleId() {
            return this.moduleId;
        }

        public final boolean isCreatingModule() {
            return this.isCreatingModule;
        }

        public final boolean isDoneCreatingModule() {
            return this.isDoneCreatingModule;
        }

        public final void setModule(com.facebook.react.bridge.NativeModule nativeModule) {
            this.module = nativeModule;
        }

        public final void startCreatingModule() {
            this.isCreatingModule = true;
        }

        /* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.util.List<com.facebook.react.internal.turbomodule.core.TurboModuleInteropUtils.MethodDescriptor> getMethodDescriptorsFromModule(com.facebook.react.bridge.NativeModule nativeModule) {
            return com.facebook.react.internal.turbomodule.core.TurboModuleInteropUtils.getMethodDescriptorsFromModule(nativeModule);
        }

        private Companion() {
        }
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }
}
