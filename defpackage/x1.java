package defpackage;

/* JADX INFO: compiled from: r8-map-id-222123c4e899011637d6828f85df930feca526faa50e92a44205e4efedb4bb19 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x1 implements java.lang.Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ java.lang.Object e;

    public /* synthetic */ x1(defpackage.ky kyVar, int i) {
        this.d = 13;
        this.e = kyVar;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x00ec A[Catch: InterruptedException -> 0x0147, TryCatch #5 {InterruptedException -> 0x0147, blocks: (B:4:0x000c, B:10:0x001d, B:13:0x002e, B:14:0x0030, B:19:0x0043, B:21:0x0046, B:25:0x0050, B:26:0x0052, B:31:0x0064, B:33:0x0067, B:41:0x007a, B:42:0x007b, B:44:0x007d, B:45:0x007e, B:46:0x007f, B:48:0x0083, B:50:0x0088, B:51:0x008a, B:56:0x009c, B:58:0x009f, B:60:0x00a6, B:61:0x00a7, B:67:0x00bd, B:69:0x00c1, B:71:0x00c5, B:73:0x00c9, B:74:0x00ce, B:76:0x00d6, B:78:0x00de, B:80:0x00e9, B:82:0x00f9, B:84:0x00fe, B:87:0x010b, B:89:0x010f, B:96:0x0128, B:98:0x012c, B:100:0x0130, B:104:0x0138, B:102:0x0134, B:93:0x0117, B:95:0x011b, B:81:0x00ec, B:105:0x013f, B:64:0x00ac, B:66:0x00b0, B:52:0x008b, B:55:0x0092, B:91:0x0113, B:27:0x0053, B:30:0x005a, B:62:0x00a8, B:15:0x0031, B:18:0x0039), top: B:120:0x000c, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    private final void a() {
        java.lang.Long lValueOf;
        long jMin;
        defpackage.n60 n60Var;
        defpackage.q60 q60Var = (defpackage.q60) this.e;
        boolean z = true;
        boolean z2 = false;
        long jLongValue = Long.MIN_VALUE;
        boolean z3 = true;
        while (true) {
            boolean z4 = z2;
            while (!q60Var.k.get()) {
                try {
                    defpackage.n60 n60Var2 = (defpackage.n60) q60Var.j.poll((z3 && z4) ? 40L : 1500L, java.util.concurrent.TimeUnit.MILLISECONDS);
                    java.lang.Integer numValueOf = null;
                    java.lang.Long lValueOf2 = null;
                    if (n60Var2 != null) {
                        if (n60Var2 instanceof defpackage.l60) {
                            q60Var.k();
                            if (z3) {
                                synchronized (q60Var.h) {
                                    long j = q60Var.i;
                                    if (j != 0) {
                                        lValueOf2 = java.lang.Long.valueOf(com.scariflabs.horus.terminal.TerminalPtyJni.a.nativeEngineCompressionActivity(j));
                                    }
                                }
                                if (lValueOf2 != null) {
                                    jLongValue = lValueOf2.longValue();
                                }
                            }
                        } else {
                            try {
                                q60Var.t(n60Var2);
                            } catch (java.lang.Throwable unused) {
                                if (n60Var2 instanceof defpackage.i60) {
                                    q60Var.m = java.lang.Math.max(q60Var.m, ((defpackage.i60) n60Var2).a);
                                }
                            }
                            if (!(n60Var2 instanceof defpackage.m60) && !(n60Var2 instanceof defpackage.k60) && !(n60Var2 instanceof defpackage.j60)) {
                                long jNanoTime = java.lang.System.nanoTime();
                                long jNanoTime2 = jNanoTime;
                                while (!q60Var.k.get()) {
                                    long jNanoTime3 = java.lang.System.nanoTime();
                                    if (q60Var.z) {
                                        long j2 = q60Var.A;
                                        if (jNanoTime3 - j2 < 150000000) {
                                            jMin = j2 + 150000000;
                                        } else {
                                            jMin = java.lang.Math.min(8000000 + jNanoTime, jNanoTime2 + 1500000);
                                        }
                                    } else {
                                        jMin = java.lang.Math.min(8000000 + jNanoTime, jNanoTime2 + 1500000);
                                    }
                                    long j3 = jMin - jNanoTime3;
                                    if (j3 <= 0 || (n60Var = (defpackage.n60) q60Var.j.poll(j3, java.util.concurrent.TimeUnit.NANOSECONDS)) == null) {
                                        break;
                                        break;
                                    }
                                    if (n60Var instanceof defpackage.l60) {
                                        q60Var.k();
                                        break;
                                    }
                                    try {
                                        q60Var.t(n60Var);
                                    } catch (java.lang.Throwable unused2) {
                                        if (n60Var instanceof defpackage.i60) {
                                            q60Var.m = java.lang.Math.max(q60Var.m, ((defpackage.i60) n60Var).a);
                                        }
                                    }
                                    if (((n60Var instanceof defpackage.m60) || (n60Var instanceof defpackage.k60) || (n60Var instanceof defpackage.j60)) && !q60Var.z) {
                                        break;
                                    } else {
                                        jNanoTime2 = java.lang.System.nanoTime();
                                    }
                                }
                            }
                            q60Var.x();
                            z = true;
                            z2 = false;
                        }
                        java.lang.Thread.currentThread().interrupt();
                        return;
                    }
                    if (z3) {
                        synchronized (q60Var.h) {
                            long j4 = q60Var.i;
                            lValueOf = j4 == 0 ? null : java.lang.Long.valueOf(com.scariflabs.horus.terminal.TerminalPtyJni.a.nativeEngineCompressionActivity(j4));
                        }
                        if (lValueOf != null) {
                            long jLongValue2 = lValueOf.longValue();
                            if (z4 || jLongValue2 != jLongValue) {
                                synchronized (q60Var.h) {
                                    long j5 = q60Var.i;
                                    if (j5 != 0) {
                                        numValueOf = java.lang.Integer.valueOf(com.scariflabs.horus.terminal.TerminalPtyJni.a.nativeEngineCompress(j5, z2));
                                    }
                                }
                                ?? IntValue = numValueOf != null ? numValueOf.intValue() : z2;
                                if (IntValue == 0) {
                                    z3 = z2;
                                    z4 = z3;
                                } else if (IntValue != z) {
                                    z4 = z2;
                                    jLongValue = jLongValue2;
                                } else {
                                    z4 = z;
                                }
                            }
                        } else {
                            z = true;
                            z2 = false;
                        }
                    } else {
                        continue;
                    }
                } catch (java.lang.InterruptedException unused3) {
                    java.lang.Thread.currentThread().interrupt();
                    return;
                }
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0187 A[LOOP:3: B:84:0x0185->B:85:0x0187, LOOP_END] */
    private final void b() throws java.lang.Throwable {
        int i;
        java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock writeLock;
        int i2;
        long j;
        defpackage.va1 va1Var;
        java.util.ArrayList arrayList;
        defpackage.cz0 cz0Var = (defpackage.cz0) this.e;
        if (defpackage.th.g.enableViewRecycling() && (va1Var = cz0Var.i) != null) {
            int i3 = cz0Var.a;
            synchronized (va1Var) {
                arrayList = new java.util.ArrayList(va1Var.d.values());
            }
            defpackage.i31 i31Var = new defpackage.i31(i3, 1, arrayList);
            if (com.facebook.react.bridge.UiThreadUtil.isOnUiThread()) {
                i31Var.a();
            } else {
                com.facebook.react.bridge.UiThreadUtil.runOnUiThread(new defpackage.x1(28, i31Var));
            }
        }
        defpackage.nx0 nx0Var = new defpackage.nx0(0);
        cz0Var.o = nx0Var;
        java.util.concurrent.locks.ReentrantReadWriteLock reentrantReadWriteLock = cz0Var.f;
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i4 = 0; i4 < readHoldCount; i4++) {
            lock.unlock();
        }
        java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock.writeLock();
        writeLock2.lock();
        try {
            java.util.ArrayList arrayList2 = new java.util.ArrayList(cz0Var.e.e);
            defpackage.uc0 uc0Var = cz0Var.e;
            int[] iArr = uc0Var.b;
            java.lang.Object[] objArr = uc0Var.c;
            long[] jArr = uc0Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                long j2 = 255;
                while (true) {
                    try {
                        long j3 = jArr[i5];
                        writeLock = writeLock2;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            long j4 = j3;
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j4 & j2) < 128) {
                                    int i8 = (i5 << 3) + i7;
                                    try {
                                        int i9 = iArr[i8];
                                        defpackage.bz0 bz0Var = (defpackage.bz0) objArr[i8];
                                        nx0Var.c(i9, cz0Var);
                                        arrayList2.add(bz0Var);
                                    } catch (java.lang.Throwable th) {
                                        th = th;
                                        i = 0;
                                        for (i2 = i; i2 < readHoldCount; i2++) {
                                            lock.lock();
                                        }
                                        writeLock.unlock();
                                        throw th;
                                    }
                                }
                                j4 >>= 8;
                                i7++;
                                j2 = j2;
                            }
                            j = j2;
                            if (i6 != 8) {
                                break;
                            }
                        } else {
                            j = j2;
                        }
                        if (i5 == length) {
                            break;
                        }
                        i5++;
                        writeLock2 = writeLock;
                        j2 = j;
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        writeLock = writeLock2;
                        i = 0;
                        while (i2 < readHoldCount) {
                            lock.lock();
                        }
                        writeLock.unlock();
                        throw th;
                    }
                }
            } else {
                writeLock = writeLock2;
                j = 255;
            }
            defpackage.uc0 uc0Var2 = cz0Var.e;
            try {
                uc0Var2.e = 0;
                long[] jArr2 = uc0Var2.a;
                if (jArr2 != defpackage.dv.e) {
                    defpackage.j7.h0(jArr2);
                    long[] jArr3 = uc0Var2.a;
                    int i10 = uc0Var2.d;
                    int i11 = i10 >> 3;
                    long j5 = j << ((i10 & 7) << 3);
                    jArr3[i11] = (jArr3[i11] & (~j5)) | j5;
                }
                i = 0;
                try {
                    defpackage.j7.f0(uc0Var2.c, null, 0, uc0Var2.d);
                    int i12 = uc0Var2.d;
                    uc0Var2.f = (i12 == 7 ? 6 : i12 - (i12 / 8)) - uc0Var2.e;
                    for (int i13 = 0; i13 < readHoldCount; i13++) {
                        lock.lock();
                    }
                    writeLock.unlock();
                    java.util.Iterator it = arrayList2.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        java.lang.Object next = it.next();
                        next.getClass();
                        defpackage.cz0.g((defpackage.bz0) next);
                    }
                    cz0Var.h = null;
                    cz0Var.j = null;
                    cz0Var.k = null;
                    cz0Var.d = null;
                    cz0Var.g.clear();
                    defpackage.nx0 nx0Var2 = cz0Var.p;
                    int i14 = nx0Var2.g;
                    java.lang.Object[] objArr2 = nx0Var2.f;
                    for (int i15 = 0; i15 < i14; i15++) {
                        objArr2[i15] = null;
                    }
                    nx0Var2.g = 0;
                    nx0Var2.d = false;
                    defpackage.cr.f("cz0", "Surface [" + cz0Var.a + "] was stopped on SurfaceMountingManager.");
                } catch (java.lang.Throwable th3) {
                    th = th3;
                    while (i2 < readHoldCount) {
                        lock.lock();
                    }
                    writeLock.unlock();
                    throw th;
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                i = 0;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
            i = 0;
            writeLock = writeLock2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0121 A[Catch: InterruptedException -> 0x0165, TryCatch #0 {InterruptedException -> 0x0165, blocks: (B:52:0x00e9, B:54:0x00f1, B:55:0x0104, B:57:0x010c, B:59:0x0114, B:61:0x011f, B:63:0x012d, B:65:0x0134, B:68:0x0141, B:62:0x0121, B:69:0x0149, B:70:0x0155, B:72:0x015b), top: B:227:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x015b A[Catch: InterruptedException -> 0x0165, TRY_LEAVE, TryCatch #0 {InterruptedException -> 0x0165, blocks: (B:52:0x00e9, B:54:0x00f1, B:55:0x0104, B:57:0x010c, B:59:0x0114, B:61:0x011f, B:63:0x012d, B:65:0x0134, B:68:0x0141, B:62:0x0121, B:69:0x0149, B:70:0x0155, B:72:0x015b), top: B:227:0x00e9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object obj;
        ?? r6;
        ?? r3;
        java.util.Iterator it;
        long jMin;
        defpackage.b60 b60Var;
        int i = 2;
        android.app.Application application = 1;
        application = 1;
        boolean z = false;
        switch (this.d) {
            case com.facebook.imageutils.JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                android.app.Activity activity = (android.app.Activity) this.e;
                if (activity.isFinishing()) {
                    return;
                }
                android.os.Handler handler = defpackage.z1.g;
                java.lang.reflect.Method method = defpackage.z1.f;
                defpackage.y1 y1Var = android.os.Build.VERSION.SDK_INT;
                if (y1Var >= 28) {
                    activity.recreate();
                    return;
                }
                if (((y1Var != 26 && y1Var != 27) || method != null) && (defpackage.z1.e != null || defpackage.z1.d != null)) {
                    try {
                        java.lang.Object obj2 = defpackage.z1.c.get(activity);
                        if (obj2 != null && (obj = defpackage.z1.b.get(activity)) != null) {
                            application = activity.getApplication();
                            y1Var = new defpackage.y1(activity);
                            application.registerActivityLifecycleCallbacks(y1Var);
                            handler.post(new defpackage.h(y1Var, obj2, i, z));
                            if (y1Var != 26 && y1Var != 27) {
                                application = 0;
                            }
                            int i2 = 3;
                            try {
                                if (application != 0) {
                                    try {
                                        java.lang.Boolean bool = java.lang.Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (java.lang.Throwable th) {
                                        th = th;
                                        r3 = application;
                                        r6 = y1Var;
                                        handler.post(new defpackage.h(r3, r6, i2, z));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new defpackage.h(application, y1Var, i2, z));
                                return;
                            } catch (java.lang.Throwable th2) {
                                th = th2;
                                r3 = application;
                                r6 = y1Var;
                            }
                        }
                    } catch (java.lang.Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                ((defpackage.o3) this.e).invalidateOptionsMenu();
                return;
            case 2:
                defpackage.pe peVar = (defpackage.pe) this.e;
                java.lang.Runnable runnable = peVar.e;
                if (runnable != null) {
                    runnable.run();
                    peVar.e = null;
                    return;
                }
                return;
            case com.facebook.imageutils.TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                defpackage.re.b((defpackage.re) this.e);
                return;
            case 4:
                com.facebook.react.modules.devloading.DevLoadingModule.hide$lambda$1((com.facebook.react.modules.devloading.DevLoadingModule) this.e);
                return;
            case 5:
                com.facebook.react.modules.debug.DevMenuModule.reload$lambda$0((com.facebook.react.modules.debug.DevMenuModule) this.e);
                return;
            case 6:
                com.facebook.react.modules.debug.DevSettingsModule.reload$lambda$0((com.facebook.react.modules.debug.DevSettingsModule) this.e);
                return;
            case 7:
                com.facebook.react.modules.core.DeviceEventManagerModule.invokeDefaultBackPressRunnable$lambda$0((defpackage.zi) this.e);
                return;
            case 8:
                ((defpackage.uw0) this.e).a = false;
                return;
            case 9:
                defpackage.er erVar = (defpackage.er) this.e;
                erVar.getClass();
                com.facebook.react.bridge.UiThreadUtil.assertOnUiThread();
                erVar.h.b = true;
                return;
            case 10:
                defpackage.dr drVar = (defpackage.dr) this.e;
                if (drVar.a) {
                    return;
                }
                drVar.a = true;
                defpackage.gl0 gl0Var = defpackage.gl0.f;
                if (gl0Var != null) {
                    gl0Var.b(defpackage.fl0.g, drVar.c.h);
                    return;
                } else {
                    defpackage.nr0.g("ReactChoreographer needs to be initialized.");
                    return;
                }
            case 11:
                com.facebook.react.fabric.FabricUIManager fabricUIManager = ((defpackage.hr) this.e).a;
                fabricUIManager.mMountNotificationScheduled = false;
                java.util.List list = fabricUIManager.mSurfaceIdsWithPendingMountNotification;
                fabricUIManager.mSurfaceIdsWithPendingMountNotification = new java.util.ArrayList();
                com.facebook.react.fabric.FabricUIManagerBinding fabricUIManagerBinding = fabricUIManager.mBinding;
                if (fabricUIManagerBinding == null || fabricUIManager.mDestroyed) {
                    return;
                }
                java.util.Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    fabricUIManagerBinding.reportMount(((java.lang.Integer) it2.next()).intValue());
                }
                return;
            case 12:
                defpackage.rs rsVar = (defpackage.rs) this.e;
                synchronized (rsVar.g) {
                    try {
                        if (rsVar.k == null) {
                            return;
                        }
                        try {
                            defpackage.ct ctVarC = rsVar.c();
                            int i3 = ctVarC.e;
                            if (i3 == 2) {
                                synchronized (rsVar.g) {
                                }
                            }
                            if (i3 != 0) {
                                throw new java.lang.RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                            }
                            try {
                                int i4 = defpackage.n71.a;
                                android.os.Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                defpackage.ue0 ue0Var = rsVar.f;
                                android.content.Context context = rsVar.d;
                                ue0Var.getClass();
                                android.graphics.Typeface typefaceL = defpackage.d81.a.l(context, new defpackage.ct[]{ctVarC}, 0);
                                java.nio.MappedByteBuffer mappedByteBufferY = defpackage.th.y(rsVar.d, ctVarC.a);
                                if (mappedByteBufferY == null || typefaceL == null) {
                                    throw new java.lang.RuntimeException("Unable to open file.");
                                }
                                try {
                                    android.os.Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    defpackage.wi wiVar = new defpackage.wi(typefaceL, defpackage.dv.B(mappedByteBufferY));
                                    android.os.Trace.endSection();
                                    android.os.Trace.endSection();
                                    synchronized (rsVar.g) {
                                        try {
                                            defpackage.c81 c81Var = rsVar.k;
                                            if (c81Var != null) {
                                                c81Var.C(wiVar);
                                            }
                                        } catch (java.lang.Throwable th3) {
                                            throw th3;
                                        }
                                        break;
                                    }
                                    rsVar.b();
                                    return;
                                } catch (java.lang.Throwable th4) {
                                    int i5 = defpackage.n71.a;
                                    android.os.Trace.endSection();
                                    throw th4;
                                }
                            } catch (java.lang.Throwable th5) {
                                int i6 = defpackage.n71.a;
                                android.os.Trace.endSection();
                                throw th5;
                            }
                            break;
                        } catch (java.lang.Throwable th6) {
                            synchronized (rsVar.g) {
                                try {
                                    defpackage.c81 c81Var2 = rsVar.k;
                                    if (c81Var2 != null) {
                                        c81Var2.B(th6);
                                    }
                                    rsVar.b();
                                    return;
                                } catch (java.lang.Throwable th7) {
                                    throw th7;
                                }
                            }
                        }
                    } catch (java.lang.Throwable th8) {
                        throw th8;
                    }
                }
            case 13:
                for (com.facebook.react.modules.core.JavaTimerManager javaTimerManager : ((defpackage.ky) this.e).a) {
                    javaTimerManager.getClass();
                    java.util.WeakHashMap weakHashMap = defpackage.ky.e;
                    if (defpackage.w30.t(javaTimerManager.d).b.isEmpty()) {
                        javaTimerManager.l.set(false);
                        javaTimerManager.a();
                        javaTimerManager.b();
                    }
                }
                return;
            case 14:
                defpackage.e60 e60Var = (defpackage.e60) this.e;
                while (!e60Var.i.get()) {
                    try {
                        java.lang.Object objTake = e60Var.h.take();
                        objTake.getClass();
                        e60Var.k((defpackage.b60) objTake);
                        long jNanoTime = java.lang.System.nanoTime();
                        long jNanoTime2 = jNanoTime;
                        while (!e60Var.i.get()) {
                            long jNanoTime3 = java.lang.System.nanoTime();
                            if (e60Var.B) {
                                long j = e60Var.C;
                                if (jNanoTime3 - j < 150000000) {
                                    jMin = j + 150000000;
                                } else {
                                    jMin = java.lang.Math.min(16000000 + jNanoTime, jNanoTime2 + 3000000);
                                }
                            } else {
                                jMin = java.lang.Math.min(16000000 + jNanoTime, jNanoTime2 + 3000000);
                            }
                            long j2 = jMin - jNanoTime3;
                            if (j2 > 0 && (b60Var = (defpackage.b60) e60Var.h.poll(j2, java.util.concurrent.TimeUnit.NANOSECONDS)) != null) {
                                e60Var.k(b60Var);
                                jNanoTime2 = java.lang.System.nanoTime();
                            }
                            e60Var.P = e60Var.u();
                            it = e60Var.O.iterator();
                            while (it.hasNext()) {
                                ((defpackage.fv) it.next()).a();
                            }
                        }
                        e60Var.P = e60Var.u();
                        it = e60Var.O.iterator();
                        while (it.hasNext()) {
                            ((defpackage.fv) it.next()).a();
                        }
                    } catch (java.lang.InterruptedException unused2) {
                        java.lang.Thread.currentThread().interrupt();
                        return;
                    }
                    break;
                }
                return;
            case 15:
                a();
                return;
            case com.scariflabs.horus.terminal.TerminalRuntimeModule.GUEST_FILE_MAX_PATH_COMPONENTS /* 16 */:
                ((defpackage.y90) this.e).a();
                return;
            case 17:
                com.facebook.react.bridge.queue.MessageQueueThreadImpl.Companion.startNewBackgroundThread$lambda$0((com.facebook.react.common.futures.SimpleSettableFuture) this.e);
                return;
            case 18:
                ((defpackage.hr0) this.e).d();
                return;
            case 19:
                java.lang.Runnable runnable2 = (java.lang.Runnable) this.e;
                try {
                    android.os.Process.setThreadPriority(10);
                    break;
                } catch (java.lang.Throwable unused3) {
                }
                runnable2.run();
                return;
            case 20:
                defpackage.ji0 ji0Var = (defpackage.ji0) this.e;
                androidx.lifecycle.a aVar = ji0Var.i;
                if (ji0Var.e == 0) {
                    ji0Var.f = true;
                    aVar.d(defpackage.t60.ON_PAUSE);
                }
                if (ji0Var.d == 0 && ji0Var.f) {
                    aVar.d(defpackage.t60.ON_STOP);
                    ji0Var.g = true;
                    return;
                }
                return;
            case 21:
                com.facebook.react.runtime.ReactInstance reactInstance = (com.facebook.react.runtime.ReactInstance) this.e;
                int i7 = com.facebook.react.runtime.ReactInstance.h;
                android.os.Trace.beginSection("initializeEagerTurboModules");
                com.facebook.react.internal.turbomodule.core.TurboModuleManager turboModuleManager = reactInstance.b;
                java.util.Iterator<java.lang.String> it3 = turboModuleManager.getEagerInitModuleNames().iterator();
                while (it3.hasNext()) {
                    turboModuleManager.getModule(it3.next());
                }
                android.os.Trace.endSection();
                return;
            case 22:
                defpackage.qp0 qp0Var = (defpackage.qp0) ((defpackage.pp0) this.e).c.get();
                if (qp0Var != null) {
                    qp0Var.removeAllViews();
                    qp0Var.setId(-1);
                    return;
                }
                return;
            case 23:
                android.view.View view = (android.view.View) this.e;
                ((android.view.inputmethod.InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case com.scariflabs.horus.terminal.TerminalRuntimeModule.DEFAULT_SESSION_ROWS /* 24 */:
                b();
                return;
            case 25:
                com.scariflabs.horus.terminal.TerminalRuntimeModule._init_$lambda$16((com.scariflabs.horus.terminal.TerminalRuntimeModule) this.e);
                return;
            case 26:
                ((defpackage.ua1) this.e).a();
                return;
            case 27:
                ((defpackage.ua1) this.e).a();
                return;
            case 28:
                ((defpackage.i31) this.e).a();
                return;
            default:
                defpackage.tb1 tb1Var = (defpackage.tb1) this.e;
                tb1Var.f.clear();
                tb1Var.g.clear();
                if (tb1Var.h) {
                    tb1Var.h = false;
                    tb1Var.d.removeUIManagerEventListener(tb1Var);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ x1(int i, java.lang.Object obj) {
        this.d = i;
        this.e = obj;
    }

    public /* synthetic */ x1(defpackage.gi0 gi0Var, java.lang.Runnable runnable) {
        this.d = 19;
        this.e = runnable;
    }
}
