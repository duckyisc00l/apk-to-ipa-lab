package defpackage;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jo0 extends com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate {
    private final java.util.List<defpackage.io0> moduleProviders;
    private final java.util.Map<defpackage.io0, java.util.Map<java.lang.String, com.facebook.react.module.model.ReactModuleInfo>> packageModuleInfos;
    private final boolean shouldEnableLegacyModuleInterop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, java.util.List list, com.facebook.jni.HybridData hybridData) {
        super(hybridData);
        reactApplicationContext.getClass();
        list.getClass();
        hybridData.getClass();
        this.moduleProviders = new java.util.ArrayList();
        this.packageModuleInfos = new java.util.LinkedHashMap();
        defpackage.xn0 xn0Var = defpackage.th.g;
        this.shouldEnableLegacyModuleInterop = xn0Var.enableBridgelessArchitecture() && xn0Var.useTurboModuleInterop();
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            defpackage.w8 w8Var = (defpackage.w8) it.next();
            if (w8Var != null) {
                defpackage.io0 io0Var = new defpackage.io0(w8Var, reactApplicationContext);
                this.moduleProviders.add(io0Var);
                this.packageModuleInfos.put(io0Var, w8Var.e().a());
            } else if (this.shouldEnableLegacyModuleInterop) {
                w8Var.getClass();
                throw new java.lang.UnsupportedOperationException("createNativeModules method is not supported. Use getModule() method instead.");
            }
        }
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public java.util.List<java.lang.String> getEagerInitModuleNames() {
        java.util.Collection<com.facebook.react.module.model.ReactModuleInfo> collectionValues;
        defpackage.o70 o70VarN = defpackage.fa.n();
        java.util.Iterator<defpackage.io0> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            java.util.Map<java.lang.String, com.facebook.react.module.model.ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            if (map == null || (collectionValues = map.values()) == null) {
                collectionValues = defpackage.xp.d;
            }
            for (com.facebook.react.module.model.ReactModuleInfo reactModuleInfo : collectionValues) {
                if (reactModuleInfo.e && reactModuleInfo.d) {
                    o70VarN.add(reactModuleInfo.a);
                }
            }
        }
        return defpackage.fa.h(o70VarN);
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public com.facebook.react.bridge.NativeModule getLegacyModule(java.lang.String str) {
        str.getClass();
        if (this.shouldEnableLegacyModuleInterop) {
            com.facebook.react.bridge.NativeModule nativeModule = null;
            for (defpackage.io0 io0Var : this.moduleProviders) {
                java.util.Map<java.lang.String, com.facebook.react.module.model.ReactModuleInfo> map = this.packageModuleInfos.get(io0Var);
                com.facebook.react.module.model.ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
                if (reactModuleInfo != null && !reactModuleInfo.e && (nativeModule == null || reactModuleInfo.c)) {
                    com.facebook.react.bridge.NativeModule nativeModuleD = io0Var.a.d(io0Var.b, str);
                    if (nativeModuleD != null) {
                        nativeModule = nativeModuleD;
                    }
                }
            }
            if (!(nativeModule instanceof com.facebook.react.turbomodule.core.interfaces.TurboModule)) {
                return nativeModule;
            }
        }
        return null;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public com.facebook.react.turbomodule.core.interfaces.TurboModule getModule(java.lang.String str) {
        str.getClass();
        com.facebook.react.bridge.NativeModule nativeModule = null;
        for (defpackage.io0 io0Var : this.moduleProviders) {
            java.util.Map<java.lang.String, com.facebook.react.module.model.ReactModuleInfo> map = this.packageModuleInfos.get(io0Var);
            com.facebook.react.module.model.ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.e && (nativeModule == null || reactModuleInfo.c)) {
                com.facebook.react.bridge.NativeModule nativeModuleD = io0Var.a.d(io0Var.b, str);
                if (nativeModuleD != null) {
                    nativeModule = nativeModuleD;
                }
            }
        }
        if (!(nativeModule instanceof com.facebook.react.turbomodule.core.interfaces.TurboModule)) {
            return null;
        }
        nativeModule.getClass();
        return (com.facebook.react.turbomodule.core.interfaces.TurboModule) nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isLegacyModuleRegistered(java.lang.String str) {
        str.getClass();
        java.util.Iterator<defpackage.io0> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            java.util.Map<java.lang.String, com.facebook.react.module.model.ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            com.facebook.react.module.model.ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && !reactModuleInfo.e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isModuleRegistered(java.lang.String str) {
        str.getClass();
        java.util.Iterator<defpackage.io0> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            java.util.Map<java.lang.String, com.facebook.react.module.model.ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            com.facebook.react.module.model.ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.e) {
                return true;
            }
        }
        return false;
    }
}
