package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public final class g extends android.app.Fragment {
    private final com.unity3d.player.IPermissionRequestCallbacks a;
    private final android.app.Activity b;
    private final android.os.Looper c;

    class a implements java.lang.Runnable {
        private com.unity3d.player.IPermissionRequestCallbacks b;
        private java.lang.String c;
        private int d;
        private boolean e;

        a(com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks, java.lang.String str, int i, boolean z) {
            this.b = iPermissionRequestCallbacks;
            this.c = str;
            this.d = i;
            this.e = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.d;
            if (i != -1) {
                if (i == 0) {
                    this.b.onPermissionGranted(this.c);
                }
            } else if (this.e) {
                this.b.onPermissionDenied(this.c);
            } else {
                this.b.onPermissionDeniedAndDontAskAgain(this.c);
            }
        }
    }

    public g() {
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public g(android.app.Activity activity, com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks) {
        this.a = iPermissionRequestCallbacks;
        this.b = activity;
        this.c = android.os.Looper.myLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(java.lang.String[] strArr) {
        for (java.lang.String str : strArr) {
            this.a.onPermissionDenied(str);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        requestPermissions(getArguments().getStringArray("PermissionNames"), 96489);
    }

    @Override // android.app.Fragment
    public final void onRequestPermissionsResult(int i, java.lang.String[] strArr, int[] iArr) {
        if (i != 96489) {
            return;
        }
        if (strArr.length != 0) {
            for (int i2 = 0; i2 < strArr.length && i2 < iArr.length; i2++) {
                com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks = this.a;
                if (iPermissionRequestCallbacks != null && this.b != null && this.c != null) {
                    if (iPermissionRequestCallbacks instanceof com.unity3d.player.UnityPermissions.ModalWaitForPermissionResponse) {
                        iPermissionRequestCallbacks.onPermissionGranted(strArr[i2]);
                    } else {
                        java.lang.String str = strArr[i2] == null ? "<null>" : strArr[i2];
                        new android.os.Handler(this.c).post(new com.unity3d.player.g.a(this.a, str, iArr[i2], this.b.shouldShowRequestPermissionRationale(str)));
                    }
                }
            }
        } else if (this.a != null && this.b != null && this.c != null) {
            final java.lang.String[] stringArray = getArguments().getStringArray("PermissionNames");
            if (this.a instanceof com.unity3d.player.UnityPermissions.ModalWaitForPermissionResponse) {
                a(stringArray);
            } else {
                new android.os.Handler(this.c).post(new java.lang.Runnable() { // from class: com.unity3d.player.g.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.unity3d.player.g.this.a(stringArray);
                    }
                });
            }
        }
        android.app.FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commit();
    }
}
