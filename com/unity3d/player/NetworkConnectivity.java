package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class NetworkConnectivity extends android.app.Activity {
    private int d;
    private android.net.ConnectivityManager e;
    private final int a = 0;
    private final int b = 1;
    private final int c = 2;
    private final android.net.ConnectivityManager.NetworkCallback f = new android.net.ConnectivityManager.NetworkCallback() { // from class: com.unity3d.player.NetworkConnectivity.1
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(android.net.Network network) {
            super.onAvailable(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities networkCapabilities) {
            com.unity3d.player.NetworkConnectivity networkConnectivity;
            int i;
            super.onCapabilitiesChanged(network, networkCapabilities);
            if (networkCapabilities.hasTransport(0)) {
                networkConnectivity = com.unity3d.player.NetworkConnectivity.this;
                i = 1;
            } else {
                networkConnectivity = com.unity3d.player.NetworkConnectivity.this;
                i = 2;
            }
            networkConnectivity.d = i;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(android.net.Network network) {
            super.onLost(network);
            com.unity3d.player.NetworkConnectivity.this.d = 0;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onUnavailable() {
            super.onUnavailable();
            com.unity3d.player.NetworkConnectivity.this.d = 0;
        }
    };

    public NetworkConnectivity(android.content.Context context) {
        this.d = 0;
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) context.getSystemService("connectivity");
        this.e = connectivityManager;
        connectivityManager.registerDefaultNetworkCallback(this.f);
        android.net.NetworkInfo activeNetworkInfo = this.e.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return;
        }
        this.d = activeNetworkInfo.getType() != 0 ? 2 : 1;
    }

    public final int a() {
        return this.d;
    }

    public final void b() {
        this.e.unregisterNetworkCallback(this.f);
    }
}
