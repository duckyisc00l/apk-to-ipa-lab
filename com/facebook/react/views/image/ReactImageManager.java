package com.facebook.react.views.image;

/* JADX INFO: loaded from: classes.dex */
@U2.a(name = com.facebook.react.views.image.ReactImageManager.REACT_CLASS)
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000b\b\u0007\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001TB=\b\u0007\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB-\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rB7\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b)\u0010'J!\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010'J!\u0010-\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b0\u0010.J\u001f\u00102\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0007¢\u0006\u0004\b2\u0010$J'\u00105\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020!H\u0007¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b8\u0010'J!\u0010:\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b:\u0010'J\u001f\u0010<\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010;\u001a\u00020!H\u0007¢\u0006\u0004\b<\u0010$J!\u0010>\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b>\u0010.J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u0017H\u0007¢\u0006\u0004\b@\u0010\u001bJ\u001f\u0010B\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010A\u001a\u00020+H\u0007¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010\u001bJ!\u0010H\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010FH\u0007¢\u0006\u0004\bH\u0010IJ\u001b\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\bM\u0010NR&\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010R¨\u0006U"}, d2 = {"Lcom/facebook/react/views/image/ReactImageManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/facebook/react/views/image/h;", "LD1/b;", "draweeControllerBuilder", "Lcom/facebook/react/views/image/a;", "globalImageLoadListener", "Lcom/facebook/react/views/image/f;", "callerContextFactory", "<init>", "(LD1/b;Lcom/facebook/react/views/image/a;Lcom/facebook/react/views/image/f;)V", "", "callerContext", "(LD1/b;Ljava/lang/Object;)V", "(LD1/b;Lcom/facebook/react/views/image/a;Ljava/lang/Object;)V", "Lcom/facebook/react/uimanager/G0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/G0;)Lcom/facebook/react/views/image/h;", "", "getName", "()Ljava/lang/String;", "view", "", "accessible", "Lk5/B;", "setAccessible", "(Lcom/facebook/react/views/image/h;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "setSrc", "(Lcom/facebook/react/views/image/h;Lcom/facebook/react/bridge/ReadableArray;)V", "setSource", "", "blurRadius", "setBlurRadius", "(Lcom/facebook/react/views/image/h;F)V", "analyticTag", "setInternal_AnalyticsTag", "(Lcom/facebook/react/views/image/h;Ljava/lang/String;)V", "source", "setDefaultSource", "setLoadingIndicatorSource", "", "borderColor", "setBorderColor", "(Lcom/facebook/react/views/image/h;Ljava/lang/Integer;)V", "overlayColor", "setOverlayColor", "borderWidth", "setBorderWidth", "index", "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/image/h;IF)V", "resizeMode", "setResizeMode", "resizeMethod", "setResizeMethod", "resizeMultiplier", "setResizeMultiplier", "tintColor", "setTintColor", "enabled", "setProgressiveRenderingEnabled", "durationMs", "setFadeDuration", "(Lcom/facebook/react/views/image/h;I)V", "shouldNotifyLoadEvents", "setLoadHandlersRegistered", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "setHeaders", "(Lcom/facebook/react/views/image/h;Lcom/facebook/react/bridge/ReadableMap;)V", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "(Lcom/facebook/react/views/image/h;)V", "LD1/b;", "Lcom/facebook/react/views/image/a;", "Lcom/facebook/react/views/image/f;", "Ljava/lang/Object;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactImageManager extends com.facebook.react.uimanager.SimpleViewManager<com.facebook.react.views.image.h> {
    private static final java.lang.String ON_ERROR = "onError";
    private static final java.lang.String ON_LOAD = "onLoad";
    private static final java.lang.String ON_LOAD_END = "onLoadEnd";
    private static final java.lang.String ON_LOAD_START = "onLoadStart";
    private static final java.lang.String ON_PROGRESS = "onProgress";
    public static final java.lang.String REACT_CLASS = "RCTImageView";
    private static final java.lang.String REGISTRATION_NAME = "registrationName";
    private java.lang.Object callerContext;
    private final com.facebook.react.views.image.f callerContextFactory;
    private final D1.b draweeControllerBuilder;
    private final com.facebook.react.views.image.a globalImageLoadListener;

    public ReactImageManager() {
        this(null, null, null, 7, null);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public java.util.Map<java.lang.String, java.lang.Object> getExportedCustomDirectEventTypeConstants() {
        java.util.Map<java.lang.String, java.lang.Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new java.util.LinkedHashMap<>();
        }
        com.facebook.react.views.image.b.a aVar = com.facebook.react.views.image.b.f14593p;
        exportedCustomDirectEventTypeConstants.put(aVar.f(4), p094l5.K.e(p086k5.t.a(REGISTRATION_NAME, ON_LOAD_START)));
        exportedCustomDirectEventTypeConstants.put(aVar.f(5), p094l5.K.e(p086k5.t.a(REGISTRATION_NAME, ON_PROGRESS)));
        exportedCustomDirectEventTypeConstants.put(aVar.f(2), p094l5.K.e(p086k5.t.a(REGISTRATION_NAME, ON_LOAD)));
        exportedCustomDirectEventTypeConstants.put(aVar.f(1), p094l5.K.e(p086k5.t.a(REGISTRATION_NAME, ON_ERROR)));
        exportedCustomDirectEventTypeConstants.put(aVar.f(3), p094l5.K.e(p086k5.t.a(REGISTRATION_NAME, ON_LOAD_END)));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public java.lang.String getName() {
        return REACT_CLASS;
    }

    @p100m3.a(name = "accessible")
    public final void setAccessible(com.facebook.react.views.image.h view, boolean accessible) {
        p206z5.l.f(view, "view");
        view.setFocusable(accessible);
    }

    @p100m3.a(name = "blurRadius")
    public final void setBlurRadius(com.facebook.react.views.image.h view, float blurRadius) {
        p206z5.l.f(view, "view");
        view.setBlurRadius(blurRadius);
    }

    @p100m3.a(customType = "Color", name = "borderColor")
    public final void setBorderColor(com.facebook.react.views.image.h view, java.lang.Integer borderColor) {
        p206z5.l.f(view, "view");
        com.facebook.react.uimanager.C0990a.p(view, p156t3.o.ALL, borderColor);
    }

    @p100m3.b(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(com.facebook.react.views.image.h view, int index, float borderRadius) {
        p206z5.l.f(view, "view");
        com.facebook.react.uimanager.C0990a.q(view, p156t3.d.values()[index], java.lang.Float.isNaN(borderRadius) ? null : new com.facebook.react.uimanager.X(borderRadius, com.facebook.react.uimanager.Y.POINT));
    }

    @p100m3.a(name = "borderWidth")
    public final void setBorderWidth(com.facebook.react.views.image.h view, float borderWidth) {
        p206z5.l.f(view, "view");
        com.facebook.react.uimanager.C0990a.s(view, p156t3.o.ALL, java.lang.Float.valueOf(borderWidth));
    }

    @p100m3.a(name = "defaultSource")
    public final void setDefaultSource(com.facebook.react.views.image.h view, java.lang.String source) {
        p206z5.l.f(view, "view");
        view.setDefaultSource(source);
    }

    @p100m3.a(name = "fadeDuration")
    public final void setFadeDuration(com.facebook.react.views.image.h view, int durationMs) {
        p206z5.l.f(view, "view");
        view.setFadeDuration(durationMs);
    }

    @p100m3.a(name = "headers")
    public final void setHeaders(com.facebook.react.views.image.h view, com.facebook.react.bridge.ReadableMap headers) {
        p206z5.l.f(view, "view");
        if (headers != null) {
            view.setHeaders(headers);
        }
    }

    @p100m3.a(name = "internal_analyticTag")
    public final void setInternal_AnalyticsTag(com.facebook.react.views.image.h view, java.lang.String analyticTag) {
        p206z5.l.f(view, "view");
    }

    @p100m3.a(name = "shouldNotifyLoadEvents")
    public final void setLoadHandlersRegistered(com.facebook.react.views.image.h view, boolean shouldNotifyLoadEvents) {
        p206z5.l.f(view, "view");
        view.setShouldNotifyLoadEvents(shouldNotifyLoadEvents);
    }

    @p100m3.a(name = "loadingIndicatorSrc")
    public final void setLoadingIndicatorSource(com.facebook.react.views.image.h view, java.lang.String source) {
        p206z5.l.f(view, "view");
        view.setLoadingIndicatorSource(source);
    }

    @p100m3.a(customType = "Color", name = "overlayColor")
    public final void setOverlayColor(com.facebook.react.views.image.h view, java.lang.Integer overlayColor) {
        p206z5.l.f(view, "view");
        if (overlayColor == null) {
            view.setOverlayColor(0);
        } else {
            view.setOverlayColor(overlayColor.intValue());
        }
    }

    @p100m3.a(name = "progressiveRenderingEnabled")
    public final void setProgressiveRenderingEnabled(com.facebook.react.views.image.h view, boolean enabled) {
        p206z5.l.f(view, "view");
        view.setProgressiveRenderingEnabled(enabled);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r3.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @p100m3.a(name = "resizeMethod")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setResizeMethod(com.facebook.react.views.image.h r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p206z5.l.f(r2, r0)
            if (r3 == 0) goto L65
            int r0 = r3.hashCode()
            switch(r0) {
                case -934437708: goto L36;
                case 3005871: goto L2d;
                case 3387192: goto L1e;
                case 109250890: goto Lf;
                default: goto Le;
            }
        Le:
            goto L3e
        Lf:
            java.lang.String r0 = "scale"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L18
            goto L3e
        L18:
            com.facebook.react.views.image.c r3 = com.facebook.react.views.image.c.SCALE
            r2.setResizeMethod(r3)
            return
        L1e:
            java.lang.String r0 = "none"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L27
            goto L3e
        L27:
            com.facebook.react.views.image.c r3 = com.facebook.react.views.image.c.NONE
            r2.setResizeMethod(r3)
            return
        L2d:
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L65
            goto L3e
        L36:
            java.lang.String r0 = "resize"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L5f
        L3e:
            com.facebook.react.views.image.c r0 = com.facebook.react.views.image.c.AUTO
            r2.setResizeMethod(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = "Invalid resize method: '"
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = "'"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "ReactNative"
            p090l1.a.I(r3, r2)
            return
        L5f:
            com.facebook.react.views.image.c r3 = com.facebook.react.views.image.c.RESIZE
            r2.setResizeMethod(r3)
            return
        L65:
            com.facebook.react.views.image.c r3 = com.facebook.react.views.image.c.AUTO
            r2.setResizeMethod(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageManager.setResizeMethod(com.facebook.react.views.image.h, java.lang.String):void");
    }

    @p100m3.a(name = "resizeMode")
    public final void setResizeMode(com.facebook.react.views.image.h view, java.lang.String resizeMode) {
        p206z5.l.f(view, "view");
        view.setScaleType(com.facebook.react.views.image.d.c(resizeMode));
        view.setTileMode(com.facebook.react.views.image.d.d(resizeMode));
    }

    @p100m3.a(name = "resizeMultiplier")
    public final void setResizeMultiplier(com.facebook.react.views.image.h view, float resizeMultiplier) {
        p206z5.l.f(view, "view");
        if (resizeMultiplier < 0.01f) {
            p090l1.a.I("ReactNative", "Invalid resize multiplier: '" + resizeMultiplier + "'");
        }
        view.setResizeMultiplier(resizeMultiplier);
    }

    @p100m3.a(name = "source")
    public final void setSource(com.facebook.react.views.image.h view, com.facebook.react.bridge.ReadableArray sources) {
        p206z5.l.f(view, "view");
        view.setSource(sources);
    }

    @p100m3.a(name = "src")
    public final void setSrc(com.facebook.react.views.image.h view, com.facebook.react.bridge.ReadableArray sources) {
        p206z5.l.f(view, "view");
        setSource(view, sources);
    }

    @p100m3.a(customType = "Color", name = "tintColor")
    public final void setTintColor(com.facebook.react.views.image.h view, java.lang.Integer tintColor) {
        p206z5.l.f(view, "view");
        if (tintColor == null) {
            view.clearColorFilter();
        } else {
            view.setColorFilter(tintColor.intValue(), android.graphics.PorterDuff.Mode.SRC_IN);
        }
    }

    public ReactImageManager(D1.b bVar) {
        this(bVar, null, null, 6, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public com.facebook.react.views.image.h createViewInstance(com.facebook.react.uimanager.G0 context) {
        p206z5.l.f(context, "context");
        java.lang.Object obj = this.callerContext;
        if (obj == null) {
            obj = null;
        }
        D1.b bVarF = this.draweeControllerBuilder;
        if (bVarF == null) {
            bVarF = p202z1.d.f();
        }
        p206z5.l.c(bVarF);
        return new com.facebook.react.views.image.h(context, bVarF, null, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(com.facebook.react.views.image.h view) {
        p206z5.l.f(view, "view");
        super.onAfterUpdateTransaction(view);
        view.n();
    }

    public ReactImageManager(D1.b bVar, com.facebook.react.views.image.a aVar) {
        this(bVar, aVar, null, 4, null);
    }

    public /* synthetic */ ReactImageManager(D1.b bVar, com.facebook.react.views.image.a aVar, com.facebook.react.views.image.f fVar, int i8, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? null : bVar, (i8 & 2) != 0 ? null : aVar, (i8 & 4) != 0 ? null : fVar);
    }

    public ReactImageManager(D1.b bVar, com.facebook.react.views.image.a aVar, com.facebook.react.views.image.f fVar) {
        this.draweeControllerBuilder = bVar;
    }

    public ReactImageManager(D1.b bVar, java.lang.Object obj) {
        this(bVar, (com.facebook.react.views.image.a) null, (com.facebook.react.views.image.f) null);
        this.callerContext = obj;
    }

    public ReactImageManager(D1.b bVar, com.facebook.react.views.image.a aVar, java.lang.Object obj) {
        this(bVar, aVar, (com.facebook.react.views.image.f) null);
        this.callerContext = obj;
    }
}
