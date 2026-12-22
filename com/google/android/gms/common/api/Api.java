package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes.dex */
public final class Api<O extends com.google.android.gms.common.api.Api.ApiOptions> {
    private final java.lang.String mName;
    private final com.google.android.gms.common.api.Api.zza<?, O> zzfls;
    private final com.google.android.gms.common.api.Api.zzh<?, O> zzflt;
    private final com.google.android.gms.common.api.Api.zzf<?> zzflu;
    private final com.google.android.gms.common.api.Api.zzi<?> zzflv;

    public interface ApiOptions {

        public interface HasAccountOptions extends com.google.android.gms.common.api.Api.ApiOptions.HasOptions, com.google.android.gms.common.api.Api.ApiOptions.NotRequiredOptions {
            android.accounts.Account getAccount();
        }

        public interface HasGoogleSignInAccountOptions extends com.google.android.gms.common.api.Api.ApiOptions.HasOptions {
            com.google.android.gms.auth.api.signin.GoogleSignInAccount getGoogleSignInAccount();
        }

        public interface HasOptions extends com.google.android.gms.common.api.Api.ApiOptions {
        }

        public static final class NoOptions implements com.google.android.gms.common.api.Api.ApiOptions.NotRequiredOptions {
            private NoOptions() {
            }
        }

        public interface NotRequiredOptions extends com.google.android.gms.common.api.Api.ApiOptions {
        }

        public interface Optional extends com.google.android.gms.common.api.Api.ApiOptions.HasOptions, com.google.android.gms.common.api.Api.ApiOptions.NotRequiredOptions {
        }
    }

    public static abstract class zza<T extends com.google.android.gms.common.api.Api.zze, O> extends com.google.android.gms.common.api.Api.zzd<T, O> {
        public abstract T zza(android.content.Context context, android.os.Looper looper, com.google.android.gms.common.internal.zzr zzrVar, O o, com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks connectionCallbacks, com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener);
    }

    public interface zzb {
    }

    public static class zzc<C extends com.google.android.gms.common.api.Api.zzb> {
    }

    public static abstract class zzd<T extends com.google.android.gms.common.api.Api.zzb, O> {
        public int getPriority() {
            return com.google.android.gms.nearby.messages.Strategy.TTL_SECONDS_INFINITE;
        }

        public java.util.List<com.google.android.gms.common.api.Scope> zzr(O o) {
            return java.util.Collections.emptyList();
        }
    }

    public interface zze extends com.google.android.gms.common.api.Api.zzb {
        void disconnect();

        void dump(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr);

        android.content.Intent getSignInIntent();

        boolean isConnected();

        boolean isConnecting();

        void zza(com.google.android.gms.common.internal.zzan zzanVar, java.util.Set<com.google.android.gms.common.api.Scope> set);

        void zza(com.google.android.gms.common.internal.zzj zzjVar);

        void zza(com.google.android.gms.common.internal.zzp zzpVar);

        boolean zzaay();

        boolean zzabj();

        boolean zzagg();

        android.os.IBinder zzagh();

        java.lang.String zzagi();
    }

    public static final class zzf<C extends com.google.android.gms.common.api.Api.zze> extends com.google.android.gms.common.api.Api.zzc<C> {
    }

    public interface zzg<T extends android.os.IInterface> extends com.google.android.gms.common.api.Api.zzb {
    }

    public static abstract class zzh<T extends com.google.android.gms.common.api.Api.zzg, O> extends com.google.android.gms.common.api.Api.zzd<T, O> {
    }

    public static final class zzi<C extends com.google.android.gms.common.api.Api.zzg> extends com.google.android.gms.common.api.Api.zzc<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends com.google.android.gms.common.api.Api.zze> Api(java.lang.String str, com.google.android.gms.common.api.Api.zza<C, O> zzaVar, com.google.android.gms.common.api.Api.zzf<C> zzfVar) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(zzaVar, "Cannot construct an Api with a null ClientBuilder");
        com.google.android.gms.common.internal.zzbq.checkNotNull(zzfVar, "Cannot construct an Api with a null ClientKey");
        this.mName = str;
        this.zzfls = zzaVar;
        this.zzflt = null;
        this.zzflu = zzfVar;
        this.zzflv = null;
    }

    public final java.lang.String getName() {
        return this.mName;
    }

    public final com.google.android.gms.common.api.Api.zzd<?, O> zzagd() {
        return this.zzfls;
    }

    public final com.google.android.gms.common.api.Api.zza<?, O> zzage() {
        com.google.android.gms.common.internal.zzbq.zza(this.zzfls != null, "This API was constructed with a SimpleClientBuilder. Use getSimpleClientBuilder");
        return this.zzfls;
    }

    public final com.google.android.gms.common.api.Api.zzc<?> zzagf() {
        com.google.android.gms.common.api.Api.zzf<?> zzfVar = this.zzflu;
        if (zzfVar != null) {
            return zzfVar;
        }
        throw new java.lang.IllegalStateException("This API was constructed with null client keys. This should not be possible.");
    }
}
