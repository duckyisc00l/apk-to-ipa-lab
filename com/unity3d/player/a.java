package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
final class a implements com.unity3d.player.d {
    private static com.unity3d.player.a a;
    private com.google.android.play.core.assetpacks.AssetPackManager b;
    private java.util.HashSet c;
    private java.lang.Object d;

    /* JADX INFO: renamed from: com.unity3d.player.a$a, reason: collision with other inner class name */
    private static class RunnableC0000a implements java.lang.Runnable {
        private java.util.Set a;
        private java.lang.String b;
        private int c;
        private long d;
        private long e;
        private int f;
        private int g;

        RunnableC0000a(java.util.Set set, java.lang.String str, int i, long j, long j2, int i2, int i3) {
            this.a = set;
            this.b = str;
            this.c = i;
            this.d = j;
            this.e = j2;
            this.f = i2;
            this.g = i3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            java.util.Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((com.unity3d.player.IAssetPackManagerDownloadStatusCallback) it.next()).onStatusUpdate(this.b, this.c, this.d, this.e, this.f, this.g);
            }
        }
    }

    private class b implements com.google.android.play.core.assetpacks.AssetPackStateUpdateListener {
        private java.util.HashSet b;
        private android.os.Looper c;

        public b(com.unity3d.player.a aVar, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
            this(iAssetPackManagerDownloadStatusCallback, android.os.Looper.myLooper());
        }

        public b(com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback, android.os.Looper looper) {
            java.util.HashSet hashSet = new java.util.HashSet();
            this.b = hashSet;
            hashSet.add(iAssetPackManagerDownloadStatusCallback);
            this.c = looper;
        }

        private static java.util.Set a(java.util.HashSet hashSet) {
            return (java.util.Set) hashSet.clone();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized void onStateUpdate(com.google.android.play.core.assetpacks.AssetPackState assetPackState) {
            if (assetPackState.status() == 4 || assetPackState.status() == 5 || assetPackState.status() == 0) {
                synchronized (com.unity3d.player.a.a) {
                    com.unity3d.player.a.this.c.remove(assetPackState.name());
                    if (com.unity3d.player.a.this.c.isEmpty()) {
                        com.unity3d.player.a.this.a(com.unity3d.player.a.this.d);
                        com.unity3d.player.a.c(com.unity3d.player.a.this);
                    }
                }
            }
            if (this.b.size() == 0) {
                return;
            }
            new android.os.Handler(this.c).post(new com.unity3d.player.a.RunnableC0000a(a(this.b), assetPackState.name(), assetPackState.status(), assetPackState.totalBytesToDownload(), assetPackState.bytesDownloaded(), assetPackState.transferProgressPercentage(), assetPackState.errorCode()));
        }

        public final synchronized void a(com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
            this.b.add(iAssetPackManagerDownloadStatusCallback);
        }
    }

    private static class c implements com.google.android.play.core.tasks.OnSuccessListener {
        private com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback a;
        private android.os.Looper b = android.os.Looper.myLooper();

        /* JADX INFO: renamed from: com.unity3d.player.a$c$a, reason: collision with other inner class name */
        private static class RunnableC0001a implements java.lang.Runnable {
            private com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback a;
            private boolean b;

            RunnableC0001a(com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback, boolean z) {
                this.a = iAssetPackManagerMobileDataConfirmationCallback;
                this.b = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onMobileDataConfirmationResult(this.b);
            }
        }

        public c(com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback) {
            this.a = iAssetPackManagerMobileDataConfirmationCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(java.lang.Integer num) {
            if (this.a != null) {
                new android.os.Handler(this.b).post(new com.unity3d.player.a.c.RunnableC0001a(this.a, num.intValue() == -1));
            }
        }
    }

    private static class d implements com.google.android.play.core.tasks.OnCompleteListener {
        private com.unity3d.player.IAssetPackManagerDownloadStatusCallback a;
        private android.os.Looper b = android.os.Looper.myLooper();
        private java.lang.String c;

        public d(com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback, java.lang.String str) {
            this.a = iAssetPackManagerDownloadStatusCallback;
            this.c = str;
        }

        private void a(java.lang.String str, int i, int i2, long j) {
            new android.os.Handler(this.b).post(new com.unity3d.player.a.RunnableC0000a(java.util.Collections.singleton(this.a), str, i, j, i == 4 ? j : 0L, 0, i2));
        }

        public final void onComplete(com.google.android.play.core.tasks.Task task) {
            try {
                com.google.android.play.core.assetpacks.AssetPackStates assetPackStates = (com.google.android.play.core.assetpacks.AssetPackStates) task.getResult();
                java.util.Map mapPackStates = assetPackStates.packStates();
                if (mapPackStates.size() == 0) {
                    return;
                }
                for (com.google.android.play.core.assetpacks.AssetPackState assetPackState : mapPackStates.values()) {
                    if (assetPackState.errorCode() != 0 || assetPackState.status() == 4 || assetPackState.status() == 5 || assetPackState.status() == 0) {
                        a(assetPackState.name(), assetPackState.status(), assetPackState.errorCode(), assetPackStates.totalBytes());
                    } else {
                        com.unity3d.player.a.a.a(assetPackState.name(), this.a, this.b);
                    }
                }
            } catch (com.google.android.play.core.tasks.RuntimeExecutionException e) {
                a(this.c, 0, e.getErrorCode(), 0L);
            }
        }
    }

    private static class e implements com.google.android.play.core.tasks.OnCompleteListener {
        private com.unity3d.player.IAssetPackManagerStatusQueryCallback a;
        private android.os.Looper b = android.os.Looper.myLooper();
        private java.lang.String[] c;

        /* JADX INFO: renamed from: com.unity3d.player.a$e$a, reason: collision with other inner class name */
        private static class RunnableC0002a implements java.lang.Runnable {
            private com.unity3d.player.IAssetPackManagerStatusQueryCallback a;
            private long b;
            private java.lang.String[] c;
            private int[] d;
            private int[] e;

            RunnableC0002a(com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback, long j, java.lang.String[] strArr, int[] iArr, int[] iArr2) {
                this.a = iAssetPackManagerStatusQueryCallback;
                this.b = j;
                this.c = strArr;
                this.d = iArr;
                this.e = iArr2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onStatusResult(this.b, this.c, this.d, this.e);
            }
        }

        public e(com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback, java.lang.String[] strArr) {
            this.a = iAssetPackManagerStatusQueryCallback;
            this.c = strArr;
        }

        public final void onComplete(com.google.android.play.core.tasks.Task task) {
            if (this.a == null) {
                return;
            }
            int i = 0;
            try {
                com.google.android.play.core.assetpacks.AssetPackStates assetPackStates = (com.google.android.play.core.assetpacks.AssetPackStates) task.getResult();
                java.util.Map mapPackStates = assetPackStates.packStates();
                int size = mapPackStates.size();
                java.lang.String[] strArr = new java.lang.String[size];
                int[] iArr = new int[size];
                int[] iArr2 = new int[size];
                for (com.google.android.play.core.assetpacks.AssetPackState assetPackState : mapPackStates.values()) {
                    strArr[i] = assetPackState.name();
                    iArr[i] = assetPackState.status();
                    iArr2[i] = assetPackState.errorCode();
                    i++;
                }
                new android.os.Handler(this.b).post(new com.unity3d.player.a.e.RunnableC0002a(this.a, assetPackStates.totalBytes(), strArr, iArr, iArr2));
            } catch (com.google.android.play.core.tasks.RuntimeExecutionException e) {
                java.lang.String message = e.getMessage();
                for (java.lang.String str : this.c) {
                    if (message.contains(str)) {
                        new android.os.Handler(this.b).post(new com.unity3d.player.a.e.RunnableC0002a(this.a, 0L, new java.lang.String[]{str}, new int[]{0}, new int[]{e.getErrorCode()}));
                        return;
                    }
                }
                java.lang.String[] strArr2 = this.c;
                int[] iArr3 = new int[strArr2.length];
                int[] iArr4 = new int[strArr2.length];
                for (int i2 = 0; i2 < this.c.length; i2++) {
                    iArr3[i2] = 0;
                    iArr4[i2] = e.getErrorCode();
                }
                new android.os.Handler(this.b).post(new com.unity3d.player.a.e.RunnableC0002a(this.a, 0L, this.c, iArr3, iArr4));
            }
        }
    }

    private a(android.content.Context context) {
        if (a != null) {
            throw new java.lang.RuntimeException("AssetPackManagerWrapper should be created only once. Use getInstance() instead.");
        }
        this.b = com.google.android.play.core.assetpacks.AssetPackManagerFactory.getInstance(context);
        this.c = new java.util.HashSet();
    }

    public static com.unity3d.player.d a(android.content.Context context) {
        if (a == null) {
            a = new com.unity3d.player.a(context);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(java.lang.String str, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback, android.os.Looper looper) {
        synchronized (a) {
            if (this.d == null) {
                com.unity3d.player.a.b bVar = new com.unity3d.player.a.b(iAssetPackManagerDownloadStatusCallback, looper);
                this.b.registerListener(bVar);
                this.d = bVar;
            } else {
                ((com.unity3d.player.a.b) this.d).a(iAssetPackManagerDownloadStatusCallback);
            }
            this.c.add(str);
            this.b.fetch(java.util.Collections.singletonList(str));
        }
    }

    static /* synthetic */ java.lang.Object c(com.unity3d.player.a aVar) {
        aVar.d = null;
        return null;
    }

    @Override // com.unity3d.player.d
    public final java.lang.Object a(com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        com.unity3d.player.a.b bVar = new com.unity3d.player.a.b(this, iAssetPackManagerDownloadStatusCallback);
        this.b.registerListener(bVar);
        return bVar;
    }

    @Override // com.unity3d.player.d
    public final java.lang.String a(java.lang.String str) {
        com.google.android.play.core.assetpacks.AssetPackLocation packLocation = this.b.getPackLocation(str);
        return packLocation == null ? "" : packLocation.assetsPath();
    }

    @Override // com.unity3d.player.d
    public final void a(android.app.Activity activity, com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback) {
        this.b.showCellularDataConfirmation(activity).addOnSuccessListener(new com.unity3d.player.a.c(iAssetPackManagerMobileDataConfirmationCallback));
    }

    @Override // com.unity3d.player.d
    public final void a(java.lang.Object obj) {
        if (obj instanceof com.unity3d.player.a.b) {
            this.b.unregisterListener((com.unity3d.player.a.b) obj);
        }
    }

    @Override // com.unity3d.player.d
    public final void a(java.lang.String[] strArr) {
        this.b.cancel(java.util.Arrays.asList(strArr));
    }

    @Override // com.unity3d.player.d
    public final void a(java.lang.String[] strArr, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        for (java.lang.String str : strArr) {
            this.b.getPackStates(java.util.Collections.singletonList(str)).addOnCompleteListener(new com.unity3d.player.a.d(iAssetPackManagerDownloadStatusCallback, str));
        }
    }

    @Override // com.unity3d.player.d
    public final void a(java.lang.String[] strArr, com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        this.b.getPackStates(java.util.Arrays.asList(strArr)).addOnCompleteListener(new com.unity3d.player.a.e(iAssetPackManagerStatusQueryCallback, strArr));
    }

    @Override // com.unity3d.player.d
    public final void b(java.lang.String str) {
        this.b.removePack(str);
    }
}
