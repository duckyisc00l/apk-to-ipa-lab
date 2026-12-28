package com.facebook.react;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends android.widget.FrameLayout implements com.facebook.react.uimanager.B0, com.facebook.react.uimanager.InterfaceC1023q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.facebook.react.I f13372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private java.lang.String f13373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private android.os.Bundle f13374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.facebook.react.a0.a f13375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f13376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f13378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.facebook.react.uimanager.T f13379m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.facebook.react.uimanager.S f13380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.facebook.react.C1041v f13381o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13382p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13384r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13385s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f13386t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f13387u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13388v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f13389w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f13390x;

    private class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final android.graphics.Rect f13391f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f13392g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f13393h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13394i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13395j = 0;

        a() {
            com.facebook.react.uimanager.C1037y.g(com.facebook.react.a0.this.getContext().getApplicationContext());
            this.f13391f = new android.graphics.Rect();
            this.f13392g = (int) com.facebook.react.uimanager.C1003g0.i(60.0f);
        }

        private void a() {
            g();
        }

        private void b() {
            int rotation = ((android.view.WindowManager) com.facebook.react.a0.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.f13395j == rotation) {
                return;
            }
            this.f13395j = rotation;
            com.facebook.react.uimanager.C1037y.f(com.facebook.react.a0.this.getContext().getApplicationContext());
            f(rotation);
        }

        private void c() {
            boolean zIsVisible;
            com.facebook.react.a0.this.getRootView().getWindowVisibleDisplayFrame(this.f13391f);
            android.view.WindowInsets rootWindowInsets = com.facebook.react.a0.this.getRootView().getRootWindowInsets();
            if (rootWindowInsets == null || (zIsVisible = rootWindowInsets.isVisible(android.view.WindowInsets.Type.ime())) == this.f13393h) {
                return;
            }
            this.f13393h = zIsVisible;
            if (!zIsVisible) {
                com.facebook.react.a0.this.r("keyboardDidHide", e(com.facebook.react.uimanager.C1003g0.g(this.f13391f.height()), 0.0d, com.facebook.react.uimanager.C1003g0.g(this.f13391f.width()), 0.0d));
                return;
            }
            int i8 = rootWindowInsets.getInsets(android.view.WindowInsets.Type.ime()).bottom - rootWindowInsets.getInsets(android.view.WindowInsets.Type.systemBars()).bottom;
            android.view.ViewGroup.LayoutParams layoutParams = com.facebook.react.a0.this.getRootView().getLayoutParams();
            B2.a.a(layoutParams instanceof android.view.WindowManager.LayoutParams);
            com.facebook.react.a0.this.r("keyboardDidShow", e(com.facebook.react.uimanager.C1003g0.g(((android.view.WindowManager.LayoutParams) layoutParams).softInputMode == 48 ? this.f13391f.bottom - i8 : this.f13391f.bottom), com.facebook.react.uimanager.C1003g0.g(this.f13391f.left), com.facebook.react.uimanager.C1003g0.g(this.f13391f.width()), com.facebook.react.uimanager.C1003g0.g(i8)));
        }

        private void d() {
            android.view.WindowInsets rootWindowInsets;
            android.view.DisplayCutout displayCutout;
            com.facebook.react.a0.this.getRootView().getWindowVisibleDisplayFrame(this.f13391f);
            int safeInsetTop = (android.os.Build.VERSION.SDK_INT < 28 || (rootWindowInsets = com.facebook.react.a0.this.getRootView().getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetTop();
            int i8 = com.facebook.react.uimanager.C1037y.e().heightPixels;
            android.graphics.Rect rect = this.f13391f;
            int i9 = rect.bottom;
            int i10 = (i8 - i9) + safeInsetTop;
            int i11 = this.f13394i;
            if (i11 != i10 && i10 > this.f13392g) {
                this.f13394i = i10;
                this.f13393h = true;
                com.facebook.react.a0.this.r("keyboardDidShow", e(com.facebook.react.uimanager.C1003g0.g(i9), com.facebook.react.uimanager.C1003g0.g(this.f13391f.left), com.facebook.react.uimanager.C1003g0.g(this.f13391f.width()), com.facebook.react.uimanager.C1003g0.g(this.f13394i)));
            } else {
                if (i11 == 0 || i10 > this.f13392g) {
                    return;
                }
                this.f13394i = 0;
                this.f13393h = false;
                com.facebook.react.a0.this.r("keyboardDidHide", e(com.facebook.react.uimanager.C1003g0.g(rect.height()), 0.0d, com.facebook.react.uimanager.C1003g0.g(this.f13391f.width()), 0.0d));
            }
        }

        private com.facebook.react.bridge.WritableMap e(double d8, double d9, double d10, double d11) {
            com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            com.facebook.react.bridge.WritableMap writableMapCreateMap2 = com.facebook.react.bridge.Arguments.createMap();
            writableMapCreateMap2.putDouble("height", d11);
            writableMapCreateMap2.putDouble("screenX", d9);
            writableMapCreateMap2.putDouble("width", d10);
            writableMapCreateMap2.putDouble("screenY", d8);
            writableMapCreateMap.putMap("endCoordinates", writableMapCreateMap2);
            writableMapCreateMap.putString("easing", "keyboard");
            writableMapCreateMap.putDouble("duration", 0.0d);
            return writableMapCreateMap;
        }

        private void f(int i8) {
            java.lang.String str;
            double d8;
            boolean z7 = false;
            if (i8 != 0) {
                if (i8 == 1) {
                    str = "landscape-primary";
                    d8 = -90.0d;
                } else if (i8 == 2) {
                    str = "portrait-secondary";
                    d8 = 180.0d;
                } else {
                    if (i8 != 3) {
                        return;
                    }
                    str = "landscape-secondary";
                    d8 = 90.0d;
                }
                z7 = true;
            } else {
                str = "portrait-primary";
                d8 = 0.0d;
            }
            com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            writableMapCreateMap.putString("name", str);
            writableMapCreateMap.putDouble("rotationDegrees", d8);
            writableMapCreateMap.putBoolean("isLandscape", z7);
            com.facebook.react.a0.this.r("namedOrientationDidChange", writableMapCreateMap);
        }

        private void g() {
            com.facebook.react.modules.deviceinfo.DeviceInfoModule deviceInfoModule;
            com.facebook.react.bridge.ReactContext currentReactContext = com.facebook.react.a0.this.getCurrentReactContext();
            if (currentReactContext == null || (deviceInfoModule = (com.facebook.react.modules.deviceinfo.DeviceInfoModule) currentReactContext.getNativeModule(com.facebook.react.modules.deviceinfo.DeviceInfoModule.class)) == null) {
                return;
            }
            deviceInfoModule.emitUpdateDimensionsEvent();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (com.facebook.react.a0.this.i() && com.facebook.react.a0.this.o()) {
                if (android.os.Build.VERSION.SDK_INT >= 30) {
                    c();
                } else {
                    d();
                }
                b();
                a();
            }
        }
    }

    public interface b {
    }

    public a0(android.content.Context context) {
        super(context);
        this.f13376j = 0;
        this.f13381o = new com.facebook.react.C1041v(this);
        this.f13382p = false;
        this.f13383q = android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f13384r = android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f13385s = 0;
        this.f13386t = 0;
        this.f13387u = Integer.MIN_VALUE;
        this.f13388v = Integer.MIN_VALUE;
        this.f13389w = 1;
        this.f13390x = new java.util.concurrent.atomic.AtomicInteger(0);
        k();
    }

    private void d() {
        F3.a.c(0L, "attachToReactInstanceManager");
        com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException("ReactRootView", new com.facebook.react.uimanager.Q("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (!this.f13377k) {
                this.f13377k = true;
                ((com.facebook.react.I) B2.a.c(this.f13372f)).t(this);
                getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            }
        } finally {
            com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            F3.a.i(0L);
        }
    }

    private com.facebook.react.a0.a getCustomGlobalLayoutListener() {
        if (this.f13375i == null) {
            this.f13375i = new com.facebook.react.a0.a();
        }
        return this.f13375i;
    }

    private void k() {
        setRootViewTag(com.facebook.react.uimanager.C1024r0.a());
        setClipChildren(false);
    }

    private boolean l() {
        if (!i() || !o()) {
            p090l1.a.I("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return false;
        }
        if (this.f13379m == null) {
            p090l1.a.I("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        if (!com.facebook.react.config.ReactFeatureFlags.dispatchPointerEvents || this.f13380n != null) {
            return true;
        }
        p090l1.a.I("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        return false;
    }

    private boolean m() {
        return getUIManagerType() == 2;
    }

    private boolean n() {
        int i8 = this.f13376j;
        return (i8 == 0 || i8 == -1) ? false : true;
    }

    private void q() {
        getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
    }

    private void s() {
        android.util.DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f13383q = android.view.View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        this.f13384r = android.view.View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
    }

    private void w(boolean z7, int i8, int i9) {
        com.facebook.react.bridge.UIManager uIManagerG;
        int i10;
        int i11;
        com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!j()) {
            com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            p090l1.a.I("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        boolean zM = m();
        if (zM && !n()) {
            com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            p090l1.a.m("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        com.facebook.react.bridge.ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (uIManagerG = com.facebook.react.uimanager.K0.g(currentReactContext, getUIManagerType())) != null) {
            if (zM) {
                android.graphics.Point pointB = com.facebook.react.uimanager.C0.b(this);
                int i12 = pointB.x;
                i11 = pointB.y;
                i10 = i12;
            } else {
                i10 = 0;
                i11 = 0;
            }
            if (z7 || i10 != this.f13387u || i11 != this.f13388v) {
                uIManagerG.updateRootLayoutSpecs(getRootViewTag(), i8, i9, i10, i11);
            }
            this.f13387u = i10;
            this.f13388v = i11;
        }
        com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public void a(int i8) {
        if (i8 != 101) {
            return;
        }
        p();
    }

    @Override // com.facebook.react.uimanager.B0
    public void b(android.view.View view, android.view.MotionEvent motionEvent) {
        com.facebook.react.uimanager.events.EventDispatcher eventDispatcherB;
        com.facebook.react.uimanager.S s8;
        if (l() && (eventDispatcherB = com.facebook.react.uimanager.K0.b(getCurrentReactContext(), getUIManagerType())) != null) {
            this.f13379m.f(motionEvent, eventDispatcherB);
            if (view == null || (s8 = this.f13380n) == null) {
                return;
            }
            s8.t(view, motionEvent, eventDispatcherB);
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public void c() {
        F3.a.c(0L, "ReactRootView.runApplication");
        try {
            if (j() && o()) {
                com.facebook.react.bridge.ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    return;
                }
                com.facebook.react.bridge.CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                java.lang.String jSModuleName = getJSModuleName();
                if (this.f13382p) {
                    w(true, this.f13383q, this.f13384r);
                }
                com.facebook.react.bridge.WritableNativeMap writableNativeMap = new com.facebook.react.bridge.WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                android.os.Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", com.facebook.react.bridge.Arguments.fromBundle(appProperties));
                }
                this.f13378l = true;
                ((com.facebook.react.modules.appregistry.AppRegistry) catalystInstance.getJSModule(com.facebook.react.modules.appregistry.AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            F3.a.i(0L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (java.lang.StackOverflowError e8) {
            h(e8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(android.view.KeyEvent keyEvent) {
        if (i() && o()) {
            this.f13381o.d(keyEvent);
            return super.dispatchKeyEvent(keyEvent);
        }
        p090l1.a.I("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(android.graphics.Canvas canvas, android.view.View view, long j8) {
        android.graphics.Canvas canvas2;
        android.graphics.BlendMode blendModeA;
        if (android.os.Build.VERSION.SDK_INT >= 29 && p108n3.a.c(this) == 2 && com.facebook.react.uimanager.C1035x.a(this)) {
            blendModeA = com.facebook.react.W.a(view.getTag(com.facebook.react.AbstractC0981l.f13818s));
            if (blendModeA != null) {
                android.graphics.Paint paint = new android.graphics.Paint();
                paint.setBlendMode(blendModeA);
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            blendModeA = null;
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j8);
        if (blendModeA != null) {
            canvas2.restore();
        }
        return zDrawChild;
    }

    protected void e(android.view.MotionEvent motionEvent, boolean z7) {
        if (!i() || !o()) {
            p090l1.a.I("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f13380n == null) {
            if (com.facebook.react.config.ReactFeatureFlags.dispatchPointerEvents) {
                p090l1.a.I("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
            }
        } else {
            com.facebook.react.uimanager.events.EventDispatcher eventDispatcherB = com.facebook.react.uimanager.K0.b(getCurrentReactContext(), getUIManagerType());
            if (eventDispatcherB != null) {
                this.f13380n.n(motionEvent, eventDispatcherB, z7);
            }
        }
    }

    protected void f(android.view.MotionEvent motionEvent) {
        if (!i() || !o()) {
            p090l1.a.I("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f13379m == null) {
            p090l1.a.I("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        com.facebook.react.uimanager.events.EventDispatcher eventDispatcherB = com.facebook.react.uimanager.K0.b(getCurrentReactContext(), getUIManagerType());
        if (eventDispatcherB != null) {
            this.f13379m.c(motionEvent, eventDispatcherB, getCurrentReactContext());
        }
    }

    protected void finalize() throws java.lang.Throwable {
        super.finalize();
        B2.a.b(!this.f13377k, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    @Override // com.facebook.react.uimanager.B0
    public void g(android.view.View view, android.view.MotionEvent motionEvent) {
        com.facebook.react.uimanager.events.EventDispatcher eventDispatcherB;
        if (l() && (eventDispatcherB = com.facebook.react.uimanager.K0.b(getCurrentReactContext(), getUIManagerType())) != null) {
            this.f13379m.e(motionEvent, eventDispatcherB);
            com.facebook.react.uimanager.S s8 = this.f13380n;
            if (s8 != null) {
                s8.s();
            }
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public android.os.Bundle getAppProperties() {
        return this.f13374h;
    }

    public com.facebook.react.bridge.ReactContext getCurrentReactContext() {
        com.facebook.react.I i8 = this.f13372f;
        if (i8 == null) {
            return null;
        }
        return i8.D();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public int getHeightMeasureSpec() {
        return this.f13384r;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public java.lang.String getJSModuleName() {
        return (java.lang.String) B2.a.c(this.f13373g);
    }

    public com.facebook.react.I getReactInstanceManager() {
        return this.f13372f;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public android.view.ViewGroup getRootViewGroup() {
        return this;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public int getRootViewTag() {
        return this.f13376j;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public java.util.concurrent.atomic.AtomicInteger getState() {
        return this.f13390x;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public java.lang.String getSurfaceID() {
        android.os.Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public int getUIManagerType() {
        return this.f13389w;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public int getWidthMeasureSpec() {
        return this.f13383q;
    }

    public void h(java.lang.Throwable th) {
        if (!i()) {
            throw new java.lang.RuntimeException(th);
        }
        getCurrentReactContext().handleException(new com.facebook.react.uimanager.Q(th.getMessage(), this, th));
    }

    public boolean i() {
        com.facebook.react.I i8 = this.f13372f;
        return (i8 == null || i8.D() == null) ? false : true;
    }

    public boolean j() {
        return this.f13372f != null;
    }

    public boolean o() {
        return this.f13377k;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (o()) {
            q();
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (o()) {
            q();
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z7, int i8, android.graphics.Rect rect) {
        if (i() && o()) {
            this.f13381o.a();
            super.onFocusChanged(z7, i8, rect);
        } else {
            p090l1.a.I("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z7, i8, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(android.view.MotionEvent motionEvent) {
        e(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(android.view.MotionEvent motionEvent) {
        e(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent motionEvent) {
        if (t(motionEvent)) {
            f(motionEvent);
        }
        e(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        if (this.f13382p && m()) {
            w(false, this.f13383q, this.f13384r);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        int iMax;
        int iMax2;
        F3.a.c(0L, "ReactRootView.onMeasure");
        com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean z7 = (i8 == this.f13383q && i9 == this.f13384r) ? false : true;
            this.f13383q = i8;
            this.f13384r = i9;
            int mode = android.view.View.MeasureSpec.getMode(i8);
            if (mode == Integer.MIN_VALUE || mode == 0) {
                iMax = 0;
                for (int i10 = 0; i10 < getChildCount(); i10++) {
                    android.view.View childAt = getChildAt(i10);
                    iMax = java.lang.Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
                }
            } else {
                iMax = android.view.View.MeasureSpec.getSize(i8);
            }
            int mode2 = android.view.View.MeasureSpec.getMode(i9);
            if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
                iMax2 = 0;
                for (int i11 = 0; i11 < getChildCount(); i11++) {
                    android.view.View childAt2 = getChildAt(i11);
                    iMax2 = java.lang.Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
                }
            } else {
                iMax2 = android.view.View.MeasureSpec.getSize(i9);
            }
            setMeasuredDimension(iMax, iMax2);
            this.f13382p = true;
            if (j() && !o()) {
                d();
            } else if (z7 || this.f13385s != iMax || this.f13386t != iMax2) {
                w(true, this.f13383q, this.f13384r);
            }
            this.f13385s = iMax;
            this.f13386t = iMax2;
        } finally {
            com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            F3.a.i(0L);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        if (t(motionEvent)) {
            f(motionEvent);
        }
        e(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(android.view.View view) {
        super.onViewAdded(view);
        if (this.f13378l) {
            this.f13378l = false;
            com.facebook.react.bridge.ReactMarker.logMarker(com.facebook.react.bridge.ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.f13376j);
        }
    }

    public void p() {
        this.f13379m = new com.facebook.react.uimanager.T(this);
        if (com.facebook.react.config.ReactFeatureFlags.dispatchPointerEvents) {
            this.f13380n = new com.facebook.react.uimanager.S(this);
        }
    }

    void r(java.lang.String str, com.facebook.react.bridge.WritableMap writableMap) {
        if (j()) {
            getCurrentReactContext().emitDeviceEvent(str, writableMap);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(android.view.View view, android.view.View view2) {
        if (i() && o()) {
            this.f13381o.e(view2);
            super.requestChildFocus(view, view2);
        } else {
            p090l1.a.I("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z7) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z7);
        }
    }

    public void setAppProperties(android.os.Bundle bundle) {
        com.facebook.react.bridge.UiThreadUtil.assertOnUiThread();
        this.f13374h = bundle;
        if (n()) {
            c();
        }
    }

    public void setEventListener(com.facebook.react.a0.b bVar) {
    }

    public void setIsFabric(boolean z7) {
        this.f13389w = z7 ? 2 : 1;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public void setRootViewTag(int i8) {
        this.f13376j = i8;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1023q0
    public void setShouldLogContentAppeared(boolean z7) {
        this.f13378l = z7;
    }

    public boolean t(android.view.MotionEvent motionEvent) {
        return true;
    }

    public void u(com.facebook.react.I i8, java.lang.String str, android.os.Bundle bundle) {
        F3.a.c(0L, "startReactApplication");
        try {
            com.facebook.react.bridge.UiThreadUtil.assertOnUiThread();
            B2.a.b(this.f13372f == null, "This root view has already been attached to a catalyst instance manager");
            this.f13372f = i8;
            this.f13373g = str;
            this.f13374h = bundle;
            i8.z();
            if (R2.b.h()) {
                if (!this.f13382p) {
                    s();
                }
                d();
            }
        } finally {
            F3.a.i(0L);
        }
    }

    public void v() {
        com.facebook.react.bridge.UiThreadUtil.assertOnUiThread();
        com.facebook.react.I i8 = this.f13372f;
        if (i8 != null && this.f13377k) {
            i8.B(this);
            this.f13377k = false;
        }
        this.f13372f = null;
        this.f13378l = false;
    }
}
