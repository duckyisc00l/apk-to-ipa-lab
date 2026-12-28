package com.facebook.react.defaults;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultTurboModuleManagerDelegate extends defpackage.jo0 {
    private static final defpackage.qj Companion = new defpackage.qj();

    static {
        defpackage.lj.u();
    }

    private DefaultTurboModuleManagerDelegate(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, java.util.List<? extends defpackage.w8> list, java.util.List<java.lang.Object> list2) {
        super(reactApplicationContext, list, Companion.initHybrid(list2));
    }

    public static final native com.facebook.jni.HybridData initHybrid(java.util.List<java.lang.Object> list);

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public com.facebook.jni.HybridData initHybrid() {
        throw new java.lang.UnsupportedOperationException("DefaultTurboModuleManagerDelegate.initHybrid() must never be called!");
    }

    public /* synthetic */ DefaultTurboModuleManagerDelegate(com.facebook.react.bridge.ReactApplicationContext reactApplicationContext, java.util.List list, java.util.List list2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, list, list2);
    }
}
