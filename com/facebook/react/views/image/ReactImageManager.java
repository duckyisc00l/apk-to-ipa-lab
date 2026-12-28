package com.facebook.react.views.image;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
@defpackage.vn0(name = com.facebook.react.views.image.ReactImageManager.REACT_CLASS)
public final class ReactImageManager extends com.facebook.react.uimanager.SimpleViewManager<defpackage.in0> {
    public static final defpackage.en0 Companion = new defpackage.en0();
    private static final java.lang.String ON_ERROR = "onError";
    private static final java.lang.String ON_LOAD = "onLoad";
    private static final java.lang.String ON_LOAD_END = "onLoadEnd";
    private static final java.lang.String ON_LOAD_START = "onLoadStart";
    private static final java.lang.String ON_PROGRESS = "onProgress";
    public static final java.lang.String REACT_CLASS = "RCTImageView";
    private static final java.lang.String REGISTRATION_NAME = "registrationName";
    private java.lang.Object callerContext;
    private final defpackage.dl0 callerContextFactory;
    private final defpackage.o draweeControllerBuilder;
    private final defpackage.gw globalImageLoadListener;

    public /* synthetic */ ReactImageManager(defpackage.o oVar, defpackage.gw gwVar, defpackage.dl0 dl0Var, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : oVar, (i & 2) != 0 ? null : gwVar, (i & 4) != 0 ? null : dl0Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public defpackage.in0 createViewInstance(defpackage.z51 z51Var) {
        z51Var.getClass();
        java.lang.Object obj = this.callerContext;
        if (obj == null) {
            obj = null;
        }
        defpackage.o xg0Var = this.draweeControllerBuilder;
        if (xg0Var == null) {
            defpackage.yg0 yg0Var = defpackage.bv.a;
            yg0Var.getClass();
            xg0Var = new defpackage.xg0(yg0Var.a, yg0Var.c, yg0Var.b);
        }
        return new defpackage.in0(z51Var, xg0Var, obj);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public java.util.Map<java.lang.String, java.lang.Object> getExportedCustomDirectEventTypeConstants() {
        java.util.Map<java.lang.String, java.lang.Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new java.util.LinkedHashMap<>();
        }
        java.lang.String strO = defpackage.th.o(4);
        java.util.Map mapSingletonMap = java.util.Collections.singletonMap(REGISTRATION_NAME, ON_LOAD_START);
        mapSingletonMap.getClass();
        exportedCustomDirectEventTypeConstants.put(strO, mapSingletonMap);
        java.lang.String strO2 = defpackage.th.o(5);
        java.util.Map mapSingletonMap2 = java.util.Collections.singletonMap(REGISTRATION_NAME, ON_PROGRESS);
        mapSingletonMap2.getClass();
        exportedCustomDirectEventTypeConstants.put(strO2, mapSingletonMap2);
        java.util.Map mapSingletonMap3 = java.util.Collections.singletonMap(REGISTRATION_NAME, ON_LOAD);
        mapSingletonMap3.getClass();
        exportedCustomDirectEventTypeConstants.put("topLoad", mapSingletonMap3);
        java.util.Map mapSingletonMap4 = java.util.Collections.singletonMap(REGISTRATION_NAME, ON_ERROR);
        mapSingletonMap4.getClass();
        exportedCustomDirectEventTypeConstants.put("topError", mapSingletonMap4);
        java.util.Map mapSingletonMap5 = java.util.Collections.singletonMap(REGISTRATION_NAME, ON_LOAD_END);
        mapSingletonMap5.getClass();
        exportedCustomDirectEventTypeConstants.put("topLoadEnd", mapSingletonMap5);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public java.lang.String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(defpackage.in0 in0Var) {
        in0Var.getClass();
        super.onAfterUpdateTransaction(in0Var);
        in0Var.e();
    }

    @defpackage.mo0(name = "accessible")
    public final void setAccessible(defpackage.in0 in0Var, boolean z) {
        in0Var.getClass();
        in0Var.setFocusable(z);
    }

    @defpackage.mo0(name = "blurRadius")
    public final void setBlurRadius(defpackage.in0 in0Var, float f) {
        in0Var.getClass();
        in0Var.setBlurRadius(f);
    }

    @defpackage.mo0(customType = "Color", name = "borderColor")
    public final void setBorderColor(defpackage.in0 in0Var, java.lang.Integer num) {
        in0Var.getClass();
        defpackage.dv.D(in0Var, defpackage.n90.e, num);
    }

    @defpackage.no0(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(defpackage.in0 in0Var, int i, float f) {
        in0Var.getClass();
        defpackage.dv.E(in0Var, defpackage.ca.values()[i], java.lang.Float.isNaN(f) ? null : new defpackage.g60(f, defpackage.h60.d));
    }

    @defpackage.mo0(name = "borderWidth")
    public final void setBorderWidth(defpackage.in0 in0Var, float f) {
        in0Var.getClass();
        defpackage.dv.G(in0Var, defpackage.n90.e, java.lang.Float.valueOf(f));
    }

    @defpackage.mo0(name = "defaultSource")
    public final void setDefaultSource(defpackage.in0 in0Var, java.lang.String str) {
        in0Var.getClass();
        in0Var.setDefaultSource(str);
    }

    @defpackage.mo0(name = "fadeDuration")
    public final void setFadeDuration(defpackage.in0 in0Var, int i) {
        in0Var.getClass();
        in0Var.setFadeDuration(i);
    }

    @defpackage.mo0(name = "headers")
    public final void setHeaders(defpackage.in0 in0Var, com.facebook.react.bridge.ReadableMap readableMap) {
        in0Var.getClass();
        if (readableMap != null) {
            in0Var.setHeaders(readableMap);
        }
    }

    @defpackage.mo0(name = "internal_analyticTag")
    public final void setInternal_AnalyticsTag(defpackage.in0 in0Var, java.lang.String str) {
        in0Var.getClass();
    }

    @defpackage.mo0(name = "shouldNotifyLoadEvents")
    public final void setLoadHandlersRegistered(defpackage.in0 in0Var, boolean z) {
        in0Var.getClass();
        in0Var.setShouldNotifyLoadEvents(z);
    }

    @defpackage.mo0(name = "loadingIndicatorSrc")
    public final void setLoadingIndicatorSource(defpackage.in0 in0Var, java.lang.String str) {
        in0Var.getClass();
        in0Var.setLoadingIndicatorSource(str);
    }

    @defpackage.mo0(customType = "Color", name = "overlayColor")
    public final void setOverlayColor(defpackage.in0 in0Var, java.lang.Integer num) {
        in0Var.getClass();
        if (num == null) {
            in0Var.setOverlayColor(0);
        } else {
            in0Var.setOverlayColor(num.intValue());
        }
    }

    @defpackage.mo0(name = "progressiveRenderingEnabled")
    public final void setProgressiveRenderingEnabled(defpackage.in0 in0Var, boolean z) {
        in0Var.getClass();
        in0Var.setProgressiveRenderingEnabled(z);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0059, please report this as an issue */
    @defpackage.mo0(name = "resizeMethod")
    public final void setResizeMethod(defpackage.in0 in0Var, java.lang.String str) {
        in0Var.getClass();
        defpackage.a20.d.getClass();
        defpackage.a20 a20Var = defpackage.a20.e;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -934437708) {
                if (iHashCode != 0) {
                    if (iHashCode != 3005871) {
                        if (iHashCode != 3387192) {
                            if (iHashCode == 109250890 && str.equals("scale")) {
                                a20Var = defpackage.a20.g;
                            } else {
                                defpackage.cr.r("ReactNative", "Invalid resize method: '" + str + "'");
                            }
                        } else if (str.equals("none")) {
                            a20Var = defpackage.a20.h;
                        } else {
                            defpackage.cr.r("ReactNative", "Invalid resize method: '" + str + "'");
                        }
                    } else if (!str.equals("auto")) {
                        defpackage.cr.r("ReactNative", "Invalid resize method: '" + str + "'");
                    }
                } else if (!str.equals("")) {
                    defpackage.cr.r("ReactNative", "Invalid resize method: '" + str + "'");
                }
            } else if (str.equals("resize")) {
                a20Var = defpackage.a20.f;
            } else {
                defpackage.cr.r("ReactNative", "Invalid resize method: '" + str + "'");
            }
        }
        in0Var.setResizeMethod(a20Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r13.equals("none") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r13.equals("repeat") == false) goto L29;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x005a, please report this as an issue */
    @defpackage.mo0(name = "resizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setResizeMode(defpackage.in0 r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageManager.setResizeMode(in0, java.lang.String):void");
    }

    @defpackage.mo0(name = "resizeMultiplier")
    public final void setResizeMultiplier(defpackage.in0 in0Var, float f) {
        in0Var.getClass();
        if (f < 0.01f) {
            defpackage.cr.r("ReactNative", "Invalid resize multiplier: '" + f + "'");
        }
        in0Var.setResizeMultiplier(f);
    }

    @defpackage.mo0(name = "source")
    public final void setSource(defpackage.in0 in0Var, com.facebook.react.bridge.ReadableArray readableArray) {
        in0Var.getClass();
        in0Var.setSource(readableArray);
    }

    @defpackage.mo0(name = "src")
    public final void setSrc(defpackage.in0 in0Var, com.facebook.react.bridge.ReadableArray readableArray) {
        in0Var.getClass();
        setSource(in0Var, readableArray);
    }

    @defpackage.mo0(customType = "Color", name = "tintColor")
    public final void setTintColor(defpackage.in0 in0Var, java.lang.Integer num) {
        in0Var.getClass();
        if (num == null) {
            in0Var.clearColorFilter();
        } else {
            in0Var.setColorFilter(num.intValue(), android.graphics.PorterDuff.Mode.SRC_IN);
        }
    }

    public ReactImageManager(defpackage.o oVar) {
        this(oVar, null, null, 6, null);
    }

    public ReactImageManager(defpackage.o oVar, defpackage.gw gwVar) {
        this(oVar, gwVar, null, 4, null);
    }

    public ReactImageManager() {
        this(null, null, null, 7, null);
    }

    public ReactImageManager(defpackage.o oVar, defpackage.gw gwVar, defpackage.dl0 dl0Var) {
        this.draweeControllerBuilder = oVar;
    }

    public ReactImageManager(defpackage.o oVar, java.lang.Object obj) {
        this(oVar, (defpackage.gw) null, (defpackage.dl0) null);
        this.callerContext = obj;
    }

    public ReactImageManager(defpackage.o oVar, defpackage.gw gwVar, java.lang.Object obj) {
        this(oVar, gwVar, (defpackage.dl0) null);
        this.callerContext = obj;
    }
}
